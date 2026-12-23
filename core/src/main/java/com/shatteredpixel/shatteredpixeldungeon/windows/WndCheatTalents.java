/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License
 * as published by the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingListPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.ColorBlock;

public class WndCheatTalents extends Window {

    private final int width;
    private static final int HEIGHT = 110;

    private final ScrollingListPane list = new ScrollingListPane();

    private static String tierRowText(int tier, Hero hero) {
        if (hero == null || !hero.isTalentTierUnlocked(tier)) {
            return Messages.get(WndCheats.class, "tier_locked", tier);
        }
        int bonus = hero.cheatTalentBonus(tier);
        return Messages.get(WndCheats.class, "tier_available", tier, hero.talentPointsAvailable(tier), bonus);
    }

    public WndCheatTalents() {
        super();
        width = CheatWindowLayout.width(160);

        Hero hero = Dungeon.hero;
        // Attach before populating: ScrollPane layout needs its Window camera.
        add(list);
        for (int tier = 1; tier <= Talent.MAX_TALENT_TIERS; tier++) {
            list.addItem(new TierItem(tier, hero));
        }

        RedButton reset = new RedButton(Messages.get(WndCheats.class, "reset_all")) {
            @Override
            protected void onClick() {
                if (Dungeon.hero != null) Dungeon.hero.resetCheatTalentBonuses();
                hide();
                GameScene.show(new WndCheatTalents());
            }
        };
        reset.setRect(4, HEIGHT - 22, width - 8, 18);
        boolean hasBonus = false;
        if (hero != null) {
            for (int tier = 1; tier <= Talent.MAX_TALENT_TIERS; tier++) {
                if (hero.cheatTalentBonus(tier) != 0) hasBonus = true;
            }
        }
        reset.active = hasBonus;
        add(reset);

        resize(width, HEIGHT);
        list.camera = camera;
        list.setRect(4, 4, width - 8, HEIGHT - 29);
    }

    private class TierItem extends ScrollingListPane.ListItem {
        private final int tier;
        private final boolean unlocked;
        private final ColorBlock background;

        TierItem(int tier, Hero hero) {
            super(null, tierRowText(tier, hero));
            this.tier = tier;
            unlocked = hero != null && hero.isTalentTierUnlocked(tier);
            background = new ColorBlock(1, 1, unlocked ? 0xFF9B2525 : 0xFF444444);
            background.alpha(0.95f);
            addToBack(background);
            label.hardlight(unlocked ? 0xFFFFFF : 0x999999);
        }



        @Override
        protected void layout() {
            super.layout();
            background.size(width, height - 1);
            background.x = x;
            background.y = y + 1;
        }

        @Override
        public boolean onClick(float x, float y) {
            if (!unlocked || !inside(x, y)) return false;
            WndCheatTalents.this.hide();
            GameScene.show(new WndCheatTalentInput(tier));
            return true;
        }
    }
}
