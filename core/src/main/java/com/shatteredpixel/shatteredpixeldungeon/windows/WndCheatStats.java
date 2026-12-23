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

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.CheatStatEntry;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingListPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;

public class WndCheatStats extends Window {

    private final int width;
    private static final int HEIGHT = 166;
    private final ScrollingListPane list = new ScrollingListPane();

    public WndCheatStats() {
        super();
        width = CheatWindowLayout.width(160);
        // Attach the pane before adding items. ScrollPane.layout() may access
        // its camera while ScrollingListPane.addItem()/addTitle() is running.
        add(list);

        String lastGroup = null;
        for (CheatStatEntry entry : CheatStatEntry.all()) {
            if (!entry.group.equals(lastGroup)) {
                list.addTitle(Messages.get(WndCheats.class, "group_" + entry.group.toLowerCase()));
                lastGroup = entry.group;
            }
            list.addItem(new StatItem(entry));
        }

        RedButton heal = new RedButton(Messages.get(WndCheats.class, "full_heal")) {
            @Override protected void onClick() {
                if (Dungeon.hero != null) Dungeon.hero.HP = Dungeon.hero.HT;
            }
        };
        heal.setRect(4, HEIGHT - 22, (width - 12) / 2, 18);
        add(heal);

        RedButton reset = new RedButton(Messages.get(WndCheats.class, "reset_all")) {
            @Override protected void onClick() {
                if (Dungeon.hero != null) {
                    for (CheatStatEntry entry : CheatStatEntry.all()) entry.reset(Dungeon.hero);
                }
                hide();
                GameScene.show(new WndCheatStats());
            }
        };
        reset.setRect(8 + (width - 12) / 2, HEIGHT - 22, (width - 12) / 2, 18);
        boolean hasChanges = false;
        for (CheatStatEntry entry : CheatStatEntry.all()) {
            if (entry.changed(Dungeon.hero)) hasChanges = true;
        }
        reset.active = hasChanges;
        add(reset);
        resize(width, HEIGHT);
        list.camera = camera;
        list.setRect(4, 4, width - 8, HEIGHT - 29);
    }

    private class StatItem extends ScrollingListPane.ListItem {
        private final CheatStatEntry entry;

        StatItem(CheatStatEntry entry) {
            super(null, Messages.get(WndCheats.class, "stat_" + entry.id) + ": " + entry.displayValue(Dungeon.hero)
                    + (entry.changed(Dungeon.hero) ? " *" : ""));
            this.entry = entry;
        }

        @Override
        public boolean onClick(float x, float y) {
            if (!inside(x, y)) return false;
            WndCheatStats.this.hide();
            GameScene.show(new WndCheatStatInput(entry));
            return true;
        }
    }
}
