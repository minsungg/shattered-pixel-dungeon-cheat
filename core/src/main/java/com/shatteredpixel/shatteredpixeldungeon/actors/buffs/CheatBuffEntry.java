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

		// Buffs requiring explicit initial state.
		register(entries, AdrenalineSurge.class, true, hero -> {
			AdrenalineSurge buff = Buff.affect(hero, AdrenalineSurge.class);
			buff.reset(5, 1f);
		});
		register(entries, ArcaneArmor.class, true, hero -> {
			ArcaneArmor buff = Buff.affect(hero, ArcaneArmor.class);
			buff.set(5, 1);
		});
		register(entries, ArtifactRecharge.class, true, hero -> {
			ArtifactRecharge buff = Buff.affect(hero, ArtifactRecharge.class);
			buff.set(DEFAULT_DURATION);
		});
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
		register(entries, GreaterHaste.class, true, hero -> {
			GreaterHaste buff = Buff.affect(hero, GreaterHaste.class);
			buff.set(5);
		});
		register(entries, Healing.class, true, hero -> {
			Healing buff = Buff.affect(hero, Healing.class);
			buff.setHeal(20, 0f, 1);
		});
		register(entries, PhysicalEmpower.class, true, hero -> {
			PhysicalEmpower buff = Buff.affect(hero, PhysicalEmpower.class);
			buff.set(2, 5);
		});
		register(entries, Poison.class, true, hero -> {
			Poison buff = Buff.affect(hero, Poison.class);
			buff.set(DEFAULT_DURATION);
		});
		register(entries, PrismaticGuard.class, true, hero -> {
			PrismaticGuard buff = Buff.affect(hero, PrismaticGuard.class);
			buff.set(PrismaticGuard.maxHP(hero));
		});
		register(entries, ScrollEmpower.class, true, hero -> {
			ScrollEmpower buff = Buff.affect(hero, ScrollEmpower.class);
			buff.reset(3);
		});
		register(entries, WandEmpower.class, true, hero -> {
			WandEmpower buff = Buff.affect(hero, WandEmpower.class);
			buff.set(2, 3);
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

		// Effects with state or contextual behavior: removable, but not
		// granted by the generic cheat action.
		register(entries, Combo.class, true, null);
		register(entries, Fury.class, true, null);
		register(entries, HoldFast.class, true, null);
		register(entries, Momentum.class, true, null);
		register(entries, PinCushion.class, true, null);
		register(entries, Preparation.class, true, null);
		register(entries, Shadows.class, true, null);
		register(entries, SnipersMark.class, true, null);
		register(entries, SoulMark.class, true, null);
		register(entries, Stamina.class, true, null);
		register(entries, TimeStasis.class, true, null);

		// Intentionally absent: Hunger, Regeneration, LockedFloor,
		// CheatInvulnerability, trackers, and effects requiring unsafe or
		// unsupported initialization (including WellFed).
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