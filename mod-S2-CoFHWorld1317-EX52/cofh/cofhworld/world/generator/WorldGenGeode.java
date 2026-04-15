// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import cofh.cofhworld.data.numbers.ConstantProvider;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.data.numbers.INumberProvider;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

public class WorldGenGeode extends WorldGen
{
    private final List<WeightedBlock> cluster;
    private final List<WeightedBlock> outline;
    private final WeightedBlock[] genBlock;
    private List<WeightedBlock> fillBlock;
    private boolean hollow;
    private INumberProvider width;
    private INumberProvider height;
    
    public WorldGenGeode(final List<WeightedBlock> resource, final List<WeightedBlock> material, final List<WeightedBlock> cover) {
        this.cluster = resource;
        this.genBlock = material.toArray(new WeightedBlock[material.size()]);
        this.outline = cover;
        this.fillBlock = null;
        this.hollow = false;
        this.setWidth(16);
        this.setHeight(8);
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        int xStart = pos.func_177958_n();
        int yStart = pos.func_177956_o();
        int zStart = pos.func_177952_p();
        final INumberProvider.DataHolder data = new INumberProvider.DataHolder(pos);
        final int height = this.height.intValue(world, rand, data);
        final int width = this.width.intValue(world, rand, data);
        final int heightOff = height / 2;
        final int widthOff = width / 2;
        xStart -= widthOff;
        zStart -= widthOff;
        if (yStart <= heightOff) {
            return false;
        }
        yStart -= heightOff;
        final boolean[] spawnBlock = new boolean[width * width * height];
        final boolean[] hollowBlock = new boolean[width * width * height];
        final int W = width - 1;
        final int H = height - 1;
        for (int i = 0, e = rand.nextInt(4) + 4; i < e; ++i) {
            final double xSize = rand.nextDouble() * 6.0 + 3.0;
            final double ySize = rand.nextDouble() * 4.0 + 2.0;
            final double zSize = rand.nextDouble() * 6.0 + 3.0;
            final double xCenter = rand.nextDouble() * (width - xSize - 2.0) + 1.0 + xSize / 2.0;
            final double yCenter = rand.nextDouble() * (height - ySize - 4.0) + 2.0 + ySize / 2.0;
            final double zCenter = rand.nextDouble() * (width - zSize - 2.0) + 1.0 + zSize / 2.0;
            final double minDist = this.hollow ? (rand.nextGaussian() * 0.15 + 0.4) : 0.0;
            for (int x = 1; x < W; ++x) {
                for (int z = 1; z < W; ++z) {
                    for (int y = 1; y < H; ++y) {
                        final double xDist = (x - xCenter) / (xSize / 2.0);
                        final double yDist = (y - yCenter) / (ySize / 2.0);
                        final double zDist = (z - zCenter) / (zSize / 2.0);
                        final double dist = xDist * xDist + yDist * yDist + zDist * zDist;
                        if (dist < 1.0) {
                            spawnBlock[(x * width + z) * height + y] = true;
                        }
                        if (this.hollow && dist <= minDist) {
                            hollowBlock[(x * width + z) * height + y] = true;
                        }
                    }
                }
            }
        }
        for (int x2 = 0; x2 < width; ++x2) {
            for (int z2 = 0; z2 < width; ++z2) {
                for (int y2 = 0; y2 < height; ++y2) {
                    final boolean flag = (this.fillBlock != null && hollowBlock[(x2 * width + z2) * height + y2]) || spawnBlock[(x2 * width + z2) * height + y2] || (x2 < W && spawnBlock[((x2 + 1) * width + z2) * height + y2]) || (x2 > 0 && spawnBlock[((x2 - 1) * width + z2) * height + y2]) || (z2 < W && spawnBlock[(x2 * width + (z2 + 1)) * height + y2]) || (z2 > 0 && spawnBlock[(x2 * width + (z2 - 1)) * height + y2]) || (y2 < H && spawnBlock[(x2 * width + z2) * height + (y2 + 1)]) || (y2 > 0 && spawnBlock[(x2 * width + z2) * height + (y2 - 1)]);
                    if (flag && !WorldGen.canGenerateInBlock(world, xStart + x2, yStart + y2, zStart + z2, this.genBlock)) {
                        return false;
                    }
                }
            }
        }
        boolean r = false;
        for (int x2 = 0; x2 < width; ++x2) {
            for (int z2 = 0; z2 < width; ++z2) {
                for (int y2 = 0; y2 < height; ++y2) {
                    if (spawnBlock[(x2 * width + z2) * height + y2]) {
                        final boolean t = WorldGen.generateBlock(world, rand, xStart + x2, yStart + y2, zStart + z2, this.cluster);
                        r |= t;
                        if (!t) {
                            spawnBlock[(x2 * width + z2) * height + y2] = false;
                        }
                    }
                }
            }
        }
        for (int x2 = 0; x2 < width; ++x2) {
            for (int z2 = 0; z2 < width; ++z2) {
                for (int y2 = 0; y2 < height; ++y2) {
                    if (this.fillBlock != null && hollowBlock[(x2 * width + z2) * height + y2]) {
                        r |= WorldGen.generateBlock(world, rand, xStart + x2, yStart + y2, zStart + z2, this.fillBlock);
                    }
                    else {
                        final boolean flag2 = !spawnBlock[(x2 * width + z2) * height + y2] && ((x2 < W && spawnBlock[((x2 + 1) * width + z2) * height + y2]) || (x2 > 0 && spawnBlock[((x2 - 1) * width + z2) * height + y2]) || (z2 < W && spawnBlock[(x2 * width + (z2 + 1)) * height + y2]) || (z2 > 0 && spawnBlock[(x2 * width + (z2 - 1)) * height + y2]) || (y2 < H && spawnBlock[(x2 * width + z2) * height + (y2 + 1)]) || (y2 > 0 && spawnBlock[(x2 * width + z2) * height + (y2 - 1)]));
                        if (flag2) {
                            r |= WorldGen.generateBlock(world, rand, xStart + x2, yStart + y2, zStart + z2, this.outline);
                        }
                    }
                }
            }
        }
        return r;
    }
    
    public WorldGenGeode setWidth(final int width) {
        this.width = new ConstantProvider(width);
        return this;
    }
    
    public WorldGenGeode setWidth(final INumberProvider width) {
        this.width = width;
        return this;
    }
    
    public WorldGenGeode setHeight(final int height) {
        this.height = new ConstantProvider(height);
        return this;
    }
    
    public WorldGenGeode setHeight(final INumberProvider height) {
        this.height = height;
        return this;
    }
    
    public WorldGenGeode setHollow(final boolean hollow) {
        this.hollow = hollow;
        return this;
    }
    
    public WorldGenGeode setFillBlock(final List<WeightedBlock> blocks) {
        this.fillBlock = blocks;
        return this;
    }
}
