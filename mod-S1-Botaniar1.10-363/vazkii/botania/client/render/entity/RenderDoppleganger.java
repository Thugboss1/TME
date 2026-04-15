// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.entity;

import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityLiving;
import vazkii.botania.client.core.helper.ShaderHelper;
import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.entity.RenderManager;
import vazkii.botania.api.internal.ShaderCallback;
import vazkii.botania.common.entity.EntityDoppleganger;
import net.minecraft.client.renderer.entity.RenderBiped;

public class RenderDoppleganger extends RenderBiped<EntityDoppleganger>
{
    public static final float DEFAULT_GRAIN_INTENSITY = 0.05f;
    public static final float DEFAULT_DISFIGURATION = 0.025f;
    public static float grainIntensity;
    public static float disfiguration;
    public static final ShaderCallback callback;
    public static final ShaderCallback defaultCallback;
    
    public RenderDoppleganger(final RenderManager renderManager) {
        super(renderManager, (ModelBiped)new ModelPlayer(0.0f, false), 0.0f);
    }
    
    public void doRender(@Nonnull final EntityDoppleganger dopple, final double par2, final double par4, final double par6, final float par8, final float par9) {
        final int invulTime = dopple.getInvulTime();
        if (invulTime > 0) {
            RenderDoppleganger.grainIntensity = ((invulTime > 20) ? 1.0f : (invulTime * 0.05f));
            RenderDoppleganger.disfiguration = RenderDoppleganger.grainIntensity * 0.3f;
        }
        else {
            RenderDoppleganger.disfiguration = (0.025f + dopple.field_70737_aN * 0.0425f) / 2.0f;
            RenderDoppleganger.grainIntensity = 0.05f + dopple.field_70737_aN * 0.085f;
        }
        ShaderHelper.useShader(ShaderHelper.doppleganger, RenderDoppleganger.callback);
        super.func_76986_a((EntityLiving)dopple, par2, par4, par6, par8, par9);
        ShaderHelper.releaseShader();
    }
    
    @Nonnull
    protected ResourceLocation getEntityTexture(@Nonnull final EntityDoppleganger entity) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (!(mc.func_175606_aa() instanceof AbstractClientPlayer)) {
            return DefaultPlayerSkin.func_177335_a();
        }
        return ((AbstractClientPlayer)mc.func_175606_aa()).func_110306_p();
    }
    
    static {
        RenderDoppleganger.grainIntensity = 0.05f;
        RenderDoppleganger.disfiguration = 0.025f;
        callback = (shader -> {
            final int disfigurationUniform = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"disfiguration");
            ARBShaderObjects.glUniform1fARB(disfigurationUniform, RenderDoppleganger.disfiguration);
            final int grainIntensityUniform = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"grainIntensity");
            ARBShaderObjects.glUniform1fARB(grainIntensityUniform, RenderDoppleganger.grainIntensity);
            return;
        });
        defaultCallback = (shader -> {
            final int disfigurationUniform2 = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"disfiguration");
            ARBShaderObjects.glUniform1fARB(disfigurationUniform2, 0.025f);
            final int grainIntensityUniform2 = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"grainIntensity");
            ARBShaderObjects.glUniform1fARB(grainIntensityUniform2, 0.05f);
        });
    }
}
