/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.CellSelector;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

import java.util.ArrayList;

public class CheatTeleporter extends Item {

    public static final String AC_TELEPORT = "TELEPORT";

    {
        image = ItemSpriteSheet.ARTIFACT_CHAINS;
        unique = true;
        bones = false;
        defaultAction = AC_TELEPORT;
    }

    @Override
    public ArrayList<String> actions(Hero hero) {
        ArrayList<String> actions = super.actions(hero);
        actions.add(AC_TELEPORT);
        return actions;
    }

    @Override
    public boolean isUpgradable() {
        return false;
    }

    @Override
    public boolean isIdentified() {
        return true;
    }

    @Override
    public void execute(Hero hero, String action) {
        if (!AC_TELEPORT.equals(action)) {
            super.execute(hero, action);
            return;
        }

        if (hero == null || hero != Dungeon.hero || !hero.isAlive()
                || !hero.ready || hero.buff(Paralysis.class) != null
                || Dungeon.level == null) {
            GLog.w(Messages.get(this, "cannot_use"));
            return;
        }

        super.execute(hero, action);
        GameScene.selectCell(teleportListener);
    }

    private final CellSelector.Listener teleportListener = new CellSelector.Listener() {
        @Override
        public void onSelect(Integer cell) {
            if (cell == null) return;

            if (Dungeon.level == null || cell < 0 || cell >= Dungeon.level.length()
                    || !Dungeon.level.passable[cell] || Actor.findChar(cell) != null) {
                GLog.w(Messages.get(CheatTeleporter.class, "invalid_cell"));
                return;
            }

            Hero hero = Dungeon.hero;
            if (hero == null || !hero.isAlive() || !hero.ready
                    || hero.buff(Paralysis.class) != null) {
                GLog.w(Messages.get(CheatTeleporter.class, "cannot_use"));
                return;
            }

            hero.interrupt();
            // Move directly: Char.move() calls occupyCell(), which would trigger traps/plants.\n            hero.sprite.interruptMotion();\n            hero.pos = cell;\n            hero.sprite.place(cell);
            Dungeon.observe();
            GameScene.updateFog();
            GLog.p(Messages.get(CheatTeleporter.class, "teleported"));
        }

        @Override
        public String prompt() {
            return Messages.get(CheatTeleporter.class, "prompt");
        }
    };
}
