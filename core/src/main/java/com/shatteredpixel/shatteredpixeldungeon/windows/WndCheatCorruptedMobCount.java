/*
 * Shattered Pixel Dungeon Cheat Mod
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CheatCorruptedMobFactory;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;

public class WndCheatCorruptedMobCount extends Window {

    private static final int WIDTH = CheatWindowLayout.width(140);
    private static final int HEIGHT = 112;

    public WndCheatCorruptedMobCount(Runnable onSummon) {
        super();

        add(new RedButton(Messages.get(WndCheats.class, "corrupted_mob_count_title")) {
            @Override
            protected void onClick() {
                choose(1, onSummon);
            }
        }).setRect(4, 4, WIDTH - 8, 18);

        add(new RedButton(Messages.get(WndCheats.class, "corrupted_mob_count_3")) {
            @Override
            protected void onClick() {
                choose(3, onSummon);
            }
        }).setRect(4, 26, WIDTH - 8, 18);

        add(new RedButton(Messages.get(WndCheats.class, "corrupted_mob_count_5")) {
            @Override
            protected void onClick() {
                choose(5, onSummon);
            }
        }).setRect(4, 48, WIDTH - 8, 18);

        add(new RedButton(Messages.get(WndCheats.class, "corrupted_mob_count_10")) {
            @Override
            protected void onClick() {
                choose(10, onSummon);
            }
        }).setRect(4, 70, WIDTH - 8, 18);

        resize(WIDTH, HEIGHT);
    }

    private void choose(int count, Runnable onSummon) {
        hide();
        if (onSummon != null) onSummon.run();
        CheatCorruptedMobFactory.summon(count);
    }
}
