package com.mygdx.moreholes.ui;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.Rectangle;

/** A dimmed panel over the game with a title, a message and a column of big buttons: "Paused", "Game over". */
public class OverlayMenu {
    private static final float BUTTON_HEIGHT = 80f;
    private static final float GAP = 20f;
    private static final float MAX_WIDTH = 420f;

    private final String title;
    private final ButtonMenu menu;
    private final Rectangle area = new Rectangle();
    private String message = "";

    public OverlayMenu(String title, Button... buttons) {
        this.title = title;
        this.menu = new ButtonMenu(buttons);
    }

    public void setMessage(String message) {
        this.message = message;
    }

    /** Puts the buttons in the lower part of the area the overlay covers. */
    public void layout(Rectangle covered) {
        area.set(covered);
        int count = menu.buttons().size();
        float width = Math.min(MAX_WIDTH, area.width - 40f);
        float columnHeight = count * BUTTON_HEIGHT + (count - 1) * GAP;
        float top = area.y + area.height * 0.55f;
        top = Math.max(top, area.y + columnHeight + 30f);
        menu.layoutColumn(area.x + area.width / 2f, top, width, BUTTON_HEIGHT, GAP);
    }

    public Button chosen(Pointers pointers) {
        return menu.chosen(pointers);
    }

    public Iterable<Button> buttons() {
        return menu.buttons();
    }

    public void draw(Canvas canvas, Pointers pointers) {
        ShapeRenderer shapes = canvas.shapes();
        shapes.begin(ShapeType.Filled);
        shapes.setColor(Palette.SHADE);
        shapes.rect(area.x, area.y, area.width, area.height);
        shapes.end();
        canvas.batch().begin();
        float centre = area.x + area.width / 2f;
        float top = area.y + area.height - Math.max(40f, area.height * 0.12f);
        canvas.centredText(title, centre, top, area.width, Fonts.HEADING, Palette.TEXT);
        canvas.centredText(message, centre, top - 70f, area.width - 30f, Fonts.BODY, Palette.SOFT_TEXT);
        canvas.batch().end();
        ButtonPainter.draw(canvas, menu.buttons(), menu.focused(), pointers);
    }
}
