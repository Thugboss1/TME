// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.entity;

import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.MathHelper;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAGolemOrb;
import net.minecraft.client.renderer.entity.Render;

public class RenderTAGolemOrb extends Render<EntityTAGolemOrb>
{
    public RenderTAGolemOrb(final RenderManager manager) {
        super(manager);
        this.field_76989_e = 0.0f;
    }
    
    public void doRender(final EntityTAGolemOrb entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        GlStateManager.func_179132_a(false);
        this.func_110776_a(TATextures.TC_PARTICLES);
        final double x2 = (1 + entity.field_70173_aa % 6) / 32.0;
        final double x3 = x2 + 0.03125;
        final double y2 = entity.isRed() ? 0.1875 : 0.21875;
        final double y3 = y2 + 0.03125;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.8f);
        GlStateManager.func_179114_b(-this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(((this.field_76990_c.field_78733_k.field_74320_O == 2) ? -1.0f : 1.0f) * this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        final float scale = MathHelper.func_76126_a(entity.field_70173_aa / 5.0f) * 0.2f + 0.2f;
        GlStateManager.func_179152_a(1.0f + scale, 1.0f + scale, 1.0f + scale);
        final int sky = 0;
        final int block = 220;
        final Tessellator t = Tessellator.func_178181_a();
        final BufferBuilder buffer = t.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181711_k);
        buffer.func_181662_b(entity.field_70130_N / 2.0, 0.0, 0.0).func_187315_a(x3, y3).func_187314_a(sky, block).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        buffer.func_181662_b(-entity.field_70130_N / 2.0, 0.0, 0.0).func_187315_a(x2, y3).func_187314_a(sky, block).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        buffer.func_181662_b(-entity.field_70130_N / 2.0, (double)entity.field_70131_O, 0.0).func_187315_a(x2, y2).func_187314_a(sky, block).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        buffer.func_181662_b(entity.field_70130_N / 2.0, (double)entity.field_70131_O, 0.0).func_187315_a(x3, y2).func_187314_a(sky, block).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        t.func_78381_a();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179132_a(true);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityTAGolemOrb entity) {
        return null;
    }
}
