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

import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.CheatBuffEntry;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.TextInput;

import java.util.ArrayList;
import java.util.List;

public class WndCheatBuffParams extends Window {
    private static final int WIDTH = 150;
    private static final int ROW_HEIGHT = 24;
    private static final int INPUT_HEIGHT = 16;

    private final CheatBuffEntry entry;
    private final List<TextInput> inputs = new ArrayList<>();
    private final RenderedTextBlock error;

    public WndCheatBuffParams(CheatBuffEntry entry) {
        super();
        this.entry = entry;

        RenderedTextBlock title = PixelScene.renderTextBlock(entry.buffClass.getSimpleName(), 9);
        title.hardlight(TITLE_COLOR);
        title.maxWidth(WIDTH - 8);
        title.setPos((WIDTH - title.width()) / 2f, 3);
        add(title);

        float pos = title.bottom() + 5;
        int textSize = (int)PixelScene.uiCamera.zoom * 9;

        for (CheatBuffEntry.ParamSpec spec : entry.params) {
            RenderedTextBlock label = PixelScene.renderTextBlock(spec.label, 8);
            label.setPos(4, pos + 3);
            add(label);

            TextInput input = new TextInput(Chrome.get(Chrome.Type.TOAST_WHITE), false, textSize);
            input.setText(spec.defaultValue.toString());
            input.setMaxLength(12);
            input.setRect(WIDTH - 54, pos, 48, INPUT_HEIGHT);
            add(input);
            inputs.add(input);
            pos += ROW_HEIGHT;
        }

        error = PixelScene.renderTextBlock(6);
        error.hardlight(0xFF4444);
        error.maxWidth(WIDTH - 8);
        error.setPos(4, pos);
        add(error);
        pos += 10;

        RedButton apply = new RedButton("Apply") {
            @Override
            protected void onClick() {
                applyBuff();
            }
        };
        apply.setRect(4, pos, (WIDTH - 10) / 2f, 18);
        add(apply);

        RedButton cancel = new RedButton("Cancel") {
            @Override
            protected void onClick() {
                hide();
            }
        };
        cancel.setRect(apply.right() + 2, pos, (WIDTH - 10) / 2f, 18);
        add(cancel);

        resize(WIDTH, (int)(pos + 22));
        // TextInput needs its bounds refreshed after the window camera is resized.
        float inputY = title.bottom() + 5;
        for (TextInput input : inputs) {
            input.setRect(WIDTH - 54, inputY, 48, INPUT_HEIGHT);
            inputY += ROW_HEIGHT;
        }
    }

    private void applyBuff() {
        List<Number> values = new ArrayList<>();
        for (int i = 0; i < entry.params.size(); i++) {
            CheatBuffEntry.ParamSpec spec = entry.params.get(i);
            String raw = inputs.get(i).getText();
            if (!spec.validate(raw)) {
                error.text("Invalid " + spec.label + " (min " + spec.minValue + ")");
                return;
            }
            try {
                values.add(spec.parse(raw));
            } catch (RuntimeException e) {
                error.text("Invalid " + spec.label);
                return;
            }
        }

        if (Dungeon.hero == null || !entry.apply(Dungeon.hero, values)) {
            error.text("Could not apply buff.");
            return;
        }
        hide();
    }
}
