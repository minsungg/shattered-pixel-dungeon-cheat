/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.items.CheatWandEntry;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingListPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.ColorBlock;

public class WndCheatWandList extends Window {

    private final int width;
    private static final int HEIGHT = 150;

    private final ScrollingListPane list = new ScrollingListPane();

    public WndCheatWandList() {
        super();
        width = CheatWindowLayout.width(160);
        add(list);
        list.addTitle(Messages.get(WndCheats.class, "wands"));
        for (CheatWandEntry entry : CheatWandEntry.all()) {
            list.addItem(new WandItem(entry));
        }

        resize(width, HEIGHT);
        list.camera = camera;
        list.setRect(4, 4, width - 8, HEIGHT - 8);
    }

    private class WandItem extends ScrollingListPane.ListItem {

        private final CheatWandEntry entry;
        private final ColorBlock background;

        WandItem(CheatWandEntry entry) {
            super(null, Messages.get(entry.wandClass, "name"));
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
            WndCheatWandList.this.hide();
            GameScene.show(new WndCheatWandOptions(entry));
            return true;
        }
    }
}
