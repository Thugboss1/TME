// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IWidgetMouseInput extends IWidget
{
    @SideOnly(Side.CLIENT)
    void mouseClicked(final int p0, final int p1, final int p2, final boolean p3);
    
    @SideOnly(Side.CLIENT)
    void mouseReleased(final int p0, final int p1, final int p2, final boolean p3);
    
    @SideOnly(Side.CLIENT)
    void mouseClickMove(final int p0, final int p1, final int p2, final long p3, final boolean p4);
    
    @SideOnly(Side.CLIENT)
    void mouseWheelScroll(final int p0, final boolean p1);
    
    @SideOnly(Side.CLIENT)
    void mouseTick(final int p0, final int p1, final boolean p2);
    
    @SideOnly(Side.CLIENT)
    boolean usesMouseWheel();
}
