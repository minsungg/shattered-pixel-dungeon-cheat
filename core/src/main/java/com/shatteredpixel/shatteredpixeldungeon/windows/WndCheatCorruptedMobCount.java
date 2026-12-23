/*
 * Shattered Pixel Dungeon Cheat Mod
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CheatCorruptedMobFactory;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;

public class WndCheatCorruptedMobCount extends Window {

    private final int width;
    private static final int HEIGHT = 112;

    public WndCheatCorruptedMobCount(Runnable onSummon) {
        super();
        width = CheatWindowLayout.width(140);

        RedButton one = new RedButton(Messages.get(WndCheats.class, "corrupted_mob_count_1")) {
            @Override protected void onClick() { choose(1, onSummon); }
        };
        one.setRect(4, 4, width - 8, 18);
        add(one);

        RedButton three = new RedButton(Messages.get(WndCheats.class, "corrupted_mob_count_3")) {
            @Override protected void onClick() { choose(3, onSummon); }
        };
        three.setRect(4, 26, width - 8, 18);
        add(three);

        RedButton five = new RedButton(Messages.get(WndCheats.class, "corrupted_mob_count_5")) {
            @Override protected void onClick() { choose(5, onSummon); }
        };
        five.setRect(4, 48, width - 8, 18);
        add(five);

        RedButton ten = new RedButton(Messages.get(WndCheats.class, "corrupted_mob_count_10")) {
            @Override protected void onClick() { choose(10, onSummon); }
        };
        ten.setRect(4, 70, width - 8, 18);
        add(ten);

        resize(width, HEIGHT);
    }

    private void choose(int count, Runnable onSummon) {
        hide();
        if (onSummon != null) onSummon.run();
        CheatCorruptedMobFactory.summon(count);
    }
}
