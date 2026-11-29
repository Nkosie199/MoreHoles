package com.mygdx.moreholes.ui;

import com.badlogic.gdx.Preferences;

/** One setting: a name and a short list of options the player steps through. Saved as soon as it changes. */
public class Choice {
    private final Preferences store;
    private final String key;
    private final String label;
    private final String[] options;
    private int index;

    public Choice(Preferences store, String key, String label, int defaultIndex, String... options) {
        this.store = store;
        this.key = key;
        this.label = label;
        this.options = options;
        int saved = store.getInteger(key, defaultIndex);
        this.index = saved >= 0 && saved < options.length ? saved : defaultIndex;
    }

    public void next() {
        select((index + 1) % options.length);
    }

    public void previous() {
        select((index + options.length - 1) % options.length);
    }

    private void select(int newIndex) {
        index = newIndex;
        store.putInteger(key, index);
        store.flush();
    }

    public int index() {
        return index;
    }

    public String label() {
        return label;
    }

    public String value() {
        return options[index];
    }
}
