package com.mygdx.moreholes;

import com.badlogic.gdx.math.Rectangle;
import com.mygdx.moreholes.view.Layout;

/**
 * Where the game and the on-screen buttons go, in world units. With buttons, a tall screen gets the arrows and
 * "Pack dirt" under the game and a wide screen gets the arrows on the left and "Pack dirt" on the right.
 */
final class PlayLayout {
    private static final float ROW_HEIGHT = 320f;
    private static final float SIDE_WIDTH = 290f;
    private static final float ARROW = 96f;
    private static final float PAUSE_SIZE = 56f;

    final float width;
    final float height;
    /** Where the game (field and HUD) is drawn. */
    final Rectangle game;

    private PlayLayout(float width, float height, float gameX, float gameY) {
        this.width = width;
        this.height = height;
        this.game = new Rectangle(gameX, gameY, Layout.WIDTH, Layout.HEIGHT);
    }

    /** Places the pad's buttons and returns where everything else goes. */
    static PlayLayout arrange(TouchPad pad, boolean showButtons, boolean wideWindow) {
        PlayLayout layout;
        if (!showButtons) {
            layout = new PlayLayout(Layout.WIDTH, Layout.HEIGHT, 0, 0);
        } else if (wideWindow) {
            layout = new PlayLayout(SIDE_WIDTH + Layout.WIDTH + SIDE_WIDTH, Layout.HEIGHT, SIDE_WIDTH, 0);
            placeArrows(pad, SIDE_WIDTH / 2f, Layout.HEIGHT * 0.4f);
            pad.dig.place(layout.width - SIDE_WIDTH + 20f, Layout.HEIGHT * 0.4f - 110f, SIDE_WIDTH - 40f, 220f);
        } else {
            layout = new PlayLayout(Layout.WIDTH, Layout.HEIGHT + ROW_HEIGHT, 0, ROW_HEIGHT);
            placeArrows(pad, 30f + 1.5f * ARROW, ROW_HEIGHT / 2f);
            pad.dig.place(Layout.WIDTH - 230f, ROW_HEIGHT / 2f - 100f, 200f, 200f);
        }
        float top = layout.game.y + Layout.HEIGHT;
        pad.pause.place(layout.game.x + Layout.WIDTH - PAUSE_SIZE - 6f, top - PAUSE_SIZE - 4f, PAUSE_SIZE, PAUSE_SIZE);
        return layout;
    }

    /** A cross of four arrows around (centreX, centreY). */
    private static void placeArrows(TouchPad pad, float centreX, float centreY) {
        float half = ARROW / 2f;
        pad.up.place(centreX - half, centreY + half, ARROW, ARROW);
        pad.down.place(centreX - half, centreY - half - ARROW, ARROW, ARROW);
        pad.left.place(centreX - half - ARROW, centreY - half, ARROW, ARROW);
        pad.right.place(centreX + half, centreY - half, ARROW, ARROW);
    }
}
