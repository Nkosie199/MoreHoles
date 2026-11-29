package com.mygdx.moreholes.ui;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/** Filled shapes ShapeRenderer doesn't have. Call between begin(Filled) and end. */
public final class Shapes {
    private static final int CORNER_SEGMENTS = 16;

    private Shapes() {
    }

    public static void roundedRect(ShapeRenderer shapes, float x, float y, float width, float height, float radius) {
        float r = Math.min(radius, Math.min(width, height) / 2f);
        shapes.rect(x + r, y, width - 2 * r, height);
        shapes.rect(x, y + r, r, height - 2 * r);
        shapes.rect(x + width - r, y + r, r, height - 2 * r);
        shapes.circle(x + r, y + r, r, CORNER_SEGMENTS);
        shapes.circle(x + width - r, y + r, r, CORNER_SEGMENTS);
        shapes.circle(x + r, y + height - r, r, CORNER_SEGMENTS);
        shapes.circle(x + width - r, y + height - r, r, CORNER_SEGMENTS);
    }
}
