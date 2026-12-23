/*
 * Shattered Pixel Dungeon Cheat Mod
 */
package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.PurpleParticle;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndCheats;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CheatYogFistFactory {

    private static final int SPAWN_RADIUS = 5;

    private static final List<Class<? extends YogFist>> FISTS = Arrays.asList(
            // Spawn the large fist first so it can claim a valid open-space tile.
            YogFist.RustedFist.class,
            YogFist.BurningFist.class,
            YogFist.SoiledFist.class,
            YogFist.RottingFist.class,
            YogFist.BrightFist.class,
            YogFist.DarkFist.class
    );

    public static void summonAll() {
        summon(FISTS);
    }

    public static void summon(Class<? extends YogFist> fistClass) {
        summon(Arrays.asList(fistClass));
    }

    private static void summon(List<Class<? extends YogFist>> types) {
        if (Dungeon.hero == null || Dungeon.level == null || !Dungeon.hero.isAlive()) {
            GLog.w(Messages.get(WndCheats.class, "yog_fist_cannot_summon"));
            return;
        }

        ArrayList<Integer> cells = availableCells();
        Random.shuffle(cells);

        int summoned = 0;
        for (Class<? extends YogFist> type : types) {
            int cellIndex = findCell(cells, type);
            if (cellIndex == -1) continue;

            int cell = cells.remove(cellIndex);
            try {
                YogFist fist = Reflection.newInstance(type);
                fist.markCheatAlly();
                fist.pos = cell;
                fist.fieldOfView = new boolean[Dungeon.level.length()];
                Dungeon.level.updateFieldOfView(fist, fist.fieldOfView);

                GameScene.add(fist);
                if (fist.sprite != null) fist.sprite.place(cell);
                CellEmitter.get(cell).burst(PurpleParticle.BURST, 8);
                summoned++;
            } catch (Exception ignored) {
                // Continue summoning the remaining fist types if one initialization fails.
            }
        }

        Dungeon.observe();

        if (summoned == 0) {
            GLog.w(Messages.get(WndCheats.class, "yog_fist_no_space"));
        } else if (summoned < types.size()) {
            GLog.i(Messages.get(WndCheats.class, "yog_fist_partial", summoned, types.size()));
        } else if (types.size() == FISTS.size()) {
            GLog.p(Messages.get(WndCheats.class, "yog_fist_all_summoned"));
        } else {
            GLog.p(Messages.get(WndCheats.class, "yog_fist_summoned", Messages.get(WndCheats.class, typeName(types.get(0)))));
        }
    }

    private static String typeName(Class<? extends YogFist> type) {
        if (type == YogFist.BurningFist.class) return "burning_fist";
        if (type == YogFist.SoiledFist.class) return "soiled_fist";
        if (type == YogFist.RottingFist.class) return "rotting_fist";
        if (type == YogFist.BrightFist.class) return "bright_fist";
        if (type == YogFist.DarkFist.class) return "dark_fist";
        return "rusted_fist";
    }

    private static int findCell(List<Integer> cells, Class<? extends YogFist> type) {
        for (int i = 0; i < cells.size(); i++) {
            int cell = cells.get(i);
            if (type != YogFist.RustedFist.class || Dungeon.level.openSpace[cell]) {
                return i;
            }
        }
        return -1;
    }

    private static ArrayList<Integer> availableCells() {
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

    private CheatYogFistFactory() {
    }
}
