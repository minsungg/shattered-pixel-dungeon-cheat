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

    private final int width;
    private static final int MIN_LEVEL = -1000;
    private static final int MAX_LEVEL = 1000;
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
    private Weapon.Augment augment = Weapon.Augment.NONE;
    private RedButton enchantButton;
    private RedButton augmentButton;

    public WndCheatWeaponOptions(CheatWeaponEntry entry) {
        super();
        width = CheatWindowLayout.width(160);
        this.entry = entry;
        hasQuantity = !entry.isMelee();

        RenderedTextBlock title = PixelScene.renderTextBlock(
                Messages.get(entry.weaponClass, "name"), 9);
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
        if (hasQuantity) {
            RedButton levelButton = new RedButton(Messages.get(WndCheats.class, "level")) {
                @Override protected void onClick() { switchParameter(false); }
            };
            levelButton.setRect(4, y, (width - 12) / 2, 18);
            add(levelButton);

            RedButton quantityButton = new RedButton(Messages.get(WndCheats.class, "quantity")) {
                @Override protected void onClick() { switchParameter(true); }
            };
            quantityButton.setRect(8 + (width - 12) / 2, y, (width - 12) / 2, 18);
            add(quantityButton);
            y += 22;
        }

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

        if (entry.isMelee()) {
            enchantButton = new RedButton(Messages.get(WndCheats.class, "enchant_none")) {
                @Override protected void onClick() {
                    GameScene.show(new WndCheatEnchantSelect(
                            new WndCheatEnchantSelect.Selection() {
                                @Override
                                public void onSelect(int mode,
                                        Class<? extends Weapon.Enchantment> selectedClass,
                                        String label) {
                                    enchantMode = mode;
                                    enchantClass = selectedClass;
                                    enchantButton.text(Messages.get(WndCheats.class, "enchant_selected", label));
                                    cursed.checked(mode == 2
                                            || (mode == 3 && selectedClass != null
                                            && isCurse(selectedClass)));
                                }
                            }));
                }
            };
            enchantButton.setRect(4, y, width - 8, 18);
            add(enchantButton);
            y += 22;

            augmentButton = new RedButton(Messages.get(WndCheats.class, "augment_none")) {
                @Override protected void onClick() {
                    if (augment == Weapon.Augment.NONE) {
                        augment = Weapon.Augment.SPEED;
                    } else if (augment == Weapon.Augment.SPEED) {
                        augment = Weapon.Augment.DAMAGE;
                    } else {
                        augment = Weapon.Augment.NONE;
                    }
                    augmentButton.text(Messages.get(WndCheats.class, "augment_selected", Messages.get(WndCheats.class, "augment_" + augment.name().toLowerCase(java.util.Locale.ROOT))));
                }
            };
            augmentButton.setRect(4, y, width - 8, 18);
            add(augmentButton);
            y += 22;
        }

        error = PixelScene.renderTextBlock(6);
        error.hardlight(0xFFFF4444);
        error.maxWidth(width - 8);
        error.setPos(4, y);
        add(error);
        y += 13;

        RedButton give = new RedButton(Messages.get(WndCheats.class, "give")) {
            @Override protected void onClick() { giveWeapon(); }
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
            parameterLabel.text(Messages.get(WndCheats.class, "quantity_range", 1, MAX_QUANTITY));
            input.setText(quantityText);
        } else {
            parameterLabel.text(Messages.get(WndCheats.class, "level_range", MIN_LEVEL, MAX_LEVEL));
            input.setText(levelText);
        }
    }

    private void giveWeapon() {
        if (Dungeon.hero == null || Dungeon.level == null) {
            error.text(Messages.get(WndCheats.class, "no_active_hero"));
            return;
        }

        if (editingQuantity) quantityText = input.getText();
        else levelText = input.getText();

        final int level;
        final int quantity;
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

            if (hasQuantity) {
                if (!quantityText.trim().matches("[+-]?\\d+")) {
                    error.text(Messages.get(WndCheats.class, "quantity_integer"));
                    return;
                }
                long parsedQuantity = Long.parseLong(quantityText.trim());
                if (parsedQuantity < 1 || parsedQuantity > MAX_QUANTITY) {
                    error.text(Messages.get(WndCheats.class, "quantity_range_error", 1, MAX_QUANTITY));
                    return;
                }
                quantity = (int) parsedQuantity;
            } else {
                quantity = 1;
            }
        } catch (NumberFormatException e) {
            error.text(Messages.get(WndCheats.class, "invalid_number"));
            return;
        }

        if (!CheatWeaponFactory.give(entry, level, quantity, identified.checked(),
                cursed.checked(), enchantMode, enchantClass, augment)) {
            error.text(Messages.get(WndCheats.class, "create_weapon_failed"));
            return;
        }

        hide();
    }
}
