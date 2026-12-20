/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClothArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.LeatherArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.MailArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ScaleArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class CheatArmorEntry {

    public final Class<? extends Armor> armorClass;

    private CheatArmorEntry(Class<? extends Armor> armorClass) {
        this.armorClass = armorClass;
    }

    private static final List<Class<? extends Armor>> ARMOR_CLASSES =
            Collections.unmodifiableList(Arrays.<Class<? extends Armor>>asList(
                    ClothArmor.class,
                    LeatherArmor.class,
                    MailArmor.class,
                    ScaleArmor.class,
                    PlateArmor.class
            ));

    public static List<CheatArmorEntry> all() {
        java.util.ArrayList<CheatArmorEntry> result = new java.util.ArrayList<>();
        for (Class<? extends Armor> armorClass : ARMOR_CLASSES) {
            result.add(new CheatArmorEntry(armorClass));
        }
        return Collections.unmodifiableList(result);
    }
}
