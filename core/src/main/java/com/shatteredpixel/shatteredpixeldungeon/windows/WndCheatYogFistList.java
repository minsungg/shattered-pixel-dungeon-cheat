/*
 * Shattered Pixel Dungeon Cheat Mod
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CheatYogFistFactory;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.YogFist;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;

public class WndCheatYogFistList extends Window {

    private final int width;
    private static final int HEIGHT = 158;

    public WndCheatYogFistList(Runnable onSummon) {
        super();
        width = CheatWindowLayout.width(150);

        addButton(Messages.get(WndCheats.class, "yog_fist_all"), 4, 4, onSummon, null);

        addButton(Messages.get(WndCheats.class, "yog_fist_burning"), 4, 26, onSummon,
                YogFist.BurningFist.class);
        addButton(Messages.get(WndCheats.class, "yog_fist_soiled"), 4, 48, onSummon,
                YogFist.SoiledFist.class);
        addButton(Messages.get(WndCheats.class, "yog_fist_rotting"), 4, 70, onSummon,
                YogFist.RottingFist.class);
        addButton(Messages.get(WndCheats.class, "yog_fist_bright"), 4, 92, onSummon,
                YogFist.BrightFist.class);
        addButton(Messages.get(WndCheats.class, "yog_fist_dark"), 4, 114, onSummon,
                YogFist.DarkFist.class);
        addButton(Messages.get(WndCheats.class, "yog_fist_rusted"), 4, 136, onSummon,
                YogFist.RustedFist.class);

        resize(width, HEIGHT);
    }

    private void addButton(String label, int x, int y, Runnable onSummon,
                           Class<? extends YogFist> type) {
        RedButton button = new RedButton(label) {
            @Override
            protected void onClick() {
                hide();
                if (onSummon != null) onSummon.run();
                if (type == null) CheatYogFistFactory.summonAll();
                else CheatYogFistFactory.summon(type);
            }
        };
        button.setRect(x, y, width - 8, 18);
        add(button);
    }
}
