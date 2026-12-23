/*
 * Shattered Pixel Dungeon Cheat Mod
 */
package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.watabou.utils.Bundle;

/**
 * Armored statue variant that persists the optional cheat faction setting.
 * Equipment and HP/HT are serialized by ArmoredStatue and Char respectively.
 */
public class CheatArmoredStatue extends ArmoredStatue {

    private static final String CHEAT_ALIGNMENT = "cheat_alignment";

    @Override
    public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        bundle.put(CHEAT_ALIGNMENT, alignment == null
                ? Char.Alignment.ENEMY.name() : alignment.name());
    }

    @Override
    public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        String saved = bundle.getString(CHEAT_ALIGNMENT);
        try {
            alignment = saved == null || saved.isEmpty()
                    ? Char.Alignment.ENEMY : Char.Alignment.valueOf(saved);
        } catch (IllegalArgumentException ignored) {
            alignment = Char.Alignment.ENEMY;
        }
    }
}
