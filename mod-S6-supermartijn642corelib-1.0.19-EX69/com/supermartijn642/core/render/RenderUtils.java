// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.render;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import com.supermartijn642.core.block.BlockShape;
import net.minecraft.client.renderer.entity.RenderManager;
import com.supermartijn642.core.ClientUtils;
import net.minecraft.util.math.Vec3d;

public class RenderUtils
{
    public static boolean depthTest;
    
    public static void enableDepthTest() {
        RenderUtils.depthTest = true;
    }
    
    public static void disableDepthTest() {
        RenderUtils.depthTest = false;
    }
    
    public static void resetState() {
        RenderUtils.depthTest = true;
    }
    
    public static Vec3d getCameraPosition() {
        final RenderManager renderManager = ClientUtils.getMinecraft().func_175598_ae();
        return new Vec3d(renderManager.field_78730_l, renderManager.field_78731_m, renderManager.field_78728_n);
    }
    
    public static void renderShape(final BlockShape shape, final float red, final float green, final float blue, final float alpha) {
        final boolean depthTest = GL11.glIsEnabled(2929);
        final boolean texture = GL11.glIsEnabled(3553);
        final boolean lighting = GL11.glIsEnabled(2896);
        final boolean blend = GL11.glIsEnabled(3042);
        final boolean cull = GL11.glIsEnabled(2884);
        if (RenderUtils.depthTest) {
            GlStateManager.func_179126_j();
        }
        else {
            GlStateManager.func_179097_i();
        }
        GlStateManager.func_179090_x();
        GlStateManager.func_179140_f();
        GlStateManager.func_179147_l();
        GlStateManager.func_179092_a(516, 0.0f);
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179129_p();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
        shape.forEachEdge((x1, y1, z1, x2, y2, z2) -> {
            buffer.func_181662_b(x1, y1, z1).func_181666_a(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x2, y2, z2).func_181666_a(red, green, blue, alpha).func_181675_d();
            return;
        });
        tessellator.func_78381_a();
        if (depthTest) {
            GlStateManager.func_179126_j();
        }
        else {
            GlStateManager.func_179097_i();
        }
        if (texture) {
            GlStateManager.func_179098_w();
        }
        if (lighting) {
            GlStateManager.func_179145_e();
        }
        if (!blend) {
            GlStateManager.func_179084_k();
        }
        if (cull) {
            GlStateManager.func_179089_o();
        }
    }
    
    public static void renderShapeSides(final BlockShape shape, final float red, final float green, final float blue, final float alpha) {
        final boolean depthTest = GL11.glIsEnabled(2929);
        final boolean texture = GL11.glIsEnabled(3553);
        final boolean lighting = GL11.glIsEnabled(2896);
        final boolean blend = GL11.glIsEnabled(3042);
        final boolean cull = GL11.glIsEnabled(2884);
        if (RenderUtils.depthTest) {
            GlStateManager.func_179126_j();
            GlStateManager.func_179143_c(515);
            GlStateManager.func_179132_a(false);
        }
        else {
            GlStateManager.func_179097_i();
        }
        GlStateManager.func_179090_x();
        GlStateManager.func_179140_f();
        GlStateManager.func_179147_l();
        GlStateManager.func_179092_a(516, 0.0f);
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179129_p();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder builder = tessellator.func_178180_c();
        builder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        shape.forEachBox(box -> {
            final float minX = (float)box.field_72340_a;
            final float maxX = (float)box.field_72336_d;
            final float minY = (float)box.field_72338_b;
            final float maxY = (float)box.field_72337_e;
            final float minZ = (float)box.field_72339_c;
            final float maxZ = (float)box.field_72334_f;
            builder.func_181662_b((double)minX, (double)minY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)maxY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)maxY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)minY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)minY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)minY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)maxY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)maxY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)minY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)minY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)minY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)minY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)maxY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)maxY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)maxY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)maxY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)minY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)minY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)maxY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)minX, (double)maxY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)minY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)maxY, (double)minZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)maxY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            builder.func_181662_b((double)maxX, (double)minY, (double)maxZ).func_181666_a(red, green, blue, alpha).func_181675_d();
            return;
        });
        tessellator.func_78381_a();
        if (depthTest) {
            GlStateManager.func_179126_j();
            GlStateManager.func_179132_a(true);
        }
        else {
            GlStateManager.func_179097_i();
        }
        if (texture) {
            GlStateManager.func_179098_w();
        }
        if (lighting) {
            GlStateManager.func_179145_e();
        }
        if (!blend) {
            GlStateManager.func_179084_k();
        }
        if (cull) {
            GlStateManager.func_179089_o();
        }
    }
    
    public static void renderBox(final AxisAlignedBB box, final float red, final float green, final float blue, final float alpha) {
        renderShape(BlockShape.create(box), red, green, blue, alpha);
    }
    
    public static void renderBoxSides(final AxisAlignedBB box, final float red, final float green, final float blue, final float alpha) {
        renderShapeSides(BlockShape.create(box), red, green, blue, alpha);
    }
    
    public static void renderShape(final BlockShape shape, final float red, final float green, final float blue) {
        renderShape(shape, red, green, blue, 1.0f);
    }
    
    public static void renderShapeSides(final BlockShape shape, final float red, final float green, final float blue) {
        renderShapeSides(shape, red, green, blue, 1.0f);
    }
    
    public static void renderBox(final AxisAlignedBB box, final float red, final float green, final float blue) {
        renderShape(BlockShape.create(box), red, green, blue, 1.0f);
    }
    
    public static void renderBoxSides(final AxisAlignedBB box, final float red, final float green, final float blue) {
        renderShapeSides(BlockShape.create(box), red, green, blue, 1.0f);
    }
    
    static {
        RenderUtils.depthTest = true;
    }
}
