/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CheatMobFactory;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CheatMobEntry;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingListPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.ColorBlock;

public class WndCheatMobList extends Window {

    private final int width;
    private static final int HEIGHT = 190;

    private final ScrollingListPane list = new ScrollingListPane();
    private final boolean randomPosition;
    private final Runnable onMobSelected;

    public WndCheatMobList(boolean randomPosition) {
        this(randomPosition, null);
    }

    public WndCheatMobList(boolean randomPosition, Runnable onMobSelected) {
        super();
        width = CheatWindowLayout.width(160);
        this.randomPosition = randomPosition;
        this.onMobSelected = onMobSelected;

        add(list);
        list.addTitle(randomPosition ? Messages.get(WndCheats.class, "summon_mob_random") : Messages.get(WndCheats.class, "summon_mob"));
        for (Class<? extends Mob> mobClass : CheatMobEntry.all()) {
            list.addItem(new MobItem(mobClass));
        }

        resize(width, HEIGHT);
        list.camera = camera;
        list.setRect(4, 4, width - 8, HEIGHT - 8);
    }

    private class MobItem extends ScrollingListPane.ListItem {

        private final Class<? extends Mob> mobClass;
        private final ColorBlock background;

        MobItem(Class<? extends Mob> mobClass) {
            super(null, Messages.get(mobClass, "name"));
            this.mobClass = mobClass;
            background = new ColorBlock(1, 1, 0xFF783333);
            background.alpha(0.95f);
            addToBack(background);
            label.hardlight(0xFFFFFF);
        }

        @Override
        protected void layout() {
            super.layout();
            background.size(width, height - 1);
            background.x = x;
            background.y = y + 1;
        }

        @Override
        public boolean onClick(float x, float y) {
            if (!inside(x, y)) return false;
            WndCheatMobList.this.hide();
            if (onMobSelected != null) onMobSelected.run();
            if (randomPosition) {
                CheatMobFactory.summonRandom(mobClass);
            } else {
                CheatMobFactory.choosePosition(mobClass);
            }
            return true;
        }
    }
}
