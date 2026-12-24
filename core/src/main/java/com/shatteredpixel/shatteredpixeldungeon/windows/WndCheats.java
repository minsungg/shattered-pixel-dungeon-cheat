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

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.CheatInvulnerability;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatWeaponEntry;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatTeleporter;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.CheatRingBag;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.CheckBox;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.watabou.noosa.ui.Component;

public class WndCheats extends WndTabbed {

    private static final int WIDTH_P = 120;
    private static final int WIDTH_L = 180;
    private static final int HEIGHT = 170;

    public WndCheats() {
        super();

        int width = CheatWindowLayout.width(PixelScene.landscape() ? WIDTH_L : WIDTH_P);

        Component characterPanel = new Component();
        characterPanel.setSize(width, HEIGHT);

        CheckBox invincibility = new CheckBox(Messages.get(WndCheats.class, "invincible")) {
            @Override
            protected void onClick() {
                super.onClick();

                if (checked()) {
                    Buff.affect(Dungeon.hero, CheatInvulnerability.class);
                } else {
                    Buff.detach(Dungeon.hero, CheatInvulnerability.class);
                }

                checked(Dungeon.hero.buff(CheatInvulnerability.class) != null);
            }
        };
        invincibility.checked(Dungeon.hero.buff(CheatInvulnerability.class) != null);
        invincibility.setRect(4, 4, width - 8, 18);
        characterPanel.add(invincibility);

        RedButton giveBuff = new RedButton(Messages.get(WndCheats.class, "give_buff")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatBuffList());
            }
        };
        giveBuff.setRect(4, 26, width - 8, 16);
        characterPanel.add(giveBuff);

        RedButton editStats = new RedButton(Messages.get(WndCheats.class, "edit_stats")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatStats());
            }
        };
        editStats.setRect(4, 46, width - 8, 16);
        characterPanel.add(editStats);

        RedButton talentPoints = new RedButton(Messages.get(WndCheats.class, "talent_points")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatTalents());
            }
        };
        talentPoints.setRect(4, 66, width - 8, 16);
        characterPanel.add(talentPoints);

        super.add(characterPanel);

        Component itemsPanel = new Component();
        itemsPanel.setSize(width, HEIGHT);

        RedButton meleeWeapons = new RedButton(Messages.get(WndCheats.class, "melee_weapons")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatWeaponList(CheatWeaponEntry.Category.MELEE));
            }
        };
        meleeWeapons.setRect(4, 4, width - 8, 16);
        itemsPanel.add(meleeWeapons);

        RedButton missileWeapons = new RedButton(Messages.get(WndCheats.class, "missile_weapons")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatWeaponList(CheatWeaponEntry.Category.MISSILE));
            }
        };
        missileWeapons.setRect(4, 24, width - 8, 16);
        itemsPanel.add(missileWeapons);

        RedButton armor = new RedButton(Messages.get(WndCheats.class, "armor")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatArmorList());
            }
        };
        armor.setRect(4, 44, width - 8, 16);
        itemsPanel.add(armor);

        RedButton rings = new RedButton(Messages.get(WndCheats.class, "rings")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatRingList());
            }
        };
        rings.setRect(4, 64, width - 8, 16);
        itemsPanel.add(rings);

        RedButton wands = new RedButton(Messages.get(WndCheats.class, "wands")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatWandList());
            }
        };
        wands.setRect(4, 84, width - 8, 16);
        itemsPanel.add(wands);

        RedButton artifacts = new RedButton(Messages.get(WndCheats.class, "artifacts")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatArtifactList());
            }
        };
        artifacts.setRect(4, 104, width - 8, 16);
        itemsPanel.add(artifacts);

        RedButton consumables = new RedButton(Messages.get(WndCheats.class, "consumables")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatConsumableCategories());
            }
        };
        consumables.setRect(4, 124, width - 8, 16);
        itemsPanel.add(consumables);

        RedButton specialItems = new RedButton(Messages.get(WndCheats.class, "special_items")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatSpecialCategories());
            }
        };
        specialItems.setRect(4, 144, width - 8, 16);
        itemsPanel.add(specialItems);

        super.add(itemsPanel);

        Component sandboxPanel = new Component();
        sandboxPanel.setSize(width, HEIGHT);

        RedButton giveTeleportItem = new RedButton(Messages.get(WndCheats.class, "give_teleport_item")) {
            @Override
            protected void onClick() {
                if (Dungeon.hero.belongings.getItem(CheatTeleporter.class) != null) {
                    GLog.i(Messages.get(CheatTeleporter.class, "already_have"));
                    return;
                }

                CheatTeleporter item = new CheatTeleporter();
                if (!item.collect()) {
                    Dungeon.level.drop(item, Dungeon.hero.pos).sprite.drop();
                }
                GLog.p(Messages.get(CheatTeleporter.class, "given"));
            }
        };
        giveTeleportItem.setRect(4, 4, width - 8, 16);
        sandboxPanel.add(giveTeleportItem);

        RedButton giveTimeFreezeItem = new RedButton(Messages.get(WndCheats.class, "give_time_freeze_item")) {
            @Override
            protected void onClick() {
                if (Dungeon.hero.belongings.getItem(CheatHourglass.class) != null) {
                    GLog.i(Messages.get(WndCheats.class, "time_freeze_item_already_have"));
                    return;
                }

                CheatHourglass item = new CheatHourglass();
                if (!item.collect()) {
                    Dungeon.level.drop(item, Dungeon.hero.pos).sprite.drop();
                }
                GLog.p(Messages.get(WndCheats.class, "time_freeze_item_given"));
            }
        };
        giveTimeFreezeItem.setRect(4, 24, width - 8, 16);
        sandboxPanel.add(giveTimeFreezeItem);

        RedButton giveRingBag = new RedButton(Messages.get(WndCheats.class, "give_ring_bag")) {
            @Override
            protected void onClick() {
                if (Dungeon.hero.belongings.getItem(CheatRingBag.class) != null) {
                    GLog.i(Messages.get(WndCheats.class, "ring_bag_already_have"));
                    return;
                }
                CheatRingBag bag = new CheatRingBag();
                if (!bag.collect()) {
                    Dungeon.level.drop(bag, Dungeon.hero.pos).sprite.drop();
                }
                GLog.p(Messages.get(WndCheats.class, "ring_bag_given"));
            }
        };
        giveRingBag.setRect(4, 144, width - 8, 16);
        sandboxPanel.add(giveRingBag);

        RedButton summonMob = new RedButton(Messages.get(WndCheats.class, "summon_mob")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatMobList(false, new Runnable() {
                    @Override public void run() { WndCheats.this.hide(); }
                }));
            }
        };
        summonMob.setRect(4, 44, width - 8, 16);
        sandboxPanel.add(summonMob);

        RedButton summonMobRandom = new RedButton(Messages.get(WndCheats.class, "summon_mob_random")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatMobList(true));
            }
        };
        summonMobRandom.setRect(4, 64, width - 8, 16);
        sandboxPanel.add(summonMobRandom);


        RedButton armoredStatue = new RedButton(Messages.get(WndCheats.class, "armored_statue")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatArmoredStatueOptions(new Runnable() {
                    @Override public void run() { WndCheats.this.hide(); }
                }));
            }
        };
        armoredStatue.setRect(4, 84, width - 8, 16);
        sandboxPanel.add(armoredStatue);

        RedButton summonCorruptedMobs = new RedButton(Messages.get(WndCheats.class, "summon_corrupted_mobs")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatCorruptedMobCount(new Runnable() {
                    @Override public void run() { WndCheats.this.hide(); }
                }));
            }
        };
        summonCorruptedMobs.setRect(4, 104, width - 8, 16);
        sandboxPanel.add(summonCorruptedMobs);

        RedButton summonYogFists = new RedButton(Messages.get(WndCheats.class, "summon_yog_fists")) {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatYogFistList(new Runnable() {
                    @Override public void run() { WndCheats.this.hide(); }
                }));
            }
        };
        summonYogFists.setRect(4, 124, width - 8, 16);
        sandboxPanel.add(summonYogFists);

        super.add(sandboxPanel);

        add(new LabeledTab(Messages.get(WndCheats.class, "hero")) {
            @Override
            protected void select(boolean value) {
                super.select(value);
                characterPanel.visible = characterPanel.active = value;
            }
        });

        add(new LabeledTab(Messages.get(WndCheats.class, "items")) {
            @Override
            protected void select(boolean value) {
                super.select(value);
                itemsPanel.visible = itemsPanel.active = value;
            }
        });

        add(new LabeledTab(Messages.get(WndCheats.class, "misc")) {
            @Override
            protected void select(boolean value) {
                super.select(value);
                sandboxPanel.visible = sandboxPanel.active = value;
            }
        });

        resize(width, HEIGHT);
        layoutTabs();
        select(0);
    }
}
