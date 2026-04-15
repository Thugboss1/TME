// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Random;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.entity.EntityChaosGuardian;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

@SideOnly(Side.CLIENT)
public class LayerCHaosGuardianDeath implements LayerRenderer<EntityChaosGuardian>
{
    public void doRenderLayer(final EntityChaosGuardian entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (entitylivingbaseIn.deathTicks > 0) {
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder vertexbuffer = tessellator.func_178180_c();
            RenderHelper.func_74518_a();
            final float f = (entitylivingbaseIn.deathTicks + partialTicks) / 200.0f;
            float f2 = 0.0f;
            if (f > 0.8f) {
                f2 = (f - 0.8f) / 0.2f;
            }
            final Random random = new Random(432L);
            GlStateManager.func_179090_x();
            GlStateManager.func_179103_j(7425);
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
            GlStateManager.func_179118_c();
            GlStateManager.func_179089_o();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, -1.0f, -2.0f);
            for (int i = 0; i < (f + f * f) / 2.0f * 60.0f; ++i) {
                GlStateManager.func_179114_b(random.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(random.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(random.nextFloat() * 360.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(random.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(random.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(random.nextFloat() * 360.0f + f * 90.0f, 0.0f, 0.0f, 1.0f);
                final float f3 = random.nextFloat() * 20.0f + 5.0f + f2 * 10.0f;
                final float f4 = random.nextFloat() * 2.0f + 1.0f + f2 * 2.0f;
                vertexbuffer.func_181668_a(6, DefaultVertexFormats.field_181706_f);
                vertexbuffer.func_181662_b(0.0, 0.0, 0.0).func_181669_b(255, 255, 255, (int)(255.0f * (1.0f - f2))).func_181675_d();
                vertexbuffer.func_181662_b(-0.866 * f4, (double)f3, (double)(-0.5f * f4)).func_181669_b(255, 0, 255, 0).func_181675_d();
                vertexbuffer.func_181662_b(0.866 * f4, (double)f3, (double)(-0.5f * f4)).func_181669_b(255, 0, 255, 0).func_181675_d();
                vertexbuffer.func_181662_b(0.0, (double)f3, (double)(1.0f * f4)).func_181669_b(255, 0, 255, 0).func_181675_d();
                vertexbuffer.func_181662_b(-0.866 * f4, (double)f3, (double)(-0.5f * f4)).func_181669_b(255, 0, 255, 0).func_181675_d();
                tessellator.func_78381_a();
            }
            GlStateManager.func_179121_F();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179129_p();
            GlStateManager.func_179084_k();
            GlStateManager.func_179103_j(7424);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179098_w();
            GlStateManager.func_179141_d();
            RenderHelper.func_74519_b();
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
}
