// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import com.meteor.extrabotany.common.entity.EntitySplashGrenade;
import net.minecraft.client.renderer.entity.Render;

public class RenderSplashGrenade extends Render<EntitySplashGrenade>
{
    public RenderSplashGrenade(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(@Nonnull final EntitySplashGrenade entity, final double x, final double y, final double z, final float par8, final float par9) {
        GlStateManager.func_179094_E();
        this.func_180548_c((Entity)entity);
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179091_B();
        final TextureAtlasSprite textureatlassprite = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178087_a(entity.getPotion().func_77973_b(), entity.getPotion().func_77960_j());
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        final float f = textureatlassprite.func_94209_e();
        final float f2 = textureatlassprite.func_94212_f();
        final float f3 = textureatlassprite.func_94206_g();
        final float f4 = textureatlassprite.func_94210_h();
        final float f5 = 1.0f;
        final float f6 = 0.5f;
        final float f7 = 0.25f;
        GlStateManager.func_179114_b(180.0f - this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(((this.field_76990_c.field_78733_k.field_74320_O == 2) ? -1 : 1) * -this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        if (this.field_188301_f) {
            GlStateManager.func_179142_g();
            GlStateManager.func_187431_e(this.func_188298_c((Entity)entity));
        }
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        bufferbuilder.func_181662_b(-0.5, -0.25, 0.0).func_187315_a((double)f, (double)f4).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        bufferbuilder.func_181662_b(0.5, -0.25, 0.0).func_187315_a((double)f2, (double)f4).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        bufferbuilder.func_181662_b(0.5, 0.75, 0.0).func_187315_a((double)f2, (double)f3).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        bufferbuilder.func_181662_b(-0.5, 0.75, 0.0).func_187315_a((double)f, (double)f3).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        tessellator.func_78381_a();
        if (this.field_188301_f) {
            GlStateManager.func_187417_n();
            GlStateManager.func_179119_h();
        }
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, par8, par9);
    }
    
    @Nonnull
    protected ResourceLocation getEntityTexture(@Nonnull final EntitySplashGrenade entity) {
        return TextureMap.field_110575_b;
    }
}
