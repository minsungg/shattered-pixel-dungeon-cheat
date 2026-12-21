/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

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

public class WndCheatArtifactOptions extends Window {

    private static final int WIDTH = 160;

    private final CheatArtifactEntry entry;
    private final CheckBox identified;
    private final CheckBox cursed;
    private final RenderedTextBlock error;

    public WndCheatArtifactOptions(CheatArtifactEntry entry) {
        super();
        this.entry = entry;

        RenderedTextBlock title = PixelScene.renderTextBlock(
                Messages.get(entry.artifactClass, "name"), 9);
        title.hardlight(TITLE_COLOR);
        title.maxWidth(WIDTH - 8);
        title.setPos(4, 4);
        add(title);

        RenderedTextBlock note = PixelScene.renderTextBlock(
                Messages.get(WndCheats.class, "artifact_default_level"), 7);
        note.maxWidth(WIDTH - 8);
        note.setPos(4, title.bottom() + 5);
        add(note);

        float y = note.bottom() + 7;

        identified = new CheckBox(Messages.get(WndCheats.class, "identified"));
        identified.checked(true);
        identified.setRect(4, y, WIDTH - 8, 18);
        add(identified);
        y += 22;

        cursed = new CheckBox(Messages.get(WndCheats.class, "cursed"));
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

        RedButton give = new RedButton(Messages.get(WndCheats.class, "give")) {
            @Override protected void onClick() { giveArtifact(); }
        };
        give.setRect(4, y, 74, 18);
        add(give);

        RedButton cancel = new RedButton(Messages.get(WndCheats.class, "cancel")) {
            @Override protected void onClick() { hide(); }
        };
        cancel.setRect(82, y, 74, 18);
        add(cancel);

        resize(WIDTH, (int) (y + 22));
        PointerEvent.clearKeyboardThisPress = false;
    }

    private void giveArtifact() {
        if (Dungeon.hero == null || Dungeon.level == null) {
            error.text(Messages.get(WndCheats.class, "no_active_hero"));
            return;
        }

        if (!CheatArtifactFactory.give(entry, identified.checked(), cursed.checked())) {
            error.text(Messages.get(WndCheats.class, "artifact_give_failed"));
            return;
        }

        hide();
    }
}
