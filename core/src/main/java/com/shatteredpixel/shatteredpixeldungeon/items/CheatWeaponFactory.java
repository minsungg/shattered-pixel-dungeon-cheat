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
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.Dart;
import java.security.SecureRandom;
import com.watabou.utils.Reflection;

public final class CheatWeaponFactory {

    private CheatWeaponFactory() {
    }

    public static boolean give(CheatWeaponEntry entry, int level, int quantity,
                               boolean identified, boolean cursed,
                               int enchantMode,
                               Class<? extends Weapon.Enchantment> enchantClass,
                               Weapon.Augment augment) {

        Hero hero = Dungeon.hero;
        if (hero == null || Dungeon.level == null || entry == null) return false;

        Weapon weapon = Reflection.newInstance(entry.weaponClass);
        if (weapon == null) return false;

        // Set the raw level directly. Calling upgrade() would trigger gameplay
        // side effects such as enchant loss, missile durability resets and trackers.
        weapon.level(level);

        if (weapon instanceof MissileWeapon) {
            MissileWeapon missile = (MissileWeapon) weapon;
            missile.quantity(quantity);
            // All Dart variants use setID=0 by default. Give cheat-created darts
            // a fresh identity so collect() cannot merge them into another stack.
            if (missile instanceof Dart) {
                missile.setID = new SecureRandom().nextLong();
            }
        }

        if (weapon instanceof MeleeWeapon) {
            MeleeWeapon melee = (MeleeWeapon) weapon;
            melee.augment = augment == null ? Weapon.Augment.NONE : augment;
            melee.enchant(resolveEnchantment(enchantMode, enchantClass));
        }

        if (identified) {
            weapon.identify();
        }

        weapon.cursed = cursed;
        weapon.cursedKnown = cursed || identified;

        if (!weapon.collect()) {
            Dungeon.level.drop(weapon, hero.pos).sprite.drop();
        }

        return true;
    }

    private static Weapon.Enchantment resolveEnchantment(
            int mode, Class<? extends Weapon.Enchantment> enchantClass) {
        switch (mode) {
            case 1:
                return Weapon.Enchantment.random();
            case 2:
                return Weapon.Enchantment.randomCurse();
            case 3:
                return enchantClass == null ? null : Reflection.newInstance(enchantClass);
            case 0:
            default:
                return null;
        }
    }
}
