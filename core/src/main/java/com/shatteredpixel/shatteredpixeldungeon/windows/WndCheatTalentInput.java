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

import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.TextInput;
import com.watabou.input.PointerEvent;

public class WndCheatTalentInput extends Window {

    private final int width;
    private final int tier;
    private TextInput input;
    private RenderedTextBlock error;

    public WndCheatTalentInput(int tier) {
        super();
        width = CheatWindowLayout.width(150);
        this.tier = tier;

        Hero hero = Dungeon.hero;
        if (hero == null || !hero.isTalentTierUnlocked(tier)) {
            hide();
            return;
        }

        RenderedTextBlock title = PixelScene.renderTextBlock(Messages.get(WndCheats.class, "tier_talent_points", tier), 9);
        title.hardlight(TITLE_COLOR);
        title.setPos(4, 4);
        add(title);

        RenderedTextBlock current = PixelScene.renderTextBlock(
                Messages.get(WndCheats.class, "talent_points_available", hero.talentPointsAvailable(tier), hero.cheatTalentBonus(tier)), 7);
        current.setPos(4, title.bottom() + 5);
        add(current);

        RenderedTextBlock hint = PixelScene.renderTextBlock(Messages.get(WndCheats.class, "bonus_points_hint"), 7);
        hint.setPos(4, current.bottom() + 4);
        add(hint);

        input = new TextInput(Chrome.get(Chrome.Type.TOAST_WHITE), false,
                (int) PixelScene.uiCamera.zoom * 9);
        input.setMaxLength(2);
        input.setText(Integer.toString(hero.cheatTalentBonus(tier)));
        // Add first, then lay out after the Window has its final camera size.
        add(input);
        input.setRect(4, hint.bottom() + 5, width - 8, 18);

        error = PixelScene.renderTextBlock(6);
        error.hardlight(0xFFFF4444);
        error.maxWidth(width - 8);
        error.setPos(4, input.bottom() + 3);
        add(error);

        float y = input.bottom() + 17;
        RedButton apply = new RedButton(Messages.get(WndCheats.class, "apply")) {
            @Override
            protected void onClick() {
                applyValue();
            }
        };
        apply.setRect(4, y, (width - 12) / 2, 18);
        add(apply);

        RedButton reset = new RedButton(Messages.get(WndCheats.class, "reset")) {
            @Override
            protected void onClick() {
                if (Dungeon.hero != null) Dungeon.hero.cheatTalentBonus(tier, 0);
                hide();
                GameScene.show(new WndCheatTalents());
            }
        };
        reset.setRect(8 + (width - 12) / 2, y, (width - 12) / 2, 18);
        add(reset);

        resize(width, (int) (y + 22));

        // Match WndTextInput: refresh Stage coordinates after Window resize,
        // then prevent the opening pointer press from clearing keyboard focus.
        input.setRect(4, hint.bottom() + 5, width - 8, 18);
        PointerEvent.clearKeyboardThisPress = false;
    }

    private void applyValue() {
        Hero hero = Dungeon.hero;
        if (hero == null || !hero.isTalentTierUnlocked(tier)) return;

        String value = input.getText().trim();
        if (!value.matches("\\d{1,2}")) {
            error.text(Messages.get(WndCheats.class, "talent_points_invalid"));
            return;
        }

        try {
            int bonus = Integer.parseInt(value);
            if (bonus < 0 || bonus > 99) {
                error.text(Messages.get(WndCheats.class, "talent_points_range"));
                return;
            }
            hero.cheatTalentBonus(tier, bonus);
        } catch (NumberFormatException e) {
            error.text(Messages.get(WndCheats.class, "talent_points_invalid"));
            return;
        }

        hide();
        GameScene.show(new WndCheatTalents());
    }
}
