/*
 * Shattered Pixel Dungeon Cheat Mod
 * Persistent allied corruption without damage over time.
 */
package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;

/**
 * Corruption's normal ally conversion and visuals, but without its HP drain.
 * AllyBuff makes the alignment persistent through save/load.
 */
public class CheatCorruption extends Corruption {

    @Override
    public boolean act() {
        spend(TICK);
        return true;
    }

    @Override
    public int totalIncomingDMG() {
        return 0;
    }
}
