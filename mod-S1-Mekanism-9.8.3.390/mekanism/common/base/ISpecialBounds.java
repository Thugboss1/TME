// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraft.block.Block;

public interface ISpecialBounds
{
    void setRenderBounds(final Block p0, final int p1);
    
    boolean doDefaultBoundSetting(final int p0);
}
