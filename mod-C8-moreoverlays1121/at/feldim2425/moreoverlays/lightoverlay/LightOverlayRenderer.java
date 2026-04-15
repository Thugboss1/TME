// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.lightoverlay;

import java.util.LinkedList;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EnumCreatureType;
import java.util.Iterator;
import org.lwjgl.opengl.GL11;
import at.feldim2425.moreoverlays.config.Config;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;

public class LightOverlayRenderer
{
    private static final ResourceLocation BLANK_TEX;
    private static final AxisAlignedBB TEST_BB;
    private static List<Pair<BlockPos, Byte>> overlayCache;
    private static RenderManager render;
    
    public static void renderOverlays() {
        if (LightOverlayRenderer.overlayCache == null) {
            return;
        }
        Minecraft.func_71410_x().field_71446_o.func_110577_a(LightOverlayRenderer.BLANK_TEX);
        GlStateManager.func_179094_E();
        GL11.glLineWidth(Config.render_spawnLineWidth);
        GlStateManager.func_179137_b(-LightOverlayRenderer.render.field_78730_l, -LightOverlayRenderer.render.field_78731_m, -LightOverlayRenderer.render.field_78728_n);
        final float ar = (Config.render_spawnAColor >> 16 & 0xFF) / 255.0f;
        final float ag = (Config.render_spawnAColor >> 8 & 0xFF) / 255.0f;
        final float ab = (Config.render_spawnAColor & 0xFF) / 255.0f;
        final float nr = (Config.render_spawnNColor >> 16 & 0xFF) / 255.0f;
        final float ng = (Config.render_spawnNColor >> 8 & 0xFF) / 255.0f;
        final float nb = (Config.render_spawnNColor & 0xFF) / 255.0f;
        synchronized (LightOverlayRenderer.overlayCache) {
            for (final Pair<BlockPos, Byte> entry : LightOverlayRenderer.overlayCache) {
                final Byte mode = (Byte)entry.getValue();
                if (mode != null) {
                    if (mode == 0) {
                        continue;
                    }
                    if (mode == 1) {
                        renderCross((BlockPos)entry.getKey(), nr, ng, nb);
                    }
                    else {
                        if (mode != 2) {
                            continue;
                        }
                        renderCross((BlockPos)entry.getKey(), ar, ag, ab);
                    }
                }
            }
        }
        GlStateManager.func_179121_F();
    }
    
    public static synchronized void refreshCache() {
        if (Minecraft.func_71410_x().field_71439_g == null) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final int px = (int)Math.floor(player.field_70165_t);
        final int py = Math.min(Math.max((int)player.field_70163_u, 0), player.field_70170_p.func_72800_K() - 1);
        final int pz = (int)Math.floor(player.field_70161_v);
        final int y1 = py - Config.light_DownRange;
        final int y2 = py + Config.light_UpRange;
        synchronized (LightOverlayRenderer.overlayCache) {
            LightOverlayRenderer.overlayCache.clear();
            for (int xo = -Config.light_HRange; xo <= Config.light_HRange; ++xo) {
                for (int zo = -Config.light_HRange; zo <= Config.light_HRange; ++zo) {
                    final BlockPos pos1 = new BlockPos(px + xo, py, pz + zo);
                    final Biome biome = player.field_70170_p.func_180494_b(pos1);
                    if (biome.func_76741_f() > 0.0f) {
                        if (!biome.func_76747_a(EnumCreatureType.MONSTER).isEmpty()) {
                            for (int y3 = y1; y3 <= y2; ++y3) {
                                final BlockPos pos2 = new BlockPos(px + xo, y3, pz + zo);
                                final byte mode = getSpawnModeAt(pos2, player.field_70170_p);
                                if (mode != 0) {
                                    LightOverlayRenderer.overlayCache.add((Pair<BlockPos, Byte>)Pair.of((Object)pos2, (Object)mode));
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private static byte getSpawnModeAt(final BlockPos pos, final World world) {
        if (world.func_175642_b(EnumSkyBlock.BLOCK, pos) >= Config.light_SaveLevel) {
            return 0;
        }
        final IBlockState state = world.func_180495_p(pos.func_177977_b());
        if (!state.func_177230_c().canCreatureSpawn(state, (IBlockAccess)world, pos.func_177977_b(), EntityLiving.SpawnPlacementType.ON_GROUND)) {
            return 0;
        }
        if (!checkCollision(pos, world)) {
            return 0;
        }
        if (world.func_175642_b(EnumSkyBlock.SKY, pos) >= Config.light_SaveLevel) {
            return 1;
        }
        return 2;
    }
    
    private static boolean checkCollision(final BlockPos pos, final World world) {
        final IBlockState block1 = world.func_180495_p(pos);
        if (block1.func_185915_l() || (!Config.light_IgnoreLayer && world.func_180495_p(pos.func_177984_a()).func_185915_l())) {
            return false;
        }
        if (world.func_175623_d(pos) && (Config.light_IgnoreLayer || world.func_175623_d(pos.func_177984_a()))) {
            return true;
        }
        final AxisAlignedBB bb = LightOverlayRenderer.TEST_BB.func_72317_d((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
        if (!world.func_184144_a((Entity)null, bb).isEmpty() || world.func_72953_d(bb)) {
            return false;
        }
        if (Config.light_IgnoreLayer) {
            return true;
        }
        final AxisAlignedBB bb2 = bb.func_72317_d(0.0, 1.0, 0.0);
        return world.func_184144_a((Entity)null, bb2).isEmpty() && !world.func_72953_d(bb2);
    }
    
    private static void renderCross(final BlockPos pos, final float r, final float g, final float b) {
        final double y = pos.func_177956_o() + 0.005;
        final double x0 = pos.func_177958_n();
        final double x2 = x0 + 1.0;
        final double z0 = pos.func_177952_p();
        final double z2 = z0 + 1.0;
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder renderer = tess.func_178180_c();
        renderer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
        renderer.func_181662_b(x0, y, z0).func_181666_a(r, g, b, 1.0f).func_181675_d();
        renderer.func_181662_b(x2, y, z2).func_181666_a(r, g, b, 1.0f).func_181675_d();
        renderer.func_181662_b(x2, y, z0).func_181666_a(r, g, b, 1.0f).func_181675_d();
        renderer.func_181662_b(x0, y, z2).func_181666_a(r, g, b, 1.0f).func_181675_d();
        tess.func_78381_a();
    }
    
    public static void clearCache() {
        LightOverlayRenderer.overlayCache.clear();
    }
    
    static {
        BLANK_TEX = new ResourceLocation("moreoverlays", "textures/blank.png");
        TEST_BB = new AxisAlignedBB(0.3, 0.0, 0.3, 0.7, 1.0, 0.7);
        LightOverlayRenderer.overlayCache = new LinkedList<Pair<BlockPos, Byte>>();
        LightOverlayRenderer.render = Minecraft.func_71410_x().func_175598_ae();
    }
}
