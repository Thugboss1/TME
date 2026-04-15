// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item;

import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;

@SideOnly(Side.CLIENT)
public abstract class MekanismItemStackRenderer extends TileEntityItemStackRenderer
{
    protected abstract void renderBlockSpecific(@Nonnull final ItemStack p0, final ItemCameraTransforms.TransformType p1);
    
    protected abstract void renderItemSpecific(@Nonnull final ItemStack p0, final ItemCameraTransforms.TransformType p1);
    
    @Nonnull
    protected abstract ItemCameraTransforms.TransformType getTransform(@Nonnull final ItemStack p0);
    
    protected boolean earlyExit() {
        return false;
    }
    
    protected void renderWithTransform(@Nonnull final ItemStack stack) {
        final ItemCameraTransforms.TransformType transformType = this.getTransform(stack);
        if (transformType == ItemCameraTransforms.TransformType.GUI) {
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        }
        this.renderBlockSpecific(stack, transformType);
        if (!this.earlyExit()) {
            if (transformType == ItemCameraTransforms.TransformType.GUI) {
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            }
            else {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            }
            this.renderItemSpecific(stack, transformType);
        }
    }
    
    public void func_179022_a(@Nonnull final ItemStack stack) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final MekanismRenderer.RenderState renderState = MekanismRenderer.pauseRenderer(tessellator);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        this.renderWithTransform(stack);
        GlStateManager.func_179121_F();
        MekanismRenderer.resumeRenderer(tessellator, renderState);
    }
}
