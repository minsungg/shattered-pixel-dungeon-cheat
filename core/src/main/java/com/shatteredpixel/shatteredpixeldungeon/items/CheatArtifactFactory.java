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
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.watabou.utils.Reflection;

public final class CheatArtifactFactory {

    private CheatArtifactFactory() {
    }

    public static boolean give(CheatArtifactEntry entry, int visibleLevel,
                               boolean identified, boolean cursed) {
        Hero hero = Dungeon.hero;
        if (hero == null || Dungeon.level == null || entry == null) return false;

        // Artifacts are unique: do not create another copy already owned or equipped.
        if (hero.belongings.getItem(entry.artifactClass) != null) return false;

        Artifact artifact = Reflection.newInstance(entry.artifactClass);
        if (artifact == null) return false;

        // Artifact levels are displayed on a 0-10 scale, while each artifact
        // may use a different internal level cap.
        artifact.transferUpgrade(visibleLevel);

        if (identified) {
            artifact.identify();
        }

        artifact.cursed = cursed;
        artifact.cursedKnown = cursed || identified;

        if (!artifact.collect()) {
            Dungeon.level.drop(artifact, hero.pos).sprite.drop();
        }

        // Prevent the same artifact from appearing in future natural generation.
        Generator.removeArtifact(entry.artifactClass);
        return true;
    }
}
