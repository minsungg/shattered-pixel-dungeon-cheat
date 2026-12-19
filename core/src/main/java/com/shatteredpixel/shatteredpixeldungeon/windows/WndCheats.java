/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.watabou.noosa.ui.Component;

public class WndCheats extends WndTabbed {

    private static final int WIDTH_P = 120;
    private static final int WIDTH_L = 180;
    private static final int HEIGHT = 80;

    public WndCheats() {
        super();

        int width = PixelScene.landscape() ? WIDTH_L : WIDTH_P;

        Component characterPanel = new Component();
        characterPanel.setSize(width, HEIGHT);
        super.add(characterPanel);

        Component itemsPanel = new Component();
        itemsPanel.setSize(width, HEIGHT);
        super.add(itemsPanel);

        Component sandboxPanel = new Component();
        sandboxPanel.setSize(width, HEIGHT);
        super.add(sandboxPanel);

        add(new LabeledTab("Character") {
            @Override
            protected void select(boolean value) {
                super.select(value);
                characterPanel.visible = characterPanel.active = value;
            }
        });

        add(new LabeledTab("Items") {
            @Override
            protected void select(boolean value) {
                super.select(value);
                itemsPanel.visible = itemsPanel.active = value;
            }
        });

        add(new LabeledTab("Sandbox") {
            @Override
            protected void select(boolean value) {
                super.select(value);
                sandboxPanel.visible = sandboxPanel.active = value;
            }
        });

        resize(width, HEIGHT);
        layoutTabs();
        select(0);
    }
}
