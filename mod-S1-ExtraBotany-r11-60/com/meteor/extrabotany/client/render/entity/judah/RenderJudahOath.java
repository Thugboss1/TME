// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity.judah;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.ShaderHelper;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import com.meteor.extrabotany.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.common.entity.judah.EntityJudahOath;
import net.minecraft.client.renderer.entity.Render;

public class RenderJudahOath extends Render<EntityJudahOath>
{
    private static final ResourceLocation texture;
    
    public RenderJudahOath(final RenderManager renderManager) {
        super(renderManager);
        this.field_76989_e = 0.0f;
    }
    
    public void doRender(@Nonnull final EntityJudahOath weapon, final double par2, final double par4, final double par6, final float par8, final float par9) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)par2, (float)par4 + 3.0f, (float)par6);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179114_b(weapon.getRotation(), 0.0f, 1.0f, 0.0f);
        float s = 1.65f;
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        GlStateManager.func_179140_f();
        final float rz = 180.0f;
        final float rx = 0.0f;
        final float ry = 0.0f;
        final float mul = 1.6f;
        s *= mul;
        final float sr = 1.0f / s;
        final TextureAtlasSprite icon = MiscellaneousIcons.INSTANCE.judahIcons[weapon.getType().getMetadata()];
        final float f = icon.func_94209_e();
        final float f2 = icon.func_94212_f();
        final float f3 = icon.func_94206_g();
        final float f4 = icon.func_94210_h();
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179152_a(s, s, s);
        IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.0625f);
        GlStateManager.func_179152_a(sr, sr, sr);
        GlStateManager.func_179114_b(-ry, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(-1.0f, 1.0f, 1.0f);
        GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179152_a(s, s, s);
        IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.0625f);
        GlStateManager.func_179152_a(sr, sr, sr);
        GlStateManager.func_179114_b(-ry, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
        GlStateManager.func_179129_p();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ShaderHelper.releaseShader();
        GlStateManager.func_179145_e();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
    }
    
    @Nonnull
    protected ResourceLocation getEntityTexture(@Nonnull final EntityJudahOath entity) {
        return TextureMap.field_110575_b;
    }
    
    static {
        texture = new ResourceLocation("extrabotany:textures/model/base.png");
    }
}
