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
import com.shatteredpixel.shatteredpixeldungeon.items.CheatConsumableEntry;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatConsumableFactory;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.CheckBox;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.input.PointerEvent;
import com.watabou.noosa.TextInput;
import com.watabou.utils.Reflection;

public class WndCheatConsumableOptions extends Window {

    private final int width;
    private static final int MAX_QUANTITY = 999;

    private final CheatConsumableEntry entry;
    private final boolean stackable;
    private final TextInput input;
    private float inputY;
    private final CheckBox identified;
    private final RenderedTextBlock error;

    public WndCheatConsumableOptions(CheatConsumableEntry entry) {
        super();
        width = CheatWindowLayout.width(160);
        this.entry = entry;

        Item prototype = Reflection.newInstance(entry.itemClass);
        stackable = prototype != null && prototype.stackable;

        RenderedTextBlock title = PixelScene.renderTextBlock(
                Messages.get(entry.itemClass, "name"), 9);
        title.hardlight(TITLE_COLOR);
        title.maxWidth(width - 8);
        title.setPos(4, 4);
        add(title);

        float y = title.bottom() + 8;
        if (stackable) {
            RenderedTextBlock quantityLabel = PixelScene.renderTextBlock(
                    Messages.get(WndCheats.class, "quantity_range", 1, MAX_QUANTITY), 7);
            quantityLabel.maxWidth(width - 8);
            quantityLabel.setPos(4, y);
            add(quantityLabel);
            y = quantityLabel.bottom() + 8;
        }

        if (stackable) {
            input = new TextInput(Chrome.get(Chrome.Type.TOAST_WHITE), false,
                    (int) PixelScene.uiCamera.zoom * 9);
            input.setMaxLength(8);
            input.setText("1");
            add(input);
            inputY = y;
            input.setRect(4, inputY, width - 8, 18);
            y = input.bottom() + 5;
        } else {
            input = null;
        }

        identified = new CheckBox(Messages.get(WndCheats.class, "identified"));
        identified.checked(true);
        identified.setRect(4, y, width - 8, 18);
        add(identified);
        y += 22;

        error = PixelScene.renderTextBlock(6);
        error.hardlight(0xFFFF4444);
        error.maxWidth(width - 8);
        error.setPos(4, y);
        add(error);
        y += 13;

        RedButton give = new RedButton(Messages.get(WndCheats.class, "give")) {
            @Override protected void onClick() { giveItem(); }
        };
        give.setRect(4, y, (width - 12) / 2, 18);
        add(give);

        RedButton cancel = new RedButton(Messages.get(WndCheats.class, "cancel")) {
            @Override protected void onClick() { hide(); }
        };
        cancel.setRect(8 + (width - 12) / 2, y, (width - 12) / 2, 18);
        add(cancel);

        resize(width, (int) (y + 22));
        if (stackable) {
            input.setRect(4, inputY, width - 8, 18);
            PointerEvent.clearKeyboardThisPress = false;
        }
    }

    private void giveItem() {
        if (Dungeon.hero == null || Dungeon.level == null) {
            error.text(Messages.get(WndCheats.class, "no_active_hero"));
            return;
        }

        int quantity = 1;
        if (stackable) {
            try {
                String value = input.getText().trim();
                if (!value.matches("[+-]?\\d+")) {
                    error.text(Messages.get(WndCheats.class, "quantity_integer"));
                    return;
                }
                long parsed = Long.parseLong(value);
                if (parsed < 1 || parsed > MAX_QUANTITY) {
                    error.text(Messages.get(WndCheats.class, "quantity_range_error", 1, MAX_QUANTITY));
                    return;
                }
                quantity = (int) parsed;
            } catch (NumberFormatException e) {
                error.text(Messages.get(WndCheats.class, "invalid_number"));
                return;
            }
        }

        if (!CheatConsumableFactory.give(entry, quantity, identified.checked())) {
            error.text(Messages.get(WndCheats.class, "create_item_failed"));
            return;
        }

        hide();
    }
}
