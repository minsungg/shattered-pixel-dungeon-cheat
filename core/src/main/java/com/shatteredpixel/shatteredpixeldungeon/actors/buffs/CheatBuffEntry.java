/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Single allowlist for buffs exposed to the cheat UI.
 *
 * A null add action means that the buff may be removed but cannot be granted
 * through the current cheat UI. Buffs outside this list are never manipulated.
 */
public final class CheatBuffEntry {

	public interface AddAction {
		void apply(Hero hero);
	}

	private static final float DEFAULT_DURATION = 10f;

	private static final Map<Class<? extends Buff>, CheatBuffEntry> BY_CLASS = new HashMap<>();
	private static final List<CheatBuffEntry> ALL;

	public final Class<? extends Buff> buffClass;
	private final AddAction addAction;
	private final boolean deletable;

	private CheatBuffEntry(Class<? extends Buff> buffClass, boolean deletable, AddAction addAction) {
		this.buffClass = buffClass;
		this.deletable = deletable;
		this.addAction = addAction;
	}

	static {
		List<CheatBuffEntry> entries = new ArrayList<>();

		// Simple timed buffs with no additional state to initialize.
		addTimed(entries, Adrenaline.class);
		addTimed(entries, Bless.class);
		addTimed(entries, FrostImbue.class);
		addTimed(entries, Haste.class);
		addTimed(entries, Invisibility.class);
		addTimed(entries, Levitation.class);
		addTimed(entries, MagicalSight.class);
		addTimed(entries, MindVision.class);
		addTimed(entries, Recharging.class);
		addTimed(entries, Vulnerable.class);

		// Buffs requiring explicit initial state.
		register(entries, FireImbue.class, true, hero -> {
			FireImbue buff = Buff.affect(hero, FireImbue.class);
			buff.set(DEFAULT_DURATION);
		});
		register(entries, ToxicImbue.class, true, hero -> {
			ToxicImbue buff = Buff.affect(hero, ToxicImbue.class);
			buff.set(DEFAULT_DURATION);
		});
		register(entries, Barkskin.class, true, hero -> {
			Barkskin buff = Buff.affect(hero, Barkskin.class);
			buff.set(5, (int) DEFAULT_DURATION);
		});
		register(entries, Barrier.class, true, hero -> {
			Barrier buff = Buff.affect(hero, Barrier.class);
			buff.setShield(10);
		});
		register(entries, Burning.class, true, hero -> {
			Burning buff = Buff.affect(hero, Burning.class);
			buff.reignite(hero, DEFAULT_DURATION);
		});
		register(entries, Poison.class, true, hero -> {
			Poison buff = Buff.affect(hero, Poison.class);
			buff.set(DEFAULT_DURATION);
		});
		register(entries, Bleeding.class, true, hero -> {
			Bleeding buff = Buff.affect(hero, Bleeding.class);
			buff.set(5);
		});

		// Deletion-only effects. These are safe to detach from the Hero,
		// but need combat, item, or ability context to be initialized correctly.
		register(entries, Blindness.class, true, null);
		register(entries, Charm.class, true, null);
		register(entries, Chill.class, true, null);
		register(entries, Corrosion.class, true, null);
		register(entries, Cripple.class, true, null);
		register(entries, Daze.class, true, null);
		register(entries, Degrade.class, true, null);
		register(entries, Doom.class, true, null);
		register(entries, Drowsy.class, true, null);
		register(entries, Frost.class, true, null);
		register(entries, Hex.class, true, null);
		register(entries, MagicalSleep.class, true, null);
		register(entries, Ooze.class, true, null);
		register(entries, Paralysis.class, true, null);
		register(entries, Roots.class, true, null);
		register(entries, Sleep.class, true, null);
		register(entries, Slow.class, true, null);
		register(entries, Vertigo.class, true, null);
		register(entries, Weakness.class, true, null);

		// Other Hero effects with meaningful detach behavior or state.
		register(entries, ArcaneArmor.class, true, null);
		register(entries, ArtifactRecharge.class, true, null);
		register(entries, Awareness.class, true, null);
		register(entries, Combo.class, true, null);
		register(entries, Foresight.class, true, null);
		register(entries, Fury.class, true, null);
		register(entries, GreaterHaste.class, true, null);
		register(entries, Healing.class, true, null);
		register(entries, HeroDisguise.class, true, null);
		register(entries, HoldFast.class, true, null);
		register(entries, Light.class, true, null);
		register(entries, MagicImmune.class, true, null);
		register(entries, Momentum.class, true, null);
		register(entries, PhysicalEmpower.class, true, null);
		register(entries, PinCushion.class, true, null);
		register(entries, Preparation.class, true, null);
		register(entries, PrismaticGuard.class, true, null);
		register(entries, ScrollEmpower.class, true, null);
		register(entries, Shadows.class, true, null);
		register(entries, SnipersMark.class, true, null);
		register(entries, SoulMark.class, true, null);
		register(entries, Speed.class, true, null);
		register(entries, Stamina.class, true, null);
		register(entries, TimeStasis.class, true, null);
		register(entries, WandEmpower.class, true, null);
		register(entries, WellFed.class, true, null);

		ALL = Collections.unmodifiableList(entries);
	}

	private static <T extends FlavourBuff> void addTimed(List<CheatBuffEntry> entries, Class<T> type) {
		register(entries, type, true, hero -> Buff.affect(hero, type, DEFAULT_DURATION));
	}

	private static void register(List<CheatBuffEntry> entries,
			Class<? extends Buff> type, boolean deletable, AddAction addAction) {
		CheatBuffEntry entry = new CheatBuffEntry(type, deletable, addAction);
		BY_CLASS.put(type, entry);
		entries.add(entry);
	}

	public static List<CheatBuffEntry> all() {
		return ALL;
	}

	public static CheatBuffEntry get(Class<? extends Buff> type) {
		return BY_CLASS.get(type);
	}

	public static boolean canAdd(Class<? extends Buff> type) {
		CheatBuffEntry entry = get(type);
		return entry != null && entry.addAction != null;
	}

	public static boolean canDelete(Buff buff) {
		if (buff == null || buff.target != Dungeon.hero) {
			return false;
		}
		CheatBuffEntry entry = get(buff.getClass());
		return entry != null && entry.deletable;
	}

	public static boolean add(Class<? extends Buff> type) {
		CheatBuffEntry entry = get(type);
		if (entry == null || entry.addAction == null || Dungeon.hero == null) {
			return false;
		}
		entry.addAction.apply(Dungeon.hero);
		BuffIndicator.refreshHero();
		return true;
	}

	public static boolean delete(Buff buff) {
		if (!canDelete(buff)) {
			return false;
		}
		buff.detach();
		BuffIndicator.refreshHero();
		return true;
	}
}
