package com.mygdx.moreholes.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;

/** Asks about several keys that mean the same thing at once. */
public final class Keyboard {
    private Keyboard() {
    }

    public static boolean justPressed(int... keys) {
        for (int key : keys) {
            if (Gdx.input.isKeyJustPressed(key)) {
                return true;
            }
        }
        return false;
    }

    public static boolean held(int... keys) {
        for (int key : keys) {
            if (Gdx.input.isKeyPressed(key)) {
                return true;
            }
        }
        return false;
    }

    /** Esc, Backspace or Android's back button. */
    public static boolean backPressed() {
        return justPressed(Keys.ESCAPE, Keys.BACK, Keys.BACKSPACE);
    }

    public static boolean confirmPressed() {
        return justPressed(Keys.ENTER, Keys.SPACE, Keys.NUMPAD_ENTER);
    }
}
