// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item.machine;

import net.minecraft.client.Minecraft;
import mekanism.common.util.ItemDataUtils;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.client.model.ModelResistiveHeater;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderResistiveHeaterItem
{
    private static ModelResistiveHeater resistiveHeater;
    
    public static void renderStack(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179109_b(0.05f, -0.96f, 0.05f);
        MekanismRenderer.bindTexture(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "ResistiveHeater.png"));
        RenderResistiveHeaterItem.resistiveHeater.render(0.0625f, ItemDataUtils.getDouble(stack, "energyStored") > 0.0, Minecraft.func_71410_x().field_71446_o, true);
    }
    
    static {
        RenderResistiveHeaterItem.resistiveHeater = new ModelResistiveHeater();
    }
}
