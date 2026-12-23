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

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.CheatBuffEntry;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingListPane;
import com.watabou.noosa.ColorBlock;
import com.watabou.utils.Reflection;

public class WndCheatBuffList extends WndTabbed {

    private final int width;
    private static final int HEIGHT = 150;

    private final ScrollingListPane positive = new ScrollingListPane();
    private final ScrollingListPane neutral = new ScrollingListPane();
    private final ScrollingListPane negative = new ScrollingListPane();

    public WndCheatBuffList() {
        super();
        width = CheatWindowLayout.width(150);

        super.add(positive);
        super.add(neutral);
        super.add(negative);

        for (CheatBuffEntry entry : CheatBuffEntry.addable()) {
            Buff buff = Reflection.newInstance(entry.buffClass);
            switch (buff.type) {
                case POSITIVE:
                    positive.addItem(new BuffListItem(entry));
                    break;
                case NEGATIVE:
                    negative.addItem(new BuffListItem(entry));
                    break;
                case NEUTRAL:
                default:
                    neutral.addItem(new BuffListItem(entry));
                    break;
            }
        }

        add(new LabeledTab(Messages.get(WndCheats.class, "positive")) {
            @Override protected void select(boolean value) {
                super.select(value);
                positive.visible = positive.active = value;
            }
        });
        add(new LabeledTab(Messages.get(WndCheats.class, "neutral")) {
            @Override protected void select(boolean value) {
                super.select(value);
                neutral.visible = neutral.active = value;
            }
        });
        add(new LabeledTab(Messages.get(WndCheats.class, "negative")) {
            @Override protected void select(boolean value) {
                super.select(value);
                negative.visible = negative.active = value;
            }
        });

        resize(width, HEIGHT);
        layoutTabs();

        positive.camera = camera;
        neutral.camera = camera;
        negative.camera = camera;
        positive.setRect(4, 4, width - 8, HEIGHT - 29);
        neutral.setRect(4, 4, width - 8, HEIGHT - 29);
        negative.setRect(4, 4, width - 8, HEIGHT - 29);
        select(0);
    }

    private class BuffListItem extends ScrollingListPane.ListItem {

        private final CheatBuffEntry entry;
        private final ColorBlock background;

        BuffListItem(CheatBuffEntry entry) {
            super(null, Messages.get(entry.buffClass, "name"));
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

            WndCheatBuffList.this.hide();
            GameScene.show(new WndCheatBuffParams(entry));
            return true;
        }
    }
}
