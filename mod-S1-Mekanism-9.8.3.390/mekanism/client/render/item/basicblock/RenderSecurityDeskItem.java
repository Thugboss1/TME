// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item.basicblock;

import net.minecraft.client.Minecraft;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.client.model.ModelSecurityDesk;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderSecurityDeskItem
{
    private static ModelSecurityDesk securityDesk;
    
    public static void renderStack(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        if (transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND) {
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        }
        else {
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        }
        GlStateManager.func_179152_a(0.8f, 0.8f, 0.8f);
        GlStateManager.func_179109_b(0.0f, -0.8f, 0.0f);
        MekanismRenderer.bindTexture(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "SecurityDesk.png"));
        RenderSecurityDeskItem.securityDesk.render(0.0625f, Minecraft.func_71410_x().field_71446_o);
    }
    
    static {
        RenderSecurityDeskItem.securityDesk = new ModelSecurityDesk();
    }
}
