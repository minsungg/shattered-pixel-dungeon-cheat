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

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Explicit allowlist for buffs that may be manipulated by the cheat UI.
 *
 * Adding and removing are separate permissions: a buff can be removable
 * without being safe to construct with its default state.
 */
public final class CheatBuffRegistry {

	private static final class Entry {
		final boolean canAdd;
		final boolean canDelete;

		Entry(boolean canAdd, boolean canDelete) {
			this.canAdd = canAdd;
			this.canDelete = canDelete;
		}
	}

	private static final Map<Class<? extends Buff>, Entry> ENTRIES;

	static {
		Map<Class<? extends Buff>, Entry> entries = new HashMap<>();

		// Ordinary status effects: safe to remove; creation can be enabled
		// independently once the UI supplies an appropriate duration/config.
		register(entries, true, true,
				Adrenaline.class,
				Bless.class,
				Barkskin.class,
				Barrier.class,
				FireImbue.class,
				FrostImbue.class,
				Haste.class,
				Invisibility.class,
				Levitation.class,
				MagicalSight.class,
				MindVision.class,
				Recharging.class,
				Regeneration.class,
				ToxicImbue.class,
				Vulnerable.class
		);

		// Deletion-only entries. These effects need runtime state or more
		// specialized setup before they can be safely created by the cheat UI.
		register(entries, false, true,
				AdrenalineSurge.class,
				Amok.class,
				Blindness.class,
				Bleeding.class,
				Burning.class,
				Chill.class,
				Charm.class,
				Cripple.class,
				Daze.class,
				Degrade.class,
				Doom.class,
				Dread.class,
				Drowsy.class,
				Frost.class,
				Hex.class,
				MagicalSleep.class,
				Ooze.class,
				Paralysis.class,
				Poison.class,
				Roots.class,
				Sleep.class,
				Slow.class,
				Terror.class,
				Vertigo.class,
				Weakness.class
		);

		// These effects have meaningful internal state or gameplay side effects.
		// They are removable, but are not offered for default-instance creation.
		register(entries, false, true,
				Berserk.class,
				Combo.class,
				LifeLink.class,
				Momentum.class,
				MonkEnergy.class,
				PinCushion.class,
				Preparation.class,
				ShieldBuff.class,
				SnipersMark.class,
				SoulMark.class,
				Stamina.class,
				WellFed.class
		);

		// Hunger and every Invulnerability variant are intentionally absent.
		// Internal trackers, challenge/state buffs, and non-player-only buffs
		// are also deny-by-default.

		ENTRIES = Collections.unmodifiableMap(entries);
	}

	private CheatBuffRegistry() {
	}

	@SafeVarargs
	private static void register(Map<Class<? extends Buff>, Entry> entries,
			boolean canAdd, boolean canDelete, Class<? extends Buff>... classes) {
		for (Class<? extends Buff> buffClass : classes) {
			entries.put(buffClass, new Entry(canAdd, canDelete));
		}
	}

	public static boolean canAdd(Class<? extends Buff> buffClass) {
		Entry entry = ENTRIES.get(buffClass);
		return entry != null && entry.canAdd;
	}

	public static boolean canDelete(Buff buff) {
		if (buff == null) {
			return false;
		}
		Entry entry = ENTRIES.get(buff.getClass());
		return entry != null && entry.canDelete;
	}

	public static boolean isRegistered(Class<? extends Buff> buffClass) {
		return ENTRIES.containsKey(buffClass);
	}
}
