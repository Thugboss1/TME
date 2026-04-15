// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.entity;

import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.client.renderer.entity.RenderManager;
import thecodex6824.thaumicaugmentation.common.entity.EntityPrimalWisp;
import net.minecraft.client.renderer.entity.Render;

public class RenderPrimalWisp extends Render<EntityPrimalWisp>
{
    protected static final float[][] ASPECT_ROTATIONS;
    
    public RenderPrimalWisp(final RenderManager m) {
        super(m);
        this.field_76989_e = 0.0f;
    }
    
    public void doRender(final EntityPrimalWisp entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        this.func_110776_a(TATextures.TC_PARTICLES);
        GlStateManager.func_179094_E();
        GlStateManager.func_179092_a(516, 0.0145f);
        GL11.glAlphaFunc(516, 0.0145f);
        GlStateManager.func_179132_a(false);
        GL11.glDepthMask(false);
        GlStateManager.func_179147_l();
        GL11.glEnable(3042);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        GL11.glBlendFunc(770, 1);
        GlStateManager.func_179137_b(x, y + entity.field_70131_O / 2.0, z);
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(-this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(((this.field_76990_c.field_78733_k.field_74320_O == 2) ? -1.0f : 1.0f) * this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f);
        GlStateManager.func_179140_f();
        final Tessellator t = Tessellator.func_178181_a();
        final BufferBuilder buffer = t.func_178180_c();
        double tX = (entity.field_70173_aa % 16 + 512.0) % 64.0 / 64.0;
        double tY = 0.1255;
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(1.125, -1.125, 0.0).func_187315_a(tX + 0.015625, tY + 0.015625).func_181675_d();
        buffer.func_181662_b(-1.125, -1.125, 0.0).func_187315_a(tX, tY + 0.015625).func_181675_d();
        buffer.func_181662_b(-1.125, 1.125, 0.0).func_187315_a(tX, tY).func_181675_d();
        buffer.func_181662_b(1.125, 1.125, 0.0).func_187315_a(tX + 0.015625, tY).func_181675_d();
        t.func_78381_a();
        tX = (entity.field_70173_aa % 16 + 320.0) % 64.0 / 64.0;
        tY = 0.078125;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.25f);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(1.6875, -1.6875, 0.0).func_187315_a(tX + 0.015625, tY + 0.015625).func_181675_d();
        buffer.func_181662_b(-1.6875, -1.6875, 0.0).func_187315_a(tX, tY + 0.015625).func_181675_d();
        buffer.func_181662_b(-1.6875, 1.6875, 0.0).func_187315_a(tX, tY).func_181675_d();
        buffer.func_181662_b(1.6875, 1.6875, 0.0).func_187315_a(tX + 0.015625, tY).func_181675_d();
        t.func_78381_a();
        this.func_110776_a(TATextures.NODE);
        tX = (entity.field_70173_aa % 16.0 + 800.0) % 32.0 / 32.0;
        tY = 0.78125;
        GlStateManager.func_179131_c(1.0f, 1.0f, 0.8f, 0.75f);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(1.125, -1.125, 0.0).func_187315_a(tX + 0.03125, tY + 0.03125).func_181675_d();
        buffer.func_181662_b(-1.125, -1.125, 0.0).func_187315_a(tX, tY + 0.03125).func_181675_d();
        buffer.func_181662_b(-1.125, 1.125, 0.0).func_187315_a(tX, tY).func_181675_d();
        buffer.func_181662_b(1.125, 1.125, 0.0).func_187315_a(tX + 0.03125, tY).func_181675_d();
        t.func_78381_a();
        GlStateManager.func_179121_F();
        for (int i = 0; i < Aspect.getPrimalAspects().size(); ++i) {
            final Aspect aspect = Aspect.getPrimalAspects().get(i);
            final float[] rot = (i < RenderPrimalWisp.ASPECT_ROTATIONS.length) ? RenderPrimalWisp.ASPECT_ROTATIONS[i] : RenderPrimalWisp.ASPECT_ROTATIONS[RenderPrimalWisp.ASPECT_ROTATIONS.length - 1];
            GlStateManager.func_179094_E();
            final float rotateAmount = (entity.field_70173_aa + partialTicks) % 40.0f / 40.0f * 360.0f;
            GlStateManager.func_179114_b(rotateAmount, rot[3], rot[4], rot[5]);
            GlStateManager.func_179109_b(rot[0], rot[1], rot[2]);
            GlStateManager.func_179114_b(-rotateAmount, rot[3], rot[4], rot[5]);
            GlStateManager.func_179114_b(-this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(((this.field_76990_c.field_78733_k.field_74320_O == 2) ? -1.0f : 1.0f) * this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
            final int color = aspect.getColor();
            GlStateManager.func_179131_c((color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / 255.0f, (color & 0xFF) / 255.0f, 0.55f);
            buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            buffer.func_181662_b(0.5625, -0.5625, 0.0).func_187315_a(tX + 0.03125, tY + 0.03125).func_181675_d();
            buffer.func_181662_b(-0.5625, -0.5625, 0.0).func_187315_a(tX, tY + 0.03125).func_181675_d();
            buffer.func_181662_b(-0.5625, 0.5625, 0.0).func_187315_a(tX, tY).func_181675_d();
            buffer.func_181662_b(0.5625, 0.5625, 0.0).func_187315_a(tX + 0.03125, tY).func_181675_d();
            t.func_78381_a();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179145_e();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179121_F();
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityPrimalWisp entity) {
        return null;
    }
    
    static {
        ASPECT_ROTATIONS = new float[][] { { 0.0f, 0.0f, 0.75f, 1.0f, 0.0f, 0.0f }, { 0.75f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f }, { 0.5f, 0.0f, 0.5f, 0.0f, 1.0f, 0.0f }, { -0.5f, 0.75f, 0.0f, 1.0f, 0.0f, 1.0f }, { 0.0f, 0.5f, -0.75f, 1.0f, 1.0f, 0.0f }, { -0.75f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f }, { 0.25f, 0.25f, 0.25f, 1.0f, 1.0f, 1.0f } };
    }
}
