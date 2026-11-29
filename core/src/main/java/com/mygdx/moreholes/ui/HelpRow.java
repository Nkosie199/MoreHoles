package com.mygdx.moreholes.ui;

/** One line of "How to play": the on-screen button's picture, what it does, and the keys that do the same. */
public class HelpRow {
    final Icon icon;
    final String action;
    final String keys;

    public HelpRow(Icon icon, String action, String keys) {
        this.icon = icon;
        this.action = action;
        this.keys = keys;
    }
}
