package com.example.apurbokeyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class ApurboInputMethodService : InputMethodService() {

    override fun onCreateInputView(): View {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(16, 24, 16, 24)
        }

        val helloButton = Button(this).apply {
            text = "Apurbo"
            setOnClickListener {
                currentInputConnection?.commitText("Apurbo ", 1)
            }
        }

        val spaceButton = Button(this).apply {
            text = "Space"
            setOnClickListener {
                currentInputConnection?.commitText(" ", 1)
            }
        }

        val backspaceButton = Button(this).apply {
            text = "Del"
            setOnClickListener {
                currentInputConnection?.deleteSurroundingText(1, 0)
            }
        }

        container.addView(helloButton)
        container.addView(spaceButton)
        container.addView(backspaceButton)
        return container
    }
}
