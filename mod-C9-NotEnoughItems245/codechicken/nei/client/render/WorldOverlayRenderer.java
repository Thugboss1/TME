// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.client.render;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.math.BlockPos;
import codechicken.lib.math.MathHelper;
import org.lwjgl.opengl.GL11;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.nei.NEIClientConfig;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import codechicken.nei.config.KeyBindings;
import net.minecraft.client.Minecraft;
import codechicken.lib.vec.Cuboid6;
import codechicken.nei.handler.KeyManager;

public class WorldOverlayRenderer implements KeyManager.IKeyStateTracker
{
    public static final WorldOverlayRenderer INSTANCE;
    public static int mobOverlay;
    public static int chunkOverlay;
    private static Cuboid6 c;
    
    public static void reset() {
        WorldOverlayRenderer.mobOverlay = 0;
        WorldOverlayRenderer.chunkOverlay = 0;
    }
    
    @Override
    public void tickKeyStates() {
        if (Minecraft.func_71410_x().field_71462_r != null) {
            return;
        }
        if (KeyBindings.get("nei.options.keys.world.moboverlay").func_151468_f()) {
            WorldOverlayRenderer.mobOverlay = (WorldOverlayRenderer.mobOverlay + 1) % 2;
        }
        if (KeyBindings.get("nei.options.keys.world.chunkoverlay").func_151468_f()) {
            WorldOverlayRenderer.chunkOverlay = (WorldOverlayRenderer.chunkOverlay + 1) % 3;
        }
    }
    
    @SubscribeEvent
    public void renderLastEvent(final RenderWorldLastEvent event) {
        if (NEIClientConfig.isEnabled()) {
            GlStateManager.func_179094_E();
            GlStateTracker.pushState();
            final Entity entity = Minecraft.func_71410_x().func_175606_aa();
            RenderUtils.translateToWorldCoords(entity, event.getPartialTicks());
            renderChunkBounds(entity);
            renderMobSpawnOverlay(entity);
            GlStateTracker.popState();
            GlStateManager.func_179121_F();
        }
    }
    
    private static void renderMobSpawnOverlay(final Entity entity) {
        if (WorldOverlayRenderer.mobOverlay == 0) {
            return;
        }
        Loader.instance();
        final boolean cms = Loader.isModLoaded("customspawner");
        GlStateManager.func_179090_x();
        GlStateManager.func_179140_f();
        GL11.glLineWidth(1.5f);
        GL11.glBegin(1);
        GlStateManager.func_179124_c(1.0f, 0.0f, 0.0f);
        final World world = entity.field_70170_p;
        final int x1 = (int)entity.field_70165_t;
        final int z1 = (int)entity.field_70161_v;
        final int y1 = (int)MathHelper.clip(entity.field_70163_u, 16.0, (double)(world.func_72800_K() - 16));
        for (int x2 = x1 - 16; x2 <= x1 + 16; ++x2) {
            for (int z2 = z1 - 16; z2 <= z1 + 16; ++z2) {
                final BlockPos pos = new BlockPos(x2, y1, z2);
                final Chunk chunk = world.func_175726_f(pos);
                final Biome biome = world.func_180494_b(pos);
                if (cms || !biome.func_76747_a(EnumCreatureType.MONSTER).isEmpty()) {
                    if (biome.func_76741_f() > 0.0f) {
                        for (int y2 = y1 - 16; y2 < y1 + 16; ++y2) {
                            final int spawnMode = getSpawnMode(chunk, x2, y2, z2);
                            if (spawnMode != 0) {
                                if (spawnMode == 1) {
                                    GlStateManager.func_179124_c(1.0f, 1.0f, 0.0f);
                                }
                                else {
                                    GlStateManager.func_179124_c(1.0f, 0.0f, 0.0f);
                                }
                                GL11.glVertex3d((double)x2, y2 + 0.004, (double)z2);
                                GL11.glVertex3d((double)(x2 + 1), y2 + 0.004, (double)(z2 + 1));
                                GL11.glVertex3d((double)(x2 + 1), y2 + 0.004, (double)z2);
                                GL11.glVertex3d((double)x2, y2 + 0.004, (double)(z2 + 1));
                            }
                        }
                    }
                }
            }
        }
        GL11.glEnd();
        GlStateManager.func_179145_e();
        GlStateManager.func_179098_w();
    }
    
