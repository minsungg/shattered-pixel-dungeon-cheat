/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.items.CheatWeaponEntry;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;

public class WndCheatWeaponCategories extends Window {

    private static final int WIDTH = 150;
    private static final int HEIGHT = 54;

    public WndCheatWeaponCategories() {
        super();

        RedButton melee = new RedButton("Melee Weapons") {
            @Override
            protected void onClick() {
                hide();
                GameScene.show(new WndCheatWeaponList(CheatWeaponEntry.Category.MELEE));
            }
        };
        melee.setRect(4, 4, WIDTH - 8, 18);
        add(melee);

        RedButton missile = new RedButton("Missile Weapons") {
            @Override
            protected void onClick() {
                hide();
                GameScene.show(new WndCheatWeaponList(CheatWeaponEntry.Category.MISSILE));
            }
        };
        missile.setRect(4, 26, WIDTH - 8, 18);
        add(missile);

        resize(WIDTH, HEIGHT);
    }
}
