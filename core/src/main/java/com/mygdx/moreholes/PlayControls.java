package com.mygdx.moreholes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.mygdx.moreholes.ui.Canvas;
import com.mygdx.moreholes.ui.Keyboard;
import com.mygdx.moreholes.ui.Pointers;
import com.mygdx.moreholes.view.Layout;
import com.mygdx.moreholes.world.Direction;
import com.mygdx.moreholes.world.GridBody;

/**
 * Turns keys, on-screen buttons and touches on the field into Molly's moves. Holding a finger on the field steers
 * Molly towards it; tapping Molly packs dirt. Read once a frame with {@link #read}.
 */
class PlayControls {
    private static final int MAX_FINGERS = 5;
    private static final float ON_MOLLY = Layout.TILE * 0.75f;

    private final TouchPad pad;
    private final Canvas canvas;
    private final Vector2 point = new Vector2();
    private Direction direction;
    private boolean dig;
    private boolean pause;

    PlayControls(TouchPad pad, Canvas canvas) {
        this.pad = pad;
        this.canvas = canvas;
    }

    /** @param pointers already updated this frame; @param game where the game is drawn in the world */
    void read(Pointers pointers, Rectangle game, GridBody molly) {
        pause = Keyboard.justPressed(Keys.P, Keys.ESCAPE, Keys.BACK) || pointers.justPressed(pad.pause);
        dig = Keyboard.justPressed(Keys.SPACE, Keys.E) || pointers.justPressed(pad.dig)
            || tappedMolly(pointers.tapPoint(), game, molly);
        direction = keyOrPadDirection(pointers);
        if (direction == null) {
            direction = fieldDirection(game, molly);
        }
    }

    private Direction keyOrPadDirection(Pointers pointers) {
        if (Keyboard.held(Keys.UP, Keys.W) || pointers.isHeld(pad.up)) {
            return Direction.UP;
        }
        if (Keyboard.held(Keys.DOWN, Keys.S) || pointers.isHeld(pad.down)) {
            return Direction.DOWN;
        }
        if (Keyboard.held(Keys.LEFT, Keys.A) || pointers.isHeld(pad.left)) {
            return Direction.LEFT;
        }
        if (Keyboard.held(Keys.RIGHT, Keys.D) || pointers.isHeld(pad.right)) {
            return Direction.RIGHT;
        }
        return null;
    }

    /** The way from Molly to the first finger held on the field, or null. */
    private Direction fieldDirection(Rectangle game, GridBody molly) {
        for (int finger = 0; finger < MAX_FINGERS; finger++) {
            if (!Gdx.input.isTouched(finger)) {
                continue;
            }
            canvas.toWorld(Gdx.input.getX(finger), Gdx.input.getY(finger), point);
            if (!onField(point, game)) {
                continue;
            }
            float dx = point.x - game.x - centreX(molly);
            float dy = point.y - game.y - centreY(molly);
            if (Math.abs(dx) < ON_MOLLY && Math.abs(dy) < ON_MOLLY) {
                return null;
            }
            if (Math.abs(dx) > Math.abs(dy)) {
                return dx > 0 ? Direction.RIGHT : Direction.LEFT;
            }
            return dy > 0 ? Direction.UP : Direction.DOWN;
        }
        return null;
    }

    private static boolean tappedMolly(Vector2 tap, Rectangle game, GridBody molly) {
        return tap != null && onField(tap, game)
            && Math.abs(tap.x - game.x - centreX(molly)) < ON_MOLLY
            && Math.abs(tap.y - game.y - centreY(molly)) < ON_MOLLY;
    }

    private static boolean onField(Vector2 at, Rectangle game) {
        return at.x >= game.x && at.x <= game.x + Layout.FIELD_WIDTH
            && at.y >= game.y && at.y < game.y + Layout.FIELD_HEIGHT;
    }

    private static float centreX(GridBody molly) {
        return (molly.drawX() + 0.5f) * Layout.TILE;
    }

    private static float centreY(GridBody molly) {
        return (molly.drawY() + 0.5f) * Layout.TILE;
    }

    Direction direction() {
        return direction;
    }

    boolean dig() {
        return dig;
    }

    boolean pause() {
        return pause;
    }
}
