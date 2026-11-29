package com.mygdx.moreholes.ui;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.Align;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** The goal in a sentence or two, then each control as its on-screen button next to the keys that do the same. */
public class HelpScreen extends ScreenAdapter {
    private static final float SHORT_SIDE = 720f;
    private static final float HEADER = 210f;
    private static final float FOOTER = 120f;
    private static final float MAX_ROW = 96f;

    private final Canvas canvas;
    private final Color background;
    private final String goal;
    private final List<HelpRow> rows;
    private final Runnable onBack;
    private final Pointers pointers;
    private final List<Button> pictures = new ArrayList<>();
    private final Button back = new Button("Back", Icon.BACK, Palette.INFO);
    private final ButtonMenu menu = new ButtonMenu(back);

    public HelpScreen(Canvas canvas, Color background, String goal, List<HelpRow> rows, Runnable onBack) {
        this.canvas = canvas;
        this.background = background;
        this.goal = goal;
        this.rows = rows;
        this.onBack = onBack;
        this.pointers = new Pointers(canvas);
        for (HelpRow row : rows) {
            pictures.add(new Button("", row.icon, Palette.PAD));
        }
    }

    @Override
    public void render(float delta) {
        canvas.matchWindow(SHORT_SIDE);
        float rowHeight = Math.min(MAX_ROW, (canvas.height() - HEADER - FOOTER) / rows.size());
        float width = Math.min(canvas.width() - 40f, 760f);
        float left = (canvas.width() - width) / 2f;
        back.place(canvas.width() / 2f - 150f, 24f, 300f, 76f);
        pointers.update(Collections.singletonList(back));
        if (Keyboard.backPressed() || menu.chosen(pointers) == back) {
            onBack.run();
            return;
        }
        canvas.begin(background);
        canvas.batch().begin();
        canvas.centredText("How to play", canvas.width() / 2f, canvas.height() - 30f, canvas.width(), Fonts.HEADING,
            Palette.TEXT);
        canvas.centredText(goal, canvas.width() / 2f, canvas.height() - 90f, width, Fonts.BODY, Palette.SOFT_TEXT);
        float top = canvas.height() - HEADER;
        for (int i = 0; i < rows.size(); i++) {
            float y = top - (i + 1) * rowHeight;
            pictures.get(i).place(left, y + 6f, rowHeight - 12f, rowHeight - 12f);
            float textX = left + rowHeight + 10f;
            float textWidth = width - rowHeight - 10f;
            canvas.textBlock(rows.get(i).action, textX, y + rowHeight * 0.72f, textWidth, Fonts.BODY, Palette.TEXT,
                Align.left);
            canvas.textBlock("Keys: " + rows.get(i).keys, textX, y + rowHeight * 0.34f, textWidth, Fonts.SMALL,
                Palette.SOFT_TEXT, Align.left);
        }
        canvas.batch().end();
        ButtonPainter.draw(canvas, pictures, null, null);
        ButtonPainter.draw(canvas, menu.buttons(), menu.focused(), pointers);
    }
}
