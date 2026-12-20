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
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.watabou.utils.Reflection;

public final class CheatSpecialFactory {

    private CheatSpecialFactory() {
    }

    public static boolean give(CheatSpecialEntry entry, int quantity, boolean identified) {
        Hero hero = Dungeon.hero;
        if (hero == null || Dungeon.level == null || entry == null
                || quantity < 1 || quantity > 999) return false;

        Item item = Reflection.newInstance(entry.itemClass);
        if (item == null || (!item.stackable && quantity != 1)) return false;

        // Unique items (including trinkets and bags) must not be duplicated.
        if (item.unique && hero.belongings.getItem(entry.itemClass) != null) return false;

        if (item.stackable) item.quantity(quantity);
        if (identified) item.identify();

        if (!item.collect()) {
            Dungeon.level.drop(item, hero.pos).sprite.drop();
        }
        return true;
    }
}
