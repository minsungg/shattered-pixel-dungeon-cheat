/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.watabou.utils.Reflection;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultDM100;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultDM200;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultElemental;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultGhoul;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultGolem;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultRat;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultShaman;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultSkeleton;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class CheatMobEntry {

    private static final List<Class<? extends Mob>> MOBS = new ArrayList<>();

    static {
        add(
                Acidic.class, Albino.class, ArmoredBrute.class, ArmoredStatue.class,
                Bandit.class, Bat.class, Bee.class, Brute.class, CausticSlime.class,
                Crab.class, CrystalGuardian.class, CrystalMimic.class, CrystalWisp.class,
                DM100.class, DM200.class, DM201.class, EbonyMimic.class, Elemental.class,
                Eye.class, FetidRat.class, FungalSentry.class, FungalSpinner.class,
                Ghoul.class, Gnoll.class, GnollExile.class, GnollGeomancer.class,
                GnollGuard.class, GnollSapper.class, GnollTrickster.class, GoldenMimic.class,
                Golem.class, GreatCrab.class, HermitCrab.class, Mimic.class, Monk.class,
                Necromancer.class, PhantomPiranha.class, Piranha.class, Rat.class,
                RipperDemon.class, RotLasher.class, Scorpio.class, Senior.class,
                Shaman.class, Skeleton.class, Slime.class, Snake.class,
                SpectralNecromancer.class, Spinner.class, Statue.class, Succubus.class,
                Swarm.class, Thief.class, Warlock.class, Wraith.class,
                VaultDM100.class, VaultDM200.class, VaultElemental.class, VaultGhoul.class,
                VaultGolem.class, VaultRat.class, VaultShaman.class, VaultSkeleton.class
        );
    }

    @SafeVarargs
    private static void add(Class<? extends Mob>... classes) {
        Collections.addAll(MOBS, classes);
    }

    public static List<Class<? extends Mob>> all() {
        List<Class<? extends Mob>> result = new ArrayList<>();
        for (Class<? extends Mob> mobClass : MOBS) {
            if (Modifier.isAbstract(mobClass.getModifiers())) continue;
            if (com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.NPC.class
                    .isAssignableFrom(mobClass)) continue;
            try {
                Mob mob = Reflection.newInstance(mobClass);
                if (Char.hasProp(mob, Char.Property.BOSS)
                        || Char.hasProp(mob, Char.Property.BOSS_MINION)) continue;
                result.add(mobClass);
            } catch (Exception ignored) {
                // Classes requiring special initialization are handled by the summon factory.
                result.add(mobClass);
            }
        }
        return Collections.unmodifiableList(result);
    }

    private CheatMobEntry() {
    }
}
