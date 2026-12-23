/*
 * Shattered Pixel Dungeon Cheat Mod
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CheatArmoredStatueFactory;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatArmorEntry;
import com.shatteredpixel.shatteredpixeldungeon.items.CheatWeaponEntry;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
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
import com.watabou.utils.Reflection;

import java.util.List;

public class WndCheatArmoredStatueOptions extends Window {

    private static final int WIDTH = CheatWindowLayout.width(168);
    private static final int HEIGHT = 220;

    private final CheatArmoredStatueFactory.Config config = new CheatArmoredStatueFactory.Config();
    private final List<CheatWeaponEntry> weapons = CheatWeaponEntry.all(CheatWeaponEntry.Category.MELEE);
    private final List<CheatArmorEntry> armors = CheatArmorEntry.all();
    private int weaponIndex = -1; // -1 = random
    private int armorIndex = -1;
    private int hpIndex;
    private int alignmentIndex;
    private int enchantIndex = 1;
    private int glyphIndex = 1;
    private final TextInput levelInput;
    private final float levelInputY;
    private final RedButton levelTargetButton;
    private String weaponLevelValue = "99";
    private String armorLevelValue = "99";
    private boolean editingWeaponLevel = true;
    private final RenderedTextBlock status;
    private final RedButton weaponButton;
    private final RedButton armorButton;
    private final RedButton hpButton;
    private final RedButton alignmentButton;
    private final RedButton enchantButton;
    private final RedButton glyphButton;
    private final CheckBox haste;
    private final CheckBox bless;
    private final CheckBox magicImmune;
    private final CheckBox barrier;
    private final Runnable onSummon;

    private static final int[] HP_MULTIPLIERS = {1, 5, 10, 50, 100};

    public WndCheatArmoredStatueOptions(Runnable onSummon) {
        super();
        this.onSummon = onSummon;
        float y = 4;

        RenderedTextBlock title = PixelScene.renderTextBlock(
                Messages.get(WndCheats.class, "armored_statue_options"), 9);
        title.hardlight(TITLE_COLOR);
        title.maxWidth(WIDTH - 8);
        title.setPos(4, y);
        add(title);
        y = title.bottom() + 5;

        weaponButton = button(Messages.get(WndCheats.class, "armored_weapon_random"), 4, y, WIDTH - 8, 18,
                new Runnable() { @Override public void run() { cycleWeapon(); }});
        y += 20;
        armorButton = button(Messages.get(WndCheats.class, "armored_armor_random"), 4, y, WIDTH - 8, 18,
                new Runnable() { @Override public void run() { cycleArmor(); }});
        y += 20;
        levelTargetButton = button("", 4, y, WIDTH - 8, 18,
                new Runnable() { @Override public void run() { switchLevelTarget(); }});
        y += 20;
        levelInputY = y;
        levelInput = input("99", y); y += 20;

        enchantButton = button("", 4, y, WIDTH - 8, 18,
                new Runnable() { @Override public void run() { enchantIndex = 1 - enchantIndex; updateLabels(); }});
        y += 20;

        glyphButton = button("", 4, y, WIDTH - 8, 18,
                new Runnable() { @Override public void run() { glyphIndex = 1 - glyphIndex; updateLabels(); }});
        y += 20;

        hpButton = button("", 4, y, WIDTH - 8, 18,
                new Runnable() { @Override public void run() { hpIndex = (hpIndex + 1) % HP_MULTIPLIERS.length; updateLabels(); }});
        y += 20;
        alignmentButton = button("", 4, y, WIDTH - 8, 18,
                new Runnable() { @Override public void run() { alignmentIndex = 1 - alignmentIndex; updateLabels(); }});
        y += 20;

        haste = check("armored_haste", y); y += 18;
        bless = check("armored_bless", y); y += 18;
        magicImmune = check("armored_magic_immune", y); y += 18;
        barrier = check("armored_barrier", y); y += 20;

        status = PixelScene.renderTextBlock(6);
        status.hardlight(0xFFFF4444);
        status.maxWidth(WIDTH - 8);
        status.setPos(4, y);
        add(status);
        y += 13;

        int bw = (WIDTH - 12) / 2;
        RedButton summon = new RedButton(Messages.get(WndCheats.class, "armored_summon_tile")) {
            @Override protected void onClick() { summon(false); }
        };
        summon.setRect(4, y, bw, 18); add(summon);
        RedButton random = new RedButton(Messages.get(WndCheats.class, "armored_summon_random")) {
            @Override protected void onClick() { summon(true); }
        };
        random.setRect(8 + bw, y, bw, 18); add(random);

        resize(WIDTH, (int)y + 22);
        levelInput.setRect(4, levelInputY, WIDTH - 8, 18);
        PointerEvent.clearKeyboardThisPress = false;
        updateLabels();
    }

    private void switchLevelTarget() {
        if (editingWeaponLevel) weaponLevelValue = levelInput.getText();
        else armorLevelValue = levelInput.getText();
        editingWeaponLevel = !editingWeaponLevel;
        levelInput.setText(editingWeaponLevel ? weaponLevelValue : armorLevelValue);
        updateLabels();
    }

    private TextInput input(String value, float y) {
        TextInput input = new TextInput(Chrome.get(Chrome.Type.TOAST_WHITE), false,
                (int) PixelScene.uiCamera.zoom * 9);
        input.setMaxLength(3);
        input.setText(value);
        add(input);
        input.setRect(4, y, WIDTH - 8, 18);
        return input;
    }

    private RedButton button(String label, int x, float y, int width, int height, final Runnable action) {
        RedButton button = new RedButton(label) {
            @Override protected void onClick() { action.run(); }
        };
        button.setRect(x, y, width, height);
        add(button);
        return button;
    }

    private CheckBox check(String key, float y) {
        CheckBox box = new CheckBox(Messages.get(WndCheats.class, key));
        box.setRect(4, y, WIDTH - 8, 16);
        add(box);
        return box;
    }

    private void cycleWeapon() {
        weaponIndex++;
        if (weaponIndex >= weapons.size()) weaponIndex = -1;
        updateLabels();
    }

    private void cycleArmor() {
        armorIndex++;
        if (armorIndex >= armors.size()) armorIndex = -1;
        updateLabels();
    }

    private void updateLabels() {
        String weapon = weaponIndex < 0 ? Messages.get(WndCheats.class, "armored_weapon_random")
                : Messages.get(weapons.get(weaponIndex).weaponClass, "name");
        String armor = armorIndex < 0 ? Messages.get(WndCheats.class, "armored_armor_random")
                : Messages.get(armors.get(armorIndex).armorClass, "name");
        weaponButton.text(Messages.get(WndCheats.class, "armored_weapon", weapon));
        armorButton.text(Messages.get(WndCheats.class, "armored_armor", armor));
        enchantButton.text(Messages.get(WndCheats.class, enchantIndex == 0 ? "armored_enchant_none" : "armored_enchant_random"));
        glyphButton.text(Messages.get(WndCheats.class, glyphIndex == 0 ? "armored_glyph_none" : "armored_glyph_random"));
        hpButton.text(Messages.get(WndCheats.class, "armored_hp", HP_MULTIPLIERS[hpIndex]));
        alignmentButton.text(Messages.get(WndCheats.class,
                alignmentIndex == 0 ? "armored_alignment_enemy" : "armored_alignment_ally"));
        levelTargetButton.text(Messages.get(WndCheats.class,
                editingWeaponLevel ? "armored_edit_weapon_level" : "armored_edit_armor_level"));
    }

    private void summon(boolean random) {
        if (editingWeaponLevel) weaponLevelValue = levelInput.getText();
        else armorLevelValue = levelInput.getText();
        String wl = weaponLevelValue.trim();
        String al = armorLevelValue.trim();
        try {
            if (!wl.matches("\\d+") || !al.matches("\\d+")) throw new NumberFormatException();
            int w = Integer.parseInt(wl), a = Integer.parseInt(al);
            if (w < 0 || w > 99 || a < 0 || a > 99) throw new NumberFormatException();
            config.weaponClass = weaponIndex < 0 ? null : weapons.get(weaponIndex).weaponClass;
            config.armorClass = armorIndex < 0 ? null : armors.get(armorIndex).armorClass;
            config.weaponLevel = w;
            config.armorLevel = a;
            config.enchantMode = enchantIndex;
            config.glyphMode = glyphIndex;
            config.hpMultiplier = HP_MULTIPLIERS[hpIndex];
            config.alignment = alignmentIndex == 0 ? Char.Alignment.ENEMY : Char.Alignment.ALLY;
            config.haste = haste.checked();
            config.bless = bless.checked();
            config.magicImmune = magicImmune.checked();
            config.barrier = barrier.checked();
        } catch (NumberFormatException e) {
            status.text(Messages.get(WndCheats.class, "armored_level_error"));
            return;
        }
        hide();
        if (onSummon != null) onSummon.run();
        if (random) com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CheatArmoredStatueFactory.summonRandom(config);
        else com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CheatArmoredStatueFactory.choosePosition(config);
    }
}
