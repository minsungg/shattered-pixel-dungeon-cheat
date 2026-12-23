/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatArtifactEntry;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatArtifactFactory;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.CheckBox;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.input.PointerEvent;
import com.watabou.noosa.TextInput;

public class WndCheatArtifactOptions extends Window {

    private final int width;
    private static final int MIN_LEVEL = 0;
    private static final int MAX_LEVEL = 10;

    private final CheatArtifactEntry entry;
    private final TextInput input;
    private final RenderedTextBlock error;
    private final CheckBox identified;
    private final CheckBox cursed;

    public WndCheatArtifactOptions(CheatArtifactEntry entry) {
        super();
        width = CheatWindowLayout.width(160);
        this.entry = entry;

        RenderedTextBlock title = PixelScene.renderTextBlock(
                Messages.get(entry.artifactClass, "name"), 9);
        title.hardlight(TITLE_COLOR);
        title.maxWidth(width - 8);
        title.setPos(4, 4);
        add(title);

        RenderedTextBlock parameterLabel = PixelScene.renderTextBlock(
                Messages.get(WndCheats.class, "artifact_level_range", MIN_LEVEL, MAX_LEVEL), 7);
        parameterLabel.maxWidth(width - 8);
        parameterLabel.setPos(4, title.bottom() + 8);
        add(parameterLabel);

        input = new TextInput(Chrome.get(Chrome.Type.TOAST_WHITE), false,
                (int) PixelScene.uiCamera.zoom * 9);
        input.setMaxLength(3);
        input.setText("0");
        add(input);
        input.setRect(4, parameterLabel.bottom() + 8, width - 8, 18);

        float y = input.bottom() + 5;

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

        int buttonWidth = (width - 12) / 2;
        RedButton give = new RedButton(Messages.get(WndCheats.class, "give")) {
            @Override protected void onClick() { giveArtifact(); }
        };
        give.setRect(4, y, buttonWidth, 18);
        add(give);

        RedButton cancel = new RedButton(Messages.get(WndCheats.class, "cancel")) {
            @Override protected void onClick() { hide(); }
        };
        cancel.setRect(8 + buttonWidth, y, buttonWidth, 18);
        add(cancel);

        resize(width, (int) (y + 22));
        input.setRect(4, parameterLabel.bottom() + 8, width - 8, 18);
        PointerEvent.clearKeyboardThisPress = false;
    }

    private void giveArtifact() {
        if (Dungeon.hero == null || Dungeon.level == null) {
            error.text(Messages.get(WndCheats.class, "no_active_hero"));
            return;
        }

        final int level;
        try {
            String value = input.getText().trim();
            if (!value.matches("[+-]?\\d+")) {
                error.text(Messages.get(WndCheats.class, "level_integer"));
                return;
            }
            long parsed = Long.parseLong(value);
            if (parsed < MIN_LEVEL || parsed > MAX_LEVEL) {
                error.text(Messages.get(WndCheats.class, "artifact_level_range_error", MIN_LEVEL, MAX_LEVEL));
                return;
            }
            level = (int) parsed;
        } catch (NumberFormatException e) {
            error.text(Messages.get(WndCheats.class, "invalid_number"));
            return;
        }

        if (!CheatArtifactFactory.give(entry, level, identified.checked(), cursed.checked())) {
            error.text(Messages.get(WndCheats.class, "artifact_give_failed"));
            return;
        }

        hide();
    }
}
