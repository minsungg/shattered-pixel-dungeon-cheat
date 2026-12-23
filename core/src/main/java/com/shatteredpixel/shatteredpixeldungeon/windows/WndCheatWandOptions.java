/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatWandEntry;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatWandFactory;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.CheckBox;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.input.PointerEvent;
import com.watabou.noosa.TextInput;
import com.watabou.utils.Reflection;

public class WndCheatWandOptions extends Window {

    private final int width;
    private static final int MIN_LEVEL = -2;
    private static final int MAX_LEVEL = 1000;

    private final CheatWandEntry entry;
    private final TextInput input;
    private final RenderedTextBlock parameterLabel;
    private final RenderedTextBlock error;
    private final CheckBox identified;
    private final CheckBox cursed;
    private String levelText = "0";
    private String chargesText = "2";
    private boolean editingCharges;

    public WndCheatWandOptions(CheatWandEntry entry) {
        super();
        width = CheatWindowLayout.width(160);
        this.entry = entry;

        RenderedTextBlock title = PixelScene.renderTextBlock(
                Messages.get(entry.wandClass, "name"), 9);
        title.hardlight(TITLE_COLOR);
        title.maxWidth(width - 8);
        title.setPos(4, 4);
        add(title);

        parameterLabel = PixelScene.renderTextBlock(7);
        parameterLabel.maxWidth(width - 8);
        parameterLabel.setPos(4, title.bottom() + 8);
        add(parameterLabel);

        input = new TextInput(Chrome.get(Chrome.Type.TOAST_WHITE), false,
                (int) PixelScene.uiCamera.zoom * 9);
        input.setMaxLength(8);
        input.setText(levelText);
        add(input);
        input.setRect(4, parameterLabel.bottom() + 8, width - 8, 18);

        float y = input.bottom() + 4;

        RedButton levelButton = new RedButton(Messages.get(WndCheats.class, "level")) {
            @Override protected void onClick() { switchParameter(false); }
        };
        levelButton.setRect(4, y, (width - 12) / 2, 18);
        add(levelButton);

        RedButton chargesButton = new RedButton(Messages.get(WndCheats.class, "charges")) {
            @Override protected void onClick() { switchParameter(true); }
        };
        chargesButton.setRect(8 + (width - 12) / 2, y, (width - 12) / 2, 18);
        add(chargesButton);
        y += 22;

        identified = new CheckBox(Messages.get(WndCheats.class, "identified"));
        identified.checked(true);
        identified.setRect(4, y, width - 8, 18);
        add(identified);
        y += 22;

        cursed = new CheckBox(Messages.get(WndCheats.class, "cursed"));
        cursed.checked(false);
        cursed.setRect(4, y, width - 8, 18);
        add(cursed);
        y += 22;

        error = PixelScene.renderTextBlock(6);
        error.hardlight(0xFFFF4444);
        error.maxWidth(width - 8);
        error.setPos(4, y);
        add(error);
        y += 13;

        RedButton give = new RedButton(Messages.get(WndCheats.class, "give")) {
            @Override protected void onClick() { giveWand(); }
        };
        give.setRect(4, y, (width - 12) / 2, 18);
        add(give);

        RedButton cancel = new RedButton(Messages.get(WndCheats.class, "cancel")) {
            @Override protected void onClick() { hide(); }
        };
        cancel.setRect(8 + (width - 12) / 2, y, (width - 12) / 2, 18);
        add(cancel);

        resize(width, (int) (y + 22));
        input.setRect(4, parameterLabel.bottom() + 8, width - 8, 18);
        PointerEvent.clearKeyboardThisPress = false;
        updateParameter();
    }

    private void switchParameter(boolean charges) {
        if (editingCharges == charges) return;
        if (editingCharges) chargesText = input.getText();
        else levelText = input.getText();
        editingCharges = charges;
        updateParameter();
    }

    private void updateParameter() {
        if (editingCharges) {
            parameterLabel.text(Messages.get(WndCheats.class, "charges_max"));
            input.setText(chargesText);
        } else {
            parameterLabel.text(Messages.get(WndCheats.class, "level_range", MIN_LEVEL, MAX_LEVEL));
            input.setText(levelText);
        }
    }

    private void giveWand() {
        if (Dungeon.hero == null || Dungeon.level == null) {
            error.text(Messages.get(WndCheats.class, "no_active_hero"));
            return;
        }

        if (editingCharges) chargesText = input.getText();
        else levelText = input.getText();

        final int level;
        final int charges;
        try {
            if (!levelText.trim().matches("[+-]?\\d+")) {
                error.text(Messages.get(WndCheats.class, "level_integer"));
                return;
            }
            long parsedLevel = Long.parseLong(levelText.trim());
            if (parsedLevel < MIN_LEVEL || parsedLevel > MAX_LEVEL) {
                error.text(Messages.get(WndCheats.class, "level_range_error", MIN_LEVEL, MAX_LEVEL));
                return;
            }
            level = (int) parsedLevel;

            if (!chargesText.trim().matches("[+-]?\\d+")) {
                error.text(Messages.get(WndCheats.class, "charges_integer"));
                return;
            }
            long parsedCharges = Long.parseLong(chargesText.trim());
            int initialCharges = Reflection.newInstance(entry.wandClass).initialCharges();
            int maxCharges = Math.min(initialCharges + level, 10);
            if (parsedCharges < 0 || parsedCharges > maxCharges) {
                error.text(Messages.get(WndCheats.class, "charges_range_error", 0, Math.max(0, maxCharges)));
                return;
            }
            charges = (int) parsedCharges;
        } catch (NumberFormatException e) {
            error.text(Messages.get(WndCheats.class, "invalid_number"));
            return;
        }

        if (!CheatWandFactory.give(entry, level, charges,
                identified.checked(), cursed.checked())) {
            error.text(Messages.get(WndCheats.class, "create_wand_failed"));
            return;
        }

        hide();
    }
}
