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

### 3. Sandbox (MISC)

- **Grant Teleport Item**
  - Grants a dedicated teleport item.
  - Use the item and select a destination tile to teleport there.
  - The item has unlimited uses and only allows valid, unoccupied tiles.
- **Summon Mob**
  - Select a mob from the list, then choose a tile on the map where it will spawn.
- **Summon Mob (Random)**
  - Select a mob to spawn it at a random passable, unoccupied tile on the current floor.

Bosses and boss-related entities, NPCs, and abstract or otherwise unsuitable classes are excluded from the summon list. Mobs that require special initialization, such as statues and mimics, are created using dedicated handling.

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

## Notes

- This is a personal single-player cheat mod.
- Cheat features are activated manually by the player through the in-game panel.
- Retain the original Shattered Pixel Dungeon license and copyright notices. The original project is licensed under GPL-3.0.
