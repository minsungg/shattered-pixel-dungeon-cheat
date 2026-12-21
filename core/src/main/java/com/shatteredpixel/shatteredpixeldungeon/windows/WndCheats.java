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

        int width = PixelScene.landscape() ? WIDTH_L : WIDTH_P;

        Component characterPanel = new Component();
        characterPanel.setSize(width, HEIGHT);

        CheckBox invincibility = new CheckBox("Invincible") {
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

        RedButton giveBuff = new RedButton("Give Buff") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatBuffList());
            }
        };
        giveBuff.setRect(4, 26, width - 8, 18);
        characterPanel.add(giveBuff);

        RedButton editStats = new RedButton("Edit Stats") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatStats());
            }
        };
        editStats.setRect(4, 48, width - 8, 18);
        characterPanel.add(editStats);

        RedButton talentPoints = new RedButton("Talent Points") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatTalents());
            }
        };
        talentPoints.setRect(4, 70, width - 8, 18);
        characterPanel.add(talentPoints);

        super.add(characterPanel);

        Component itemsPanel = new Component();
        itemsPanel.setSize(width, HEIGHT);

        RedButton meleeWeapons = new RedButton("Melee Weapons") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatWeaponList(CheatWeaponEntry.Category.MELEE));
            }
        };
        meleeWeapons.setRect(4, 4, width - 8, 16);
        itemsPanel.add(meleeWeapons);

        RedButton missileWeapons = new RedButton("Missile Weapons") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatWeaponList(CheatWeaponEntry.Category.MISSILE));
            }
        };
        missileWeapons.setRect(4, 22, width - 8, 16);
        itemsPanel.add(missileWeapons);

        RedButton armor = new RedButton("Armor") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatArmorList());
            }
        };
        armor.setRect(4, 40, width - 8, 16);
        itemsPanel.add(armor);

        RedButton rings = new RedButton("Rings") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatRingList());
            }
        };
        rings.setRect(4, 58, width - 8, 16);
        itemsPanel.add(rings);

        RedButton wands = new RedButton("Wands") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatWandList());
            }
        };
        wands.setRect(4, 76, width - 8, 16);
        itemsPanel.add(wands);

        RedButton artifacts = new RedButton("Artifacts") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatArtifactList());
            }
        };
        artifacts.setRect(4, 94, width - 8, 16);
        itemsPanel.add(artifacts);

        RedButton consumables = new RedButton("Consumables") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatConsumableCategories());
            }
        };
        consumables.setRect(4, 112, width - 8, 16);
        itemsPanel.add(consumables);

        RedButton specialItems = new RedButton("Special Items") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatSpecialCategories());
            }
        };
        specialItems.setRect(4, 130, width - 8, 16);
        itemsPanel.add(specialItems);

        super.add(itemsPanel);

        Component sandboxPanel = new Component();
        sandboxPanel.setSize(width, HEIGHT);

        RedButton giveTeleportItem = new RedButton("Give Teleport Item") {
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

        RedButton summonMob = new RedButton("Summon Mob") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatMobList(false));
            }
        };
        summonMob.setRect(4, 22, width - 8, 16);
        sandboxPanel.add(summonMob);

        RedButton summonMobRandom = new RedButton("Summon Mob (Random)") {
            @Override
            protected void onClick() {
                GameScene.show(new WndCheatMobList(true));
            }
        };
        summonMobRandom.setRect(4, 40, width - 8, 16);
        sandboxPanel.add(summonMobRandom);

        super.add(sandboxPanel);

        add(new LabeledTab("Hero") {
            @Override
            protected void select(boolean value) {
                super.select(value);
                characterPanel.visible = characterPanel.active = value;
            }
        });

        add(new LabeledTab("Items") {
            @Override
            protected void select(boolean value) {
                super.select(value);
                itemsPanel.visible = itemsPanel.active = value;
            }
        });

        add(new LabeledTab("MISC") {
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
