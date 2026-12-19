/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */

package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Buffs explicitly exposed to the cheat UI. */
public final class CheatBuffEntry {

    public enum ParamType { INT, FLOAT }

    public static final class ParamSpec {
        public final String label;
        public final ParamType type;
        public final Number defaultValue;
        public final Number minValue;

        public ParamSpec(String label, ParamType type, Number defaultValue, Number minValue) {
            this.label = label;
            this.type = type;
            this.defaultValue = defaultValue;
            this.minValue = minValue;
        }

        public boolean validate(String raw) {
            try {
                if (type == ParamType.INT) {
                    int value = Integer.parseInt(raw.trim());
                    return value >= minValue.intValue();
                }
                float value = Float.parseFloat(raw.trim());
                return Float.isFinite(value) && value >= minValue.floatValue();
            } catch (RuntimeException e) {
                return false;
            }
        }

        public Number parse(String raw) {
            return type == ParamType.INT
                    ? Integer.valueOf(raw.trim())
                    : Float.valueOf(raw.trim());
        }
    }

    public interface AddAction {
        void apply(Hero hero, List<Number> values);
    }

    private static final Map<Class<? extends Buff>, CheatBuffEntry> BY_CLASS = new HashMap<>();
    private static final List<CheatBuffEntry> ALL;

    public final Class<? extends Buff> buffClass;
    public final List<ParamSpec> params;
    private final AddAction addAction;
    private final boolean deletable;

    private CheatBuffEntry(Class<? extends Buff> buffClass, boolean deletable,
                           List<ParamSpec> params, AddAction addAction) {
        this.buffClass = buffClass;
        this.deletable = deletable;
        this.params = Collections.unmodifiableList(new ArrayList<>(params));
        this.addAction = addAction;
    }