    private static int getSpawnMode(final Chunk chunk, final int x, final int y, final int z) {
        final World world = chunk.func_177412_p();
        final BlockPos pos = new BlockPos(x, y, z);
        if (!WorldEntitySpawner.func_180267_a(EntityLiving.SpawnPlacementType.ON_GROUND, world, pos) || chunk.func_177413_a(EnumSkyBlock.BLOCK, pos) >= 8) {
            return 0;
        }
        WorldOverlayRenderer.c.set(x + 0.2, y + 0.01, z + 0.2, x + 0.8, y + 1.8, z + 0.8);
        final AxisAlignedBB aabb = WorldOverlayRenderer.c.aabb();
        if (!world.func_72855_b(aabb) || !world.func_72839_b((Entity)null, aabb).isEmpty() || world.func_72953_d(aabb)) {
            return 0;
        }
        if (chunk.func_177413_a(EnumSkyBlock.SKY, pos) >= 8) {
            return 1;
        }
        return 2;
    }
    
    private static void renderChunkBounds(final Entity entity) {
        if (WorldOverlayRenderer.chunkOverlay == 0) {
            return;
        }
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179140_f();
        GL11.glLineWidth(1.5f);
        GL11.glBegin(1);
        for (int cx = -4; cx <= 4; ++cx) {
            for (int cz = -4; cz <= 4; ++cz) {
                final double x1 = entity.field_70176_ah + cx << 4;
                final double z1 = entity.field_70164_aj + cz << 4;
                final double x2 = x1 + 16.0;
                final double z2 = z1 + 16.0;
                double dy = 128.0;
                double y1 = Math.floor(entity.field_70163_u - dy / 2.0);
                double y2 = y1 + dy;
                if (y1 < 0.0) {
                    y1 = 0.0;
                    y2 = dy;
                }
                if (y1 > entity.field_70170_p.func_72800_K()) {
                    y2 = entity.field_70170_p.func_72800_K();
                    y1 = y2 - dy;
                }
                final double dist = Math.pow(1.5, -(cx * cx + cz * cz));
                GlStateManager.func_179131_c(0.9f, 0.0f, 0.0f, (float)dist);
                if (cx >= 0 && cz >= 0) {
                    GL11.glVertex3d(x2, y1, z2);
                    GL11.glVertex3d(x2, y2, z2);
                }
                if (cx >= 0 && cz <= 0) {
                    GL11.glVertex3d(x2, y1, z1);
                    GL11.glVertex3d(x2, y2, z1);
                }
                if (cx <= 0 && cz >= 0) {
                    GL11.glVertex3d(x1, y1, z2);
                    GL11.glVertex3d(x1, y2, z2);
                }
                if (cx <= 0 && cz <= 0) {
                    GL11.glVertex3d(x1, y1, z1);
                    GL11.glVertex3d(x1, y2, z1);
                }
                if (WorldOverlayRenderer.chunkOverlay == 2 && cx == 0 && cz == 0) {
                    dy = 32.0;
                    y1 = Math.floor(entity.field_70163_u - dy / 2.0);
                    y2 = y1 + dy;
                    if (y1 < 0.0) {
                        y1 = 0.0;
                        y2 = dy;
                    }
                    if (y1 > entity.field_70170_p.func_72800_K()) {
                        y2 = entity.field_70170_p.func_72800_K();
                        y1 = y2 - dy;
                    }
                    GlStateManager.func_179131_c(0.0f, 0.9f, 0.0f, 0.4f);
                    for (double y3 = (int)y1; y3 <= y2; ++y3) {
                        GL11.glVertex3d(x2, y3, z1);
                        GL11.glVertex3d(x2, y3, z2);
                        GL11.glVertex3d(x1, y3, z1);
                        GL11.glVertex3d(x1, y3, z2);
                        GL11.glVertex3d(x1, y3, z2);
                        GL11.glVertex3d(x2, y3, z2);
                        GL11.glVertex3d(x1, y3, z1);
                        GL11.glVertex3d(x2, y3, z1);
                    }
                    for (double h = 1.0; h <= 15.0; ++h) {
                        GL11.glVertex3d(x1 + h, y1, z1);
                        GL11.glVertex3d(x1 + h, y2, z1);
                        GL11.glVertex3d(x1 + h, y1, z2);
                        GL11.glVertex3d(x1 + h, y2, z2);
                        GL11.glVertex3d(x1, y1, z1 + h);
                        GL11.glVertex3d(x1, y2, z1 + h);
                        GL11.glVertex3d(x2, y1, z1 + h);
                        GL11.glVertex3d(x2, y2, z1 + h);
                    }
                }
            }
        }
        GL11.glEnd();
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179098_w();
    }
    
    static {
        INSTANCE = new WorldOverlayRenderer();
        WorldOverlayRenderer.mobOverlay = 0;
        WorldOverlayRenderer.chunkOverlay = 0;
        WorldOverlayRenderer.c = new Cuboid6();
    }
}
