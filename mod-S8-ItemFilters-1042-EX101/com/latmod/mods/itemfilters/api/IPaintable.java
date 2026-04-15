// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.api;

import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;

public interface IPaintable
{
    void paint(final IBlockState p0, final EnumFacing p1, final boolean p2);
    
    IBlockState getPaint();
}
