// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import java.util.Arrays;
import cofh.cofhworld.data.numbers.ConstantProvider;
import net.minecraft.world.biome.Biome;
import net.minecraft.block.material.Material;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.data.numbers.INumberProvider;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

public class WorldGenAdvLakes extends WorldGen
{
    private static final List<WeightedBlock> GAP_BLOCK;
    private final List<WeightedBlock> cluster;
    private final WeightedBlock[] genBlock;
    private List<WeightedBlock> outlineBlock;
    private List<WeightedBlock> gapBlock;
    private boolean solidOutline;
    private boolean totalOutline;
    private INumberProvider width;
    private INumberProvider height;
    
    public WorldGenAdvLakes(final List<WeightedBlock> resource, final List<WeightedBlock> block) {
        this.outlineBlock = null;
        this.gapBlock = WorldGenAdvLakes.GAP_BLOCK;
        this.solidOutline = false;
        this.totalOutline = false;
        this.cluster = resource;
        if (block == null) {
            this.genBlock = null;
        }
        else {
            this.genBlock = block.toArray(new WeightedBlock[block.size()]);
        }
        this.setWidth(16);
        this.setHeight(9);
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        int xStart = pos.func_177958_n();
        int yStart = pos.func_177956_o();
        int zStart = pos.func_177952_p();
        final INumberProvider.DataHolder data = new INumberProvider.DataHolder(pos);
        final int width = this.width.intValue(world, rand, data);
        final int height = this.height.intValue(world, rand, data);
        final int widthOff = width / 2;
        int heightOff;
        for (heightOff = height / 2 + 1, xStart -= widthOff, zStart -= widthOff; yStart > heightOff && world.func_175623_d(new BlockPos(xStart, yStart, zStart)); --yStart) {}
        --heightOff;
        if (yStart <= heightOff) {
            return false;
        }
        yStart -= heightOff;
        final boolean[] spawnBlock = new boolean[width * width * height];
        final int W = width - 1;
        final int H = height - 1;
        for (int i = 0, e = rand.nextInt(4) + 4; i < e; ++i) {
            final double xSize = rand.nextDouble() * 6.0 + 3.0;
            final double ySize = rand.nextDouble() * 4.0 + 2.0;
            final double zSize = rand.nextDouble() * 6.0 + 3.0;
            final double xCenter = rand.nextDouble() * (width - xSize - 2.0) + 1.0 + xSize / 2.0;
            final double yCenter = rand.nextDouble() * (height - ySize - 4.0) + 2.0 + ySize / 2.0;
            final double zCenter = rand.nextDouble() * (width - zSize - 2.0) + 1.0 + zSize / 2.0;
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
                    }
                }
            }
        }
        for (int x2 = 0; x2 < width; ++x2) {
            for (int z2 = 0; z2 < width; ++z2) {
                for (int y2 = 0; y2 < height; ++y2) {
                    final boolean flag = spawnBlock[(x2 * width + z2) * height + y2] || (x2 < W && spawnBlock[((x2 + 1) * width + z2) * height + y2]) || (x2 > 0 && spawnBlock[((x2 - 1) * width + z2) * height + y2]) || (z2 < W && spawnBlock[(x2 * width + (z2 + 1)) * height + y2]) || (z2 > 0 && spawnBlock[(x2 * width + (z2 - 1)) * height + y2]) || (y2 < H && spawnBlock[(x2 * width + z2) * height + (y2 + 1)]) || (y2 > 0 && spawnBlock[(x2 * width + z2) * height + (y2 - 1)]);
                    if (flag) {
                        if (y2 >= heightOff) {
                            final Material material = world.func_180495_p(new BlockPos(xStart + x2, yStart + y2, zStart + z2)).func_185904_a();
                            if (material.func_76224_d()) {
                                return false;
                            }
                        }
                        else if (!WorldGen.canGenerateInBlock(world, xStart + x2, yStart + y2, zStart + z2, this.genBlock)) {
                            return false;
                        }
                    }
                }
            }
        }
        for (int x2 = 0; x2 < width; ++x2) {
            for (int z2 = 0; z2 < width; ++z2) {
                for (int y2 = 0; y2 < height; ++y2) {
                    if (spawnBlock[(x2 * width + z2) * height + y2]) {
                        if (y2 < heightOff) {
                            WorldGen.generateBlock(world, rand, xStart + x2, yStart + y2, zStart + z2, this.genBlock, this.cluster);
                        }
                        else if (WorldGen.canGenerateInBlock(world, xStart + x2, yStart + y2, zStart + z2, this.genBlock)) {
                            WorldGen.generateBlock(world, rand, xStart + x2, yStart + y2, zStart + z2, this.gapBlock);
                        }
                    }
                }
            }
        }
        for (int x2 = 0; x2 < width; ++x2) {
            for (int z2 = 0; z2 < width; ++z2) {
                for (int y2 = 0; y2 < height; ++y2) {
                    if (spawnBlock[(x2 * width + z2) * height + y2] && world.func_180495_p(new BlockPos(xStart + x2, yStart + y2 - 1, zStart + z2)).func_177230_c().equals(Blocks.field_150346_d) && world.func_175642_b(EnumSkyBlock.SKY, new BlockPos(xStart + x2, yStart + y2, zStart + z2)) > 0) {
                        final Biome bgb = world.func_180494_b(new BlockPos(xStart + x2, 0, zStart + z2));
                        world.func_180501_a(new BlockPos(xStart + x2, yStart + y2 - 1, zStart + z2), bgb.field_76752_A, 2);
                    }
                }
            }
        }
        if (this.outlineBlock != null) {
            for (int x2 = 0; x2 < width; ++x2) {
                for (int z2 = 0; z2 < width; ++z2) {
                    for (int y2 = 0; y2 < height; ++y2) {
                        final boolean flag = !spawnBlock[(x2 * width + z2) * height + y2] && ((x2 < W && spawnBlock[((x2 + 1) * width + z2) * height + y2]) || (x2 > 0 && spawnBlock[((x2 - 1) * width + z2) * height + y2]) || (z2 < W && spawnBlock[(x2 * width + (z2 + 1)) * height + y2]) || (z2 > 0 && spawnBlock[(x2 * width + (z2 - 1)) * height + y2]) || (y2 < H && spawnBlock[(x2 * width + z2) * height + (y2 + 1)]) || (y2 > 0 && spawnBlock[(x2 * width + z2) * height + (y2 - 1)]));
                        if (flag && ((this.solidOutline | y2 < heightOff) || rand.nextInt(2) != 0) && (this.totalOutline || world.func_180495_p(new BlockPos(xStart + x2, yStart + y2, zStart + z2)).func_185904_a().func_76220_a())) {
                            WorldGen.generateBlock(world, rand, xStart + x2, yStart + y2, zStart + z2, this.outlineBlock);
                        }
                    }
                }
            }
        }
        return true;
    }
    
    public WorldGenAdvLakes setWidth(final int width) {
        this.width = new ConstantProvider(width);
        return this;
    }
    
    public WorldGenAdvLakes setWidth(final INumberProvider width) {
        this.width = width;
        return this;
    }
    
    public WorldGenAdvLakes setHeight(final int height) {
        this.height = new ConstantProvider(height);
        return this;
    }
    
    public WorldGenAdvLakes setHeight(final INumberProvider height) {
        this.height = height;
        return this;
    }
    
    public WorldGenAdvLakes setSolidOutline(final boolean outline) {
        this.solidOutline = outline;
        return this;
    }
    
    public WorldGenAdvLakes setTotalOutline(final boolean outline) {
        this.totalOutline = outline;
        return this;
    }
    
    public WorldGenAdvLakes setOutlineBlock(final List<WeightedBlock> blocks) {
        this.outlineBlock = blocks;
        return this;
    }
    
    public WorldGenAdvLakes setGapBlock(final List<WeightedBlock> blocks) {
        this.gapBlock = blocks;
        return this;
    }
    
    static {
        GAP_BLOCK = Arrays.asList(new WeightedBlock(Blocks.field_150350_a, 0));
    }
}
