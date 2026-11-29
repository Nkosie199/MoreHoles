package com.mygdx.moreholes.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

/** A tappable, clickable rectangle with a picture and/or a word on it. Placed by whichever screen shows it. */
public class Button {
    private final Rectangle bounds = new Rectangle();
    private final Icon icon;
    private final Color colour;
    private String label;

    public Button(String label, Icon icon, Color colour) {
        this.label = label;
        this.icon = icon;
        this.colour = colour;
    }

    public Button place(float x, float y, float width, float height) {
        bounds.set(x, y, width, height);
        return this;
    }

    public boolean contains(Vector2 point) {
        return bounds.contains(point);
    }

    public Rectangle bounds() {
        return bounds;
    }

    public String label() {
        return label;
    }

    public boolean hasLabel() {
        return label != null && !label.isEmpty();
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Icon icon() {
        return icon;
    }

    public Color colour() {
        return colour;
    }
}
