// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.worldgen;

import java.util.EnumSet;
import net.minecraft.world.IBlockAccess;
import forestry.api.world.ITreeGenData;
import forestry.arboriculture.worldgen.TreeBlockType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockVine;
import net.minecraft.init.Blocks;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import forestry.core.utils.VectUtil;
import net.minecraft.util.math.Vec3i;
import net.minecraft.block.state.IBlockState;
import forestry.arboriculture.worldgen.ITreeBlockType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class WorldGenHelper
{
    public static boolean addBlock(final World world, final BlockPos pos, final ITreeBlockType type, final EnumReplaceMode replaceMode) {
        if (!world.func_175667_e(pos)) {
            return false;
        }
        final IBlockState blockState = world.func_180495_p(pos);
        if (replaceMode.canReplace(blockState, world, pos)) {
            type.setBlock(world, pos);
            return true;
        }
        return false;
    }
    
    public static void generateCylinderFromTreeStartPos(final World world, final ITreeBlockType block, final BlockPos startPos, final int girth, final float radius, final int height, final EnumReplaceMode replace) {
        generateCylinderFromPos(world, block, startPos.func_177982_a(girth / 2, 0, girth / 2), radius, height, replace);
    }
    
    public static void generateCylinderFromPos(final World world, final ITreeBlockType block, final BlockPos center, final float radius, final int height, final EnumReplaceMode replace) {
        final BlockPos start = new BlockPos((double)(center.func_177958_n() - radius), (double)center.func_177956_o(), (double)(center.func_177952_p() - radius));
        for (int x = 0; x < radius * 2.0f + 1.0f; ++x) {
            for (int y = height - 1; y >= 0; --y) {
                for (int z = 0; z < radius * 2.0f + 1.0f; ++z) {
                    final BlockPos position = start.func_177982_a(x, y, z);
                    final Vec3i treeCenter = new Vec3i(center.func_177958_n(), position.func_177956_o(), center.func_177952_p());
                    if (position.func_177951_i(treeCenter) <= radius * radius + 0.01) {
                        final EnumFacing direction = VectUtil.direction((Vec3i)position, treeCenter);
                        block.setDirection(direction);
                        addBlock(world, position, block, replace);
                    }
                }
            }
        }
    }
    
    public static void generateCircleFromTreeStartPos(final World world, final Random rand, final BlockPos startPos, final int girth, final float radius, final int width, final int height, final ITreeBlockType block, final float chance, final EnumReplaceMode replace) {
        generateCircle(world, rand, startPos.func_177982_a(girth / 2, 0, girth / 2), radius, width, height, block, chance, replace);
    }
    
    public static void generateCircle(final World world, final Random rand, final BlockPos center, final float radius, final int width, final int height, final ITreeBlockType block, final float chance, final EnumReplaceMode replace) {
        final Vec3i start = new Vec3i((double)(center.func_177958_n() - radius), (double)center.func_177956_o(), (double)(center.func_177952_p() - radius));
        final Vec3i area = new Vec3i((double)(radius * 2.0f + 1.0f), (double)height, (double)(radius * 2.0f + 1.0f));
        for (int x = start.func_177958_n(); x < start.func_177958_n() + area.func_177958_n(); ++x) {
            for (int y = start.func_177956_o() + area.func_177956_o() - 1; y >= start.func_177956_o(); --y) {
                for (int z = start.func_177952_p(); z < start.func_177952_p() + area.func_177952_p(); ++z) {
                    if (rand.nextFloat() <= chance) {
                        final double distance = new Vec3i(x, y, z).func_185332_f(center.func_177958_n(), y, center.func_177952_p());
                        if (radius - width - 0.01 < distance && distance <= radius + 0.01) {
                            addBlock(world, new BlockPos(x, y, z), block, replace);
                        }
                    }
                }
            }
        }
    }
    
    public static void generateSphereFromTreeStartPos(final World world, final BlockPos startPos, final int girth, final int radius, final ITreeBlockType block, final EnumReplaceMode replace) {
        generateSphere(world, startPos.func_177982_a(girth / 2, 0, girth / 2), radius, block, replace);
    }
    
    public static void generateSphere(final World world, final BlockPos center, final int radius, final ITreeBlockType block, final EnumReplaceMode replace) {
        final Vec3i start = new Vec3i(center.func_177958_n() - radius, center.func_177956_o() - radius, center.func_177952_p() - radius);
        final Vec3i area = new Vec3i(radius * 2 + 1, radius * 2 + 1, radius * 2 + 1);
        for (int x = start.func_177958_n(); x < start.func_177958_n() + area.func_177958_n(); ++x) {
            for (int y = start.func_177956_o() + area.func_177956_o() - 1; y >= start.func_177956_o(); --y) {
                for (int z = start.func_177952_p(); z < start.func_177952_p() + area.func_177952_p(); ++z) {
                    if (center.func_185332_f(x, y, z) <= radius + 0.01) {
                        addBlock(world, new BlockPos(x, y, z), block, replace);
                    }
                }
            }
        }
    }
    
    public static Set<BlockPos> generateTreeTrunk(final World world, final Random rand, final ITreeBlockType wood, final BlockPos startPos, final int height, final int girth, final int yStart, final float vinesChance, @Nullable final EnumFacing leanDirection, final float leanScale) {
        final Set<BlockPos> treeTops = new HashSet<BlockPos>();
        final int leanStartY = (int)Math.floor(height * 0.33f);
        int prevXOffset = 0;
        int prevZOffset = 0;
        int leanX = 0;
        int leanZ = 0;
        if (leanDirection != null) {
            leanX = leanDirection.func_82601_c();
            leanZ = leanDirection.func_82599_e();
        }
        for (int x = 0; x < girth; ++x) {
            for (int z = 0; z < girth; ++z) {
                for (int y = height - 1; y >= yStart; --y) {
                    float lean;
                    if (y < leanStartY) {
                        lean = 0.0f;
                    }
                    else {
                        lean = leanScale * (y - leanStartY) / (height - leanStartY);
                    }
                    final int xOffset = (int)Math.floor(leanX * lean);
                    final int zOffset = (int)Math.floor(leanZ * lean);
                    if (xOffset != prevXOffset || zOffset != prevZOffset) {
                        prevXOffset = xOffset;
                        prevZOffset = zOffset;
                        if (y > 0) {
                            if (leanDirection != null) {
                                wood.setDirection(leanDirection);
                            }
                            addBlock(world, startPos.func_177982_a(x + xOffset, y - 1, z + zOffset), wood, EnumReplaceMode.ALL);
                            wood.setDirection(EnumFacing.UP);
                        }
                    }
                    final BlockPos pos = startPos.func_177982_a(x + xOffset, y, z + zOffset);
                    addBlock(world, pos, wood, EnumReplaceMode.ALL);
                    addVines(world, rand, pos, vinesChance);
                    if (y + 1 == height) {
                        treeTops.add(pos);
                    }
                }
            }
        }
        return treeTops;
    }
    
    protected static void addVines(final World world, final Random rand, final BlockPos pos, final float chance) {
        if (chance <= 0.0f) {
            return;
        }
        if (rand.nextFloat() < chance) {
            final IBlockState blockState = Blocks.field_150395_bd.func_176223_P().func_177226_a((IProperty)BlockVine.field_176278_M, (Comparable)true);
            addBlock(world, pos.func_177976_e(), new TreeBlockType(blockState), EnumReplaceMode.AIR);
        }
        if (rand.nextFloat() < chance) {
            final IBlockState blockState = Blocks.field_150395_bd.func_176223_P().func_177226_a((IProperty)BlockVine.field_176280_O, (Comparable)true);
            addBlock(world, pos.func_177974_f(), new TreeBlockType(blockState), EnumReplaceMode.AIR);
        }
        if (rand.nextFloat() < chance) {
            final IBlockState blockState = Blocks.field_150395_bd.func_176223_P().func_177226_a((IProperty)BlockVine.field_176279_N, (Comparable)true);
            addBlock(world, pos.func_177978_c(), new TreeBlockType(blockState), EnumReplaceMode.AIR);
        }
        if (rand.nextFloat() < chance) {
            final IBlockState blockState = Blocks.field_150395_bd.func_176223_P().func_177226_a((IProperty)BlockVine.field_176273_b, (Comparable)true);
            addBlock(world, pos.func_177968_d(), new TreeBlockType(blockState), EnumReplaceMode.AIR);
        }
    }
    
    public static void generatePods(final ITreeGenData tree, final World world, final Random rand, final BlockPos startPos, final int height, final int minHeight, final int girth, final EnumReplaceMode replaceMode) {
        for (int y = height - 1; y >= minHeight; --y) {
            for (int x = 0; x < girth; ++x) {
                for (int z = 0; z < girth; ++z) {
                    if (x <= 0 || x >= girth || z <= 0 || z >= girth) {
                        trySpawnFruitBlock(tree, world, rand, startPos.func_177982_a(x + 1, y, z), replaceMode);
                        trySpawnFruitBlock(tree, world, rand, startPos.func_177982_a(x - 1, y, z), replaceMode);
                        trySpawnFruitBlock(tree, world, rand, startPos.func_177982_a(x, y, z + 1), replaceMode);
                        trySpawnFruitBlock(tree, world, rand, startPos.func_177982_a(x, y, z - 1), replaceMode);
                    }
                }
            }
        }
    }
    
    private static void trySpawnFruitBlock(final ITreeGenData tree, final World world, final Random rand, final BlockPos pos, final EnumReplaceMode replaceMode) {
        final IBlockState blockState = world.func_180495_p(pos);
        if (replaceMode.canReplace(blockState, world, pos)) {
            tree.trySpawnFruitBlock(world, rand, pos);
        }
    }
    
    public static void generateSupportStems(final ITreeBlockType wood, final World world, final Random rand, final BlockPos startPos, final int height, final int girth, final float chance, final float maxHeight) {
        final int min = -1;
        for (int max = girth, x = -1; x <= max; ++x) {
            for (int z = -1; z <= max; ++z) {
                if ((x != -1 || z != -1) && (x != max || z != max) && (x != -1 || z != max)) {
                    if (x != max || z != -1) {
                        final int stemHeight = rand.nextInt(Math.round(height * maxHeight));
                        if (rand.nextFloat() < chance) {
                            for (int y = 0; y < stemHeight; ++y) {
                                addBlock(world, startPos.func_177982_a(x, y, z), wood, EnumReplaceMode.SOFT);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public static Set<BlockPos> generateBranches(final World world, final Random rand, final ITreeBlockType wood, final BlockPos startPos, final int girth, final float spreadY, final float spreadXZ, int radius, final int count, final float chance) {
        final Set<BlockPos> branchEnds = new HashSet<BlockPos>();
        if (radius < 1) {
            radius = 1;
        }
        for (final EnumFacing branchDirection : EnumFacing.field_176754_o) {
            wood.setDirection(branchDirection);
            BlockPos branchStart = startPos;
            final int offsetX = branchDirection.func_82601_c();
            final int offsetZ = branchDirection.func_82599_e();
            if (offsetX > 0) {
                branchStart = branchStart.func_177982_a(girth - 1, 0, 0);
            }
            if (offsetZ > 0) {
                branchStart = branchStart.func_177982_a(0, 0, girth - 1);
            }
            for (int i = 0; i < count; ++i) {
                if (rand.nextFloat() <= chance) {
                    int y = 0;
                    int x = 0;
                    int z = 0;
                    BlockPos branchEnd = null;
                    for (int r = 0; r < radius; ++r) {
                        if (rand.nextFloat() < spreadY) {
                            ++y;
                            wood.setDirection(EnumFacing.UP);
                        }
                        else if (rand.nextFloat() < spreadXZ) {
                            if (branchDirection.func_176740_k() == EnumFacing.Axis.Z) {
                                if (rand.nextBoolean()) {
                                    ++x;
                                }
                                else {
                                    --x;
                                }
                                wood.setDirection(EnumFacing.EAST);
                            }
                            else if (branchDirection.func_176740_k() == EnumFacing.Axis.X) {
                                if (rand.nextBoolean()) {
                                    ++z;
                                }
                                else {
                                    --z;
                                }
                                wood.setDirection(EnumFacing.SOUTH);
                            }
                        }
                        else {
                            x += offsetX;
                            z += offsetZ;
                            wood.setDirection(branchDirection);
                        }
                        final BlockPos pos = branchStart.func_177982_a(x, y, z);
                        if (!addBlock(world, pos, wood, EnumReplaceMode.SOFT)) {
                            break;
                        }
                        branchEnd = pos;
                    }
                    if (branchEnd != null) {
                        branchEnds.add(branchEnd);
                    }
                }
            }
        }
        return branchEnds;
    }
    
    public enum EnumReplaceMode
    {
        AIR {
            @Override
            public boolean canReplace(final IBlockState blockState, final World world, final BlockPos pos) {
                return world.func_175623_d(pos);
            }
        }, 
        ALL {
            @Override
            public boolean canReplace(final IBlockState blockState, final World world, final BlockPos pos) {
                return true;
            }
        }, 
        SOFT {
            @Override
            public boolean canReplace(final IBlockState blockState, final World world, final BlockPos pos) {
                return blockState.func_177230_c().func_176200_f((IBlockAccess)world, pos);
            }
        };
        
        public abstract boolean canReplace(final IBlockState p0, final World p1, final BlockPos p2);
    }
    
    public enum Direction
    {
        NORTH(EnumFacing.NORTH), 
        SOUTH(EnumFacing.SOUTH), 
        WEST(EnumFacing.WEST), 
        EAST(EnumFacing.EAST);
        
        public final EnumFacing facing;
        
        private Direction(final EnumFacing forgeDirection) {
            this.facing = forgeDirection;
        }
        
        public static Direction getRandom(final Random random) {
            return values()[random.nextInt(values().length)];
        }
        
        public static Direction getRandomOther(final Random random, final Direction direction) {
            final EnumSet<Direction> directions = EnumSet.allOf(Direction.class);
            directions.remove(direction);
            final int size = directions.size();
            return directions.toArray(new Direction[size])[random.nextInt(size)];
        }
    }
}
