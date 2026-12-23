/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingListPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.ColorBlock;
import com.watabou.utils.Reflection;

public class WndCheatEnchantSelect extends Window {

    public interface Selection {
        void onSelect(int mode, Class<? extends Weapon.Enchantment> enchantClass, String label);
    }

    private final int width;
    private static final int HEIGHT = 190;

    private final ScrollingListPane list = new ScrollingListPane();
    private final Selection selection;

    public WndCheatEnchantSelect(Selection selection) {
        super();
        width = CheatWindowLayout.width(160);
        this.selection = selection;

        // Attach before populating; ScrollPane layout needs its parent camera.
        add(list);

        addOption(Messages.get(WndCheats.class, "none"), 0, null);
        addOption(Messages.get(WndCheats.class, "random_good"), 1, null);
        addTitle(Messages.get(WndCheats.class, "good_enchantments"));
        addClasses(Weapon.Enchantment.common);
        addClasses(Weapon.Enchantment.uncommon);
        addClasses(Weapon.Enchantment.rare);
        addTitle(Messages.get(WndCheats.class, "curse_enchantments"));
        addOption(Messages.get(WndCheats.class, "random_curse"), 2, null);
        addClasses(Weapon.Enchantment.curses);

        resize(width, HEIGHT);
        list.camera = camera;
        list.setRect(4, 4, width - 8, HEIGHT - 8);
    }

    private void addTitle(String title) {
        list.addTitle(title);
    }

    @SuppressWarnings("unchecked")
    private void addClasses(Class<?>[] classes) {
        for (Class<?> type : classes) {
            Class<? extends Weapon.Enchantment> enchantClass =
                    (Class<? extends Weapon.Enchantment>) type;
            Weapon.Enchantment enchantment = Reflection.newInstance(enchantClass);
            if (enchantment != null) {
                addOption(enchantment.name(), 3, enchantClass);
            }
        }
    }

    private void addOption(String label, int mode,
                           Class<? extends Weapon.Enchantment> enchantClass) {
        list.addItem(new EnchantItem(label, mode, enchantClass));
    }

    private class EnchantItem extends ScrollingListPane.ListItem {

        private final int mode;
        private final Class<? extends Weapon.Enchantment> enchantClass;
        private final String optionLabel;
        private final ColorBlock background;

        EnchantItem(String label, int mode,
                    Class<? extends Weapon.Enchantment> enchantClass) {
            super(null, label);
            this.mode = mode;
            this.enchantClass = enchantClass;
            this.optionLabel = label;
            background = new ColorBlock(1, 1, 0xFF783333);
            background.alpha(0.95f);
            addToBack(background);
            this.label.hardlight(0xFFFFFF);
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
            WndCheatEnchantSelect.this.hide();
            selection.onSelect(mode, enchantClass, optionLabel);
            return true;
        }
    }
}
