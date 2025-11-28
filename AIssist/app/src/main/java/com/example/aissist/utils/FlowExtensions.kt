package com.example.aissist.utils

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

fun <T> Flow<T>.collectWhenStarted(owner: LifecycleOwner, collector: suspend (T) -> Unit) {
    owner.lifecycleScope.launch {
        owner.repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
            this@collectWhenStarted.collect { collector(it) }
        }
    }
}
