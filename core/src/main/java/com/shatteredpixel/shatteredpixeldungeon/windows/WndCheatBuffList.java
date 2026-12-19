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

public class WndCheatBuffList extends Window {

    private static final int WIDTH = 140;
    private static final int HEIGHT = 150;

    public WndCheatBuffList() {
        super();

        ScrollingListPane list = new ScrollingListPane();
        // Attach first so ScrollPane.layout() can resolve the parent window camera.
        add(list);
        list.setRect(4, 4, WIDTH - 8, HEIGHT - 8);

        for (CheatBuffEntry entry : CheatBuffEntry.addable()) {
            list.addItem(new BuffListItem(entry));
        }

        resize(WIDTH, HEIGHT);
    }

    private class BuffListItem extends ScrollingListPane.ListItem {

        private final CheatBuffEntry entry;

        BuffListItem(CheatBuffEntry entry) {
            super(null, entry.buffClass.getSimpleName());
            this.entry = entry;
        }

        @Override
        public boolean onClick(float x, float y) {
            if (x < this.x || x > this.x + width()
                    || y < this.y || y > this.y + height()) {
                return false;
            }

            WndCheatBuffList.this.hide();
            GameScene.show(new WndCheatBuffParams(entry));
            return true;
        }
    }
}
