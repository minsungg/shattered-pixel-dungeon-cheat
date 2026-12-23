/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;

import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.CheatStatEntry;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.TextInput;
import com.watabou.input.PointerEvent;

public class WndCheatStatInput extends Window {

    private final int width;
    private final CheatStatEntry entry;
    private final TextInput input;
    private final RenderedTextBlock error;

    public WndCheatStatInput(CheatStatEntry entry) {
        super();
        width = CheatWindowLayout.width(150);
        this.entry = entry;

        RenderedTextBlock title = PixelScene.renderTextBlock(Messages.get(WndCheats.class, "stat_" + entry.id), 9);
        title.hardlight(TITLE_COLOR);
        title.maxWidth(width - 8);
        title.setPos(4, 4);
        add(title);

        RenderedTextBlock current = PixelScene.renderTextBlock(
                Messages.get(WndCheats.class, "current_value", entry.displayValue(Dungeon.hero)), 7);
        current.maxWidth(width - 8);
        current.setPos(4, title.bottom() + 5);
        add(current);

        RenderedTextBlock original = PixelScene.renderTextBlock(
                Messages.get(WndCheats.class, "original_value", (entry.changed(Dungeon.hero)
                        ? (entry.integer ? Integer.toString(Math.round(Dungeon.hero.cheatStatOriginal(entry.id)))
                        : String.format(java.util.Locale.US, "%.2f", Dungeon.hero.cheatStatOriginal(entry.id)))
                        : "—")), 6);
        original.maxWidth(width - 8);
        original.setPos(4, current.bottom() + 3);
        add(original);

        RenderedTextBlock range = PixelScene.renderTextBlock(
                Messages.get(WndCheats.class, "range", entry.min, entry.maxValue(Dungeon.hero)), 6);
        range.maxWidth(width - 8);
        range.setPos(4, original.bottom() + 2);
        add(range);

        input = new TextInput(Chrome.get(Chrome.Type.TOAST_WHITE), false,
                (int) PixelScene.uiCamera.zoom * 9);
        input.setMaxLength(16);
        input.setText(entry.displayValue(Dungeon.hero));
        // Add first, then lay out after the Window has its final camera size.
        add(input);
        input.setRect(4, range.bottom() + 6, width - 8, 18);

        error = PixelScene.renderTextBlock(6);
        error.hardlight(0xFFFF4444);
        error.maxWidth(width - 8);
        error.setPos(4, input.bottom() + 3);
        add(error);

        float y = input.bottom() + 17;
        RedButton apply = new RedButton(Messages.get(WndCheats.class, "apply")) {
            @Override protected void onClick() { applyValue(); }
        };
        apply.setRect(4, y, (width - 12) / 2, 18);
        add(apply);

        RedButton reset = new RedButton(Messages.get(WndCheats.class, "reset")) {
            @Override protected void onClick() {
                if (Dungeon.hero != null) entry.reset(Dungeon.hero);
                hide();
                GameScene.show(new WndCheatStats());
            }
        };
        reset.setRect(8 + (width - 12) / 2, y, (width - 12) / 2, 18);
        add(reset);

        resize(width, (int) (y + 22));

        // TextInput computes its libGDX Stage coordinates from its parent camera.
        // Re-layout now that resize() has finalized that camera.
        input.setRect(4, range.bottom() + 6, width - 8, 18);
        PointerEvent.clearKeyboardThisPress = false;
    }

    private void applyValue() {
        if (Dungeon.hero == null) return;

        String text = input.getText().trim();
        final float value;

        try {
            if (entry.integer) {
                if (!text.matches("[+-]?\\d+")) {
                    error.text(Messages.get(WndCheats.class, "enter_whole_number"));
                    return;
                }
                long parsed = Long.parseLong(text);
                if (parsed < entry.min || parsed > entry.maxValue(Dungeon.hero)) {
                    error.text(Messages.get(WndCheats.class, "range", entry.min, entry.maxValue(Dungeon.hero)));
                    return;
                }
                value = parsed;
            } else {
                if (!text.matches("[+-]?(?:\\d+(?:\\.\\d*)?|\\.\\d+)(?:[eE][+-]?\\d+)?")) {
                    error.text(Messages.get(WndCheats.class, "enter_valid_number"));
                    return;
                }
                double parsed = Double.parseDouble(text);
                if (Double.isNaN(parsed) || Double.isInfinite(parsed)
                        || parsed < entry.min || parsed > entry.maxValue(Dungeon.hero)) {
                    error.text(Messages.get(WndCheats.class, "range", entry.min, entry.maxValue(Dungeon.hero)));
                    return;
                }
                value = (float) parsed;
            }
        } catch (NumberFormatException e) {
            error.text(entry.integer ? Messages.get(WndCheats.class, "enter_valid_whole_number") : Messages.get(WndCheats.class, "enter_valid_number"));
            return;
        }

        entry.apply(Dungeon.hero, value);
        hide();
        GameScene.show(new WndCheatStats());
    }
}
