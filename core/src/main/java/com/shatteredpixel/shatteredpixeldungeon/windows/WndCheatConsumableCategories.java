/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

import com.shatteredpixel.shatteredpixeldungeon.items.CheatConsumableEntry;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;

public class WndCheatConsumableCategories extends Window {

    private final int width;
    private static final int HEIGHT = 114;

    public WndCheatConsumableCategories() {
        super();
        width = CheatWindowLayout.width(160);
        CheatConsumableEntry.Category[] categories = CheatConsumableEntry.Category.values();

        for (int i = 0; i < categories.length; i++) {
            final CheatConsumableEntry.Category category = categories[i];
            RedButton button = new RedButton(Messages.get(WndCheats.class, "category_" + category.name().toLowerCase(java.util.Locale.ROOT))) {
                @Override protected void onClick() {
                    WndCheatConsumableCategories.this.hide();
                    GameScene.show(new WndCheatConsumableList(category));
                }
            };
            button.setRect(4, 4 + i * 22, width - 8, 18);
            add(button);
        }

        resize(width, HEIGHT);
    }
}
