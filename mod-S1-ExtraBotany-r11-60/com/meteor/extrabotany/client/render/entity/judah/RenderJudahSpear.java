// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity.judah;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.ShaderHelper;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import com.meteor.extrabotany.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import com.meteor.extrabotany.common.entity.judah.EntityJudahSpear;
import net.minecraft.client.renderer.entity.Render;

public class RenderJudahSpear extends Render<EntityJudahSpear>
{
    public RenderJudahSpear(final RenderManager renderManager) {
        super(renderManager);
        this.field_76989_e = 0.0f;
    }
    
    public void doRender(@Nonnull final EntityJudahSpear weapon, final double par2, final double par4, final double par6, final float par8, final float par9) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)par2 - 0.05f, (float)par4, (float)par6 + 1.15f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179094_E();
        final float s = 1.0f;
        GlStateManager.func_179152_a(s, s, s);
        GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(135.0f, 0.0f, 0.0f, 1.0f);
        final int c = (weapon.getRotation() == 180.0f) ? 1 : 0;
        final int meta = weapon.getType().ordinal() * 2 + c;
        final TextureAtlasSprite icon = MiscellaneousIcons.INSTANCE.spearIcons[meta];
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final float f = icon.func_94209_e();
        final float f2 = icon.func_94212_f();
        final float f3 = icon.func_94206_g();
        final float f4 = icon.func_94210_h();
        GlStateManager.func_179152_a(1.8f, 1.8f, 1.8f);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        GlStateManager.func_179140_f();
        IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.0625f);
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
    protected ResourceLocation getEntityTexture(@Nonnull final EntityJudahSpear entity) {
        return TextureMap.field_110575_b;
    }
}
