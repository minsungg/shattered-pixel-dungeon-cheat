/*
 * Shattered Pixel Dungeon Cheat Mod
 */
package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.watabou.noosa.Image;
import com.watabou.noosa.particles.Emitter;

/**
 * Holds the hero at the current actor time, allowing player actions without
 * advancing the dungeon simulation. The buff itself is intentionally permanent
 * until the cheat hourglass is toggled off.
 */
public class CheatTimeFreeze extends Buff {

    {
        type = buffType.POSITIVE;
        revivePersists = true;
    }

    @Override
    public boolean act() {
        // Never let the normal one-shot Buff.act() remove this buff. Keep its
        // scheduler entry behind the frozen hero without advancing dungeon time.
        if (target != null) {
            postpone(Math.max(1f, target.cooldown()));
        }
        return true;
    }

    @Override
    public int icon() {
        return BuffIndicator.TIME;
    }

    @Override
    public void tintIcon(Image icon) {
        icon.hardlight(0.55f, 0.78f, 1f);
    }

    @Override
    public String desc() {
        return com.shatteredpixel.shatteredpixeldungeon.messages.Messages.get(this, "desc");
    }

    @Override
    public void fx(boolean on) {
        if (target != Dungeon.hero) return;

        Emitter.freezeEmitters = on;

        if (Dungeon.level != null) {
            for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0])) {
                if (mob.sprite == null) continue;
                if (on) {
                    mob.sprite.add(CharSprite.State.PARALYSED);
                } else if (mob.paralysed <= 0) {
                    mob.sprite.remove(CharSprite.State.PARALYSED);
                }
            }
            Dungeon.observe();
        }

        BuffIndicator.refreshHero();
    }
}
