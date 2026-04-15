// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

@Deprecated
public class WorldGenSmallTree extends WorldGen
{
    private final List<WeightedBlock> leaves;
    private final List<WeightedBlock> trunk;
    private final WeightedBlock[] genBlock;
    public WeightedBlock[] genSurface;
    public int minHeight;
    public int heightVariance;
    public boolean treeChecks;
    public boolean leafVariance;
    public boolean relaxedGrowth;
    public boolean waterLoving;
    
    public WorldGenSmallTree(final List<WeightedBlock> resource, final List<WeightedBlock> leaf, final List<WeightedBlock> block) {
        this.genSurface = null;
        this.minHeight = 5;
        this.heightVariance = 3;
        this.treeChecks = true;
        this.leafVariance = true;
        this.relaxedGrowth = false;
        this.waterLoving = false;
        this.trunk = resource;
        this.leaves = leaf;
        this.genBlock = block.toArray(new WeightedBlock[block.size()]);
    }
    
    protected int getLeafRadius(final int height, final int level, final boolean check) {
        if (check) {
            if (level >= 1 + height - 2) {
                return 2;
            }
            return this.relaxedGrowth ? 0 : 1;
        }
        else {
            if (level >= 1 + height - 4) {
                return 1 - (level - height) / 2;
            }
            return 0;
        }
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final int treeHeight = ((this.heightVariance <= 1) ? 0 : rand.nextInt(this.heightVariance)) + this.minHeight;
        final int worldHeight = world.func_72800_K();
        if (y + treeHeight + 1 <= worldHeight) {
            if (!WorldGen.canGenerateInBlock(world, x, y - 1, z, this.genSurface)) {
                return false;
            }
            if (y < worldHeight - treeHeight - 1) {
                if (this.treeChecks) {
                    for (int yOffset = y; yOffset <= y + 1 + treeHeight; ++yOffset) {
                        int radius = this.getLeafRadius(treeHeight, yOffset - y, true);
                        if (!(yOffset >= 0 & yOffset < worldHeight)) {
                            return false;
                        }
                        if (radius == 0) {
                            BlockPos offsetPos = new BlockPos(x, yOffset, z);
                            IBlockState state = world.func_180495_p(offsetPos);
                            if (!state.func_177230_c().isLeaves(state, (IBlockAccess)world, offsetPos) && !state.func_177230_c().isAir(state, (IBlockAccess)world, offsetPos) && !state.func_177230_c().func_176200_f((IBlockAccess)world, offsetPos) && !state.func_177230_c().canBeReplacedByLeaves(state, (IBlockAccess)world, offsetPos) && !WorldGen.canGenerateInBlock(world, offsetPos, this.genBlock)) {
                                return false;
                            }
                            if (!this.waterLoving && yOffset >= y + 1) {
                                radius = 1;
                                for (int xOffset = x - radius; xOffset <= x + radius; ++xOffset) {
                                    for (int zOffset = z - radius; zOffset <= z + radius; ++zOffset) {
                                        offsetPos = new BlockPos(xOffset, yOffset, zOffset);
                                        state = world.func_180495_p(offsetPos);
                                        if (state.func_185904_a().func_76224_d()) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                        else {
                            for (int xOffset = x - radius; xOffset <= x + radius; ++xOffset) {
                                for (int zOffset = z - radius; zOffset <= z + radius; ++zOffset) {
                                    final BlockPos offsetPos = new BlockPos(xOffset, yOffset, zOffset);
                                    final IBlockState state = world.func_180495_p(offsetPos);
                                    if (!state.func_177230_c().isLeaves(state, (IBlockAccess)world, offsetPos) && !state.func_177230_c().isAir(state, (IBlockAccess)world, offsetPos) && !state.func_177230_c().canBeReplacedByLeaves(state, (IBlockAccess)world, offsetPos) && !WorldGen.canGenerateInBlock(world, offsetPos, this.genBlock)) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                    if (!WorldGen.canGenerateInBlock(world, x, y - 1, z, this.genSurface)) {
                        return false;
                    }
                    BlockPos offsetPos = new BlockPos(x, y - 1, z);
                    IBlockState state = world.func_180495_p(offsetPos);
                    state.func_177230_c().onPlantGrow(state, world, offsetPos, new BlockPos(x, y, z));
                }
                boolean r = false;
                for (int yOffset = y; yOffset <= y + treeHeight; ++yOffset) {
                    final int var12 = yOffset - (y + treeHeight);
                    final int radius2 = this.getLeafRadius(treeHeight, yOffset - y, false);
                    if (radius2 > 0) {
                        for (int xOffset = x - radius2; xOffset <= x + radius2; ++xOffset) {
                            int xPos = xOffset - x;
                            int t;
                            xPos = (xPos + (t = xPos >> 31) ^ t);
                            for (int zOffset = z - radius2; zOffset <= z + radius2; ++zOffset) {
                                int zPos = zOffset - z;
                                zPos = (zPos + (t = zPos >> 31) ^ t);
                                final BlockPos offsetPos = new BlockPos(xOffset, yOffset, zOffset);
                                final IBlockState state = world.func_180495_p(offsetPos);
                                if (((xPos != radius2 | zPos != radius2) || !this.leafVariance || (rand.nextInt(2) != 0 && var12 != 0)) && ((this.treeChecks && (state.func_177230_c().isLeaves(state, (IBlockAccess)world, offsetPos) || state.func_177230_c().isAir(state, (IBlockAccess)world, offsetPos) || state.func_177230_c().canBeReplacedByLeaves(state, (IBlockAccess)world, offsetPos))) || WorldGen.canGenerateInBlock(world, offsetPos, this.genBlock))) {
                                    r |= WorldGen.generateBlock(world, rand, xOffset, yOffset, zOffset, this.leaves);
                                }
                            }
                        }
                    }
                }
                for (int yOffset = 0; yOffset < treeHeight; ++yOffset) {
                    final BlockPos offsetPos = new BlockPos(x, y + yOffset, z);
                    final IBlockState state = world.func_180495_p(offsetPos);
                    if ((this.treeChecks && (state.func_177230_c().isAir(state, (IBlockAccess)world, offsetPos) || state.func_177230_c().isLeaves(state, (IBlockAccess)world, offsetPos) || state.func_177230_c().func_176200_f((IBlockAccess)world, offsetPos))) || WorldGen.canGenerateInBlock(world, offsetPos, this.genBlock)) {
                        r |= WorldGen.generateBlock(world, rand, x, yOffset + y, z, this.trunk);
                    }
                }
                return r;
            }
        }
        return false;
    }
}
