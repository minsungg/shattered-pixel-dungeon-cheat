/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

import com.shatteredpixel.shatteredpixeldungeon.items.CheatSpecialEntry;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;

public class WndCheatSpecialCategories extends Window {

    private static final int WIDTH = CheatWindowLayout.width(160);
    private static final int ROW_HEIGHT = 20;

    public WndCheatSpecialCategories() {
        super();

        CheatSpecialEntry.Category[] categories = CheatSpecialEntry.Category.values();
        for (int i = 0; i < categories.length; i++) {
            final CheatSpecialEntry.Category category = categories[i];
            RedButton button = new RedButton(Messages.get(WndCheats.class, "category_" + category.name().toLowerCase(java.util.Locale.ROOT))) {
                @Override protected void onClick() {
                    WndCheatSpecialCategories.this.hide();
                    GameScene.show(new WndCheatSpecialList(category));
                }
            };
            button.setRect(4, 4 + i * ROW_HEIGHT, WIDTH - 8, 18);
            add(button);
        }

        resize(WIDTH, 8 + categories.length * ROW_HEIGHT);
    }
}
