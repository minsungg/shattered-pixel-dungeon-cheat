/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.items.food.*;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.*;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.*;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.*;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.*;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.*;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.*;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.*;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class CheatConsumableEntry {

    public enum Category {
        POTIONS("Potions"),
        SCROLLS("Scrolls"),
        STONES("Runestones"),
        FOOD("Food"),
        SPELLS("Spells");

        public final String label;
        Category(String label) { this.label = label; }
    }

    public final Class<? extends Item> itemClass;
    public final Category category;

    private CheatConsumableEntry(Category category, Class<? extends Item> itemClass) {
        this.category = category;
        this.itemClass = itemClass;
    }

    private static final List<Class<? extends Item>> POTIONS =
            Collections.unmodifiableList(Arrays.<Class<? extends Item>>asList(
                    PotionOfStrength.class, PotionOfHealing.class, PotionOfMindVision.class,
                    PotionOfFrost.class, PotionOfLiquidFlame.class, PotionOfToxicGas.class,
                    PotionOfHaste.class, PotionOfInvisibility.class, PotionOfLevitation.class,
                    PotionOfParalyticGas.class, PotionOfPurity.class, PotionOfExperience.class,
                    PotionOfMastery.class, PotionOfShielding.class, PotionOfMagicalSight.class,
                    PotionOfSnapFreeze.class, PotionOfDragonsBreath.class, PotionOfCorrosiveGas.class,
                    PotionOfStamina.class, PotionOfShroudingFog.class, PotionOfStormClouds.class,
                    PotionOfEarthenArmor.class, PotionOfCleansing.class, PotionOfDivineInspiration.class,
                    AquaBrew.class, BlizzardBrew.class, CausticBrew.class, InfernalBrew.class,
                    ShockingBrew.class, UnstableBrew.class,
                    ElixirOfAquaticRejuvenation.class, ElixirOfArcaneArmor.class,
                    ElixirOfDragonsBlood.class, ElixirOfFeatherFall.class,
                    ElixirOfHoneyedHealing.class, ElixirOfIcyTouch.class,
                    ElixirOfMight.class, ElixirOfToxicEssence.class
            ));

    private static final List<Class<? extends Item>> SCROLLS =
            Collections.unmodifiableList(Arrays.<Class<? extends Item>>asList(
                    ScrollOfUpgrade.class, ScrollOfIdentify.class, ScrollOfRemoveCurse.class,
                    ScrollOfMirrorImage.class, ScrollOfRecharging.class, ScrollOfTeleportation.class,
                    ScrollOfLullaby.class, ScrollOfMagicMapping.class, ScrollOfRage.class,
                    ScrollOfRetribution.class, ScrollOfTerror.class, ScrollOfTransmutation.class,
                    ScrollOfEnchantment.class, ScrollOfDivination.class, ScrollOfAntiMagic.class,
                    ScrollOfPrismaticImage.class, ScrollOfMysticalEnergy.class, ScrollOfPassage.class,
                    ScrollOfSirensSong.class, ScrollOfForesight.class, ScrollOfChallenge.class,
                    ScrollOfPsionicBlast.class, ScrollOfDread.class, ScrollOfMetamorphosis.class
            ));

    private static final List<Class<? extends Item>> STONES =
            Collections.unmodifiableList(Arrays.<Class<? extends Item>>asList(
                    StoneOfEnchantment.class, StoneOfIntuition.class, StoneOfDetectMagic.class,
                    StoneOfFlock.class, StoneOfShock.class, StoneOfBlink.class,
                    StoneOfDeepSleep.class, StoneOfClairvoyance.class, StoneOfAggression.class,
                    StoneOfBlast.class, StoneOfFear.class, StoneOfAugmentation.class
            ));

    private static final List<Class<? extends Item>> FOOD =
            Collections.unmodifiableList(Arrays.<Class<? extends Item>>asList(
                    Food.class, Berry.class, Blandfruit.class, ChargrilledMeat.class,
                    FrozenCarpaccio.class, MeatPie.class, MysteryMeat.class, Pasty.class,
                    PhantomMeat.class, SmallRation.class, StewedMeat.class, SupplyRation.class
            ));

    private static final List<Class<? extends Item>> SPELLS =
            Collections.unmodifiableList(Arrays.<Class<? extends Item>>asList(
                    Alchemize.class, BeaconOfReturning.class, CurseInfusion.class,
                    MagicalInfusion.class, PhaseShift.class, ReclaimTrap.class,
                    Recycle.class, SummonElemental.class, TelekineticGrab.class,
                    UnstableSpell.class, WildEnergy.class
            ));

    public static List<CheatConsumableEntry> all(Category category) {
        List<Class<? extends Item>> classes;
        switch (category) {
            case POTIONS: classes = POTIONS; break;
            case SCROLLS: classes = SCROLLS; break;
            case STONES: classes = STONES; break;
            case FOOD: classes = FOOD; break;
            case SPELLS: classes = SPELLS; break;
            default: return Collections.emptyList();
        }

        ArrayList<CheatConsumableEntry> result = new ArrayList<>();
        for (Class<? extends Item> itemClass : classes) {
            result.add(new CheatConsumableEntry(category, itemClass));
        }
        return Collections.unmodifiableList(result);
    }
}
