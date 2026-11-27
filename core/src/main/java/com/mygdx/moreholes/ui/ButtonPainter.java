package com.mygdx.moreholes.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Align;

/**
 * Draws buttons: a rounded block that sinks while pressed, a yellow ring when it has keyboard focus, then its icon
 * and word. Wide buttons put the icon left of the word; squarish ones put the word under the icon.
 */
public final class ButtonPainter {
    private static final float RADIUS = 18f;
    private static final float FOCUS_RING = 6f;
    private static final float SINK = 4f;
    private static final float ROW_SHAPE = 2.2f;
    private static final Color SHADOW = new Color(0f, 0f, 0f, 0.35f);
    private static final Color PRESSED = new Color();

    private ButtonPainter() {
    }

    /** {@code focused} and {@code pointers} may be null. */
    public static void draw(Canvas canvas, Iterable<Button> buttons, Button focused, Pointers pointers) {
        ShapeRenderer shapes = canvas.shapes();
        shapes.begin(ShapeType.Filled);
        for (Button button : buttons) {
            drawBlock(shapes, button, button == focused, pointers != null && pointers.isHeld(button));
        }
        shapes.end();
        canvas.batch().begin();
        for (Button button : buttons) {
            drawLabel(canvas, button);
        }
        canvas.batch().end();
    }

    private static void drawBlock(ShapeRenderer shapes, Button button, boolean focused, boolean held) {
        Rectangle b = button.bounds();
        if (focused) {
            shapes.setColor(Palette.HIGHLIGHT);
            Shapes.roundedRect(shapes, b.x - FOCUS_RING, b.y - FOCUS_RING, b.width + 2 * FOCUS_RING,
                b.height + 2 * FOCUS_RING, RADIUS + FOCUS_RING);
        }
        shapes.setColor(SHADOW);
        Shapes.roundedRect(shapes, b.x, b.y - SINK, b.width, b.height, RADIUS);
        shapes.setColor(held ? PRESSED.set(button.colour()).mul(0.7f, 0.7f, 0.7f, 1f) : button.colour());
        Shapes.roundedRect(shapes, b.x, b.y - (held ? SINK : 0f), b.width, b.height, RADIUS);
        if (button.icon() != Icon.NONE) {
            shapes.setColor(Palette.TEXT);
            float size = iconSize(button);
            IconPainter.draw(shapes, button.icon(), iconX(button, size), iconY(button, size), size);
        }
    }

    private static void drawLabel(Canvas canvas, Button button) {
        if (!button.hasLabel()) {
            return;
        }
        Rectangle b = button.bounds();
        float size = labelSize(button);
        float middle = b.y + b.height / 2f + canvas.capHeight(size) / 2f;
        if (button.icon() == Icon.NONE) {
            canvas.textBlock(button.label(), b.x, middle, b.width, size, Palette.TEXT, Align.center);
        } else if (isRow(button)) {
            float iconRoom = iconSize(button) + 36f;
            canvas.textBlock(button.label(), b.x + iconRoom, middle, b.width - iconRoom - 10f, size, Palette.TEXT,
                Align.left);
        } else {
            canvas.textBlock(button.label(), b.x, b.y + size + 8f, b.width, size, Palette.TEXT, Align.center);
        }
    }

    private static boolean isRow(Button button) {
        return button.bounds().width > button.bounds().height * ROW_SHAPE;
    }

    private static float iconSize(Button button) {
        Rectangle b = button.bounds();
        if (isRow(button)) {
            return b.height * 0.48f;
        }
        return Math.min(b.width, b.height) * (button.hasLabel() ? 0.46f : 0.6f);
    }

    private static float iconX(Button button, float size) {
        Rectangle b = button.bounds();
        return isRow(button) ? b.x + 22f + size / 2f : b.x + b.width / 2f;
    }

    private static float iconY(Button button, float size) {
        Rectangle b = button.bounds();
        if (isRow(button) || !button.hasLabel()) {
            return b.y + b.height / 2f;
        }
        return b.y + b.height / 2f + size * 0.32f;
    }

    private static float labelSize(Button button) {
        if (button.icon() == Icon.NONE || isRow(button)) {
            return Fonts.BUTTON;
        }
        return Math.min(Fonts.BODY, button.bounds().height * 0.2f);
    }
}
