// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import net.minecraft.util.IStringSerializable;

public enum EnumScreenPosition implements IStringSerializable
{
    CENTER("center", 0, 0), 
    TOP("top", 0, -1), 
    BOTTOM("bottom", 0, 1), 
    LEFT("left", -1, 0), 
    RIGHT("right", 1, 0), 
    TOP_LEFT("top_left", -1, -1), 
    TOP_RIGHT("top_right", 1, -1), 
    BOTTOM_LEFT("bottom_left", -1, 1), 
    BOTTOM_RIGHT("bottom_right", 1, 1);
    
    public static final NameMap<EnumScreenPosition> NAME_MAP;
    private final String name;
    public final int offsetX;
    public final int offsetY;
    
    private EnumScreenPosition(final String n, final int ox, final int oy) {
        this.name = n;
        this.offsetX = ox;
        this.offsetY = oy;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public int getX(final int screenWidth, final int width, final int offset) {
        switch (this.offsetX) {
            case -1: {
                return offset;
            }
            case 1: {
                return (screenWidth - width) / 2;
            }
            default: {
                return screenWidth - width - offset;
            }
        }
    }
    
    public int getY(final int screenHeight, final int height, final int offset) {
        switch (this.offsetY) {
            case -1: {
                return offset;
            }
            case 1: {
                return (screenHeight - height) / 2;
            }
            default: {
                return screenHeight - height - offset;
            }
        }
    }
    
    static {
        NAME_MAP = NameMap.create(EnumScreenPosition.CENTER, values());
    }
}
