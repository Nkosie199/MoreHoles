package com.mygdx.moreholes;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.mygdx.moreholes.ui.Button;
import com.mygdx.moreholes.ui.ButtonMenu;
import com.mygdx.moreholes.ui.ButtonPainter;
import com.mygdx.moreholes.ui.Canvas;
import com.mygdx.moreholes.ui.Fonts;
import com.mygdx.moreholes.ui.Icon;
import com.mygdx.moreholes.ui.Palette;
import com.mygdx.moreholes.ui.Pointers;

/** The first screen: Molly, the name, the best score, and big Play, How to play and Settings buttons. */
class MenuScreen extends ScreenAdapter {
    private static final float SHORT_SIDE = 720f;
    private static final float MOLLY_WIDTH = 170f;
    private static final float MOLLY_HEIGHT = 100f;

    private final MoreHoles game;
    private final Canvas canvas;
    private final Pointers pointers;
    private final Texture molly = new Texture("molly_rightview.png");
    private final Button play = new Button("Play", Icon.PLAY, Palette.GO);
    private final Button help = new Button("How to play", Icon.HELP, Palette.INFO);
    private final Button settings = new Button("Settings", Icon.GEAR, Palette.CALM);
    private final ButtonMenu menu = new ButtonMenu(play, help, settings);

    MenuScreen(MoreHoles game) {
        this.game = game;
        this.canvas = game.canvas();
        this.pointers = new Pointers(canvas);
    }

    @Override
    public void render(float delta) {
        canvas.matchWindow(SHORT_SIDE);
        float width = Math.min(canvas.width() - 60f, 460f);
        menu.layoutColumn(canvas.width() / 2f, canvas.height() * 0.58f, width, 112f, 28f);
        pointers.update(menu.buttons());
        Button chosen = menu.chosen(pointers);
        if (chosen == play) {
            game.startGame();
        } else if (chosen == help) {
            game.showHelp();
        } else if (chosen == settings) {
            game.showSettings();
        } else {
            draw();
        }
    }

    private void draw() {
        canvas.begin(MoreHoles.BACKGROUND);
        float top = canvas.height() * 0.95f;
        canvas.batch().begin();
        canvas.batch().draw(molly, canvas.width() / 2f - MOLLY_WIDTH / 2f, top - MOLLY_HEIGHT, MOLLY_WIDTH,
            MOLLY_HEIGHT);
        canvas.centredText("More Holes", canvas.width() / 2f, top - MOLLY_HEIGHT - 10f, canvas.width(), Fonts.TITLE,
            Palette.TEXT);
        int best = game.bestScore().value();
        if (best > 0) {
            canvas.centredText("Best score: " + best, canvas.width() / 2f, top - MOLLY_HEIGHT - 100f,
                canvas.width(), Fonts.BODY, Palette.HIGHLIGHT);
        }
        canvas.batch().end();
        ButtonPainter.draw(canvas, menu.buttons(), menu.focused(), pointers);
    }

    @Override
    public void dispose() {
        molly.dispose();
    }
}
