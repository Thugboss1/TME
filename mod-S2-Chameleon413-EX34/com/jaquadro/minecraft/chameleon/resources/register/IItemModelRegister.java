// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.resources.register;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.item.Item;

public interface IItemModelRegister
{
    Item getItem();
    
    List<ItemStack> getItemVariants();
    
    IBakedModel getModel(final ItemStack p0, final IBakedModel p1);
}
