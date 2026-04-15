// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.item;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IItemRender
{
    void renderItem(final ItemStack p0);
    
    default void renderItem(final ItemStack stack, final IBakedModel bakedmodel, final ItemCameraTransforms.TransformType transform) {
    }
}
