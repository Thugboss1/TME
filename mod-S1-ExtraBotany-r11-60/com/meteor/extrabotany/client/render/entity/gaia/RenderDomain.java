// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity.gaia;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import java.util.Random;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.common.entity.gaia.EntityDomain;
import net.minecraft.client.renderer.entity.Render;

public class RenderDomain extends Render<EntityDomain>
{
    private static final ResourceLocation flowerweapon;
    
    public RenderDomain(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(@Nonnull final EntityDomain weapon, final double par2, final double par4, final double par6, final float par8, final float par9) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)par2, (float)par4, (float)par6);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179094_E();
        float s = 1.5f;
        GlStateManager.func_179152_a(s, s, s);
        GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(135.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179121_F();
        GlStateManager.func_179129_p();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderDomain.flowerweapon);
        final Tessellator tes = Tessellator.func_178181_a();
        ShaderHelper.useShader(ShaderHelper.halo);
        final Random rand = new Random(weapon.func_110124_au().getMostSignificantBits());
        GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
        s = 2.0f;
        GlStateManager.func_179152_a(s, s, s);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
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
    protected ResourceLocation getEntityTexture(@Nonnull final EntityDomain entity) {
        return TextureMap.field_110575_b;
    }
    
    static {
        flowerweapon = new ResourceLocation("extrabotany:textures/misc/flowerweapon.png");
    }
}
