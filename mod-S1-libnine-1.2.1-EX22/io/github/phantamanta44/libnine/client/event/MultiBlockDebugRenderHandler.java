// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.EnumFacing;
import io.github.phantamanta44.libnine.component.multiblock.IMultiBlockUnit;
import io.github.phantamanta44.libnine.util.world.WorldUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import io.github.phantamanta44.libnine.util.render.RenderUtils;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraft.client.Minecraft;

public class MultiBlockDebugRenderHandler
{
    private static final int RADIUS = 7;
    private static final int RADIUS_SQ = 49;
    private static boolean enabled;
    private final Minecraft mc;
    
    public MultiBlockDebugRenderHandler() {
        this.mc = Minecraft.func_71410_x();
    }
    
    public static void toggle() {
        MultiBlockDebugRenderHandler.enabled = !MultiBlockDebugRenderHandler.enabled;
    }
    
    @SubscribeEvent
    public void onWorldRender(final RenderWorldLastEvent event) {
        if (!MultiBlockDebugRenderHandler.enabled) {
            return;
        }
        GlStateManager.func_179090_x();
        GlStateManager.func_179097_i();
        GlStateManager.func_179131_c(1.0f, 0.0f, 0.0f, 1.0f);
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder buf = tess.func_178180_c();
        final Vec3d plPos = RenderUtils.getInterpPos((Entity)this.mc.field_71439_g, event.getPartialTicks());
        final BlockPos plCoords = this.mc.field_71439_g.func_180425_c();
        final double offX = plPos.field_72450_a - plCoords.func_177958_n();
        final double offY = plPos.field_72448_b - plCoords.func_177956_o();
        final double offZ = plPos.field_72449_c - plCoords.func_177952_p();
        buf.func_181668_a(1, DefaultVertexFormats.field_181705_e);
        for (int x = -7; x <= 7; ++x) {
            for (int y = -7; y <= 8; ++y) {
                for (int z = -7; z <= 7; ++z) {
                    final BlockPos blCoords = plCoords.func_177982_a(x, y, z);
                    final double distSq = WorldUtils.getBlockCenter(blCoords).func_186679_c(plPos.field_72450_a, plPos.field_72448_b, plPos.field_72449_c);
                    if (distSq < 49.0) {
                        final TileEntity tile = this.mc.field_71441_e.func_175625_s(blCoords);
                        if (tile instanceof IMultiBlockUnit) {
                            for (final EnumFacing dir : ((IMultiBlockUnit)tile).getMultiBlockConnection().getEmittingDirs()) {
                                final double blkX = x - offX + 0.5;
                                final double blkY = y - offY + 0.5;
                                final double blkZ = z - offZ + 0.5;
                                buf.func_181662_b(blkX, blkY, blkZ).func_181675_d();
                                buf.func_181662_b(blkX + dir.func_82601_c(), blkY + dir.func_96559_d(), blkZ + dir.func_82599_e()).func_181675_d();
                            }
                        }
                    }
                }
            }
        }
        tess.func_78381_a();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179126_j();
        GlStateManager.func_179098_w();
    }
    
    static {
        MultiBlockDebugRenderHandler.enabled = false;
    }
}
