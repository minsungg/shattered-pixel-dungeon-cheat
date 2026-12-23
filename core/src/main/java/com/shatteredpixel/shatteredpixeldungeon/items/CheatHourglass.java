/*
 * Shattered Pixel Dungeon Cheat Mod
 */
package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.CheatTimeFreeze;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

import java.util.ArrayList;

/**
 * A reusable, non-artifact toggle for the cheat time-freeze buff.
 */
public class CheatHourglass extends Item {

    public static final String AC_TOGGLE = "TOGGLE";

    {
        image = ItemSpriteSheet.ARTIFACT_HOURGLASS;
        unique = true;
        bones = false;
        defaultAction = AC_TOGGLE;
    }

    @Override
    public ArrayList<String> actions(Hero hero) {
        ArrayList<String> actions = super.actions(hero);
        actions.add(AC_TOGGLE);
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
        if (!AC_TOGGLE.equals(action)) {
            super.execute(hero, action);
            return;
        }

        if (hero == null || hero != Dungeon.hero || !hero.isAlive() || !hero.ready) {
            GLog.w(Messages.get(this, "cannot_use"));
            return;
        }

        // Item.execute cancels any open game window and sets the current item/user.
        super.execute(hero, action);

        CheatTimeFreeze freeze = hero.buff(CheatTimeFreeze.class);
        if (freeze == null) {
            Buff.affect(hero, CheatTimeFreeze.class);
            GLog.p(Messages.get(this, "activated"));
        } else {
            freeze.detach();
            GLog.i(Messages.get(this, "deactivated"));
        }

        BuffIndicator.refreshHero();
        // Advance the input state without spending any game time.
        hero.next();
    }
}
