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
import mekanism.client.model.ModelDigitalMiner;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderDigitalMinerItem
{
    private static ModelDigitalMiner digitalMiner;
    
    public static void renderStack(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        if (transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND) {
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        }
        else if (transformType != ItemCameraTransforms.TransformType.GUI) {
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        }
        GlStateManager.func_179109_b(0.35f, 0.1f, 0.0f);
        MekanismRenderer.bindTexture(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "DigitalMiner.png"));
        RenderDigitalMinerItem.digitalMiner.render(0.022f, ItemDataUtils.getDouble(stack, "energyStored") > 0.0, Minecraft.func_71410_x().field_71446_o, true);
        GlStateManager.func_179121_F();
    }
    
    static {
        RenderDigitalMinerItem.digitalMiner = new ModelDigitalMiner();
    }
}
