// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item.machine;

import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.client.model.ModelSeismicVibrator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderSeismicVibratorItem
{
    private static ModelSeismicVibrator seismicVibrator;
    
    public static void renderStack(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179152_a(0.6f, 0.6f, 0.6f);
        GlStateManager.func_179109_b(0.0f, -0.55f, 0.0f);
        MekanismRenderer.bindTexture(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "SeismicVibrator.png"));
        RenderSeismicVibratorItem.seismicVibrator.render(0.0625f);
    }
    
    static {
        RenderSeismicVibratorItem.seismicVibrator = new ModelSeismicVibrator();
    }
}
