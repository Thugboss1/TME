// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.Set;

public class DynamicWindow
{
    final WindowSide side;
    public int w;
    public int h;
    public int x;
    public int y;
    public float r;
    public float g;
    public float b;
    
    public DynamicWindow(final WindowSide side) {
        this.r = 1.0f;
        this.g = 1.0f;
        this.b = 1.0f;
        this.side = side;
    }
    
    public void crop(final Set<IWidget> iWidgets) {
        int ax = Integer.MAX_VALUE;
        int ay = Integer.MAX_VALUE;
        int bx = 0;
        int by = 0;
        for (final IWidget widget : iWidgets) {
            ax = Math.min(ax, widget.getX());
            ay = Math.min(ay, widget.getY());
            bx = Math.max(bx, widget.getX() + widget.getW());
            by = Math.max(by, widget.getY() + widget.getH());
        }
        this.w = bx + 4;
        this.h = by + 4;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean drawBackgroundOverride(final DynamicGui gui, final DynamicContainer container) {
        return false;
    }
    
    public enum WindowSide
    {
        LEFT, 
        RIGHT;
    }
}
