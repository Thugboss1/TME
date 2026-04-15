// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.resources.register;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import java.util.List;

public interface IBlockModelRegister
{
    List<IBlockState> getBlockStates();
    
    IBakedModel getModel(final IBlockState p0, final IBakedModel p1);
}
