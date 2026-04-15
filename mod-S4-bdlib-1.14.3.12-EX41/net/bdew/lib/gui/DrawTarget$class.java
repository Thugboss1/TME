// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

public abstract class DrawTarget$class
{
    public static Color drawTexture$default$3(final DrawTarget $this) {
        return Color$.MODULE$.white();
    }
    
    public static void drawTextureInterpolate(final DrawTarget $this, final BaseRect r, final Texture t, final float x1, final float y1, final float x2, final float y2, final Color color) {
        $this.drawTexture(r.interpolate(x1, y1, x2, y2), Texture$.MODULE$.interpolate(t, x1, y1, x2, y2), color);
    }
    
    public static Color drawTextureInterpolate$default$7(final DrawTarget $this) {
        return Color$.MODULE$.white();
    }
    
    public static void $init$(final DrawTarget $this) {
    }
}
