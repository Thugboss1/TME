// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item.gear;

import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.client.render.item.ItemLayerWrapper;
import mekanism.client.model.ModelFreeRunners;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.client.render.item.MekanismItemStackRenderer;

@SideOnly(Side.CLIENT)
public class RenderFreeRunners extends MekanismItemStackRenderer
{
    private static ModelFreeRunners freeRunners;
    public static ItemLayerWrapper model;
    
    @Override
    protected void renderBlockSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
    }
    
    @Override
    protected void renderItemSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(90.0f, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
        GlStateManager.func_179109_b(0.2f, -1.43f, 0.12f);
        MekanismRenderer.bindTexture(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "FreeRunners.png"));
        RenderFreeRunners.freeRunners.render(0.0625f);
        GlStateManager.func_179121_F();
    }
    
    @Nonnull
    @Override
    protected ItemCameraTransforms.TransformType getTransform(@Nonnull final ItemStack stack) {
        return RenderFreeRunners.model.getTransform();
    }
    
    static {
        RenderFreeRunners.freeRunners = new ModelFreeRunners();
    }
}
