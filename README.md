# Shattered Pixel Dungeon Cheat Mod

A personal single-player cheat mod based on Shattered Pixel Dungeon. Use the in-game cheat panel to customize your character, grant items, and access sandbox features.

## Features

Click the star icon in the upper-left corner of the game screen to open the cheat panel. The panel contains three tabs: **Hero**, **Items**, and **MISC**.

### 1. Hero

- **Talent Points**
  - Set bonus talent points for each tier.
  - Locked tiers cannot be modified.
  - Supports resetting individual tiers or all tiers.
- **Invincibility Toggle**
  - Enable or disable the hero's invincibility.
- **Add and Remove Buffs**
  - Apply effects by selecting them from the registered buff/debuff list.
  - Removable active effects can be removed from their buff information window.
  - Some effects require additional parameters.
- **Edit Stats**
  - Modify HP, Max HP, Level, EXP, Strength, Attack Skill, Defense Skill, Base Speed, View Distance, and Awareness.
  - Input values are validated against each stat's allowed range and format.
  - Supports resetting changes. For progression-related stats, reset reverses the cheat-applied changes while preserving subsequent normal progression.

### 2. Items

Select a category and an item, configure the available options, and grant a new item. Existing items in the inventory cannot be modified directly.

- **Weapons**: Melee weapons and missile weapons
- **Armor**
- **Rings**
- **Wands**
- **Artifacts**
- **Consumables**: Potions, scrolls, runestones, food, and spells
- **Special Items**: Bombs, seeds, trinkets, bags, keys, quest items, remains, journal items, and miscellaneous items

Depending on the item type, the following options may be available:

- Identification status
- Quantity
- Upgrade level
- Curse status
- Weapon enchantments or armor glyphs
- Weapon or armor augments
- Wand charges

Numeric inputs, such as upgrade levels and quantities, are validated. Artifacts and other items with special progression or charge mechanics use item-specific grant options. Duplicate grants are prevented for certain unique items.

### 3. MISC

The **MISC** tab contains utility items and special summons that go beyond ordinary character and item editing.

- **Teleport Item**
  - Grants a dedicated, unlimited-use teleport item.
  - Select a destination tile to teleport to; invalid or occupied tiles are rejected.
- **Time Freeze**
  - Grants a toggleable cheat hourglass.
  - While active, the hero can continue taking actions while dungeon time is stopped and other mobs and their animations are frozen.
  - The effect remains active until toggled off.
- **Infinite Ring Bag**
  - Grants a dedicated ring sub-bag with its own inventory space.
  - Rings must be stored or removed manually; they are not automatically picked up into the bag.
  - Rings stored inside the bag remain active, so multiple rings of the same type stack their effects.
  - Supports normal ring operations such as upgrades, curse removal, identification, and transmutation, with synchronization to prevent stale ring effects.
- **Summon Mob**
  - Choose a mob from the eligible list, then select a tile where it will spawn.
- **Summon Mob (Random Tile)**
  - Choose a mob and let the mod select a valid, unoccupied tile on the current floor.
- **Summon Corrupted Allies**
  - Summons 1–10 randomly selected eligible mobs as allies around the hero.
  - The summoned mobs receive the cheat corruption effect and join the hero's side.
- **Custom Armored Statue**
  - Creates a statue with configurable melee weapon and armor.
  - Set weapon and armor upgrade levels independently (0–99), and choose random or no enchantment/glyph.
  - Configure its HP multiplier (1×, 5×, 10×, 50×, or 100×), enemy or ally alignment, and optional Haste, Bless, and Magic Immunity.
  - Choose a specific spawn tile or use a random valid tile. For example, this can create a heavily upgraded statue equipped with a +99 weapon and +99 plate armor.
- **Summon Yog-Dzewa's Fists**
  - Summon all six fist types as allies, or choose an individual type.
  - Allied fists follow and fight alongside the hero, with their boss-specific attack patterns and boss-fight behavior adjusted for normal gameplay.

The ordinary mob summon list excludes bosses, boss-related entities, NPCs, and abstract or otherwise unsuitable classes. Mobs that require special initialization, such as statues and mimics, are created with dedicated handling.

## Building

Use the Gradle Wrapper.

Windows:

```bat
gradlew.bat desktop:debug
```

Android debug APK:

```bat
gradlew.bat android:assembleDebug
```

Android release APK:

```bat
gradlew.bat android:assembleRelease
```

## Notes

- This is a personal single-player cheat mod.
- Cheat features are activated manually by the player through the in-game panel.
- Retain the original Shattered Pixel Dungeon license and copyright notices. The original project is licensed under GPL-3.0.
