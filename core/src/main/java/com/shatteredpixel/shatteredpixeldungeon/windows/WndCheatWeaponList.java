/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.items.CheatWeaponEntry;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingListPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.ColorBlock;

public class WndCheatWeaponList extends Window {

    private final int width;
    private static final int HEIGHT = 190;

    private final CheatWeaponEntry.Category category;
    private final ScrollingListPane list = new ScrollingListPane();

    public WndCheatWeaponList(CheatWeaponEntry.Category category) {
        super();
        width = CheatWindowLayout.width(160);
        this.category = category;

        // Attach before populating; ScrollPane layout needs its parent camera.
        add(list);
        list.addTitle(category == CheatWeaponEntry.Category.MELEE
                ? Messages.get(WndCheats.class, "melee_weapons") : Messages.get(WndCheats.class, "missile_weapons"));
        for (CheatWeaponEntry entry : CheatWeaponEntry.all(category)) {
            list.addItem(new WeaponItem(entry));
        }

        resize(width, HEIGHT);
        list.camera = camera;
        list.setRect(4, 4, width - 8, HEIGHT - 8);
    }

    private class WeaponItem extends ScrollingListPane.ListItem {

        private final CheatWeaponEntry entry;
        private final ColorBlock background;

        WeaponItem(CheatWeaponEntry entry) {
            super(null, Messages.get(entry.weaponClass, "name"));
            this.entry = entry;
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
            WndCheatWeaponList.this.hide();
            GameScene.show(new WndCheatWeaponOptions(entry));
            return true;
        }
    }
}
