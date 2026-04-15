// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import com.feed_the_beast.ftblib.lib.gui.GuiBase;

public abstract class ChunkSelectorMap
{
    private static ChunkSelectorMap INSTANCE;
    public static final int TILES_TEX = 16;
    public static final int TILES_GUI = 15;
    public static final int TILES_GUI2 = 7;
    
    public static ChunkSelectorMap getMap() {
        return ChunkSelectorMap.INSTANCE;
    }
    
    public static void setMap(final ChunkSelectorMap map) {
        ChunkSelectorMap.INSTANCE = map;
    }
    
    public abstract void resetMap(final int p0, final int p1);
    
    public abstract void drawMap(final GuiBase p0, final int p1, final int p2, final int p3, final int p4);
}
