/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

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
    private final int width;
    private static final int INPUT_HEIGHT = 18;

    private final CheatBuffEntry entry;
    private final List<String> values = new ArrayList<>();
    private final TextInput input;
    private final RenderedTextBlock parameterLabel;
    private final RenderedTextBlock error;
    private RedButton previousButton;
    private RedButton nextButton;
    private int selected = 0;

    public WndCheatBuffParams(CheatBuffEntry entry) {
        super();
        width = CheatWindowLayout.width(150);
        this.entry = entry;

        RenderedTextBlock title = PixelScene.renderTextBlock(Messages.get(entry.buffClass, "name"), 9);
        title.hardlight(TITLE_COLOR);
        title.maxWidth(width - 8);
        title.setPos((width - title.width()) / 2f, 3);
        add(title);

        float pos = title.bottom() + 8;
        parameterLabel = PixelScene.renderTextBlock(8);
        parameterLabel.maxWidth(width - 8);
        parameterLabel.setPos(4, pos);
        add(parameterLabel);
        pos += 14;

        input = new TextInput(Chrome.get(Chrome.Type.TOAST_WHITE), false,
                (int)PixelScene.uiCamera.zoom * 9);
        input.setMaxLength(16);
        input.setRect(4, pos, width - 8, INPUT_HEIGHT);
        add(input);
        pos += 24;

        previousButton = new RedButton(Messages.get(WndCheats.class, "previous")) {
            @Override protected void onClick() { saveCurrent(); selected = Math.max(0, selected - 1); showCurrent(); }
        };
        previousButton.setRect(4, pos, (width - 12) / 2, 18);
        add(previousButton);

        nextButton = new RedButton(Messages.get(WndCheats.class, "next")) {
            @Override protected void onClick() { saveCurrent(); selected = Math.min(entry.params.size() - 1, selected + 1); showCurrent(); }
        };
        nextButton.setRect(8 + (width - 12) / 2, pos, (width - 12) / 2, 18);
        add(nextButton);
        pos += 22;

        error = PixelScene.renderTextBlock(6);
        error.hardlight(0xFF4444);
        error.maxWidth(width - 8);
        error.setPos(4, pos);
        add(error);
        pos += 12;

        RedButton apply = new RedButton(Messages.get(WndCheats.class, "apply")) {
            @Override protected void onClick() { applyBuff(); }
        };
        apply.setRect(4, pos, (width - 12) / 2, 18);
        add(apply);

        RedButton cancel = new RedButton(Messages.get(WndCheats.class, "cancel")) {
            @Override protected void onClick() { hide(); }
        };
        cancel.setRect(8 + (width - 12) / 2, pos, (width - 12) / 2, 18);
        add(cancel);

        for (CheatBuffEntry.ParamSpec spec : entry.params) {
            values.add(spec.defaultValue.toString());
        }

        resize(width, (int)(pos + 22));
        input.setRect(4, title.bottom() + 22, width - 8, INPUT_HEIGHT);
        showCurrent();
    }

    private String parameterName(String label) {
        return Messages.get(WndCheats.class, "param_" + label.toLowerCase(java.util.Locale.ROOT).replace(" / ", "_").replace(" ", "_"));
    }

    private void saveCurrent() {
        if (!values.isEmpty()) values.set(selected, input.getText());
    }

    private void showCurrent() {
        if (entry.params.isEmpty()) return;
        CheatBuffEntry.ParamSpec spec = entry.params.get(selected);
        parameterLabel.text(Messages.get(WndCheats.class, "parameter_format", parameterName(spec.label), selected + 1, entry.params.size()));
        input.setText(values.get(selected));
        previousButton.active = selected > 0;
        nextButton.active = selected < entry.params.size() - 1;
    }

    private void applyBuff() {
        saveCurrent();
        List<Number> parsed = new ArrayList<>();
        for (int i = 0; i < entry.params.size(); i++) {
            CheatBuffEntry.ParamSpec spec = entry.params.get(i);
            String raw = values.get(i);
            if (!spec.validate(raw)) {
                selected = i;
                showCurrent();
                error.text(Messages.get(WndCheats.class, "invalid_parameter", parameterName(spec.label), spec.minValue));
                return;
            }
            try {
                parsed.add(spec.parse(raw));
            } catch (RuntimeException e) {
                selected = i;
                showCurrent();
                error.text(Messages.get(WndCheats.class, "invalid_parameter_short", parameterName(spec.label)));
                return;
            }
        }

        if (Dungeon.hero == null || !entry.apply(Dungeon.hero, parsed)) {
            error.text(Messages.get(WndCheats.class, "buff_apply_failed"));
            return;
        }
        hide();
    }
}
