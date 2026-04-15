// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

public interface IScreenPart
{
    void setScreen(final Screen p0);
    
    Screen getScreen();
    
    void updateData();
    
    void updateTileEntity();
}
