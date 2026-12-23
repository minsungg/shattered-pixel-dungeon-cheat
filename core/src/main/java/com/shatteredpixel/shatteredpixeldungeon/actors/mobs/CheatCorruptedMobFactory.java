/*
 * Shattered Pixel Dungeon Cheat Mod
 */
package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.CheatCorruption;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndCheats;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.List;

public final class CheatCorruptedMobFactory {

    private static final int MAX_COUNT = 10;
    private static final int SPAWN_RADIUS = 4;

    public static void summon(int requested) {
        if (Dungeon.hero == null || Dungeon.level == null || !Dungeon.hero.isAlive()) {
            GLog.w(Messages.get(WndCheats.class, "corrupted_mob_cannot_summon"));
            return;
        }

        int count = Math.max(1, Math.min(MAX_COUNT, requested));
        List<Integer> cells = availableCells();
        if (cells.isEmpty()) {
            GLog.w(Messages.get(WndCheats.class, "corrupted_mob_no_tile"));
            return;
        }

        List<Class<? extends Mob>> mobTypes = CheatMobEntry.all();
        if (mobTypes.isEmpty()) {
            GLog.w(Messages.get(WndCheats.class, "corrupted_mob_no_mob"));
            return;
        }

        int summoned = 0;
        while (summoned < count && !cells.isEmpty()) {
            int cell = cells.remove(Random.Int(cells.size()));
            Class<? extends Mob> mobType = mobTypes.get(Random.Int(mobTypes.size()));

            try {
                Mob mob = CheatMobFactory.create(mobType);
                if (mob == null || Char.hasProp(mob, Char.Property.BOSS)
                        || Char.hasProp(mob, Char.Property.BOSS_MINION)) {
                    continue;
                }

                mob.pos = cell;
                Buff.affect(mob, CheatCorruption.class);
                mob.alignment = Char.Alignment.ALLY;
                mob.state = mob.HUNTING;

                GameScene.add(mob);
                if (mob.sprite != null) mob.sprite.place(cell);
                summoned++;
            } catch (Exception ignored) {
                // A failed mob type or initialization must not stop the remaining summons.
            }
        }

        Dungeon.observe();

        if (summoned == 0) {
            GLog.w(Messages.get(WndCheats.class, "corrupted_mob_failed"));
        } else if (summoned < count) {
            GLog.i(Messages.get(WndCheats.class, "corrupted_mob_partial", summoned, count));
        } else {
            GLog.p(Messages.get(WndCheats.class, "corrupted_mob_summoned", summoned));
        }
    }

    private static List<Integer> availableCells() {
        ArrayList<Integer> cells = new ArrayList<>();
        int heroPos = Dungeon.hero.pos;

        for (int cell = 0; cell < Dungeon.level.length(); cell++) {
            if (Dungeon.level.distance(heroPos, cell) > SPAWN_RADIUS) continue;
            if (!Dungeon.level.passable[cell] || Dungeon.level.pit[cell]
                    || Dungeon.level.avoid[cell] || Actor.findChar(cell) != null) continue;
            cells.add(cell);
        }
        return cells;
    }

    private CheatCorruptedMobFactory() {
    }
}
