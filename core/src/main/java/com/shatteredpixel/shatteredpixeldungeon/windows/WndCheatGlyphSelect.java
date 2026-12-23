/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingListPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.ColorBlock;
import com.watabou.utils.Reflection;

public class WndCheatGlyphSelect extends Window {

    public interface Selection {
        void onSelect(int mode, Class<? extends Armor.Glyph> glyphClass, String label);
    }

    private final int width;
    private static final int HEIGHT = 190;

    private final ScrollingListPane list = new ScrollingListPane();
    private final Selection selection;

    public WndCheatGlyphSelect(Selection selection) {
        super();
        width = CheatWindowLayout.width(160);
        this.selection = selection;
        add(list);

        addOption(Messages.get(WndCheats.class, "none"), 0, null);
        addOption(Messages.get(WndCheats.class, "random_good"), 1, null);
        addTitle(Messages.get(WndCheats.class, "good_glyphs"));
        addClasses(Armor.Glyph.common);
        addClasses(Armor.Glyph.uncommon);
        addClasses(Armor.Glyph.rare);
        addTitle(Messages.get(WndCheats.class, "curse_glyphs"));
        addOption(Messages.get(WndCheats.class, "random_curse"), 2, null);
        addClasses(Armor.Glyph.curses);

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
            Class<? extends Armor.Glyph> glyphClass = (Class<? extends Armor.Glyph>) type;
            Armor.Glyph glyph = Reflection.newInstance(glyphClass);
            if (glyph != null) addOption(glyph.name(), 3, glyphClass);
        }
    }

    private void addOption(String label, int mode, Class<? extends Armor.Glyph> glyphClass) {
        list.addItem(new GlyphItem(label, mode, glyphClass));
    }

    private class GlyphItem extends ScrollingListPane.ListItem {

        private final int mode;
        private final Class<? extends Armor.Glyph> glyphClass;
        private final String optionLabel;
        private final ColorBlock background;

        GlyphItem(String label, int mode, Class<? extends Armor.Glyph> glyphClass) {
            super(null, label);
            this.mode = mode;
            this.glyphClass = glyphClass;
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
            WndCheatGlyphSelect.this.hide();
            selection.onSelect(mode, glyphClass, optionLabel);
            return true;
        }
    }
}
