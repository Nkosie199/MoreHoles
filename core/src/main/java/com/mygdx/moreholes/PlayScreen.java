package com.mygdx.moreholes;

import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.mygdx.moreholes.ui.Button;
import com.mygdx.moreholes.ui.ButtonPainter;
import com.mygdx.moreholes.ui.Canvas;
import com.mygdx.moreholes.ui.Icon;
import com.mygdx.moreholes.ui.Keyboard;
import com.mygdx.moreholes.ui.OverlayMenu;
import com.mygdx.moreholes.ui.Palette;
import com.mygdx.moreholes.ui.Pointers;
import com.mygdx.moreholes.view.WorldView;
import com.mygdx.moreholes.world.World;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** One game, from Molly's first day until she dies: playing, paused (with a menu), or over (with a menu). */
class PlayScreen extends ScreenAdapter {
    private static final float MAX_FRAME = 0.1f;
    // Stops taps or keys from the moment Molly dies from choosing something on the game-over menu.
    private static final float OVER_MENU_DELAY = 1f;
    private static final Color SIDES = new Color(0.12f, 0.08f, 0.06f, 1f);

    private enum State { PLAYING, PAUSED, OVER }

    private final MoreHoles game;
    private final Canvas canvas;
    private final GameSettings settings;
    private final Pointers pointers;
    private final TouchPad pad = new TouchPad();
    private final PlayControls controls;
    private final WorldView view = new WorldView();
    private final List<Button> playButtons = new ArrayList<>();
    private final Button resume = new Button("Keep playing", Icon.PLAY, Palette.GO);
    private final Button restart = new Button("Start again", Icon.RESTART, Palette.ACTION);
    private final Button quit = new Button("Menu", Icon.HOME, Palette.CALM);
    private final Button again = new Button("Dig again", Icon.RESTART, Palette.GO);
    private final Button menu = new Button("Menu", Icon.HOME, Palette.CALM);
    private final OverlayMenu pauseMenu = new OverlayMenu("Paused", resume, restart, quit);
    private final OverlayMenu overMenu = new OverlayMenu("Game over", again, menu);
    private World world;
    private PlayLayout layout;
    private State state;
    private float overFor;

    PlayScreen(MoreHoles game) {
        this.game = game;
        this.canvas = game.canvas();
        this.settings = game.settings();
        this.pointers = new Pointers(canvas);
        this.controls = new PlayControls(pad, canvas);
        newGame();
        arrange();
    }

    private void newGame() {
        world = World.newGame(new Random());
        state = State.PLAYING;
        overFor = 0;
    }

    /** Lays the screen out for the window's shape and whether on-screen buttons are wanted. */
    private void arrange() {
        boolean buttons = settings.showTouchButtons();
        layout = PlayLayout.arrange(pad, buttons, Canvas.isWideWindow());
        pauseMenu.layout(layout.game);
        overMenu.layout(layout.game);
        playButtons.clear();
        if (buttons) {
            playButtons.addAll(pad.moves());
        }
        playButtons.add(pad.pause);
    }

    @Override
    public void resize(int width, int height) {
        arrange();
    }

    @Override
    public void render(float delta) {
        float frame = Math.min(delta, MAX_FRAME) * settings.pace();
        canvas.setWorldSize(layout.width, layout.height);
        switch (state) {
            case PLAYING:
                play(frame);
                break;
            case PAUSED:
                choose(pauseMenu);
                break;
            default:
                overFor += delta;
                world.update(frame, null);
                choose(overMenu);
                break;
        }
        if (game.getScreen() == this) {
            draw(state == State.PAUSED ? 0 : frame);
        }
    }

    private void play(float frame) {
        pointers.update(playButtons);
        controls.read(pointers, layout.game, world.molly().body());
        if (controls.pause()) {
            state = State.PAUSED;
            return;
        }
        if (controls.dig()) {
            world.plug();
        }
        world.update(frame, controls.direction());
        if (world.isOver()) {
            boolean best = game.bestScore().record(world.score());
            overMenu.setMessage(world.molly().lastHazard().description + " on day " + world.clock().day()
                + "\nScore " + world.score() + (best ? "  New best!" : ""));
            state = State.OVER;
        }
    }

    private void choose(OverlayMenu overlay) {
        pointers.update(overlay.buttons());
        if (overlay == overMenu && overFor < OVER_MENU_DELAY) {
            return;
        }
        Button chosen = overlay.chosen(pointers);
        if (Keyboard.justPressed(Keys.P, Keys.ESCAPE, Keys.BACK)) {
            chosen = overlay == pauseMenu ? resume : menu;
        }
        if (chosen == resume) {
            state = State.PLAYING;
        } else if (chosen == restart || chosen == again) {
            newGame();
        } else if (chosen == quit || chosen == menu) {
            game.showMenu();
        }
    }

    private void draw(float frame) {
        canvas.begin(MoreHoles.BACKGROUND);
        canvas.shapes().begin(ShapeType.Filled);
        canvas.shapes().setColor(SIDES);
        canvas.shapes().rect(0, 0, layout.width, layout.height);
        canvas.shapes().end();
        canvas.moveOrigin(layout.game.x, layout.game.y);
        view.draw(world, canvas.shapes(), canvas.batch(), canvas.font(), frame);
        canvas.resetOrigin();
        ButtonPainter.draw(canvas, playButtons, null, state == State.PLAYING ? pointers : null);
        if (state == State.PAUSED) {
            pauseMenu.draw(canvas, pointers);
        } else if (state == State.OVER && overFor >= OVER_MENU_DELAY) {
            overMenu.draw(canvas, pointers);
        }
    }

    /** The browser tab or app lost focus: stop the game rather than let Molly be eaten unseen. */
    @Override
    public void pause() {
        if (state == State.PLAYING) {
            state = State.PAUSED;
        }
    }

    @Override
    public void dispose() {
        view.dispose();
    }
}
