// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelSlime;
import net.minecraft.client.model.ModelBase;
import com.buuz135.industrial.entity.EntityPinkSlime;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class LayerPinkGel implements LayerRenderer<EntityPinkSlime>
{
    private final RenderPinkSlime slimeRenderer;
    private final ModelBase slimeModel;
    
    public LayerPinkGel(final RenderPinkSlime slimeRenderer) {
        this.slimeModel = (ModelBase)new ModelSlime(0);
        this.slimeRenderer = slimeRenderer;
    }
    
    public void doRenderLayer(final EntityPinkSlime entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (!entitylivingbaseIn.func_82150_aj()) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179108_z();
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            this.slimeModel.func_178686_a(this.slimeRenderer.func_177087_b());
            if (entitylivingbaseIn.func_145818_k_() && RenderPinkSlime.NAMES.contains(entitylivingbaseIn.func_145748_c_().func_150260_c().toLowerCase())) {
                final float speed = 72.0f;
                final int hsb = (int)(entitylivingbaseIn.field_70170_p.func_82737_E() % speed);
                final Color color = Color.getHSBColor(hsb / speed, 0.75f, 0.75f);
                GlStateManager.func_179131_c(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, 1.0f);
            }
            this.slimeModel.func_78088_a((Entity)entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            GlStateManager.func_179084_k();
            GlStateManager.func_179133_A();
        }
    }
    
    public boolean func_177142_b() {
        return true;
    }
}
