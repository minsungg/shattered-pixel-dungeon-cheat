/*
 * Shattered Pixel Dungeon Cheat Mod
 * A dedicated container whose rings are treated as simultaneously active.
 */
package com.shatteredpixel.shatteredpixeldungeon.items.bags;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

import java.util.ArrayList;

public class CheatRingBag extends Bag {

    public static final int MAX_EFFECTIVE_BONUS = 50;

    {
        image = ItemSpriteSheet.RING_HOLDER;
        unique = true;
        keptThoughLostInvent = true;
    }

    @Override
    public int capacity() {
        // WndBag lays out 25 slots: 5 equipment slots + this bag + 19 contents.
        return 19;
    }

    @Override
    public boolean canHold(Item item) {
        // Deliberately reject Item.collect's automatic nested-bag routing.
        // Rings enter only through Ring.collect(this), which is the explicit/manual path.
        return false;
    }

    public boolean addRing(Ring ring) {
        if (ring == null || items.contains(ring) || items.size() >= capacity()) {
            return false;
        }
        ring.keptThoughLostInvent = true;
        items.add(ring);
        items.sort(Item.itemComparator);
        Item.updateQuickslot();
        return true;
    }

    public boolean storeRing(Ring ring, Hero hero) {
        if (ring == null || hero == null || items.size() >= capacity() || contains(ring)) {
            return false;
        }

        Bag source = null;
        for (Bag bag : hero.belongings.getBags()) {
            if (bag != this && bag.contains(ring)) {
                source = bag;
                break;
            }
        }
        if (source == null || ring.isEquipped(hero)) {
            return false;
        }

        ring.detachAll(source);
        if (!ring.collect(this)) {
            ring.collect(hero.belongings.backpack);
            return false;
        }

        syncCheatRingBuffs(hero);
        hero.updateHT(false);
        return true;
    }

    public boolean removeRing(Ring ring, Hero hero) {
        if (ring == null || hero == null || !items.contains(ring)) {
            return false;
        }

        ring.detachAll(this);
        if (!ring.collect(hero.belongings.backpack)) {
            Dungeon.level.drop(ring, hero.pos).sprite.drop();
        }

        syncCheatRingBuffs(hero);
        hero.updateHT(false);
        return true;
    }

    @Override
    public boolean collect(Bag container) {
        // Keep the bag itself in the root backpack so an unblessed Ankh cannot
        // lose it merely because it happened to be nested in another bag.
        if (container.owner instanceof Hero
                && ((Hero) container.owner).belongings.backpack != container) {
            return false;
        }
        boolean collected = super.collect(container);
        if (collected && owner instanceof Hero && !Belongings.bundleRestoring) {
            syncCheatRingBuffs((Hero) owner);
        }
        return collected;
    }

    @Override
    public void onDetach() {
        Hero previousOwner = owner instanceof Hero ? (Hero) owner : null;
        for (Item item : items) {
            if (item instanceof Ring) {
                ((Ring) item).deactivate();
            }
        }
        super.onDetach();
        if (previousOwner != null && previousOwner.isAlive()) {
            syncCheatRingBuffs(previousOwner);
        }
    }

    @Override
    public void resurrect() {
        // Unlike ordinary bags, preserve every ring through an unblessed Ankh.
        for (Item item : items) {
            if (item instanceof Ring) {
                item.keptThoughLostInvent = true;
            }
        }
    }

    public static void syncCheatRingBuffs(Hero hero) {
        if (hero == null || hero.belongings == null) return;

        ArrayList<Ring> expected = new ArrayList<>();
        if (hero.belongings.ring() instanceof Ring) {
            expected.add(hero.belongings.ring());
        }
        if (hero.belongings.misc() instanceof Ring && !expected.contains(hero.belongings.misc())) {
            expected.add((Ring) hero.belongings.misc());
        }

        CheatRingBag bag = hero.belongings.getItem(CheatRingBag.class);
        if (bag != null) {
            for (Item item : bag.items) {
                if (item instanceof Ring && !expected.contains(item)) {
                    expected.add((Ring) item);
                }
            }
        }

        // Remove orphaned ring buffs first, retaining normally equipped rings.
        for (Ring.RingBuff buff : hero.buffs(Ring.RingBuff.class)) {
            if (!expected.contains(buff.ring())) {
                buff.detach();
            }
        }

        // Ring.activate is idempotent for a ring already attached to this Hero.
        for (Ring ring : expected) {
            ring.activate(hero);
        }
        hero.updateHT(false);
    }

    public static int clampBonus(Char target, int bonus, Class<? extends Ring.RingBuff> type) {
        if (target instanceof Hero) {
            CheatRingBag bag = ((Hero) target).belongings.getItem(CheatRingBag.class);
            if (bag != null) {
                for (Item item : bag.items) {
                    if (item instanceof Ring && ((Ring) item).buffClass() == type) {
                        return Math.max(-MAX_EFFECTIVE_BONUS, Math.min(MAX_EFFECTIVE_BONUS, bonus));
                    }
                }
            }
        }
        return bonus;
    }
}
