// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity.gaia;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import com.meteor.extrabotany.client.model.ModelVoidHerrscher;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.common.entity.gaia.EntityVoidHerrscher;
import net.minecraft.client.renderer.entity.RenderBiped;

public class RenderVoidHerrscher extends RenderBiped<EntityVoidHerrscher>
{
    private static final ResourceLocation GAIA_TEXTURES;
    private static final ResourceLocation WING_TEXTURES;
    private final ModelVoidHerrscher model;
    
    public RenderVoidHerrscher(final RenderManager renderManager) {
        super(renderManager, (ModelBiped)new ModelVoidHerrscher(0.0f), 0.0f);
        this.model = new ModelVoidHerrscher(0.0f);
    }
    
    public void doRender(@Nonnull final EntityVoidHerrscher dopple, final double par2, final double par4, final double par6, final float par8, final float partialTicks) {
        super.func_76986_a((EntityLiving)dopple, par2, par4, par6, par8, partialTicks);
    }
    
    @Nonnull
    protected ResourceLocation getEntityTexture(@Nonnull final EntityVoidHerrscher entity) {
        return RenderVoidHerrscher.WING_TEXTURES;
    }
    
    static {
        GAIA_TEXTURES = new ResourceLocation("extrabotany:textures/entity/voidherrscher.png");
        WING_TEXTURES = new ResourceLocation("extrabotany:textures/entity/wing.png");
    }
}
