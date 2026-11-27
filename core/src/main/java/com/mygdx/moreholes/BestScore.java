package com.mygdx.moreholes;

import com.badlogic.gdx.Preferences;

/** The highest score on this device. */
class BestScore {
    private static final String KEY = "bestScore";

    private final Preferences store;

    BestScore(Preferences store) {
        this.store = store;
    }

    int value() {
        return store.getInteger(KEY, 0);
    }

    /** Keeps the score if it beats the best; true when it did. */
    boolean record(int score) {
        if (score <= value()) {
            return false;
        }
        store.putInteger(KEY, score);
        store.flush();
        return true;
    }
}
