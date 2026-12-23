/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.windows.WndCheats;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.CellSelector;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;

public final class CheatMobFactory {

    public static void choosePosition(Class<? extends Mob> mobClass) {
        if (!canSummon()) return;

        GameScene.selectCell(new CellSelector.Listener() {
            @Override
            public void onSelect(Integer cell) {
                if (cell == null) return;
                if (!validCell(cell)) {
                    GLog.w(Messages.get(WndCheats.class, "mob_invalid_tile"));
                    return;
                }
                summon(mobClass, cell);
            }

            @Override
            public String prompt() {
                return Messages.get(WndCheats.class, "mob_select_tile");
            }
        });
    }

    public static void summonRandom(Class<? extends Mob> mobClass) {
        if (!canSummon()) return;

        ArrayList<Integer> candidates = new ArrayList<>();
        for (int cell = 0; cell < Dungeon.level.length(); cell++) {
            if (validCell(cell)) candidates.add(cell);
        }

        if (candidates.isEmpty()) {
            GLog.w(Messages.get(WndCheats.class, "mob_no_available_tile"));
            return;
        }

        summon(mobClass, candidates.get(Random.Int(candidates.size())));
    }

    private static boolean canSummon() {
        if (Dungeon.hero == null || Dungeon.level == null || !Dungeon.hero.isAlive()) {
            GLog.w(Messages.get(WndCheats.class, "mob_cannot_summon"));
            return false;
        }
        return true;
    }

    private static boolean validCell(int cell) {
        return Dungeon.level != null
                && cell >= 0 && cell < Dungeon.level.length()
                && Dungeon.level.passable[cell]
                && Actor.findChar(cell) == null;
    }

    private static void summon(Class<? extends Mob> mobClass, int cell) {
        if (!canSummon() || !validCell(cell)) {
            GLog.w(Messages.get(WndCheats.class, "mob_invalid_tile"));
            return;
        }

        try {
            Mob mob = create(mobClass);
            if (mob == null || Char.hasProp(mob, Char.Property.BOSS)
                    || Char.hasProp(mob, Char.Property.BOSS_MINION)) {
                GLog.w(Messages.get(WndCheats.class, "mob_not_summonable"));
                return;
            }

            mob.pos = cell;
            mob.state = mob.WANDERING;
            GameScene.add(mob);
            if (mob.sprite != null) mob.sprite.place(cell);
            Dungeon.observe();
            GLog.p(Messages.get(WndCheats.class, "mob_summoned", Messages.get(mobClass, "name")));
        } catch (Exception e) {
            GLog.w(Messages.get(WndCheats.class, "mob_summon_failed", Messages.get(mobClass, "name")));
        }
    }

    public static Mob create(Class<? extends Mob> mobClass) {
        if (mobClass == Statue.class) {
            Statue statue = Reflection.newInstance(Statue.class);
            statue.createWeapon(false);
            return statue;
        }
        if (mobClass == ArmoredStatue.class) {
            ArmoredStatue statue = Reflection.newInstance(ArmoredStatue.class);
            statue.createWeapon(false);
            return statue;
        }
        if (Mimic.class.isAssignableFrom(mobClass)) {
            return Mimic.spawnAt(-1, mobClass, false);
        }
        return Reflection.newInstance(mobClass);
    }

    private CheatMobFactory() {
    }
}
