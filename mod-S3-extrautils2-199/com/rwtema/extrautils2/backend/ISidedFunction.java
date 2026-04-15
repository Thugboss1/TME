// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface ISidedFunction<F, T>
{
    @SideOnly(Side.SERVER)
    T applyServer(final F p0);
    
    @SideOnly(Side.CLIENT)
    T applyClient(final F p0);
}
