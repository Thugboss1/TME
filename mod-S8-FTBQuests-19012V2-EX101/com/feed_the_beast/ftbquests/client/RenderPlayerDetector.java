// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.client;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftbquests.tile.TilePlayerDetector;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderPlayerDetector extends TileEntitySpecialRenderer<TilePlayerDetector>
{
    public void render(final TilePlayerDetector detector, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!ClientQuestFile.exists() || !Minecraft.func_71410_x().field_71439_g.field_71075_bZ.field_75098_d) {
            return;
        }
        final BlockPos pos = detector.func_174877_v();
        final AxisAlignedBB aabb = detector.getAABB();
        final double minX = x + aabb.field_72340_a - pos.func_177958_n();
        final double minY = y + aabb.field_72338_b - pos.func_177956_o();
        final double minZ = z + aabb.field_72339_c - pos.func_177952_p();
        final double maxX = x + aabb.field_72336_d - pos.func_177958_n();
        final double maxY = y + aabb.field_72337_e - pos.func_177956_o();
        final double maxZ = z + aabb.field_72334_f - pos.func_177952_p();
        final int col = Color.getHSBColor((detector.hashCode() & 0x1F) / 31.0f, 0.5f, 1.0f).getRGB();
        final int r = col >> 16 & 0xFF;
        final int g = col >> 8 & 0xFF;
        final int b = col & 0xFF;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        GlStateManager.func_179106_n();
        GlStateManager.func_179140_f();
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        this.func_190053_a(true);
        GlStateManager.func_187441_d(2.0f);
        if (Minecraft.func_71410_x().field_71439_g.func_70093_af()) {
            final int a = 33;
            GlStateManager.func_179097_i();
            bufferbuilder.func_181668_a(3, DefaultVertexFormats.field_181706_f);
            bufferbuilder.func_181662_b(minX, minY, minZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(minX, minY, minZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(maxX, minY, minZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(maxX, minY, maxZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(minX, minY, maxZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(minX, minY, minZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(minX, maxY, minZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(maxX, maxY, minZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(maxX, maxY, maxZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(minX, maxY, maxZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(minX, maxY, minZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(minX, maxY, maxZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(minX, minY, maxZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(maxX, minY, maxZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(maxX, maxY, maxZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(maxX, maxY, minZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(maxX, minY, minZ).func_181669_b(r, g, b, 33).func_181675_d();
            bufferbuilder.func_181662_b(maxX, minY, minZ).func_181669_b(r, g, b, 33).func_181675_d();
            tessellator.func_78381_a();
        }
        GlStateManager.func_179126_j();
        final int a = 180;
        bufferbuilder.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        bufferbuilder.func_181662_b(minX, minY, minZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(minX, minY, minZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(maxX, minY, minZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(maxX, minY, maxZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(minX, minY, maxZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(minX, minY, minZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(minX, maxY, minZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(maxX, maxY, minZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(maxX, maxY, maxZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(minX, maxY, maxZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(minX, maxY, minZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(minX, maxY, maxZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(minX, minY, maxZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(maxX, minY, maxZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(maxX, maxY, maxZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(maxX, maxY, minZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(maxX, minY, minZ).func_181669_b(r, g, b, 180).func_181675_d();
        bufferbuilder.func_181662_b(maxX, minY, minZ).func_181669_b(r, g, b, 180).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_187441_d(1.0f);
        this.func_190053_a(false);
        GlStateManager.func_187441_d(1.0f);
        GlStateManager.func_179145_e();
        GlStateManager.func_179098_w();
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179127_m();
    }
}
