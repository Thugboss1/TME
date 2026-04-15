// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class SubTypeItemRenderer<TYPE> extends MekanismItemStackRenderer
{
    @Nullable
    protected abstract ItemLayerWrapper getModel(final TYPE p0);
    
    @Nullable
    protected abstract TYPE getType(@Nonnull final ItemStack p0);
    
    @Nonnull
    @Override
    protected ItemCameraTransforms.TransformType getTransform(@Nonnull final ItemStack stack) {
        final TYPE type = this.getType(stack);
        if (type == null) {
            return ItemCameraTransforms.TransformType.NONE;
        }
        final ItemLayerWrapper model = this.getModel(type);
        if (model == null) {
            return ItemCameraTransforms.TransformType.NONE;
        }
        return model.getTransform();
    }
}
