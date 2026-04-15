// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.BasePoint;

public abstract class Widget$class
{
    public static void handleTooltip(final Widget $this, final BasePoint p, final MutableList tip) {
    }
    
    public static void mouseClicked(final Widget $this, final BasePoint p, final int button) {
    }
    
    public static boolean keyTyped(final Widget $this, final char c, final int i) {
        return false;
    }
    
    public static void draw(final Widget $this, final BasePoint mouse, final float partial) {
    }
    
    public static void drawBackground(final Widget $this, final BasePoint mouse) {
    }
    
    public static void looseFocus(final Widget $this) {
    }
    
    public static void $init$(final Widget $this) {
    }
}
