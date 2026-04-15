// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.common.entity.EntitySubspace;
import net.minecraft.client.renderer.entity.Render;

public class RenderSubspace extends Render<EntitySubspace>
{
    public ResourceLocation getTexture(final EntitySubspace sub) {
        return new ResourceLocation("extrabotany:textures/misc/subspace_" + Math.floorMod(sub.field_70173_aa, 6) + ".png");
    }
    
    public RenderSubspace(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(@Nonnull final EntitySubspace weapon, final double par2, final double par4, final double par6, final float par8, final float par9) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)par2, (float)par4, (float)par6);
        GlStateManager.func_179114_b(weapon.getRotation(), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179094_E();
        GlStateManager.func_179121_F();
        GlStateManager.func_179129_p();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.getTexture(weapon));
        final Tessellator tes = Tessellator.func_178181_a();
        ShaderHelper.useShader(ShaderHelper.halo);
        GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
        if (weapon.field_70173_aa < weapon.getLiveTicks()) {
            final float s = Math.min(weapon.getSize(), Math.max(0.0f, (weapon.field_70173_aa - weapon.getDelay()) / 10.0f));
            GlStateManager.func_179152_a(s, s, s);
        }
        else {
            final float s = Math.max(0.0f, weapon.getSize() - (weapon.field_70173_aa - weapon.getLiveTicks()) / 5.0f);
            GlStateManager.func_179152_a(s, s, s);
        }
        tes.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
        tes.func_178180_c().func_181662_b(-1.0, 0.0, -1.0).func_187315_a(0.0, 0.0).func_181675_d();
        tes.func_178180_c().func_181662_b(-1.0, 0.0, 1.0).func_187315_a(0.0, 1.0).func_181675_d();
        tes.func_178180_c().func_181662_b(1.0, 0.0, 1.0).func_187315_a(1.0, 1.0).func_181675_d();
        tes.func_178180_c().func_181662_b(1.0, 0.0, -1.0).func_187315_a(1.0, 0.0).func_181675_d();
        tes.func_78381_a();
        ShaderHelper.releaseShader();
        GlStateManager.func_179145_e();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
    }
    
    @Nonnull
    protected ResourceLocation getEntityTexture(@Nonnull final EntitySubspace entity) {
        return TextureMap.field_110575_b;
    }
}
