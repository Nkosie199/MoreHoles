package com.mygdx.moreholes.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Which buttons fingers (or the mouse) are on, and which were pressed since the last frame. Presses are caught as
 * they happen, so a tap shorter than a frame still counts. Several fingers count at once, so a player can hold "left"
 * and tap "turn". A finger already down when the screen opened doesn't hold anything until it lifts.
 */
public class Pointers extends InputAdapter {
    private static final int MAX_FINGERS = 5;

    private final Canvas canvas;
    private final Vector2 point = new Vector2();
    private final List<Vector2> downsSinceLastFrame = new ArrayList<>();
    private final List<Vector2> downs = new ArrayList<>();
    private final Set<Button> held = new HashSet<>();
    private final Set<Button> pressed = new HashSet<>();
    private boolean armed;

    /** Starts listening for presses; the newest Pointers gets them. */
    public Pointers(Canvas canvas) {
        this.canvas = canvas;
        Gdx.input.setInputProcessor(this);
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        downsSinceLastFrame.add(canvas.toWorld(screenX, screenY, new Vector2()));
        return true;
    }

    /** Call once a frame, before asking about any button. */
    public void update(Iterable<Button> buttons) {
        downs.clear();
        downs.addAll(downsSinceLastFrame);
        downsSinceLastFrame.clear();
        pressed.clear();
        for (Vector2 down : downs) {
            addButtonsAt(down, buttons, pressed);
        }
        held.clear();
        armed = armed || !Gdx.input.isTouched();
        if (!armed) {
            return;
        }
        for (int finger = 0; finger < MAX_FINGERS; finger++) {
            if (Gdx.input.isTouched(finger)) {
                addButtonsAt(canvas.toWorld(Gdx.input.getX(finger), Gdx.input.getY(finger), point), buttons, held);
            }
        }
        held.addAll(pressed);
    }

    private static void addButtonsAt(Vector2 at, Iterable<Button> buttons, Set<Button> into) {
        for (Button button : buttons) {
            if (button.contains(at)) {
                into.add(button);
            }
        }
    }

    public boolean isHeld(Button button) {
        return held.contains(button);
    }

    public boolean justPressed(Button button) {
        return pressed.contains(button);
    }

    /** Where the first press since the last frame landed in world units, or null if there was none. */
    public Vector2 tapPoint() {
        return downs.isEmpty() ? null : downs.get(0);
    }
}
