// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import java.util.HashMap;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.ChunkPos;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.material.MapColor;
import net.minecraft.init.Blocks;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import java.util.function.Function;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import com.feed_the_beast.ftblib.lib.client.PixelBuffer;
import java.nio.ByteBuffer;

public class ThreadReloadChunkSelector extends Thread
{
    private static ByteBuffer pixelBuffer;
    private static final int PIXEL_SIZE = 256;
    private static final PixelBuffer PIXELS;
    private static final Map<IBlockState, Color4I> COLOR_CACHE;
    private static final BlockPos.MutableBlockPos CURRENT_BLOCK_POS;
    private static World world;
    private static final Function<IBlockState, Color4I> COLOR_GETTER;
    private static ThreadReloadChunkSelector instance;
    private static int textureID;
    private static final int[] HEIGHT_MAP;
    private final int startX;
    private final int startZ;
    private boolean cancelled;
    
    static int getTextureId() {
        if (ThreadReloadChunkSelector.textureID == -1) {
            ThreadReloadChunkSelector.textureID = TextureUtil.func_110996_a();
        }
        return ThreadReloadChunkSelector.textureID;
    }
    
    static void updateTexture() {
        if (ThreadReloadChunkSelector.pixelBuffer != null) {
            GlStateManager.func_179144_i(getTextureId());
            GL11.glTexParameteri(3553, 10241, 9728);
            GL11.glTexParameteri(3553, 10240, 9728);
            GL11.glTexParameteri(3553, 10242, 33071);
            GL11.glTexParameteri(3553, 10243, 33071);
            GL11.glTexImage2D(3553, 0, 32856, 256, 256, 0, 6408, 5121, ThreadReloadChunkSelector.pixelBuffer);
            ThreadReloadChunkSelector.pixelBuffer = null;
        }
    }
    
    static void reloadArea(final World w, final int sx, final int sz) {
        if (ThreadReloadChunkSelector.instance != null) {
            ThreadReloadChunkSelector.instance.cancelled = true;
            ThreadReloadChunkSelector.instance = null;
        }
        ThreadReloadChunkSelector.instance = new ThreadReloadChunkSelector(w, sx, sz);
        ThreadReloadChunkSelector.instance.cancelled = false;
        ThreadReloadChunkSelector.instance.start();
        ThreadReloadChunkSelector.COLOR_CACHE.clear();
    }
    
    private ThreadReloadChunkSelector(final World w, final int sx, final int sz) {
        super("ChunkSelectorAreaReloader");
        this.cancelled = false;
        this.setDaemon(true);
        ThreadReloadChunkSelector.world = w;
        this.startX = sx;
        this.startZ = sz;
    }
    
    private static int getBlockColor0(final IBlockState state) {
        final Block b = state.func_177230_c();
        if (b == Blocks.field_150322_A || b == Blocks.field_150377_bs) {
            return MapColor.field_151658_d.field_76291_p;
        }
        if (b == Blocks.field_150480_ab) {
            return MapColor.field_151645_D.field_76291_p;
        }
        if (b == Blocks.field_150327_N) {
            return MapColor.field_151673_t.field_76291_p;
        }
        if (b == Blocks.field_150353_l) {
            return MapColor.field_151676_q.field_76291_p;
        }
        if (b == Blocks.field_150343_Z) {
            return 1376327;
        }
        if (b == Blocks.field_150351_n) {
            return 9279387;
        }
        if (b == Blocks.field_150349_c) {
            return 5544276;
        }
        if (b == Blocks.field_185774_da) {
            return 12034379;
        }
        if (b == Blocks.field_150478_aa) {
            return 16753968;
        }
        if (b == Blocks.field_150424_aL || b == Blocks.field_150449_bY) {
            return 8327969;
        }
        if (b == Blocks.field_150328_O) {
            switch ((BlockFlower.EnumFlowerType)state.func_177229_b(Blocks.field_150328_O.func_176494_l())) {
                case DANDELION: {
                    return MapColor.field_151673_t.field_76291_p;
                }
                case POPPY: {
                    return MapColor.field_151645_D.field_76291_p;
                }
                case BLUE_ORCHID: {
                    return MapColor.field_151674_s.field_76291_p;
                }
                case ALLIUM: {
                    return MapColor.field_151675_r.field_76291_p;
                }
                case HOUSTONIA: {
                    return MapColor.field_151680_x.field_76291_p;
                }
                case RED_TULIP: {
                    return MapColor.field_151645_D.field_76291_p;
                }
                case ORANGE_TULIP: {
                    return MapColor.field_151676_q.field_76291_p;
                }
                case WHITE_TULIP: {
                    return MapColor.field_151666_j.field_76291_p;
                }
                case PINK_TULIP: {
                    return MapColor.field_151671_v.field_76291_p;
                }
                case OXEYE_DAISY: {
                    return MapColor.field_151680_x.field_76291_p;
                }
            }
        }
        else if (b == Blocks.field_150344_f) {
            switch ((BlockPlanks.EnumType)state.func_177229_b((IProperty)BlockPlanks.field_176383_a)) {
                case OAK: {
                    return 13015113;
                }
                case SPRUCE: {
                    return 8150574;
                }
                case BIRCH: {
                    return 15917203;
                }
                case JUNGLE: {
                    return 13006419;
                }
                case ACACIA: {
                    return 14712638;
                }
                case DARK_OAK: {
                    return 5319956;
                }
            }
        }
        return state.func_185909_g((IBlockAccess)ThreadReloadChunkSelector.world, (BlockPos)ThreadReloadChunkSelector.CURRENT_BLOCK_POS).field_76291_p;
    }
    
