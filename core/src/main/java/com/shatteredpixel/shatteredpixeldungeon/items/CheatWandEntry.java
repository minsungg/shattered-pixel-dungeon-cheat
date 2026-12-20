/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfBlastWave;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfCorrosion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfCorruption;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfDisintegration;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFireblast;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLightning;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLivingEarth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfMagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfPrismaticLight;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfRegrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfTransfusion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfWarding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class CheatWandEntry {

    public final Class<? extends Wand> wandClass;

    private CheatWandEntry(Class<? extends Wand> wandClass) {
        this.wandClass = wandClass;
    }

    private static final List<Class<? extends Wand>> WAND_CLASSES =
            Collections.unmodifiableList(Arrays.<Class<? extends Wand>>asList(
                    WandOfBlastWave.class,
                    WandOfCorrosion.class,
                    WandOfCorruption.class,
                    WandOfDisintegration.class,
                    WandOfFireblast.class,
                    WandOfFrost.class,
                    WandOfLightning.class,
                    WandOfLivingEarth.class,
                    WandOfMagicMissile.class,
                    WandOfPrismaticLight.class,
                    WandOfRegrowth.class,
                    WandOfTransfusion.class,
                    WandOfWarding.class
            ));

    public static List<CheatWandEntry> all() {
        ArrayList<CheatWandEntry> result = new ArrayList<>();
        for (Class<? extends Wand> wandClass : WAND_CLASSES) {
            result.add(new CheatWandEntry(wandClass));
        }
        return Collections.unmodifiableList(result);
    }
}
