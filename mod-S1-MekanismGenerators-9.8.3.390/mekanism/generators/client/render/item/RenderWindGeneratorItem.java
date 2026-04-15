// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.render.item;

import net.minecraft.client.Minecraft;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.generators.client.model.ModelWindGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderWindGeneratorItem
{
    private static ModelWindGenerator windGenerator;
    private static int angle;
    private static float lastTicksUpdated;
    
    public static void renderStack(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        if (transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND || transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND) {
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, 0.4f, 0.0f);
            if (transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND) {
                GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
            }
            else {
                GlStateManager.func_179114_b(45.0f, 0.0f, 1.0f, 0.0f);
            }
            GlStateManager.func_179114_b(50.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
            GlStateManager.func_179109_b(0.0f, -0.4f, 0.0f);
        }
        else {
            if (transformType == ItemCameraTransforms.TransformType.GUI) {
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            }
            else if (transformType == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND) {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            }
            GlStateManager.func_179109_b(0.0f, 0.4f, 0.0f);
        }
        MekanismRenderer.bindTexture(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "WindGenerator.png"));
        if (RenderWindGeneratorItem.lastTicksUpdated != Minecraft.func_71410_x().func_184121_ak()) {
            RenderWindGeneratorItem.angle = (RenderWindGeneratorItem.angle + 2) % 360;
            RenderWindGeneratorItem.lastTicksUpdated = Minecraft.func_71410_x().func_184121_ak();
        }
        RenderWindGeneratorItem.windGenerator.render(0.016f, RenderWindGeneratorItem.angle);
        GlStateManager.func_179121_F();
    }
    
    static {
        RenderWindGeneratorItem.windGenerator = new ModelWindGenerator();
        RenderWindGeneratorItem.angle = 0;
        RenderWindGeneratorItem.lastTicksUpdated = 0.0f;
    }
}
