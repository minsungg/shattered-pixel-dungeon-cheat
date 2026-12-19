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
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.ui.Component;

import java.util.List;

public class WndCheatBuffList extends Window {
    private static final int WIDTH = 140;
    private static final int HEIGHT = 150;
    private static final int ROW_HEIGHT = 18;

    public WndCheatBuffList() {
        super();
        List<CheatBuffEntry> entries = CheatBuffEntry.addable();
        Component content = new Component();
        content.setSize(WIDTH - 12, Math.max(1, entries.size() * ROW_HEIGHT));

        for (int i = 0; i < entries.size(); i++) {
            final CheatBuffEntry entry = entries.get(i);
            RedButton button = new RedButton(entry.buffClass.getSimpleName()) {
                @Override
                protected void onClick() {
                    hide();
                    GameScene.show(new WndCheatBuffParams(entry));
                }
            };
            button.leftJustify = true;
            button.setRect(0, i * ROW_HEIGHT, WIDTH - 16, ROW_HEIGHT - 1);
            content.add(button);
        }

        ScrollPane list = new ScrollPane(content);
        add(list);
        list.setRect(4, 4, WIDTH - 8, HEIGHT - 8);
        resize(WIDTH, HEIGHT);
    }
}
