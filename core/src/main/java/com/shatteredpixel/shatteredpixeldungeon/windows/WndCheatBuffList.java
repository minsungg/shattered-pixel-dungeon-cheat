/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.CheatBuffEntry;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingListPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.ColorBlock;

public class WndCheatBuffList extends Window {

    private static final int WIDTH = 140;
    private static final int HEIGHT = 150;

    private final ScrollingListPane list;

    public WndCheatBuffList() {
        super();

        list = new ScrollingListPane();
        add(list);

        for (CheatBuffEntry entry : CheatBuffEntry.addable()) {
            list.addItem(new BuffListItem(entry));
        }

        // Resize the window first, then lay out the scroll pane against its final camera.
        resize(WIDTH, HEIGHT);
        list.setRect(4, 4, WIDTH - 8, HEIGHT - 8);
    }

    private class BuffListItem extends ScrollingListPane.ListItem {

        private final CheatBuffEntry entry;
        private final ColorBlock background;

        BuffListItem(CheatBuffEntry entry) {
            super(null, entry.buffClass.getSimpleName());
            this.entry = entry;

            background = new ColorBlock(1, 1, 0xFF9B2525);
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
            if (!inside(x, y)) {
                return false;
            }

            WndCheatBuffList.this.hide();
            GameScene.show(new WndCheatBuffParams(entry));
            return true;
        }
    }
}
