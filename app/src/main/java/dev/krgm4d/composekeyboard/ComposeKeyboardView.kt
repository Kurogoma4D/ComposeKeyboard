package dev.krgm4d.composekeyboard

import android.content.Context
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.AbstractComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.savedstate.SavedStateRegistryOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner
import dev.krgm4d.composekeyboard.ui.KeyboardScreen
import dev.krgm4d.composekeyboard.viewmodel.KeyboardViewModel

class ComposeKeyboardView(
    context: Context,
    private val lifecycleOwner: LifecycleOwner,
    private val viewModelStoreOwner: ViewModelStoreOwner,
    private val savedStateRegistryOwner: SavedStateRegistryOwner
) : AbstractComposeView(context) {

    var onCommitText: ((String) -> Unit)? = null

    init {
        // Dispose Composition when View is detached from Window
        setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow)
    }

    override fun onAttachedToWindow() {
        // Set LifecycleOwner to all parent View hierarchies
        var currentParent = parent
        while (currentParent != null) {
            if (currentParent is View) {
                currentParent.setViewTreeLifecycleOwner(lifecycleOwner)
                currentParent.setViewTreeSavedStateRegistryOwner(savedStateRegistryOwner)
            }
            currentParent = currentParent.parent
        }

        setViewTreeLifecycleOwner(lifecycleOwner)
        setViewTreeSavedStateRegistryOwner(savedStateRegistryOwner)

        super.onAttachedToWindow()
    }

    @Composable
    override fun Content() {
        // Get ViewModel with specified ViewModelStoreOwner
        val viewModel: KeyboardViewModel = viewModel(viewModelStoreOwner = viewModelStoreOwner)
        viewModel.onCommitText = onCommitText

        // Compose UI root
        KeyboardScreen(viewModel = viewModel)
    }
}