    static {
        List<CheatBuffEntry> entries = new ArrayList<>();

        addTimed(entries, Adrenaline.class);
        addTimed(entries, Awareness.class);
        addTimed(entries, Bless.class);
        addTimed(entries, BlobImmunity.class);
        addTimed(entries, Foresight.class);
        addTimed(entries, FrostImbue.class);
        addTimed(entries, Haste.class);
        addTimed(entries, HeroDisguise.class);
        addTimed(entries, Invisibility.class);
        addTimed(entries, Levitation.class);
        addTimed(entries, Light.class);
        addTimed(entries, MagicImmune.class);
        addTimed(entries, MagicalSight.class);
        addTimed(entries, MindVision.class);
        addTimed(entries, Recharging.class);
        addTimed(entries, Speed.class);
        addTimed(entries, Vulnerable.class);

        register(entries, AdrenalineSurge.class, true,
                params(intParam("Boost", 5, 1), floatParam("Interval", 1, 0.1f)),
                (hero, v) -> Buff.affect(hero, AdrenalineSurge.class)
                        .reset(v.get(0).intValue(), v.get(1).floatValue()));
        register(entries, ArcaneArmor.class, true,
                params(intParam("Level", 5, 1), intParam("Time", 1, 1)),
                (hero, v) -> Buff.affect(hero, ArcaneArmor.class)
                        .set(v.get(0).intValue(), v.get(1).intValue()));
        register(entries, ArtifactRecharge.class, true,
                params(floatParam("Duration", 50, 1)),
                (hero, v) -> Buff.affect(hero, ArtifactRecharge.class).set(v.get(0).floatValue()));
        register(entries, FireImbue.class, true,
                params(floatParam("Duration", 50, 1)),
                (hero, v) -> Buff.affect(hero, FireImbue.class).set(v.get(0).floatValue()));
        register(entries, ToxicImbue.class, true,
                params(floatParam("Duration", 50, 1)),
                (hero, v) -> Buff.affect(hero, ToxicImbue.class).set(v.get(0).floatValue()));
        register(entries, Barkskin.class, true,
                params(intParam("Level", 5, 1), intParam("Time", 10, 1)),
                (hero, v) -> Buff.affect(hero, Barkskin.class)
                        .set(v.get(0).intValue(), v.get(1).intValue()));
        register(entries, Barrier.class, true,
                params(intParam("Shield", 10, 1)),
                (hero, v) -> Buff.affect(hero, Barrier.class).setShield(v.get(0).intValue()));
        register(entries, Burning.class, true,
                params(floatParam("Duration", 50, 1)),
                (hero, v) -> Buff.affect(hero, Burning.class)
                        .reignite(hero, v.get(0).floatValue()));
        register(entries, GreaterHaste.class, true,
                params(intParam("Duration", 5, 1)),
                (hero, v) -> Buff.affect(hero, GreaterHaste.class).set(v.get(0).intValue()));
        register(entries, Healing.class, true,
                params(intParam("Amount", 20, 1), floatParam("Percent / tick", 0, 0),
                        intParam("Flat / tick", 1, 0)),
                (hero, v) -> Buff.affect(hero, Healing.class).setHeal(
                        v.get(0).intValue(), v.get(1).floatValue(), v.get(2).intValue()));
        register(entries, PhysicalEmpower.class, true,
                params(intParam("Damage", 2, 1), intParam("Hits", 5, 1)),
                (hero, v) -> Buff.affect(hero, PhysicalEmpower.class)
                        .set(v.get(0).intValue(), v.get(1).intValue()));
        register(entries, Poison.class, true,
                params(floatParam("Duration", 50, 1)),
                (hero, v) -> Buff.affect(hero, Poison.class).set(v.get(0).floatValue()));
        register(entries, PrismaticGuard.class, true,
                params(intParam("HP", PrismaticGuard.maxHP(Dungeon.hero), 1)),
                (hero, v) -> Buff.affect(hero, PrismaticGuard.class).set(v.get(0).intValue()));
        register(entries, ScrollEmpower.class, true,
                params(intParam("Count", 3, 1)),
                (hero, v) -> Buff.affect(hero, ScrollEmpower.class).reset(v.get(0).intValue()));
        register(entries, WandEmpower.class, true,
                params(intParam("Damage", 2, 1), intParam("Shots", 3, 1)),
                (hero, v) -> Buff.affect(hero, WandEmpower.class)
                        .set(v.get(0).intValue(), v.get(1).intValue()));
        register(entries, Bleeding.class, true,
                params(floatParam("Level", 5, 0.1f)),
                (hero, v) -> Buff.affect(hero, Bleeding.class).set(v.get(0).floatValue()));
        register(entries, Corrosion.class, true,
                params(floatParam("Duration", 50, 1), intParam("Damage", 1, 1)),
                (hero, v) -> Buff.affect(hero, Corrosion.class)
                        .set(v.get(0).floatValue(), v.get(1).intValue()));

        // Deletion-only effects: context-sensitive effects are never granted generically.
        register(entries, Blindness.class, true, Collections.emptyList(), null);
        register(entries, Charm.class, true, Collections.emptyList(), null);
        register(entries, Chill.class, true, Collections.emptyList(), null);
        register(entries, Cripple.class, true, Collections.emptyList(), null);
        register(entries, Daze.class, true, Collections.emptyList(), null);
        register(entries, Degrade.class, true, Collections.emptyList(), null);
        register(entries, Doom.class, true, Collections.emptyList(), null);
        register(entries, Drowsy.class, true, Collections.emptyList(), null);
        register(entries, Frost.class, true, Collections.emptyList(), null);
        register(entries, Hex.class, true, Collections.emptyList(), null);
        register(entries, MagicalSleep.class, true, Collections.emptyList(), null);
        register(entries, Ooze.class, true, Collections.emptyList(), null);
        register(entries, Paralysis.class, true, Collections.emptyList(), null);
        register(entries, Roots.class, true, Collections.emptyList(), null);
        register(entries, Sleep.class, true, Collections.emptyList(), null);
        register(entries, Slow.class, true, Collections.emptyList(), null);
        register(entries, Vertigo.class, true, Collections.emptyList(), null);
        register(entries, Weakness.class, true, Collections.emptyList(), null);

        register(entries, Combo.class, true, Collections.emptyList(), null);
        register(entries, Fury.class, true, Collections.emptyList(), null);
        register(entries, HoldFast.class, true, Collections.emptyList(), null);
        register(entries, Momentum.class, true, Collections.emptyList(), null);
        register(entries, PinCushion.class, true, Collections.emptyList(), null);
        register(entries, Preparation.class, true, Collections.emptyList(), null);
        register(entries, Shadows.class, true, Collections.emptyList(), null);
        register(entries, SnipersMark.class, true, Collections.emptyList(), null);
        register(entries, SoulMark.class, true, Collections.emptyList(), null);
        register(entries, Stamina.class, true, Collections.emptyList(), null);
        register(entries, TimeStasis.class, true, Collections.emptyList(), null);

        // Hunger, Regeneration, LockedFloor, CheatInvulnerability, trackers and WellFed
        // are intentionally excluded from this registry.
        ALL = Collections.unmodifiableList(entries);
    }

