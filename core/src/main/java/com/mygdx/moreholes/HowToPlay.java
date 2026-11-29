package com.mygdx.moreholes;

import com.mygdx.moreholes.ui.HelpRow;
import com.mygdx.moreholes.ui.Icon;
import java.util.Arrays;
import java.util.List;

/** What the "How to play" screen says. */
final class HowToPlay {
    static final String GOAL = "Help Molly the mole dig! Holes to the top bring air, but snakes can get in.\n"
        + "Eat grubs on the grass, watch out for birds, and stay alive as many days as you can.";

    static final List<HelpRow> ROWS = Arrays.asList(
        new HelpRow(Icon.UP, "Dig up (or touch above Molly)", "Up arrow or W"),
        new HelpRow(Icon.DOWN, "Dig down (or touch below Molly)", "Down arrow or S"),
        new HelpRow(Icon.LEFT, "Dig left (or touch left of Molly)", "Left arrow or A"),
        new HelpRow(Icon.RIGHT, "Dig right (or touch right of Molly)", "Right arrow or D"),
        new HelpRow(Icon.DIG, "Pack dirt behind you to block a snake (or tap Molly)", "Space or E"),
        new HelpRow(Icon.PAUSE, "Pause", "P or Esc"));

    private HowToPlay() {
    }
}
