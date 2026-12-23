/*
 * Shattered Pixel Dungeon Cheat Mod
 */
package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Barrier;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bless;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Haste;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatArmorEntry;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatWeaponEntry;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.CellSelector;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndCheats;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

public final class CheatArmoredStatueFactory {

    public static final class Config {
        public Class<? extends Weapon> weaponClass;
        public int weaponLevel = 99;
        public int enchantMode = 1; // 0 none, 1 random
        public Class<? extends Armor> armorClass;
        public int armorLevel = 99;
        public int glyphMode = 1; // 0 none, 1 random
        public int hpMultiplier = 1;
        public Char.Alignment alignment = Char.Alignment.ENEMY;
        public boolean haste;
        public boolean bless;
        public boolean magicImmune;
        public boolean barrier;
    }

    private CheatArmoredStatueFactory() {}

    public static void choosePosition(final Config config) {
        if (!canSummon()) return;
        GameScene.selectCell(new CellSelector.Listener() {
            @Override public void onSelect(Integer cell) {
                if (cell == null) return;
                if (!validCell(cell)) {
                    GLog.w(Messages.get(WndCheats.class, "mob_invalid_tile"));
                    return;
                }
                summon(config, cell);
            }
            @Override public String prompt() {
                return Messages.get(WndCheats.class, "armored_statue_select_tile");
            }
        });
    }

    public static void summonRandom(Config config) {
        if (!canSummon()) return;
        java.util.ArrayList<Integer> cells = new java.util.ArrayList<>();
        for (int cell = 0; cell < Dungeon.level.length(); cell++) {
            if (validCell(cell)) cells.add(cell);
        }
        if (cells.isEmpty()) {
            GLog.w(Messages.get(WndCheats.class, "mob_no_available_tile"));
            return;
        }
        summon(config, cells.get(Random.Int(cells.size())));
    }

    private static boolean canSummon() {
        if (Dungeon.hero == null || Dungeon.level == null || !Dungeon.hero.isAlive()) {
            GLog.w(Messages.get(WndCheats.class, "mob_cannot_summon"));
            return false;
        }
        return true;
    }

    private static boolean validCell(int cell) {
        return Dungeon.level != null && cell >= 0 && cell < Dungeon.level.length()
                && Dungeon.level.passable[cell] && Actor.findChar(cell) == null;
    }

    private static void summon(Config config, int cell) {
        if (!canSummon() || !validCell(cell) || config == null) return;
        try {
            CheatArmoredStatue statue = new CheatArmoredStatue();
            // Build real equipment objects and assign them through the protected
            // fields exposed to this package; no reflection into private state.
            Weapon weapon = config.weaponClass == null
                    ? (Weapon) com.shatteredpixel.shatteredpixeldungeon.items.Generator.randomUsingDefaults(
                            com.shatteredpixel.shatteredpixeldungeon.items.Generator.Category.WEAPON)
                    : Reflection.newInstance(config.weaponClass);
            Armor armor = config.armorClass == null
                    ? com.shatteredpixel.shatteredpixeldungeon.items.Generator.randomArmor()
                    : Reflection.newInstance(config.armorClass);
            if (weapon == null || armor == null) throw new IllegalStateException("Equipment creation failed");

            weapon.level(clampLevel(config.weaponLevel));
            weapon.cursed = false;
            if (weapon instanceof com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon) {
                if (config.enchantMode == 1) weapon.enchant(Weapon.Enchantment.random());
                else weapon.enchant(null);
            }
            weapon.identify();

            armor.level(clampLevel(config.armorLevel));
            armor.cursed = false;
            if (config.glyphMode == 1) armor.inscribe(Armor.Glyph.random());
            else armor.inscribe(null);
            armor.identify();

            statue.weapon = weapon;
            statue.armor = armor;
            statue.levelGenStatue = false;

            int baseHT = statue.HT;
            long scaled = (long) baseHT * Math.max(1, config.hpMultiplier);
            statue.HT = (int) Math.min(Integer.MAX_VALUE, scaled);
            statue.HP = statue.HT;
            statue.alignment = config.alignment == null ? Char.Alignment.ENEMY : config.alignment;

            if (config.haste) Buff.prolong(statue, Haste.class, 999999f);
            if (config.bless) Buff.prolong(statue, Bless.class, 999999f);
            if (config.magicImmune) Buff.prolong(statue, MagicImmune.class, 999999f);
            if (config.barrier) Buff.affect(statue, Barrier.class).setShield(999999);

            statue.pos = cell;
            statue.state = statue.WANDERING;
            GameScene.add(statue);
            if (statue.sprite != null) statue.sprite.place(cell);
            Dungeon.observe();
            GLog.p(Messages.get(WndCheats.class, "armored_statue_summoned"));
        } catch (Exception e) {
            GLog.w(Messages.get(WndCheats.class, "armored_statue_summon_failed"));
        }
    }

    private static int clampLevel(int level) {
        return Math.max(0, Math.min(99, level));
    }
}
