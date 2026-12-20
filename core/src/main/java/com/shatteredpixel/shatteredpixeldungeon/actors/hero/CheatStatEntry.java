/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package com.shatteredpixel.shatteredpixeldungeon.actors.hero;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public final class CheatStatEntry {

    public final String id;
    public final String group;
    public final String label;
    public final boolean integer;
    public final float min;
    public final float max;
    private final Function<Hero, Float> getter;
    private final BiConsumer<Hero, Float> setter;
    private final boolean cumulative;

    private static final List<CheatStatEntry> ALL;

    static {
        List<CheatStatEntry> entries = new ArrayList<>();
        entries.add(new CheatStatEntry("hp", "Survival", "HP", true, 1, 99999,
                h -> (float) h.HP, (h, v) -> h.HP = Math.max(1, Math.min(h.HT, Math.round(v))), false));
        entries.add(new CheatStatEntry("max_hp", "Survival", "Max HP", true, 1, 99999,
                h -> (float) h.HT, (h, v) -> {
                    h.HTBoost += Math.round(v) - h.HT;
                    h.updateHT(false);
                    h.HP = Math.min(h.HP, h.HT);
                }, true));
        entries.add(new CheatStatEntry("level", "Growth", "Level", true, 1, Hero.MAX_LEVEL,
                h -> (float) h.lvl, (h, v) -> {
                    h.lvl = Math.max(1, Math.min(Hero.MAX_LEVEL, Math.round(v)));
                    h.updateHT(false);
                    h.HP = Math.min(h.HP, h.HT);
                }, false));
        entries.add(new CheatStatEntry("exp", "Growth", "EXP", true, 0, 999999,
                h -> (float) h.exp, (h, v) -> h.exp = Math.max(0, Math.round(v)), false));
        entries.add(new CheatStatEntry("str", "Combat", "STR", true, 1, 999,
                h -> (float) h.STR, (h, v) -> h.STR = Math.max(1, Math.min(999, Math.round(v))), true));
        entries.add(new CheatStatEntry("attack_skill", "Combat", "Attack Skill", true, 0, 999,
                h -> (float) h.cheatAttackSkill(), (h, v) -> h.cheatAttackSkill(Math.max(0, Math.min(999, Math.round(v)))), true));
        entries.add(new CheatStatEntry("defense_skill", "Combat", "Defense Skill", true, 0, 999,
                h -> (float) h.cheatDefenseSkill(), (h, v) -> h.cheatDefenseSkill(Math.max(0, Math.min(999, Math.round(v)))), true));
        entries.add(new CheatStatEntry("base_speed", "Exploration", "Base Speed", false, 0.1f, 20f,
                Hero::baseSpeed, (h, v) -> h.baseSpeed(Math.max(0.1f, Math.min(20f, v))), false));
        entries.add(new CheatStatEntry("view_distance", "Exploration", "View Distance", true, 1, 32,
                h -> (float) h.viewDistance, (h, v) -> {
                    h.viewDistance = Math.max(1, Math.min(32, Math.round(v)));
                    if (Dungeon.hero == h && Dungeon.level != null) Dungeon.observe();
                }, false));
        entries.add(new CheatStatEntry("awareness", "Exploration", "Awareness", false, 0, 1,
                h -> h.awareness, (h, v) -> h.awareness = Math.max(0f, Math.min(1f, v)), false));
        ALL = Collections.unmodifiableList(entries);
    }

    private CheatStatEntry(String id, String group, String label, boolean integer, float min, float max,
                           Function<Hero, Float> getter, BiConsumer<Hero, Float> setter, boolean cumulative) {
        this.id = id;
        this.group = group;
        this.label = label;
        this.integer = integer;
        this.min = min;
        this.max = max;
        this.getter = getter;
        this.setter = setter;
        this.cumulative = cumulative;
    }

    public static List<CheatStatEntry> all() {
        return ALL;
    }

    public float value(Hero hero) {
        return getter.apply(hero);
    }

    public void restoreValue(Hero hero, float value) {
        if (id.equals("base_speed") || id.equals("view_distance") || id.equals("awareness")) {
            setter.accept(hero, value);
        }
    }

    public boolean changed(Hero hero) {
        return hero.hasCheatStatOriginal(id);
    }

    public float maxValue(Hero hero) {
        if (id.equals("hp")) return hero.HT;
        if (id.equals("exp")) return Math.max(0, hero.maxExp() - 1);
        return max;
    }

    public void apply(Hero hero, float value) {
        float current = this.value(hero);
        if (!changed(hero)) hero.setCheatStatOriginal(id, current);
        if (id.equals("max_hp")) {
            int oldBoost = hero.HTBoost;
            setter.accept(hero, value);
            hero.addCheatStatDelta(id, hero.HTBoost - oldBoost);
        } else {
            if (cumulative) hero.addCheatStatDelta(id, value - current);
            setter.accept(hero, value);
        }
    }

    public void reset(Hero hero) {
        if (!changed(hero)) return;
        if (id.equals("max_hp")) {
            hero.HTBoost -= Math.round(hero.cheatStatDelta(id));
            hero.updateHT(false);
            hero.HP = Math.min(hero.HP, hero.HT);
        } else if (cumulative) {
            setter.accept(hero, value(hero) - hero.cheatStatDelta(id));
        } else {
            setter.accept(hero, hero.cheatStatOriginal(id));
        }
        hero.clearCheatStat(id);
    }

    public String displayValue(Hero hero) {
        float value = value(hero);
        return integer ? Integer.toString(Math.round(value)) : String.format(java.util.Locale.US, "%.2f", value);
    }
}
