// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.lib;

public enum GuiAlign
{
    LEFT, 
    CENTER, 
    RIGHT;
    
    public static GuiAlign fromBindings(final boolean leftBind, final boolean rightBind) {
        if (leftBind) {
            return rightBind ? GuiAlign.CENTER : GuiAlign.LEFT;
        }
        return rightBind ? GuiAlign.RIGHT : GuiAlign.CENTER;
    }
    
    public enum Vertical
    {
        TOP, 
        MIDDLE, 
        BOTTOM;
    }
    
    public enum TextRotation
    {
        NORMAL, 
        ROT_CC, 
        ROT_C, 
        ROT_180;
    }
}
