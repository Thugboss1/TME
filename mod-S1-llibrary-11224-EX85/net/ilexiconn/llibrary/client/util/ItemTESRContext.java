// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.util;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public enum ItemTESRContext
{
    INSTANCE;
    
    @Nonnull
    private ItemStack currentStack;
    @Nonnull
    private ItemCameraTransforms.TransformType currentTransform;
    
    private ItemTESRContext() {
        this.currentStack = ItemStack.field_190927_a;
        this.currentTransform = ItemCameraTransforms.TransformType.GROUND;
    }
    
    public void provideStackContext(@Nonnull final ItemStack stack) {
        this.currentStack = stack;
    }
    
    public void providePerspectiveContext(@Nonnull final ItemCameraTransforms.TransformType transform) {
        this.currentTransform = transform;
    }
    
    @Nonnull
    public ItemStack getCurrentStack() {
        return this.currentStack;
    }
    
    @Nonnull
    public ItemCameraTransforms.TransformType getCurrentTransform() {
        return this.currentTransform;
    }
}
