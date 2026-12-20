/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.AlchemistsToolkit;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.ChaliceOfBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.EtherealChains;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HornOfPlenty;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MasterThievesArmband;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.SandalsOfNature;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.SkeletonKey;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.UnstableSpellbook;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class CheatArtifactEntry {

    public final Class<? extends Artifact> artifactClass;

    private CheatArtifactEntry(Class<? extends Artifact> artifactClass) {
        this.artifactClass = artifactClass;
    }

    // Only artifacts in Generator.Category.ARTIFACT with a non-zero default
    // generation probability. Class-specific artifacts and special drops are excluded.
    private static final List<Class<? extends Artifact>> ARTIFACT_CLASSES =
            Collections.unmodifiableList(Arrays.<Class<? extends Artifact>>asList(
                    AlchemistsToolkit.class,
                    ChaliceOfBlood.class,
                    DriedRose.class,
                    EtherealChains.class,
                    HornOfPlenty.class,
                    MasterThievesArmband.class,
                    SandalsOfNature.class,
                    SkeletonKey.class,
                    TalismanOfForesight.class,
                    TimekeepersHourglass.class,
                    UnstableSpellbook.class
            ));

    public static List<CheatArtifactEntry> all() {
        ArrayList<CheatArtifactEntry> result = new ArrayList<>();
        for (Class<? extends Artifact> artifactClass : ARTIFACT_CLASSES) {
            result.add(new CheatArtifactEntry(artifactClass));
        }
        return Collections.unmodifiableList(result);
    }
}