    private static int getHeight(final int x, final int z) {
        final int index = x + z * 256;
        return (index < 0 || index >= ThreadReloadChunkSelector.HEIGHT_MAP.length) ? -1 : ThreadReloadChunkSelector.HEIGHT_MAP[index];
    }
    
    @Override
    public void run() {
        Arrays.fill(ThreadReloadChunkSelector.PIXELS.getPixels(), Color4I.rgb(ThreadReloadChunkSelector.world.func_72833_a((Entity)Minecraft.func_71410_x().field_71439_g, 0.0f)).rgba());
        Arrays.fill(ThreadReloadChunkSelector.HEIGHT_MAP, -1);
        ThreadReloadChunkSelector.pixelBuffer = ThreadReloadChunkSelector.PIXELS.toByteBuffer(false);
        final int startY = Minecraft.func_71410_x().field_71439_g.func_180425_c().func_177956_o();
        try {
            for (int index = 0; index < 226; ++index) {
                final World w = ThreadReloadChunkSelector.world;
                if (w == null) {
                    break;
                }
                final ChunkPos pos = MathUtils.getSpiralPoint(index);
                final int cx = pos.field_77276_a + 7;
                final int cz = pos.field_77275_b + 7;
                final Chunk chunk = w.func_72863_F().func_186026_b(this.startX + cx, this.startZ + cz);
                if (chunk != null) {
                    final int x = this.startX + cx << 4;
                    final int z = this.startZ + cz << 4;
                    final int topY = (w.field_73011_w.getDimension() == -1) ? (startY + 5) : Math.max(w.func_72940_L(), chunk.func_76625_h() + 15);
                    for (int wi = 0; wi < 256; ++wi) {
                        final int wx = wi % 16;
                        final int wz = wi / 16;
                        for (int by = topY; by > 0; --by) {
                            if (this.cancelled) {
                                return;
                            }
                            ThreadReloadChunkSelector.CURRENT_BLOCK_POS.func_181079_c(x + wx, by, z + wz);
                            final IBlockState state = chunk.func_186032_a(wx, by, wz);
                            if (state.func_177230_c() != Blocks.field_150329_H && !state.func_177230_c().isAir(state, (IBlockAccess)w, (BlockPos)ThreadReloadChunkSelector.CURRENT_BLOCK_POS)) {
                                ThreadReloadChunkSelector.HEIGHT_MAP[cx * 16 + wx + (cz * 16 + wz) * 256] = by;
                                break;
                            }
                        }
                    }
                }
            }
            for (int index = 0; index < 226; ++index) {
                final World w = ThreadReloadChunkSelector.world;
                if (w == null) {
                    break;
                }
                final ChunkPos pos = MathUtils.getSpiralPoint(index);
                final int cx = pos.field_77276_a + 7;
                final int cz = pos.field_77275_b + 7;
                final Chunk chunk = w.func_72863_F().func_186026_b(this.startX + cx, this.startZ + cz);
                if (chunk != null) {
                    final int x = this.startX + cx << 4;
                    final int z = this.startZ + cz << 4;
                    for (int wi = 0; wi < 256; ++wi) {
                        final int wx = wi % 16;
                        final int wz = wi / 16;
                        final int by = getHeight(cx * 16 + wx, cz * 16 + wz);
                        if (by >= 0) {
                            ThreadReloadChunkSelector.CURRENT_BLOCK_POS.func_181079_c(x + wx, by, z + wz);
                            final IBlockState state = chunk.func_186032_a(wx, by, wz);
                            Color4I color = ThreadReloadChunkSelector.COLOR_CACHE.computeIfAbsent(state, ThreadReloadChunkSelector.COLOR_GETTER).addBrightness(MathUtils.RAND.nextFloat() * 0.04f);
                            final int bn = getHeight(cx * 16 + wx, cz * 16 + wz - 1);
                            final int bw = getHeight(cx * 16 + wx - 1, cz * 16 + wz);
                            if ((by > bn && bn != -1) || (by > bw && bw != -1)) {
                                color = color.addBrightness(0.1f);
                            }
                            if ((by < bn && bn != -1) || (by < bw && bw != -1)) {
                                color = color.addBrightness(-0.1f);
                            }
                            ThreadReloadChunkSelector.PIXELS.setRGB(cx * 16 + wx, cz * 16 + wz, color.rgba());
                        }
                    }
                    ThreadReloadChunkSelector.pixelBuffer = ThreadReloadChunkSelector.PIXELS.toByteBuffer(false);
                }
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        ThreadReloadChunkSelector.pixelBuffer = ThreadReloadChunkSelector.PIXELS.toByteBuffer(false);
        ThreadReloadChunkSelector.world = null;
        ThreadReloadChunkSelector.instance = null;
    }
    
    static {
        ThreadReloadChunkSelector.pixelBuffer = null;
        PIXELS = new PixelBuffer(256, 256);
        COLOR_CACHE = new HashMap<IBlockState, Color4I>();
        CURRENT_BLOCK_POS = new BlockPos.MutableBlockPos(0, 0, 0);
        ThreadReloadChunkSelector.world = null;
        COLOR_GETTER = (state1 -> Color4I.rgb(getBlockColor0(state1)));
        ThreadReloadChunkSelector.textureID = -1;
        HEIGHT_MAP = new int[65536];
    }
}
