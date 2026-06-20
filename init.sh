#!/usr/bin/env bash
#
# KMP/CMP 보일러플레이트 초기화 스크립트.
# 새 프로젝트의 패키지명 / 앱 이름 / Gradle 컨벤션 플러그인 prefix 를 입력받아
# 전체 소스·설정을 일괄 치환하고, git 히스토리를 초기화한 뒤 스스로를 삭제한다.
#
# 사용법: 리포 루트에서  ./init.sh
#
set -euo pipefail

# macOS(BSD) / Linux(GNU) sed in-place 호환
if sed --version >/dev/null 2>&1; then SED_INPLACE=(-i); else SED_INPLACE=(-i ''); fi

# --- 가드: 리포 루트에서 실행되는지 확인 ----------------------------------------
if [ ! -f "app/settings.gradle.kts" ] || [ ! -f "init.sh" ]; then
  echo "✗ 리포 루트에서 실행하세요 (app/settings.gradle.kts 가 보이는 위치)."
  exit 1
fi

# --- placeholder (이 값들을 입력값으로 치환) ------------------------------------
readonly OLD_PKG="com.example.kmptemplate"
readonly OLD_APP="KmpTemplate"
readonly OLD_PREFIX="template"   # 컨벤션 플러그인 id prefix: template.kmp.* / template.android.application

# --- 입력 ----------------------------------------------------------------------
read -rp "패키지 (예: com.acme.myapp): " PKG
read -rp "앱 표시 이름 (예: MyApp): " APP
DEFAULT_PREFIX="$(printf '%s' "$PKG" | awk -F. '{print $NF}')"
read -rp "Gradle 컨벤션 플러그인 prefix [$DEFAULT_PREFIX]: " PREFIX
PREFIX="${PREFIX:-$DEFAULT_PREFIX}"

# --- 검증 ----------------------------------------------------------------------
printf '%s' "$PKG" | grep -Eq '^[a-z][a-z0-9_]*(\.[a-z][a-z0-9_]*)+$' \
  || { echo "✗ 패키지 형식이 올바르지 않습니다 (소문자.소문자, 최소 2단계)."; exit 1; }
[ -n "$APP" ] || { echo "✗ 앱 이름은 비울 수 없습니다."; exit 1; }
printf '%s' "$PREFIX" | grep -Eq '^[a-z][a-z0-9_]*$' \
  || { echo "✗ prefix 는 소문자/숫자만 가능합니다."; exit 1; }

PKG_PATH="$(printf '%s' "$PKG" | tr '.' '/')"

cat <<EOF

  패키지   : $OLD_PKG  ->  $PKG
  앱 이름  : $OLD_APP  ->  $APP
  플러그인 : $OLD_PREFIX.kmp.*  ->  $PREFIX.kmp.*

EOF
read -rp "진행할까요? [y/N] " OK
[ "$OK" = "y" ] || [ "$OK" = "Y" ] || { echo "취소됨."; exit 1; }

# --- 1) 텍스트 치환 ------------------------------------------------------------
find . -type f \
  \( -name '*.kt' -o -name '*.kts' -o -name '*.xml' -o -name '*.swift' \
     -o -name '*.plist' -o -name '*.xcconfig' -o -name '*.toml' \
     -o -name '*.pbxproj' -o -name '*.md' -o -name '*.properties' \) \
  -not -path './.git/*' -not -path '*/build/*' -not -path '*/.gradle/*' -print0 \
| xargs -0 sed "${SED_INPLACE[@]}" \
    -e "s/${OLD_PKG//./\\.}/$PKG/g" \
    -e "s/${OLD_PREFIX}\\.kmp\\./$PREFIX.kmp./g" \
    -e "s/${OLD_PREFIX}\\.android\\.application/$PREFIX.android.application/g" \
    -e "s/templateKmp/${PREFIX}Kmp/g" \
    -e "s/templateAndroidApp/${PREFIX}AndroidApp/g" \
    -e "s/$OLD_APP/$APP/g"

# --- 2) 패키지 디렉토리 트리 이동 ----------------------------------------------
#     .../kotlin/com/example/kmptemplate/<rest>  ->  .../kotlin/<PKG_PATH>/<rest>
OLD_PKG_PATH="$(printf '%s' "$OLD_PKG" | tr '.' '/')"
while IFS= read -r d; do
  base="$d"; for _ in $(seq 1 $(printf '%s' "$OLD_PKG" | awk -F. '{print NF}')); do base="$(dirname "$base")"; done
  dest="$base/$PKG_PATH"
  mkdir -p "$dest"
  ( shopt -s dotglob nullglob; mv "$d"/* "$dest"/ 2>/dev/null || true )
  # 비워진 옛 패키지 상위 디렉토리 정리
  old_top="$base/$(printf '%s' "$OLD_PKG" | cut -d. -f1)"
  rm -rf "$base/$OLD_PKG_PATH"
  find "$old_top" -type d -empty -delete 2>/dev/null || true
done < <(find . -type d -path "*/kotlin/$OLD_PKG_PATH" -not -path '*/build/*')

# --- 3) git 히스토리 초기화 ----------------------------------------------------
rm -rf .git
git init -q

# --- 4) 자기 자신 삭제 ---------------------------------------------------------
rm -f init.sh

cat <<EOF
✓ 초기화 완료.

다음 단계:
  cd app && ./gradlew :androidApp:assembleDebug   # 빌드 확인
  git add -A && git commit -m "Initial commit"

iOS 번들 ID / 서명은 app/iosApp/Configuration/Config.xcconfig 에서 TEAM_ID 등을 설정하세요.
EOF
