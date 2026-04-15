// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.world;

import codechicken.lib.reflect.ReflectionManager;
import net.minecraft.init.Blocks;
import com.brandon3055.draconicevolution.blocks.DraconiumOre;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import codechicken.lib.reflect.ObfMapping;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenEnderComet extends WorldGenerator
{
    private int spawnX;
    private int spawnY;
    private int spawnZ;
    private int tailX;
    private int tailY;
    private int tailZ;
    private int size;
    private static ChunkPos popPos;
    private static ObfMapping mapping;
    
    public WorldGenEnderComet() {
        super(false);
    }
    
    private void initialize(final Random rand, final int x, final int y, final int z) {
        this.spawnX = x;
        this.spawnY = y;
        this.spawnZ = z;
        final double rotation = rand.nextInt();
        final double xmod = Math.sin(rotation);
        final double zmod = Math.cos(rotation);
        final int distMod = 150 + rand.nextInt(50);
        this.tailX = x + (int)(xmod * distMod);
        this.tailY = y + 40 + rand.nextInt(40);
        this.tailZ = z + (int)(zmod * distMod);
        this.size = 2 + rand.nextInt(8);
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        this.initialize(random, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        setCascadingWarningEnabled(false);
        this.generateCore(world, random, this.size);
        this.generateTrail(world, random);
        setCascadingWarningEnabled(true);
        return true;
    }
    
    private void generateCore(final World world, final Random rand, final int r) {
        for (int x = this.spawnX - r; x <= this.spawnX + r; ++x) {
            for (int z = this.spawnZ - r; z <= this.spawnZ + r; ++z) {
                for (int y = this.spawnY - r; y <= this.spawnY + r; ++y) {
                    if ((int)getDistance(x, y, z, this.spawnX, this.spawnY, this.spawnZ) <= r) {
                        final float genP = rand.nextFloat();
                        final BlockPos pos = new BlockPos(x, y, z);
                        if (0.1f > genP) {
                            this.func_175903_a(world, pos, DraconiumOre.getEnd());
                        }
                        else if (0.4f > genP) {
                            this.func_175903_a(world, pos, Blocks.field_150343_Z.func_176223_P());
                        }
                        else {
                            this.func_175903_a(world, pos, Blocks.field_150343_Z.func_176223_P());
                        }
                    }
                }
            }
        }
    }
    
    private void generateTrail(final World world, final Random rand) {
        final int xDiff = this.tailX - this.spawnX;
        final int yDiff = this.tailY - this.spawnY;
        final int zDiff = this.tailZ - this.spawnZ;
        for (int p = 0; p < 100; p += 2) {
            final int cX = this.spawnX + (int)(p / 100.0f * xDiff);
            final int cY = this.spawnY + (int)(p / 100.0f * yDiff);
            final int cZ = this.spawnZ + (int)(p / 100.0f * zDiff);
            final float pc = p / 100.0f;
            int density = 500 - (int)(pc * 550.0f);
            if (density < 20) {
                density = 20;
            }
            this.generateTrailSphere(world, cX, cY, cZ, this.size + 3 - (int)(pc * (this.size - 2)), density, rand);
            density = 1000 - (int)(pc * 10000.0f);
            this.generateTrailSphere(world, cX, cY, cZ, this.size + 3 - (int)(pc * (this.size - 2)), density, rand);
        }
    }
    
    public void generateTrailSphere(final World world, final int xi, final int yi, final int zi, final int r, int density, final Random rand) {
        if (density <= 0) {
            return;
        }
        if (density > 10000) {
            density = 10000;
        }
        for (int x = xi - r; x <= xi + r; ++x) {
            for (int z = zi - r; z <= zi + r; ++z) {
                for (int y = yi - r; y <= yi + r; ++y) {
                    final BlockPos pos = new BlockPos(x, y, z);
                    if (density >= rand.nextInt(10000) && world.func_175623_d(pos) && (int)getDistance(x, y, z, xi, yi, zi) == r) {
                        if (0.9f >= rand.nextFloat()) {
                            this.func_175903_a(world, pos, Blocks.field_150377_bs.func_176223_P());
                        }
                        else if (rand.nextBoolean()) {
                            this.func_175903_a(world, pos, Blocks.field_150343_Z.func_176223_P());
                        }
                        else {
                            this.func_175903_a(world, pos, DraconiumOre.getEnd());
                        }
                    }
                }
            }
        }
    }
    
    public static double getDistance(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2) {
        final int dx = x1 - x2;
        final int dy = y1 - y2;
        final int dz = z1 - z2;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
    
    private static void setCascadingWarningEnabled(final boolean enabled) {
        try {
            if (enabled) {
                ReflectionManager.setField(WorldGenEnderComet.mapping, (Object)null, (Object)WorldGenEnderComet.popPos);
                WorldGenEnderComet.popPos = null;
            }
            else {
                WorldGenEnderComet.popPos = (ChunkPos)ReflectionManager.getField(WorldGenEnderComet.mapping, (Object)null, (Class)ChunkPos.class);
                ReflectionManager.setField(WorldGenEnderComet.mapping, (Object)null, (Object)null);
            }
        }
        catch (final Throwable t) {}
    }
    
    static {
        WorldGenEnderComet.popPos = null;
        WorldGenEnderComet.mapping = new ObfMapping("net/minecraft/world/chunk/Chunk", "populating");
    }
}
