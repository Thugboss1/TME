// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.client.renderer.entity;

import noppes.npcs.LogWriter;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import noppes.npcs.client.model.ModelWrapper;

public class NPCRendererHelper
{
    private static final ModelWrapper wrapper;
    
    public static String getTexture(final RenderLivingBase render, final Entity entity) {
        final ResourceLocation location = render.func_110775_a(entity);
        if (location != null) {
            return location.toString();
        }
        return TextureMap.field_174945_f.toString();
    }
    
    public static void preRenderCallback(final EntityLivingBase entity, final float f, final RenderLivingBase render) {
        render.func_77041_b(entity, f);
    }
    
    public static void renderModel(final EntityLivingBase entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final RenderLivingBase render, final ModelBase main, final ResourceLocation resource) {
        NPCRendererHelper.wrapper.mainModelOld = render.field_77045_g;
        if (!(main instanceof ModelWrapper)) {
            NPCRendererHelper.wrapper.wrapped = main;
            NPCRendererHelper.wrapper.texture = resource;
            render.field_77045_g = NPCRendererHelper.wrapper;
        }
        try {
            render.func_77036_a(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
        }
        catch (final Exception e) {
            LogWriter.except(e);
        }
        render.field_77045_g = NPCRendererHelper.wrapper.mainModelOld;
    }
    
    public static float handleRotationFloat(final EntityLivingBase entity, final float par2, final RenderLivingBase renderEntity) {
        return renderEntity.func_77044_a(entity, par2);
    }
    
    public static void drawLayers(final EntityLivingBase entity, final float p_177093_2_, final float p_177093_3_, final float p_177093_4_, final float p_177093_5_, final float p_177093_6_, final float p_177093_7_, final float p_177093_8_, final RenderLivingBase renderEntity) {
        renderEntity.func_177093_a(entity, p_177093_2_, p_177093_3_, p_177093_4_, p_177093_5_, p_177093_6_, p_177093_7_, p_177093_8_);
    }
    
    static {
        wrapper = new ModelWrapper();
    }
}
