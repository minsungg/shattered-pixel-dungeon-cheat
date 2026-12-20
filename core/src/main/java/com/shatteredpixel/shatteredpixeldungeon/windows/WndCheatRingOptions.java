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
import com.shatteredpixel.shatteredpixeldungeon.items.CheatRingEntry;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatRingFactory;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.CheckBox;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.input.PointerEvent;
import com.watabou.noosa.TextInput;

public class WndCheatRingOptions extends Window {

    private static final int WIDTH = 160;
    private static final int MIN_LEVEL = -1000;
    private static final int MAX_LEVEL = 1000;

    private final CheatRingEntry entry;
    private final TextInput input;
    private final CheckBox identified;
    private final CheckBox cursed;
    private final RenderedTextBlock error;

    public WndCheatRingOptions(CheatRingEntry entry) {
        super();
        this.entry = entry;

        RenderedTextBlock title = PixelScene.renderTextBlock(
                Messages.get(entry.ringClass, "name"), 9);
        title.hardlight(TITLE_COLOR);
        title.maxWidth(WIDTH - 8);
        title.setPos(4, 4);
        add(title);

        RenderedTextBlock levelLabel = PixelScene.renderTextBlock(
                "Level (" + MIN_LEVEL + " to " + MAX_LEVEL + ")", 7);
        levelLabel.maxWidth(WIDTH - 8);
        levelLabel.setPos(4, title.bottom() + 5);
        add(levelLabel);

        input = new TextInput(Chrome.get(Chrome.Type.TOAST_WHITE), false,
                (int) PixelScene.uiCamera.zoom * 9);
        input.setMaxLength(8);
        input.setText("0");
        add(input);
        input.setRect(4, levelLabel.bottom() + 4, WIDTH - 8, 18);

        float y = input.bottom() + 5;

        identified = new CheckBox("Identified");
        identified.checked(true);
        identified.setRect(4, y, WIDTH - 8, 18);
        add(identified);
        y += 22;

        cursed = new CheckBox("Cursed");
        cursed.checked(false);
        cursed.setRect(4, y, WIDTH - 8, 18);
        add(cursed);
        y += 22;

        error = PixelScene.renderTextBlock(6);
        error.hardlight(0xFFFF4444);
        error.maxWidth(WIDTH - 8);
        error.setPos(4, y);
        add(error);
        y += 13;

        RedButton give = new RedButton("Give") {
            @Override protected void onClick() { giveRing(); }
        };
        give.setRect(4, y, 74, 18);
        add(give);

        RedButton cancel = new RedButton("Cancel") {
            @Override protected void onClick() { hide(); }
        };
        cancel.setRect(82, y, 74, 18);
        add(cancel);

        resize(WIDTH, (int) (y + 22));
        input.setRect(4, levelLabel.bottom() + 4, WIDTH - 8, 18);
        PointerEvent.clearKeyboardThisPress = false;
    }

    private void giveRing() {
        if (Dungeon.hero == null || Dungeon.level == null) {
            error.text("No active hero or level.");
            return;
        }

        final int level;
        try {
            String value = input.getText().trim();
            if (!value.matches("[+-]?\\d+")) {
                error.text("Level must be an integer.");
                return;
            }
            long parsed = Long.parseLong(value);
            if (parsed < MIN_LEVEL || parsed > MAX_LEVEL) {
                error.text("Level range: " + MIN_LEVEL + " to " + MAX_LEVEL);
                return;
            }
            level = (int) parsed;
        } catch (NumberFormatException e) {
            error.text("Invalid number.");
            return;
        }

        if (!CheatRingFactory.give(entry, level, identified.checked(), cursed.checked())) {
            error.text("Could not create ring.");
            return;
        }

        hide();
    }
}
