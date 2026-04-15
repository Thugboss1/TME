// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.render;

import java.util.HashMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;

public class TESRBase<T extends TileEntity> extends TileEntitySpecialRenderer<T>
{
    protected static Map<ItemStack, IBakedModel> itemModelCache;
    private boolean isLightSet;
    private float lastBrightnessX;
    private float lastBrightnessY;
    
    public TESRBase() {
        this.isLightSet = false;
        this.lastBrightnessX = 0.0f;
        this.lastBrightnessY = 0.0f;
    }
    
    public void func_192841_a(final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
    }
    
    public void renderItem(final ItemStack stack) {
        if (!stack.func_190926_b()) {
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
        }
    }
    
    public static IBakedModel getStackModel(final ItemStack stack) {
        if (stack.func_190926_b()) {
            throw new IllegalArgumentException("BrandonsCore:TESRBase#getStackModel Someone attempted to get the model from a null itemstack! ");
        }
        return TESRBase.itemModelCache.computeIfAbsent(stack, stack1 -> Minecraft.func_71410_x().func_175599_af().func_184393_a(stack, (World)null, (EntityLivingBase)null));
    }
    
    public void setLighting(final float light) {
        if (!this.isLightSet) {
            this.lastBrightnessX = OpenGlHelper.lastBrightnessX;
            this.lastBrightnessY = OpenGlHelper.lastBrightnessY;
            this.isLightSet = true;
        }
        GlStateManager.func_179140_f();
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, light, light);
    }
    
    public void resetLighting() {
        if (this.isLightSet) {
            this.isLightSet = false;
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, this.lastBrightnessX, this.lastBrightnessY);
        }
        GlStateManager.func_179145_e();
    }
    
    public void translateScaleTranslate(final double translate, final double x, final double y, final double z) {
        GlStateManager.func_179137_b(translate, translate, translate);
        GlStateManager.func_179139_a(x, y, z);
        GlStateManager.func_179137_b(-translate, -translate, -translate);
    }
    
    public void translateRotateTranslate(final double translate, final float angle, final float x, final float y, final float z) {
        GlStateManager.func_179137_b(translate, translate, translate);
        GlStateManager.func_179114_b(angle, x, y, z);
        GlStateManager.func_179137_b(-translate, -translate, -translate);
    }
    
    public void preRenderFancy() {
        GlStateManager.func_187421_b(3553, 10242, 10497);
        GlStateManager.func_187421_b(3553, 10243, 10497);
        GlStateManager.func_179129_p();
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
    }
    
    public void midRenderFancy() {
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179132_a(false);
    }
    
    public void postRenderFancy() {
        GlStateManager.func_179098_w();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179084_k();
    }
    
    static {
        TESRBase.itemModelCache = new HashMap<ItemStack, IBakedModel>();
    }
}
