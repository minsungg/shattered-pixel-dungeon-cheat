/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.items.bombs.*;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.*;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.*;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.*;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.*;
import com.shatteredpixel.shatteredpixeldungeon.items.remains.*;
import com.shatteredpixel.shatteredpixeldungeon.items.journal.*;
import com.shatteredpixel.shatteredpixeldungeon.plants.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class CheatSpecialEntry {

    public enum Category {
        BOMBS("Bombs"),
        SEEDS("Seeds"),
        TRINKETS("Trinkets"),
        BAGS("Bags"),
        KEYS("Keys"),
        QUEST("Quest Items"),
        REMAINS("Remains"),
        JOURNAL("Journal"),
        OTHER("Other Items");

        public final String label;
        Category(String label) { this.label = label; }
    }

    public final Category category;
    public final Class<? extends Item> itemClass;

    private CheatSpecialEntry(Category category, Class<? extends Item> itemClass) {
        this.category = category;
        this.itemClass = itemClass;
    }

    private static final List<Class<? extends Item>> BOMBS = immutable(
            Bomb.class, ArcaneBomb.class, Firebomb.class, FlashBangBomb.class,
            FrostBomb.class, HolyBomb.class, Noisemaker.class, RegrowthBomb.class,
            ShrapnelBomb.class, SmokeBomb.class, WoollyBomb.class
    );

    private static final List<Class<? extends Item>> SEEDS = immutable(
            Blindweed.Seed.class, Earthroot.Seed.class, Fadeleaf.Seed.class,
            Firebloom.Seed.class, Icecap.Seed.class, Mageroyal.Seed.class,
            Rotberry.Seed.class, Sorrowmoss.Seed.class, Starflower.Seed.class,
            Stormvine.Seed.class, Sungrass.Seed.class, Swiftthistle.Seed.class
    );

    private static final List<Class<? extends Item>> TRINKETS = immutable(
            ChaoticCenser.class, CrackedSpyglass.class, DimensionalSundial.class,
            ExoticCrystals.class, EyeOfNewt.class, FerretTuft.class, MimicTooth.class,
            MossyClump.class, ParchmentScrap.class, PetrifiedSeed.class, RatSkull.class,
            SaltCube.class, ShardOfOblivion.class, ThirteenLeafClover.class,
            TrapMechanism.class, VialOfBlood.class
    );

    private static final List<Class<? extends Item>> BAGS = immutable(
            Bag.class, MagicalHolster.class, PotionBandolier.class,
            ScrollHolder.class, VelvetPouch.class
    );

    private static final List<Class<? extends Item>> KEYS = immutable(
            CrystalKey.class, GoldenKey.class, IronKey.class, WornKey.class
    );

    private static final List<Class<? extends Item>> QUEST = immutable(
            CeremonialCandle.class, CorpseDust.class, DarkGold.class, DwarfToken.class,
            Embers.class, EscapeCrystal.class, GooBlob.class, ImpStatue.class,
            MetalShard.class, Pickaxe.class, VaultBeacon.class
    );

    private static final List<Class<? extends Item>> REMAINS = immutable(
            BowFragment.class, BrokenHilt.class, BrokenStaff.class,
            CloakScrap.class, SealShard.class, TornPage.class
    );

    private static final List<Class<? extends Item>> JOURNAL = immutable(
            AlchemyPage.class, DocumentPage.class, GuidePage.class,
            Guidebook.class, RegionLorePage.Sewers.class, RegionLorePage.Prison.class,
            RegionLorePage.Caves.class, RegionLorePage.City.class, RegionLorePage.Halls.class
    );

    // LostBackpack is intentionally excluded. WondrousResin and TrinketCatalyst
    // are crafting materials, not generated trinket choices.
    private static final List<Class<? extends Item>> OTHER = immutable(
            Amulet.class, Ankh.class, ArcaneResin.class, BrokenSeal.class,
            CheatHourglass.class, Dewdrop.class, EnergyCrystal.class, Gold.class, Honeypot.class,
            KingsCrown.class, LiquidMetal.class, Stylus.class, TengusMask.class,
            Torch.class, Waterskin.class, TrinketCatalyst.class, WondrousResin.class
    );

    @SafeVarargs
    private static List<Class<? extends Item>> immutable(Class<? extends Item>... classes) {
        return Collections.unmodifiableList(Arrays.asList(classes));
    }

    public static List<CheatSpecialEntry> all(Category category) {
        List<Class<? extends Item>> classes;
        switch (category) {
            case BOMBS: classes = BOMBS; break;
            case SEEDS: classes = SEEDS; break;
            case TRINKETS: classes = TRINKETS; break;
            case BAGS: classes = BAGS; break;
            case KEYS: classes = KEYS; break;
            case QUEST: classes = QUEST; break;
            case REMAINS: classes = REMAINS; break;
            case JOURNAL: classes = JOURNAL; break;
            case OTHER: classes = OTHER; break;
            default: return Collections.emptyList();
        }

        ArrayList<CheatSpecialEntry> result = new ArrayList<>();
        for (Class<? extends Item> itemClass : classes) {
            result.add(new CheatSpecialEntry(category, itemClass));
        }
        return Collections.unmodifiableList(result);
    }
}
