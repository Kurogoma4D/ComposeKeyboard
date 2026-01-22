package dev.krgm4d.composekeyboard.viewmodel

import androidx.lifecycle.ViewModel

class KeyboardViewModel : ViewModel() {
    // Text input callback (injected from IMEService)
    var onCommitText: ((String) -> Unit)? = null

    fun onKeyClick(key: String) {
        // When keyboard key is clicked
        onCommitText?.invoke(key)
    }
}
