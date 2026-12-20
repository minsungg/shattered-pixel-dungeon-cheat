/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfAccuracy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfArcana;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfElements;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEvasion;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfForce;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfFuror;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfMight;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfSharpshooting;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfTenacity;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfWealth;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class CheatRingEntry {

    public final Class<? extends Ring> ringClass;

    private CheatRingEntry(Class<? extends Ring> ringClass) {
        this.ringClass = ringClass;
    }

    private static final List<Class<? extends Ring>> RING_CLASSES =
            Collections.unmodifiableList(Arrays.<Class<? extends Ring>>asList(
                    RingOfAccuracy.class,
                    RingOfArcana.class,
                    RingOfElements.class,
                    RingOfEnergy.class,
                    RingOfEvasion.class,
                    RingOfForce.class,
                    RingOfFuror.class,
                    RingOfHaste.class,
                    RingOfMight.class,
                    RingOfSharpshooting.class,
                    RingOfTenacity.class,
                    RingOfWealth.class
            ));

    public static List<CheatRingEntry> all() {
        ArrayList<CheatRingEntry> result = new ArrayList<>();
        for (Class<? extends Ring> ringClass : RING_CLASSES) {
            result.add(new CheatRingEntry(ringClass));
        }
        return Collections.unmodifiableList(result);
    }
}
