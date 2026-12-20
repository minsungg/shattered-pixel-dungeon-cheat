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
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.watabou.utils.Reflection;

public final class CheatWandFactory {

    private CheatWandFactory() {
    }

    public static boolean give(CheatWandEntry entry, int level, int charges,
                               boolean identified, boolean cursed) {
        Hero hero = Dungeon.hero;
        if (hero == null || Dungeon.level == null || entry == null) return false;

        Wand wand = Reflection.newInstance(entry.wandClass);
        if (wand == null) return false;

        // Wand.level() recalculates maxCharges, so set current charges afterwards.
        wand.level(level);
        if (charges < 0 || charges > wand.maxCharges) return false;
        wand.curCharges = charges;

        if (identified) {
            wand.identify();
        }

        wand.cursed = cursed;
        wand.cursedKnown = cursed || identified;

        if (!wand.collect()) {
            Dungeon.level.drop(wand, hero.pos).sprite.drop();
        }

        return true;
    }
}