    private static ParamSpec intParam(String label, int value, int min) {
        return new ParamSpec(label, ParamType.INT, value, min);
    }

    private static ParamSpec floatParam(String label, float value, float min) {
        return new ParamSpec(label, ParamType.FLOAT, value, min);
    }

    private static List<ParamSpec> params(ParamSpec... specs) {
        return Arrays.asList(specs);
    }

    private static <T extends FlavourBuff> void addTimed(List<CheatBuffEntry> entries, Class<T> type) {
        register(entries, type, true, params(floatParam("Duration", 50, 1)),
                (hero, v) -> Buff.affect(hero, type, v.get(0).floatValue()));
    }

    private static void register(List<CheatBuffEntry> entries, Class<? extends Buff> type,
                                 boolean deletable, List<ParamSpec> params, AddAction addAction) {
        CheatBuffEntry entry = new CheatBuffEntry(type, deletable, params, addAction);
        BY_CLASS.put(type, entry);
        entries.add(entry);
    }

    public static List<CheatBuffEntry> all() { return ALL; }

    public static List<CheatBuffEntry> addable() {
        List<CheatBuffEntry> result = new ArrayList<>();
        for (CheatBuffEntry entry : ALL) if (entry.addAction != null) result.add(entry);
        return Collections.unmodifiableList(result);
    }

    public static CheatBuffEntry get(Class<? extends Buff> type) { return BY_CLASS.get(type); }

    public static boolean canAdd(Class<? extends Buff> type) {
        CheatBuffEntry entry = get(type);
        return entry != null && entry.addAction != null;
    }

    public static boolean canDelete(Buff buff) {
        if (buff == null || buff.target != Dungeon.hero) return false;
        CheatBuffEntry entry = get(buff.getClass());
        return entry != null && entry.deletable;
    }

    public boolean apply(Hero hero, List<Number> values) {
        if (hero == null || addAction == null || values == null || values.size() != params.size()) return false;
        addAction.apply(hero, values);
        BuffIndicator.refreshHero();
        return true;
    }

    public static boolean add(Class<? extends Buff> type) {
        CheatBuffEntry entry = get(type);
        if (entry == null || entry.addAction == null || Dungeon.hero == null) return false;
        List<Number> defaults = new ArrayList<>();
        for (ParamSpec spec : entry.params) defaults.add(spec.defaultValue);
        return entry.apply(Dungeon.hero, defaults);
    }

    public static boolean delete(Buff buff) {
        if (!canDelete(buff)) return false;
        buff.detach();
        BuffIndicator.refreshHero();
        return true;
    }
}
