/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.*;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.*;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class CheatWeaponEntry {

    public enum Category {
        MELEE,
        MISSILE
    }

    public final Class<? extends Weapon> weaponClass;
    public final Category category;

    private CheatWeaponEntry(Class<? extends Weapon> weaponClass, Category category) {
        this.weaponClass = weaponClass;
        this.category = category;
    }

    private static final List<Class<? extends Weapon>> MELEE_CLASSES =
            Collections.unmodifiableList(Arrays.<Class<? extends Weapon>>asList(
                    WornShortsword.class, Dagger.class, Gloves.class, Rapier.class, Cudgel.class,
                    Shortsword.class, HandAxe.class, Spear.class, Quarterstaff.class, Dirk.class, Sickle.class,
                    Sword.class, Mace.class, Scimitar.class, RoundShield.class, Sai.class, Whip.class,
                    Longsword.class, BattleAxe.class, Flail.class, RunicBlade.class, AssassinsBlade.class,
                    Crossbow.class, Katana.class,
                    Greatsword.class, WarHammer.class, Glaive.class, Greataxe.class, Greatshield.class,
                    Gauntlet.class, WarScythe.class
            ));

    private static final List<Class<? extends Weapon>> MISSILE_CLASSES =
            Collections.unmodifiableList(Arrays.<Class<? extends Weapon>>asList(
                    ThrowingStone.class, ThrowingKnife.class, ThrowingSpike.class, Dart.class,
                    FishingSpear.class, ThrowingClub.class, Shuriken.class,
                    ThrowingSpear.class, Kunai.class, Bolas.class,
                    Javelin.class, Tomahawk.class, HeavyBoomerang.class,
                    Trident.class, ThrowingHammer.class, ForceCube.class,
                    AdrenalineDart.class, BlindingDart.class, ChillingDart.class,
                    CleansingDart.class, DisplacingDart.class, HealingDart.class,
                    HolyDart.class, IncendiaryDart.class, ParalyticDart.class,
                    PoisonDart.class, RotDart.class, ShockingDart.class
            ));

    public static List<CheatWeaponEntry> all(Category category) {
        List<Class<? extends Weapon>> classes =
                category == Category.MELEE ? MELEE_CLASSES : MISSILE_CLASSES;
        java.util.ArrayList<CheatWeaponEntry> result = new java.util.ArrayList<>();
        for (Class<? extends Weapon> weaponClass : classes) {
            result.add(new CheatWeaponEntry(weaponClass, category));
        }
        return Collections.unmodifiableList(result);
    }

    public boolean isMelee() {
        return category == Category.MELEE;
    }
}
