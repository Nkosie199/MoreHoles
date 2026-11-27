package com.mygdx.moreholes.ui;

import com.badlogic.gdx.Input.Keys;
import java.util.Arrays;
import java.util.List;

/** A column of buttons chosen by tap, click, or the arrow keys and Enter. */
public class ButtonMenu {
    private final List<Button> buttons;
    private int focus;

    public ButtonMenu(Button... buttons) {
        this.buttons = Arrays.asList(buttons);
    }

    /** Stacks the buttons downwards from top, centred on centreX. */
    public void layoutColumn(float centreX, float top, float width, float height, float gap) {
        for (int i = 0; i < buttons.size(); i++) {
            buttons.get(i).place(centreX - width / 2f, top - height - i * (height + gap), width, height);
        }
    }

    /** The button chosen this frame, or null. Up and Down move the highlight; Enter or Space picks it. */
    public Button chosen(Pointers pointers) {
        if (Keyboard.justPressed(Keys.DOWN, Keys.S, Keys.TAB)) {
            focus = (focus + 1) % buttons.size();
        }
        if (Keyboard.justPressed(Keys.UP, Keys.W)) {
            focus = (focus + buttons.size() - 1) % buttons.size();
        }
        if (Keyboard.confirmPressed()) {
            return buttons.get(focus);
        }
        for (int i = 0; i < buttons.size(); i++) {
            if (pointers.justPressed(buttons.get(i))) {
                focus = i;
                return buttons.get(i);
            }
        }
        return null;
    }

    public List<Button> buttons() {
        return buttons;
    }

    public Button focused() {
        return buttons.get(focus);
    }
}
