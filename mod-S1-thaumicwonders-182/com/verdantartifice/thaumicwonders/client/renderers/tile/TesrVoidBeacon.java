// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.renderers.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileVoidBeacon;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class TesrVoidBeacon extends TileEntitySpecialRenderer<TileVoidBeacon>
{
    public static final ResourceLocation TEXTURE_BEACON_BEAM;
    
    public void render(final TileVoidBeacon te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        this.renderBeacon(x, y + 0.19, z, partialTicks, te.shouldBeamRender(), te.getBeamSegments(), (double)te.func_145831_w().func_82737_E());
    }
    
    protected void renderBeacon(final double x, final double y, final double z, final double partialTicks, final double textureScale, final List<TileVoidBeacon.BeamSegment> beamSegments, final double totalWorldTime) {
        GlStateManager.func_179092_a(516, 0.1f);
        this.func_147499_a(TesrVoidBeacon.TEXTURE_BEACON_BEAM);
        if (textureScale > 0.0) {
            GlStateManager.func_179106_n();
            int yOffset = 0;
            for (int j = 0; j < beamSegments.size(); ++j) {
                final TileVoidBeacon.BeamSegment segment = beamSegments.get(j);
                this.renderBeamSegment(x, y, z, partialTicks, textureScale, totalWorldTime, yOffset, segment.getHeight(), segment.getColors());
                yOffset += segment.getHeight();
            }
            GlStateManager.func_179127_m();
        }
    }
    
    protected void renderBeamSegment(final double x, final double y, final double z, final double partialTicks, final double textureScale, final double totalWorldTime, final int yOffset, final int height, final float[] colors) {
        this.renderBeamSegment(x, y, z, partialTicks, textureScale, totalWorldTime, yOffset, height, colors, 0.2, 0.25);
    }
    
    protected void renderBeamSegment(final double x, final double y, final double z, final double partialTicks, final double textureScale, final double totalWorldTime, final int yOffset, final int height, final float[] colors, final double beamRadius, final double glowRadius) {
        final int i = yOffset + height;
        GlStateManager.func_187421_b(3553, 10242, 10497);
        GlStateManager.func_187421_b(3553, 10243, 10497);
        GlStateManager.func_179140_f();
        GlStateManager.func_179129_p();
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        final double d0 = totalWorldTime + partialTicks;
        final double d2 = (height < 0) ? d0 : (-d0);
        final double d3 = MathHelper.func_181162_h(d2 * 0.2 - MathHelper.func_76128_c(d2 * 0.1));
        final float f = colors[0];
        final float f2 = colors[1];
        final float f3 = colors[2];
        double d4 = d0 * 0.025 * -1.5;
        double d5 = 0.5 + Math.cos(d4 + 2.356194490192345) * beamRadius;
        double d6 = 0.5 + Math.sin(d4 + 2.356194490192345) * beamRadius;
        double d7 = 0.5 + Math.cos(d4 + 0.7853981633974483) * beamRadius;
        double d8 = 0.5 + Math.sin(d4 + 0.7853981633974483) * beamRadius;
        double d9 = 0.5 + Math.cos(d4 + 3.9269908169872414) * beamRadius;
        double d10 = 0.5 + Math.sin(d4 + 3.9269908169872414) * beamRadius;
        double d11 = 0.5 + Math.cos(d4 + 5.497787143782138) * beamRadius;
        double d12 = 0.5 + Math.sin(d4 + 5.497787143782138) * beamRadius;
        double d13 = 1.0;
        double d14 = -1.0 + d3;
        final double d15 = height * textureScale * (0.5 / beamRadius) + d14;
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        bufferbuilder.func_181662_b(x + d5, y + i, z + d6).func_187315_a(1.0, d15).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d5, y + yOffset, z + d6).func_187315_a(1.0, d14).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d7, y + yOffset, z + d8).func_187315_a(0.0, d14).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d7, y + i, z + d8).func_187315_a(0.0, d15).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d11, y + i, z + d12).func_187315_a(1.0, d15).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d11, y + yOffset, z + d12).func_187315_a(1.0, d14).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d9, y + yOffset, z + d10).func_187315_a(0.0, d14).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d9, y + i, z + d10).func_187315_a(0.0, d15).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d7, y + i, z + d8).func_187315_a(1.0, d15).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d7, y + yOffset, z + d8).func_187315_a(1.0, d14).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d11, y + yOffset, z + d12).func_187315_a(0.0, d14).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d11, y + i, z + d12).func_187315_a(0.0, d15).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d9, y + i, z + d10).func_187315_a(1.0, d15).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d9, y + yOffset, z + d10).func_187315_a(1.0, d14).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d5, y + yOffset, z + d6).func_187315_a(0.0, d14).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(x + d5, y + i, z + d6).func_187315_a(0.0, d15).func_181666_a(f, f2, f3, 1.0f).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179132_a(false);
        d4 = 0.5 - glowRadius;
        d5 = 0.5 - glowRadius;
        d6 = 0.5 + glowRadius;
        d7 = 0.5 - glowRadius;
        d8 = 0.5 - glowRadius;
        d9 = 0.5 + glowRadius;
        d10 = 0.5 + glowRadius;
        d11 = 0.5 + glowRadius;
        d12 = 0.0;
        d13 = -1.0 + d3;
        d14 = height * textureScale + d13;
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        bufferbuilder.func_181662_b(x + d4, y + i, z + d5).func_187315_a(1.0, d14).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d4, y + yOffset, z + d5).func_187315_a(1.0, d13).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d6, y + yOffset, z + d7).func_187315_a(0.0, d13).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d6, y + i, z + d7).func_187315_a(0.0, d14).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d10, y + i, z + d11).func_187315_a(1.0, d14).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d10, y + yOffset, z + d11).func_187315_a(1.0, d13).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d8, y + yOffset, z + d9).func_187315_a(0.0, d13).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d8, y + i, z + d9).func_187315_a(0.0, d14).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d6, y + i, z + d7).func_187315_a(1.0, d14).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d6, y + yOffset, z + d7).func_187315_a(1.0, d13).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d10, y + yOffset, z + d11).func_187315_a(0.0, d13).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d10, y + i, z + d11).func_187315_a(0.0, d14).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d8, y + i, z + d9).func_187315_a(1.0, d14).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d8, y + yOffset, z + d9).func_187315_a(1.0, d13).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d4, y + yOffset, z + d5).func_187315_a(0.0, d13).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        bufferbuilder.func_181662_b(x + d4, y + i, z + d5).func_187315_a(0.0, d14).func_181666_a(f, f2, f3, 0.125f).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179145_e();
        GlStateManager.func_179098_w();
        GlStateManager.func_179132_a(true);
    }
    
    public boolean isGlobalRenderer(final TileVoidBeacon te) {
        return true;
    }
    
    static {
        TEXTURE_BEACON_BEAM = new ResourceLocation("textures/entity/beacon_beam.png");
    }
}
