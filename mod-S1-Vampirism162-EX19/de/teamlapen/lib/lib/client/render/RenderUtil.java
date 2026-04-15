// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderUtil
{
    public static <T extends EntityLivingBase> void renderGlowing(final RenderLivingBase<T> render, final ModelRenderer modelPart, final ResourceLocation texture, final float brightness, final T entity, final float scale) {
        render.func_110776_a(texture);
        startGlowing(entity.func_82150_aj(), brightness);
        modelPart.func_78785_a(scale);
        endGlowing(entity.func_70070_b());
    }
    
    public static <T extends EntityLivingBase> void renderGlowing(final RenderLivingBase<T> render, final ResourceLocation texture, final float brightness, final T entity, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        render.func_110776_a(texture);
        render.func_110776_a(texture);
        startGlowing(entity.func_82150_aj(), brightness);
        render.func_177087_b().func_78088_a((Entity)entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        endGlowing(entity.func_70070_b());
    }
    
    private static void startGlowing(final boolean entityInvisible, final float brightness) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179141_d();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
        if (entityInvisible) {
            GlStateManager.func_179132_a(false);
        }
        else {
            GlStateManager.func_179132_a(true);
        }
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, brightness, 0.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71460_t.func_191514_d(true);
    }
    
    private static void endGlowing(final int brightnessForRender) {
        Minecraft.func_71410_x().field_71460_t.func_191514_d(false);
        final int i = brightnessForRender;
        final int j = i % 65536;
        final int k = i / 65536;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)j, (float)k);
        GlStateManager.func_179084_k();
    }
}
