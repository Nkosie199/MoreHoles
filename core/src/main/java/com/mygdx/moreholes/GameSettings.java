package com.mygdx.moreholes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Peripheral;
import com.badlogic.gdx.Preferences;
import com.mygdx.moreholes.ui.Choice;
import java.util.Arrays;
import java.util.List;

/** The player's settings, kept between visits (in the browser's storage on the web). */
class GameSettings {
    private static final int AUTO = 0;
    private static final int ALWAYS = 1;
    private static final float[] PACES = {0.65f, 1f};

    private final Choice touchButtons;
    private final Choice speed;

    GameSettings(Preferences store) {
        touchButtons = new Choice(store, "touchButtons", "On-screen buttons", AUTO, "Auto", "Always", "Off");
        speed = new Choice(store, "speed", "Speed", 1, "Gentle", "Normal");
    }

    List<Choice> all() {
        return Arrays.asList(touchButtons, speed);
    }

    /** "Auto" shows them on phones and tablets, and hides them where there's no touch screen. */
    boolean showTouchButtons() {
        switch (touchButtons.index()) {
            case AUTO:
                return Gdx.input.isPeripheralAvailable(Peripheral.MultitouchScreen);
            case ALWAYS:
                return true;
            default:
                return false;
        }
    }

    /** How fast the whole world runs: Gentle slows everything, Molly included. */
    float pace() {
        return PACES[speed.index()];
    }
}
