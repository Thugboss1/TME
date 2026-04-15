// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.render.item;

import net.minecraft.client.Minecraft;
import mekanism.common.util.ItemDataUtils;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.generators.client.model.ModelHeatGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderHeatGeneratorItem
{
    private static ModelHeatGenerator heatGenerator;
    
    public static void renderStack(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        MekanismRenderer.bindTexture(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "HeatGenerator.png"));
        RenderHeatGeneratorItem.heatGenerator.render(0.0625f, ItemDataUtils.getDouble(stack, "energyStored") > 0.0, Minecraft.func_71410_x().field_71446_o);
    }
    
    static {
        RenderHeatGeneratorItem.heatGenerator = new ModelHeatGenerator();
    }
}
