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
import com.shatteredpixel.shatteredpixeldungeon.items.CheatWeaponEntry;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatWeaponFactory;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.CheckBox;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.input.PointerEvent;
import com.watabou.noosa.TextInput;

public class WndCheatWeaponOptions extends Window {

    private static final int WIDTH = 160;
    private static final int MIN_LEVEL = -10;
    private static final int MAX_LEVEL = 20;
    private static final int MAX_QUANTITY = 999;

    private final CheatWeaponEntry entry;
    private final TextInput input;
    private final RenderedTextBlock parameterLabel;
    private final RenderedTextBlock error;
    private final CheckBox identified;
    private final CheckBox cursed;
    private final boolean hasQuantity;
    private String levelText = "0";
    private String quantityText = "1";
    private boolean editingQuantity;
    private int enchantMode = 0;
    private Class<? extends Weapon.Enchantment> enchantClass;
    private String enchantLabel = "None";
    private Weapon.Augment augment = Weapon.Augment.NONE;
    private RedButton enchantButton;
    private RedButton augmentButton;

    public WndCheatWeaponOptions(CheatWeaponEntry entry) {
        super();
        this.entry = entry;
        hasQuantity = !entry.isMelee();

        RenderedTextBlock title = PixelScene.renderTextBlock(
                Messages.get(entry.weaponClass, "name"), 9);
        title.hardlight(TITLE_COLOR);
        title.maxWidth(WIDTH - 8);
        title.setPos(4, 4);
        add(title);

        parameterLabel = PixelScene.renderTextBlock(7);
        parameterLabel.maxWidth(WIDTH - 8);
        parameterLabel.setPos(4, title.bottom() + 5);
        add(parameterLabel);

        input = new TextInput(Chrome.get(Chrome.Type.TOAST_WHITE), false,
                (int) PixelScene.uiCamera.zoom * 9);
        input.setMaxLength(8);
        input.setText(levelText);
        add(input);
        input.setRect(4, parameterLabel.bottom() + 4, WIDTH - 8, 18);

        float y = input.bottom() + 4;
        if (hasQuantity) {
            RedButton levelButton = new RedButton("Level") {
                @Override protected void onClick() { switchParameter(false); }
            };
            levelButton.setRect(4, y, 72, 18);
            add(levelButton);

            RedButton quantityButton = new RedButton("Quantity") {
                @Override protected void onClick() { switchParameter(true); }
            };
            quantityButton.setRect(80, y, 76, 18);
            add(quantityButton);
            y += 22;
        }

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

        if (entry.isMelee()) {
            enchantButton = new RedButton("Enchant: None") {
                @Override protected void onClick() {
                    GameScene.show(new WndCheatEnchantSelect(
                            new WndCheatEnchantSelect.Selection() {
                                @Override
                                public void onSelect(int mode,
                                        Class<? extends Weapon.Enchantment> selectedClass,
                                        String label) {
                                    enchantMode = mode;
                                    enchantClass = selectedClass;
                                    enchantLabel = label;
                                    enchantButton.text("Enchant: " + label);
                                    cursed.checked(mode == 2
                                            || (mode == 3 && selectedClass != null
                                            && isCurse(selectedClass)));
                                }
                            }));
                }
            };
            enchantButton.setRect(4, y, WIDTH - 8, 18);
            add(enchantButton);
            y += 22;

            augmentButton = new RedButton("Augment: NONE") {
                @Override protected void onClick() {
                    if (augment == Weapon.Augment.NONE) {
                        augment = Weapon.Augment.SPEED;
                    } else if (augment == Weapon.Augment.SPEED) {
                        augment = Weapon.Augment.DAMAGE;
                    } else {
                        augment = Weapon.Augment.NONE;
                    }
                    augmentButton.text("Augment: " + augment.name());
                }
            };
            augmentButton.setRect(4, y, WIDTH - 8, 18);
            add(augmentButton);
            y += 22;
        }

        error = PixelScene.renderTextBlock(6);
        error.hardlight(0xFFFF4444);
        error.maxWidth(WIDTH - 8);
        error.setPos(4, y);
        add(error);
        y += 13;

        RedButton give = new RedButton("Give") {
            @Override protected void onClick() { giveWeapon(); }
        };
        give.setRect(4, y, 74, 18);
        add(give);

        RedButton cancel = new RedButton("Cancel") {
            @Override protected void onClick() { hide(); }
        };
        cancel.setRect(82, y, 74, 18);
        add(cancel);

        resize(WIDTH, (int) (y + 22));
        input.setRect(4, parameterLabel.bottom() + 4, WIDTH - 8, 18);
        PointerEvent.clearKeyboardThisPress = false;
        updateParameter();
    }

    private static boolean isCurse(Class<? extends Weapon.Enchantment> enchantClass) {
        Weapon.Enchantment enchantment = com.watabou.utils.Reflection.newInstance(enchantClass);
        return enchantment != null && enchantment.curse();
    }

    private void switchParameter(boolean quantity) {
        if (!hasQuantity || editingQuantity == quantity) return;
        if (editingQuantity) quantityText = input.getText();
        else levelText = input.getText();
        editingQuantity = quantity;
        updateParameter();
    }

    private void updateParameter() {
        if (editingQuantity) {
            parameterLabel.text("Quantity (1 - " + MAX_QUANTITY + ")");
            input.setText(quantityText);
        } else {
            parameterLabel.text("Level (" + MIN_LEVEL + " to " + MAX_LEVEL + ")");
            input.setText(levelText);
        }
    }

    private void giveWeapon() {
        if (Dungeon.hero == null || Dungeon.level == null) {
            error.text("No active hero or level.");
            return;
        }

        if (editingQuantity) quantityText = input.getText();
        else levelText = input.getText();

        final int level;
        final int quantity;
        try {
            if (!levelText.trim().matches("[+-]?\\d+")) {
                error.text("Level must be an integer.");
                return;
            }
            long parsedLevel = Long.parseLong(levelText.trim());
            if (parsedLevel < MIN_LEVEL || parsedLevel > MAX_LEVEL) {
                error.text("Level range: " + MIN_LEVEL + " to " + MAX_LEVEL);
                return;
            }
            level = (int) parsedLevel;

            if (hasQuantity) {
                if (!quantityText.trim().matches("[+-]?\\d+")) {
                    error.text("Quantity must be an integer.");
                    return;
                }
                long parsedQuantity = Long.parseLong(quantityText.trim());
                if (parsedQuantity < 1 || parsedQuantity > MAX_QUANTITY) {
                    error.text("Quantity range: 1 to " + MAX_QUANTITY);
                    return;
                }
                quantity = (int) parsedQuantity;
            } else {
                quantity = 1;
            }
        } catch (NumberFormatException e) {
            error.text("Invalid number.");
            return;
        }

        if (!CheatWeaponFactory.give(entry, level, quantity, identified.checked(),
                cursed.checked(), enchantMode, enchantClass, augment)) {
            error.text("Could not create weapon.");
            return;
        }

        hide();
    }
}
