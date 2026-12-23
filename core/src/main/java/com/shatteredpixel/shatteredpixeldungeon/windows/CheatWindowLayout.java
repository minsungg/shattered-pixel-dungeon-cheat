/*
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License.
 */
package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;

/** Layout helpers for cheat windows on narrow mobile screens. */
final class CheatWindowLayout {

    private CheatWindowLayout() {
    }

    static int width(int preferredWidth) {
        if (PixelScene.uiCamera == null) return preferredWidth;
        return Math.max(104, Math.min(preferredWidth, (int) PixelScene.uiCamera.width - 16));
    }
}
