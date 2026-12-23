/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.items.CheatArtifactEntry;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingListPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.ColorBlock;

public class WndCheatArtifactList extends Window {

    private static final int WIDTH = CheatWindowLayout.width(160);
    private static final int HEIGHT = 150;

    private final ScrollingListPane list = new ScrollingListPane();

    public WndCheatArtifactList() {
        super();
        add(list);
        list.addTitle(Messages.get(WndCheats.class, "artifacts"));
        for (CheatArtifactEntry entry : CheatArtifactEntry.all()) {
            list.addItem(new ArtifactItem(entry));
        }

        resize(WIDTH, HEIGHT);
        list.camera = camera;
        list.setRect(4, 4, WIDTH - 8, HEIGHT - 8);
    }

    private class ArtifactItem extends ScrollingListPane.ListItem {

        private final CheatArtifactEntry entry;
        private final ColorBlock background;

        ArtifactItem(CheatArtifactEntry entry) {
            super(null, Messages.get(entry.artifactClass, "name"));
            this.entry = entry;
            background = new ColorBlock(1, 1, 0xFF783333);
            background.alpha(0.95f);
            addToBack(background);
            label.hardlight(0xFFFFFF);
        }

        @Override
        protected void layout() {
            super.layout();
            background.size(width, height - 1);
            background.x = x;
            background.y = y + 1;
        }

        @Override
        public boolean onClick(float x, float y) {
            if (!inside(x, y)) return false;
            WndCheatArtifactList.this.hide();
            GameScene.show(new WndCheatArtifactOptions(entry));
            return true;
        }
    }
}
