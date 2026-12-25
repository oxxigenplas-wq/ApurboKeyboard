package com.example.apurbokeyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class ApurboInputMethodService : InputMethodService() {
    override fun onCreateInputView(): View {
        return LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            addView(Button(context).apply {
                text = "ক"
                setOnClickListener {
                    currentInputConnection?.commitText("ক", 1)
                }
            })
            addView(Button(context).apply {
                text = "Space"
                setOnClickListener {
                    currentInputConnection?.commitText(" ", 1)
                }
            })
            addView(Button(context).apply {
                text = "⌫"
                setOnClickListener {
                    currentInputConnection?.deleteSurroundingText(1, 0)
                }
            })
        }
    }
}
