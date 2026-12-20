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
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.watabou.utils.Reflection;

public final class CheatRingFactory {

    private CheatRingFactory() {
    }

    public static boolean give(CheatRingEntry entry, int level,
                               boolean identified, boolean cursed) {
        Hero hero = Dungeon.hero;
        if (hero == null || Dungeon.level == null || entry == null) return false;

        Ring ring = Reflection.newInstance(entry.ringClass);
        if (ring == null) return false;

        // Set level directly; Ring.upgrade() has additional curse-clearing behavior.
        ring.level(level);

        if (identified) {
            ring.identify();
        }

        ring.cursed = cursed;
        ring.cursedKnown = cursed || identified;

        if (!ring.collect()) {
            Dungeon.level.drop(ring, hero.pos).sprite.drop();
        }

        return true;
    }
}
