// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.render.item;

import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.generators.client.model.ModelAdvancedSolarGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderAdvancedSolarGeneratorItem
{
    private static ModelAdvancedSolarGenerator advancedSolarGenerator;
    
    public static void renderStack(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        MekanismRenderer.bindTexture(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "AdvancedSolarGenerator.png"));
        RenderAdvancedSolarGeneratorItem.advancedSolarGenerator.render(0.022f);
    }
    
    static {
        RenderAdvancedSolarGeneratorItem.advancedSolarGenerator = new ModelAdvancedSolarGenerator();
    }
}
