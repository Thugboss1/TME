// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.entity;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.entity.RenderManager;
import thecodex6824.thaumicaugmentation.common.entity.EntityFocusShield;
import net.minecraft.client.renderer.entity.Render;

public class RenderFocusShield extends Render<EntityFocusShield>
{
    protected static final double[] ALPHA_STRETCH;
    
    public RenderFocusShield(final RenderManager manager) {
        super(manager);
    }
    
    protected float getAlpha(final EntityFocusShield entity, final int layer, final float baseAlpha, final float partialTicks) {
        if (layer == 0) {
            return (float)(Math.sin((entity.field_70173_aa + partialTicks) / 76.39437268410977) + 1.0) / 2.0f;
        }
        if (layer == 1) {
            return (float)(Math.sin((entity.field_70173_aa + partialTicks) / 57.29577951308232) + 1.0) / 2.0f;
        }
        return Math.max((float)(Math.sin((entity.field_70173_aa + partialTicks) / 38.197186342054884) + 1.0) / 2.0f, Math.min(baseAlpha + 0.1f, 1.0f));
    }
    
    protected Vec3d getEntityLookVector(final float yaw, final float pitch) {
        final float f = MathHelper.func_76134_b(-yaw * 0.017453292f - 3.1415927f);
        final float f2 = MathHelper.func_76126_a(-yaw * 0.017453292f - 3.1415927f);
        final float f3 = -MathHelper.func_76134_b(-pitch * 0.017453292f);
        final float f4 = MathHelper.func_76126_a(-pitch * 0.017453292f);
        return new Vec3d((double)(f2 * f3), (double)f4, (double)(f * f3));
    }
    
    public void doRender(final EntityFocusShield entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        Entity rv = Minecraft.func_71410_x().func_175606_aa();
        if (rv == null) {
            rv = (Entity)Minecraft.func_71410_x().field_71439_g;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y + rv.func_70047_e() / entity.field_70131_O, z);
        GlStateManager.func_179114_b(entity.field_70177_z + 180.0f, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(entity.field_70125_A, -1.0f, 0.0f, 0.0f);
        GlStateManager.func_179137_b(-entity.field_70130_N / 2.0, (double)(-(rv.func_70047_e() / entity.field_70131_O)), 0.0);
        GlStateManager.func_179152_a(entity.field_70130_N, entity.field_70131_O, entity.field_70130_N);
        GlStateManager.func_179140_f();
        GlStateManager.func_179129_p();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int color = entity.getColor();
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color & 0xFF) / 255.0f;
        final Tessellator t = Tessellator.func_178181_a();
        final BufferBuilder buffer = t.func_178180_c();
        float baseAlpha = 0.25f;
        if (entity.getTotalLifespan() > 0 && entity.getTotalLifespan() - entity.getTimeAlive() <= 100) {
            baseAlpha = ((entity.getTimeAlive() % 8 < 4) ? 0.0f : baseAlpha);
        }
        if (baseAlpha > 1.0E-6f) {
            for (final ResourceLocation loc : TATextures.BASE_LAYERS) {
                this.func_110776_a(loc);
                buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, 1.0).func_181666_a(r, g, b, baseAlpha).func_181675_d();
                buffer.func_181662_b(0.0, 1.0, 0.0).func_187315_a(0.0, 0.0).func_181666_a(r, g, b, baseAlpha).func_181675_d();
                buffer.func_181662_b(1.0, 1.0, 0.0).func_187315_a(1.0, 0.0).func_181666_a(r, g, b, baseAlpha).func_181675_d();
                buffer.func_181662_b(1.0, 0.0, 0.0).func_187315_a(1.0, 1.0).func_181666_a(r, g, b, baseAlpha).func_181675_d();
                t.func_78381_a();
            }
            for (int i = 0; i < TATextures.RUNE_LAYERS.length; ++i) {
                final float alpha = this.getAlpha(entity, i, baseAlpha, partialTicks);
                this.func_110776_a(TATextures.RUNE_LAYERS[i]);
                buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, 1.0).func_181666_a(r, g, b, alpha).func_181675_d();
                buffer.func_181662_b(0.0, 1.0, 0.0).func_187315_a(0.0, 0.0).func_181666_a(r, g, b, alpha).func_181675_d();
                buffer.func_181662_b(1.0, 1.0, 0.0).func_187315_a(1.0, 0.0).func_181666_a(r, g, b, alpha).func_181675_d();
                buffer.func_181662_b(1.0, 0.0, 0.0).func_187315_a(1.0, 1.0).func_181666_a(r, g, b, alpha).func_181675_d();
                t.func_78381_a();
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityFocusShield entity) {
        return null;
    }
    
    static {
        ALPHA_STRETCH = new double[] { 114.59155902616465, 76.39437268410977, 38.197186342054884 };
    }
}
