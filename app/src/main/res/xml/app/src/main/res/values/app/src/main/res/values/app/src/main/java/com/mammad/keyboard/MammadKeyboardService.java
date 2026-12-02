package com.mammad.keyboard;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.LinearLayout;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;

public class MammadKeyboardService extends InputMethodService {

    private boolean english = false;
    private LinearLayout keyboard;

    @Override
    public View onCreateInputView() {
        buildKeyboard();
        return keyboard;
    }

    private void buildKeyboard() {
        keyboard = new LinearLayout(this);
        keyboard.setOrientation(LinearLayout.VERTICAL);
        keyboard.setPadding(5, 8, 5, 8);
        keyboard.setBackgroundColor(Color.rgb(22, 24, 27));

        String[][] keys;

        if (english) {
            keys = new String[][] {
                {"q","w","e","r","t","y","u","i","o","p"},
                {"a","s","d","f","g","h","j","k","l"},
                {"z","x","c","v","b","n","m"}
            };
        } else {
            keys = new String[][] {
                {"ض","ص","ث","ق","ف","غ","ع","ه","خ","ح","ج"},
                {"ش","س","ی","ب","ل","ا","ت","ن","م","ک","گ"},
                {"ظ","ط","ز","ر","ذ","د","پ","و"}
            };
        }

        for (String[] row : keys) {
            addRow(row);
        }

        addRow(new String[] {
            "🌐", "۱۲۳", "،", "فاصله", "⌫", "↵"
        });
    }

    private void addRow(String[] labels) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);

        for (String label : labels) {
            Button button = new Button(this);
            button.setText(label);
            button.setTextColor(Color.WHITE);
            button.setTextSize(label.equals("فاصله") ? 13 : 17);
            button.setTypeface(Typeface.DEFAULT_BOLD);
            button.setAllCaps(false);
            button.setPadding(0, 0, 0, 0);
            button.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                    label.equals("🌐")
                    ? Color.rgb(0, 170, 170)
                    : Color.rgb(48, 52, 58)
                )
            );

            LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                    0, dp(48), 1
                );

            params.setMargins(2, 3, 2, 3);
            row.addView(button, params);

            button.setOnClickListener(v -> press(label));
        }

        keyboard.addView(row);
    }

    private void press(String key) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;

        switch (key) {
            case "🌐":
                english = !english;
                buildKeyboard();
                break;

            case "فاصله":
                ic.commitText(" ", 1);
                break;

            case "⌫":
                ic.deleteSurroundingText(1, 0);
                break;

            case "↵":
                ic.commitText("\n", 1);
                break;

            case "۱۲۳":
                ic.commitText("123", 1);
                break;

            default:
                ic.commitText(key, 1);
        }
    }

    private int dp(int value) {
        return (int) (value *
            getResources().getDisplayMetrics().density);
    }
                                }
