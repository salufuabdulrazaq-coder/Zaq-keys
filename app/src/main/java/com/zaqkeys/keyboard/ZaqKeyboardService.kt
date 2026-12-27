package com.zaqkeys.keyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class ZaqKeyboardService : InputMethodService() {

    override fun onCreateInputView(): View {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(8, 8, 8, 8)
        }

        val rows = listOf(
            "qwertyuiop",
            "asdfghjkl",
            "zxcvbnm"
        )

        for (row in rows) {
            val rowLayout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }
            for (char in row) {
                val btn = Button(this).apply {
                    text = char.toString()
                    layoutParams = LinearLayout.LayoutParams(0, 140, 1f)
                    setOnClickListener {
                        currentInputConnection?.commitText(char.toString(), 1)
                    }
                }
                rowLayout.addView(btn)
            }
            layout.addView(rowLayout)
        }

        val bottomRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        val spaceBtn = Button(this).apply {
            text = "SPACE"
            layoutParams = LinearLayout.LayoutParams(0, 140, 3f)
            setOnClickListener {
                currentInputConnection?.commitText(" ", 1)
            }
        }

        val deleteBtn = Button(this).apply {
            text = "⌫"
            layoutParams = LinearLayout.LayoutParams(0, 140, 1f)
            setOnClickListener {
                currentInputConnection?.deleteSurroundingText(1, 0)
            }
        }

        val enterBtn = Button(this).apply {
            text = "ENTER"
            layoutParams = LinearLayout.LayoutParams(0, 140, 1f)
            setOnClickListener {
                currentInputConnection?.commitText("\n", 1)
            }
        }

        bottomRow.addView(spaceBtn)
        bottomRow.addView(deleteBtn)
        bottomRow.addView(enterBtn)
        layout.addView(bottomRow)

        return layout
    }
}