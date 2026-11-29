package com.mygdx.moreholes;

import com.mygdx.moreholes.ui.Button;
import com.mygdx.moreholes.ui.Icon;
import com.mygdx.moreholes.ui.Palette;
import java.util.Arrays;
import java.util.List;

/** The big on-screen buttons for phones and tablets, plus the pause button every player sees. */
class TouchPad {
    final Button up = new Button("", Icon.UP, Palette.PAD);
    final Button down = new Button("", Icon.DOWN, Palette.PAD);
    final Button left = new Button("", Icon.LEFT, Palette.PAD);
    final Button right = new Button("", Icon.RIGHT, Palette.PAD);
    final Button dig = new Button("Pack dirt", Icon.DIG, Palette.ACTION);
    final Button pause = new Button("", Icon.PAUSE, Palette.CALM);

    List<Button> moves() {
        return Arrays.asList(up, down, left, right, dig);
    }
}
