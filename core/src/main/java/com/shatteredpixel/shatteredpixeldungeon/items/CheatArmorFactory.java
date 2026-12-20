/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.watabou.utils.Reflection;

public final class CheatArmorFactory {

    private CheatArmorFactory() {
    }

    public static boolean give(CheatArmorEntry entry, int level, boolean identified,
                               boolean cursed, int glyphMode,
                               Class<? extends Armor.Glyph> glyphClass,
                               Armor.Augment augment) {
        Hero hero = Dungeon.hero;
        if (hero == null || Dungeon.level == null || entry == null) return false;

        Armor armor = Reflection.newInstance(entry.armorClass);
        if (armor == null) return false;

        // Assign the requested level directly to avoid upgrade side effects.
        armor.level(level);
        armor.augment = augment == null ? Armor.Augment.NONE : augment;
        armor.inscribe(resolveGlyph(glyphMode, glyphClass));

        if (identified) {
            armor.identify();
        }

        armor.cursed = cursed;
        armor.cursedKnown = cursed || identified;

        if (!armor.collect()) {
            Dungeon.level.drop(armor, hero.pos).sprite.drop();
        }

        return true;
    }

    private static Armor.Glyph resolveGlyph(
            int mode, Class<? extends Armor.Glyph> glyphClass) {
        switch (mode) {
            case 1:
                return Armor.Glyph.random();
            case 2:
                return Armor.Glyph.randomCurse();
            case 3:
                return glyphClass == null ? null : Reflection.newInstance(glyphClass);
            case 0:
            default:
                return null;
        }
    }
}
