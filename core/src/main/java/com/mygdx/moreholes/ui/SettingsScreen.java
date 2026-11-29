package com.mygdx.moreholes.ui;

import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;
import java.util.List;

/** One big button per setting showing its current value; tap it (or Enter, Left, Right) to change it. */
public class SettingsScreen extends ScreenAdapter {
    private static final float SHORT_SIDE = 720f;
    private static final float ROW_HEIGHT = 84f;
    private static final float GAP = 18f;

    private final Canvas canvas;
    private final Color background;
    private final List<Choice> choices;
    private final Runnable onBack;
    private final Pointers pointers;
    private final List<Button> rows = new ArrayList<>();
    private final Button back = new Button("Back", Icon.BACK, Palette.INFO);
    private final ButtonMenu menu;

    public SettingsScreen(Canvas canvas, Color background, List<Choice> choices, Runnable onBack) {
        this.canvas = canvas;
        this.background = background;
        this.choices = choices;
        this.onBack = onBack;
        this.pointers = new Pointers(canvas);
        for (int i = 0; i < choices.size(); i++) {
            rows.add(new Button("", Icon.GEAR, Palette.CALM));
        }
        List<Button> all = new ArrayList<>(rows);
        all.add(back);
        menu = new ButtonMenu(all.toArray(new Button[0]));
        refreshLabels();
    }

    @Override
    public void render(float delta) {
        canvas.matchWindow(SHORT_SIDE);
        layout();
        pointers.update(menu.buttons());
        if (Keyboard.backPressed()) {
            onBack.run();
            return;
        }
        if (handleChoice()) {
            return;
        }
        draw();
    }

    private void layout() {
        float width = Math.min(canvas.width() - 60f, 680f);
        float top = canvas.height() - 150f;
        menu.layoutColumn(canvas.width() / 2f, top, width, ROW_HEIGHT, GAP);
    }

    /** True if the screen was left. */
    private boolean handleChoice() {
        int focused = rows.indexOf(menu.focused());
        if (focused >= 0 && Keyboard.justPressed(Keys.LEFT, Keys.A)) {
            choices.get(focused).previous();
        } else if (focused >= 0 && Keyboard.justPressed(Keys.RIGHT, Keys.D)) {
            choices.get(focused).next();
        }
        Button chosen = menu.chosen(pointers);
        if (chosen == back) {
            onBack.run();
            return true;
        }
        if (chosen != null) {
            choices.get(rows.indexOf(chosen)).next();
        }
        refreshLabels();
        return false;
    }

    private void refreshLabels() {
        for (int i = 0; i < rows.size(); i++) {
            rows.get(i).setLabel(choices.get(i).label() + ":  " + choices.get(i).value());
        }
    }

    private void draw() {
        canvas.begin(background);
        canvas.batch().begin();
        canvas.centredText("Settings", canvas.width() / 2f, canvas.height() - 40f, canvas.width(), Fonts.HEADING,
            Palette.TEXT);
        canvas.centredText("Tap a setting to change it", canvas.width() / 2f, canvas.height() - 100f,
            canvas.width(), Fonts.SMALL, Palette.SOFT_TEXT);
        canvas.batch().end();
        ButtonPainter.draw(canvas, menu.buttons(), menu.focused(), pointers);
    }
}
