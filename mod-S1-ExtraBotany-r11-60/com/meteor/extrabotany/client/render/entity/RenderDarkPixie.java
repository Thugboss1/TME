// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity;

import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLiving;
import vazkii.botania.client.core.helper.ShaderHelper;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.client.ClientProxy;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelBase;
import vazkii.botania.client.model.ModelPixie;
import net.minecraft.client.renderer.entity.RenderManager;
import vazkii.botania.api.internal.ShaderCallback;
import com.meteor.extrabotany.common.entity.EntityDarkPixie;
import net.minecraft.client.renderer.entity.RenderLiving;

public class RenderDarkPixie extends RenderLiving<EntityDarkPixie>
{
    final ShaderCallback callback;
    
    public RenderDarkPixie(final RenderManager renderManager) {
        super(renderManager, (ModelBase)new ModelPixie(), 0.25f);
        this.callback = (shader -> {
            final int disfigurationUniform = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"disfiguration");
            ARBShaderObjects.glUniform1fARB(disfigurationUniform, 0.025f);
            final int grainIntensityUniform = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"grainIntensity");
            ARBShaderObjects.glUniform1fARB(grainIntensityUniform, 0.05f);
        });
        this.field_76989_e = 0.0f;
    }
    
    @Nonnull
    protected ResourceLocation getEntityTexture(@Nonnull final EntityDarkPixie entity) {
        if (ClientProxy.halloween && ConfigHandler.ENABLE_FEATURES) {
            return new ResourceLocation("extrabotany:textures/entity/darkpixie_pumpkin.png");
        }
        return new ResourceLocation("extrabotany:textures/entity/darkpixie.png");
    }
    
    public void doRender(@Nonnull final EntityDarkPixie pixie, final double par2, final double par4, final double par6, final float par8, final float par9) {
        if (pixie.getType() == 1) {
            ShaderHelper.useShader(ShaderHelper.doppleganger, this.callback);
        }
        super.func_76986_a((EntityLiving)pixie, par2, par4, par6, par8, par9);
        if (pixie.getType() == 1) {
            ShaderHelper.releaseShader();
        }
    }
    
    protected int setPixieBrightness(final EntityDarkPixie par1EntityPixie, final int par2, final float par3) {
        if (par2 != 0) {
            return -1;
        }
        this.func_110776_a(this.getEntityTexture(par1EntityPixie));
        final float f1 = 1.0f;
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179112_b(1, 1);
        if (par1EntityPixie.func_82150_aj()) {
            GlStateManager.func_179132_a(false);
        }
        else {
            GlStateManager.func_179132_a(true);
        }
        final char c0 = '\uf0f0';
        final int j = c0 % 65536;
        final int k = c0 / 65536;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, j / 1.0f, k / 1.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, f1);
        return 1;
    }
}
