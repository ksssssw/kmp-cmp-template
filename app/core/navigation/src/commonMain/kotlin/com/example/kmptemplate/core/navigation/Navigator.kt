package com.example.kmptemplate.core.navigation

import androidx.navigation3.runtime.NavKey

class Navigator(val state: NavigationState) {

    fun navigate(key: NavKey) {
        when (key) {
            state.currentTopLevelKey -> clearSubStack()
            in state.topLevelKeys    -> goToTopLevel(key)
            else                     -> goToKey(key)
        }
    }

    fun goBack() {
        when {
            state.currentSubStack.size > 1 -> state.currentSubStack.removeLastOrNull()
            state.topLevelStack.size > 1   -> state.topLevelStack.removeLastOrNull()
            else                           -> Unit // 시작 루트: 시스템이 종료를 처리하므로 no-op
        }
    }

    private fun goToKey(key: NavKey) {
        state.currentSubStack.apply { remove(key); add(key) }
    }

    // 탭 전환은 히스토리를 누적하지 않는다 — 불변식: [startKey] 또는 [startKey, 현재탭].
    // 비홈 탭에서 백 → 홈 한 번에 이동, 홈에서 백 → 시스템 처리(종료).
    private fun goToTopLevel(key: NavKey) {
        state.topLevelStack.apply {
            while (size > 1) removeAt(lastIndex)
            if (key != state.startKey) add(key)
        }
    }

    private fun clearSubStack() {
        state.currentSubStack.run {
            if (size > 1) subList(1, size).clear()
        }
    }
}
