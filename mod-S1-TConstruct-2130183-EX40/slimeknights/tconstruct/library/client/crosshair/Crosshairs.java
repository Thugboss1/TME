// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.crosshair;

import slimeknights.tconstruct.library.Util;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface Crosshairs
{
    public static final Crosshair SQUARE = new Crosshair(Util.getResource("textures/gui/crosshair/square.png"));
    public static final Crosshair X = new CrosshairTriangle(Util.getResource("textures/gui/crosshair/x.png"));
    public static final Crosshair INVERSE = new CrosshairTriangle(Util.getResource("textures/gui/crosshair/inverse.png"));
    public static final Crosshair PLUS = new Crosshair(Util.getResource("textures/gui/crosshair/plus.png"));
    public static final Crosshair T = new CrosshairInverseT(Util.getResource("textures/gui/crosshair/t.png"), 15);
}
