// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model.mc;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.block.model.IBakedModel;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;

public interface ISimplifiedModel
{
    @Nonnull
    ResourceLocation getTexture();
    
    void renderModel(final float p0);
    
    void postRender();
    
    ItemCameraTransforms getCameraTransforms();
    
    Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType p0, final Pair<? extends IBakedModel, Matrix4f> p1);
    
    boolean useVanillaCameraTransform();
    
    void handleBlockState(@Nullable final IBlockState p0, @Nullable final EnumFacing p1, final long p2);
    
    void handleItemState(final ItemStack p0, final World p1, final EntityLivingBase p2);
}
