package com.mygdx.moreholes.ui;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;

/** Draws an {@link Icon} centred on a point, inside a square of the given size. Call between begin(Filled) and end. */
final class IconPainter {
    private IconPainter() {
    }

    static void draw(ShapeRenderer s, Icon icon, float x, float y, float size) {
        float h = size / 2f;
        switch (icon) {
            case LEFT:
                s.triangle(x - h, y, x + h * 0.7f, y + h, x + h * 0.7f, y - h);
                break;
            case RIGHT:
            case PLAY:
                s.triangle(x + h, y, x - h * 0.7f, y + h, x - h * 0.7f, y - h);
                break;
            case UP:
                s.triangle(x, y + h, x - h, y - h * 0.7f, x + h, y - h * 0.7f);
                break;
            case DOWN:
                s.triangle(x, y - h, x - h, y + h * 0.7f, x + h, y + h * 0.7f);
                break;
            case DIG:
                dirtPile(s, x, y, h);
                break;
            case RESTART:
                curvedArrow(s, x, y, h * 0.72f, h * 0.24f);
                break;
            case PAUSE:
                s.rect(x - h * 0.6f, y - h * 0.8f, h * 0.42f, h * 1.6f);
                s.rect(x + h * 0.18f, y - h * 0.8f, h * 0.42f, h * 1.6f);
                break;
            case HOME:
                s.triangle(x, y + h * 0.9f, x - h, y, x + h, y);
                s.rect(x - h * 0.65f, y - h * 0.85f, h * 1.3f, h * 0.9f);
                break;
            case GEAR:
                gear(s, x, y, h);
                break;
            case HELP:
                questionMark(s, x, y, h);
                break;
            case BACK:
                s.triangle(x - h, y, x - h * 0.1f, y + h * 0.8f, x - h * 0.1f, y - h * 0.8f);
                s.rect(x - h * 0.2f, y - h * 0.25f, h * 1.1f, h * 0.5f);
                break;
            default:
                break;
        }
    }

    /** A mound of dirt with clods on top: "pack dirt". */
    private static void dirtPile(ShapeRenderer s, float x, float y, float h) {
        s.arc(x, y - h * 0.6f, h, 0f, 180f, 24);
        s.circle(x - h * 0.45f, y + h * 0.55f, h * 0.22f, 12);
        s.circle(x + h * 0.15f, y + h * 0.7f, h * 0.18f, 12);
        s.circle(x + h * 0.55f, y + h * 0.5f, h * 0.15f, 12);
    }

    /** Most of a ring with an arrowhead: "go round again". */
    private static void curvedArrow(ShapeRenderer s, float x, float y, float radius, float thickness) {
        float start = 70f;
        float end = 340f;
        float step = 10f;
        for (float a = start; a < end; a += step) {
            s.rectLine(x + radius * MathUtils.cosDeg(a), y + radius * MathUtils.sinDeg(a),
                x + radius * MathUtils.cosDeg(a + step), y + radius * MathUtils.sinDeg(a + step), thickness);
        }
        float tipX = x + radius * MathUtils.cosDeg(start);
        float tipY = y + radius * MathUtils.sinDeg(start);
        float head = thickness * 1.9f;
        s.triangle(tipX + head * 1.2f, tipY, tipX - head * 0.4f, tipY + head, tipX - head * 0.4f, tipY - head);
    }

    private static void gear(ShapeRenderer s, float x, float y, float h) {
        for (int i = 0; i < 4; i++) {
            float a = i * 45f;
            s.rectLine(x - h * MathUtils.cosDeg(a), y - h * MathUtils.sinDeg(a),
                x + h * MathUtils.cosDeg(a), y + h * MathUtils.sinDeg(a), h * 0.4f);
        }
        s.circle(x, y, h * 0.72f, 24);
    }

    private static void questionMark(ShapeRenderer s, float x, float y, float h) {
        float radius = h * 0.42f;
        float thickness = h * 0.22f;
        float cy = y + h * 0.4f;
        for (float a = 160f; a > -90f; a -= 15f) {
            s.rectLine(x + radius * MathUtils.cosDeg(a), cy + radius * MathUtils.sinDeg(a),
                x + radius * MathUtils.cosDeg(a - 15f), cy + radius * MathUtils.sinDeg(a - 15f), thickness);
        }
        s.rect(x - thickness / 2f, y - h * 0.35f, thickness, h * 0.35f);
        s.circle(x, y - h * 0.75f, thickness * 0.75f, 12);
    }
}
