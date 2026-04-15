// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip.own;

public interface ITooltipProviderHC
{
    boolean isTooltipDirty();
    
    void setTooltipDirty(final boolean p0);
    
    void addInformation(final ITooltip p0);
}
