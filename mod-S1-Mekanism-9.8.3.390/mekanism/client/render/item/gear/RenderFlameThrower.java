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
import mekanism.client.model.ModelFlamethrower;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.client.render.item.MekanismItemStackRenderer;

@SideOnly(Side.CLIENT)
public class RenderFlameThrower extends MekanismItemStackRenderer
{
    private static ModelFlamethrower flamethrower;
    public static ItemLayerWrapper model;
    
    @Override
    protected void renderBlockSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
    }
    
    @Override
    protected void renderItemSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(160.0f, 0.0f, 0.0f, 1.0f);
        MekanismRenderer.bindTexture(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "Flamethrower.png"));
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 0.0f, 0.0f, 1.0f);
        if (transformType == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND || transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND || transformType == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND || transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND) {
            if (transformType == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND) {
                GlStateManager.func_179114_b(55.0f, 0.0f, 1.0f, 0.0f);
            }
            else if (transformType == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND) {
                GlStateManager.func_179114_b(-160.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(30.0f, 1.0f, 0.0f, 0.0f);
            }
            else if (transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND) {
                GlStateManager.func_179109_b(0.0f, 0.7f, 0.0f);
                GlStateManager.func_179114_b(75.0f, 0.0f, 1.0f, 0.0f);
            }
            else {
                GlStateManager.func_179109_b(-0.5f, 0.7f, 0.0f);
            }
            GlStateManager.func_179152_a(2.5f, 2.5f, 2.5f);
            GlStateManager.func_179109_b(0.0f, -1.0f, -0.5f);
        }
        else if (transformType == ItemCameraTransforms.TransformType.GUI) {
            GlStateManager.func_179109_b(-0.6f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(45.0f, 0.0f, 1.0f, 0.0f);
        }
        RenderFlameThrower.flamethrower.render(0.0625f);
        GlStateManager.func_179121_F();
    }
    
    @Nonnull
    @Override
    protected ItemCameraTransforms.TransformType getTransform(@Nonnull final ItemStack stack) {
        return RenderFlameThrower.model.getTransform();
    }
    
    static {
        RenderFlameThrower.flamethrower = new ModelFlamethrower();
    }
}
