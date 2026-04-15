// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import net.minecraft.item.Item;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.NonNullList;
import java.util.LinkedList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class BlockHelper
{
    public static int MAX_ID;
    public static byte[] rotateType;
    public static final int[][] SIDE_COORD_MOD;
    public static float[][] SIDE_COORD_AABB;
    public static final byte[] SIDE_LEFT;
    public static final byte[] SIDE_RIGHT;
    public static final byte[] SIDE_OPPOSITE;
    public static final byte[] SIDE_ABOVE;
    public static final byte[] SIDE_BELOW;
    public static final byte[] ROTATE_CLOCK_Y;
    public static final byte[] ROTATE_CLOCK_Z;
    public static final byte[] ROTATE_CLOCK_X;
    public static final byte[] ROTATE_COUNTER_Y;
    public static final byte[] ROTATE_COUNTER_Z;
    public static final byte[] ROTATE_COUNTER_X;
    public static final byte[] INVERT_AROUND_Y;
    public static final byte[] INVERT_AROUND_Z;
    public static final byte[] INVERT_AROUND_X;
    public static final byte[][] ICON_ROTATION_MAP;
    
    private BlockHelper() {
    }
    
    public static int getHighestY(final World world, final int x, final int z) {
        return world.func_175726_f(new BlockPos(x, 0, z)).func_76625_h() + 16;
    }
    
    public static int getSurfaceBlockY(final World world, final int x, final int z) {
        int y = world.func_175726_f(new BlockPos(x, 0, z)).func_76625_h() + 16;
        while (--y >= 0) {
            final BlockPos pos = new BlockPos(x, y, z);
            final IBlockState state = world.func_180495_p(pos);
            final Block block = state.func_177230_c();
            if (!block.isAir(state, (IBlockAccess)world, pos) && !block.func_176200_f((IBlockAccess)world, pos) && !block.isLeaves(state, (IBlockAccess)world, pos) && !block.isFoliage((IBlockAccess)world, pos) && !block.canBeReplacedByLeaves(state, (IBlockAccess)world, pos)) {
                return y;
            }
        }
        return y;
    }
    
    public static int getTopBlockY(final World world, final int x, final int z) {
        int y = world.func_175726_f(new BlockPos(x, 0, z)).func_76625_h() + 16;
        while (--y >= 0) {
            final BlockPos pos = new BlockPos(x, y, z);
            final IBlockState state = world.func_180495_p(pos);
            final Block block = state.func_177230_c();
            if (!block.isAir(state, (IBlockAccess)world, pos)) {
                return y;
            }
        }
        return y;
    }
    
    public static int determineXZPlaceFacing(final EntityLivingBase living) {
        final int quadrant = MathHelper.func_76128_c(living.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        switch (quadrant) {
            case 0: {
                return 2;
            }
            case 1: {
                return 5;
            }
            case 2: {
                return 3;
            }
            case 3: {
                return 4;
            }
            default: {
                return 3;
            }
        }
    }
    
    public static boolean isEqual(final Block blockA, final Block blockB) {
        return blockA == blockB || (!(blockA == null | blockB == null) && (blockA.equals(blockB) || blockA.func_149667_c(blockB)));
    }
    
    public static IBlockState getAdjacentBlock(final World world, BlockPos pos, final EnumFacing dir) {
        pos = pos.func_177972_a(dir);
        return (world == null || !world.func_175667_e(pos)) ? Blocks.field_150350_a.func_176223_P() : world.func_180495_p(pos);
    }
    
    public static TileEntity getAdjacentTileEntity(final World world, BlockPos pos, final EnumFacing dir) {
        pos = pos.func_177972_a(dir);
        return (world == null || !world.func_175667_e(pos)) ? null : world.func_175625_s(pos);
    }
    
    public static TileEntity getAdjacentTileEntity(final World world, final BlockPos pos, final int side) {
        return (world == null) ? null : getAdjacentTileEntity(world, pos, EnumFacing.field_82609_l[side]);
    }
    
    public static TileEntity getAdjacentTileEntity(final TileEntity refTile, final EnumFacing dir) {
        return (refTile == null) ? null : getAdjacentTileEntity(refTile.func_145831_w(), refTile.func_174877_v(), dir);
    }
    
    public static TileEntity getAdjacentTileEntity(final TileEntity refTile, final int side) {
        return (refTile == null) ? null : getAdjacentTileEntity(refTile.func_145831_w(), refTile.func_174877_v(), EnumFacing.field_82609_l[side]);
    }
    
    public static int determineAdjacentSide(final TileEntity refTile, final BlockPos pos) {
        return (pos.func_177956_o() > refTile.func_174877_v().func_177956_o()) ? 1 : ((pos.func_177956_o() < refTile.func_174877_v().func_177956_o()) ? 0 : ((pos.func_177952_p() > refTile.func_174877_v().func_177952_p()) ? 3 : ((pos.func_177952_p() < refTile.func_174877_v().func_177952_p()) ? 2 : ((pos.func_177958_n() > refTile.func_174877_v().func_177958_n()) ? 5 : 4))));
    }
    
    public static int[] getAdjacentCoordinatesForSide(final RayTraceResult trace) {
        final BlockPos pos = trace.func_178782_a();
        return getAdjacentCoordinatesForSide(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), trace.field_178784_b.ordinal());
    }
    
    public static int[] getAdjacentCoordinatesForSide(final int x, final int y, final int z, final int side) {
        return new int[] { x + BlockHelper.SIDE_COORD_MOD[side][0], y + BlockHelper.SIDE_COORD_MOD[side][1], z + BlockHelper.SIDE_COORD_MOD[side][2] };
    }
    
    public static AxisAlignedBB getAdjacentAABBForSide(final RayTraceResult trace) {
        final BlockPos pos = trace.func_178782_a();
        return getAdjacentAABBForSide(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), trace.field_178784_b.ordinal());
    }
    
    public static AxisAlignedBB getAdjacentAABBForSide(final BlockPos pos, final EnumFacing side) {
        return getAdjacentAABBForSide(pos, side.ordinal());
    }
    
    public static AxisAlignedBB getAdjacentAABBForSide(final BlockPos pos, final int side) {
        return getAdjacentAABBForSide(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), side);
    }
    
    public static AxisAlignedBB getAdjacentAABBForSide(final int x, final int y, final int z, final int side) {
        return new AxisAlignedBB((double)(x + BlockHelper.SIDE_COORD_MOD[side][0]), (double)(y + BlockHelper.SIDE_COORD_MOD[side][1]), (double)(z + BlockHelper.SIDE_COORD_MOD[side][2]), (double)(x + BlockHelper.SIDE_COORD_AABB[side][0]), (double)(y + BlockHelper.SIDE_COORD_AABB[side][1]), (double)(z + BlockHelper.SIDE_COORD_AABB[side][2]));
    }
    
    public static int getLeftSide(final int side) {
        return BlockHelper.SIDE_LEFT[side];
    }
    
    public static int getRightSide(final int side) {
        return BlockHelper.SIDE_RIGHT[side];
    }
    
    public static int getOppositeSide(final int side) {
        return BlockHelper.SIDE_OPPOSITE[side];
    }
    
    public static int getAboveSide(final int side) {
        return BlockHelper.SIDE_ABOVE[side];
    }
    
    public static int getBelowSide(final int side) {
        return BlockHelper.SIDE_BELOW[side];
    }
    
    public static boolean canRotate(final Block block) {
        return Block.func_149682_b(block) < BlockHelper.MAX_ID && BlockHelper.rotateType[Block.func_149682_b(block)] != 0;
    }
    
    public static IBlockState rotateVanillaBlock(final World world, final IBlockState state, final BlockPos pos) {
        final int bId = Block.func_149682_b(state.func_177230_c());
        int bMeta = state.func_177230_c().func_176201_c(state);
        final Block block = state.func_177230_c();
        switch (BlockHelper.rotateType[bId]) {
            case 1: {
                return block.func_176203_a(++bMeta % 8);
            }
            case 2: {
                return block.func_176203_a((bMeta + 8) % 16);
            }
            case 3: {
                for (final EnumFacing facing : EnumFacing.field_176754_o) {
                    final BlockPos offsetPos = pos.func_177972_a(facing);
                    if (isEqual(world.func_180495_p(offsetPos).func_177230_c(), state.func_177230_c())) {
                        world.func_180501_a(offsetPos, state.func_177230_c().func_176203_a((int)BlockHelper.SIDE_OPPOSITE[bMeta]), 1);
                        return block.func_176203_a((int)BlockHelper.SIDE_OPPOSITE[bMeta]);
                    }
                }
                return block.func_176203_a((int)BlockHelper.SIDE_LEFT[bMeta]);
            }
            default: {
                return block.func_176203_a(bMeta);
            }
        }
    }
    
    public static List<ItemStack> breakBlock(final World worldObj, final BlockPos pos, final IBlockState state, final int fortune, final boolean doBreak, final boolean silkTouch) {
        return breakBlock(worldObj, null, pos, state, fortune, doBreak, silkTouch);
    }
    
    public static List<ItemStack> breakBlock(final World worldObj, final EntityPlayer player, final BlockPos pos, final IBlockState state, final int fortune, final boolean doBreak, final boolean silkTouch) {
        if (state.func_185887_b(worldObj, pos) == -1.0f) {
            return new LinkedList<ItemStack>();
        }
        final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        if (silkTouch && state.func_177230_c().canSilkHarvest(worldObj, pos, state, player)) {
            ret.add((Object)createStackedBlock(state));
        }
        else {
            state.func_177230_c().getDrops((NonNullList)ret, (IBlockAccess)worldObj, pos, state, fortune);
        }
        if (!doBreak) {
            return (List<ItemStack>)ret;
        }
        worldObj.func_175718_b(2001, pos, Block.func_176210_f(state));
        worldObj.func_175698_g(pos);
        final List<EntityItem> result = worldObj.func_72872_a((Class)EntityItem.class, new AxisAlignedBB((double)(pos.func_177958_n() - 2), (double)(pos.func_177956_o() - 2), (double)(pos.func_177952_p() - 2), (double)(pos.func_177958_n() + 3), (double)(pos.func_177956_o() + 3), (double)(pos.func_177952_p() + 3)));
        for (final EntityItem entity : result) {
            if (!entity.field_70128_L) {
                if (entity.func_92059_d().func_190916_E() <= 0) {
                    continue;
                }
                ret.add((Object)entity.func_92059_d());
                entity.field_70170_p.func_72900_e((Entity)entity);
            }
        }
        return (List<ItemStack>)ret;
    }
    
    public static ItemStack createStackedBlock(final IBlockState state) {
        final Item item = Item.func_150898_a(state.func_177230_c());
        if (item.func_77614_k()) {
            return new ItemStack(item, 1, state.func_177230_c().func_176201_c(state));
        }
        return new ItemStack(item, 1, 0);
    }
    
    public static void callBlockUpdate(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        world.func_184138_a(pos, state, state, 3);
    }
    
    public void callNeighborStateChange(final World world, final BlockPos pos) {
        world.func_175685_c(pos, world.func_180495_p(pos).func_177230_c(), false);
    }
    
    public void callNeighborTileChange(final World world, final BlockPos pos) {
        world.func_175666_e(pos, world.func_180495_p(pos).func_177230_c());
    }
    
    static {
        BlockHelper.MAX_ID = 4096;
        BlockHelper.rotateType = new byte[BlockHelper.MAX_ID];
        SIDE_COORD_MOD = new int[][] { { 0, -1, 0 }, { 0, 1, 0 }, { 0, 0, -1 }, { 0, 0, 1 }, { -1, 0, 0 }, { 1, 0, 0 } };
        BlockHelper.SIDE_COORD_AABB = new float[][] { { 1.0f, -2.0f, 1.0f }, { 1.0f, 2.0f, 1.0f }, { 1.0f, 1.0f, 1.0f }, { 1.0f, 1.0f, 2.0f }, { 1.0f, 1.0f, 1.0f }, { 2.0f, 1.0f, 1.0f } };
        SIDE_LEFT = new byte[] { 4, 5, 5, 4, 2, 3 };
        SIDE_RIGHT = new byte[] { 5, 4, 4, 5, 3, 2 };
        SIDE_OPPOSITE = new byte[] { 1, 0, 3, 2, 5, 4 };
        SIDE_ABOVE = new byte[] { 3, 2, 1, 1, 1, 1 };
        SIDE_BELOW = new byte[] { 2, 3, 0, 0, 0, 0 };
        ROTATE_CLOCK_Y = new byte[] { 0, 1, 4, 5, 3, 2 };
        ROTATE_CLOCK_Z = new byte[] { 5, 4, 2, 3, 0, 1 };
        ROTATE_CLOCK_X = new byte[] { 2, 3, 1, 0, 4, 5 };
        ROTATE_COUNTER_Y = new byte[] { 0, 1, 5, 4, 2, 3 };
        ROTATE_COUNTER_Z = new byte[] { 4, 5, 2, 3, 1, 0 };
        ROTATE_COUNTER_X = new byte[] { 3, 2, 0, 1, 4, 5 };
        INVERT_AROUND_Y = new byte[] { 0, 1, 3, 2, 5, 4 };
        INVERT_AROUND_Z = new byte[] { 1, 0, 2, 3, 5, 4 };
        INVERT_AROUND_X = new byte[] { 1, 0, 3, 2, 4, 5 };
        (ICON_ROTATION_MAP = new byte[6][])[0] = new byte[] { 0, 1, 2, 3, 4, 5 };
        BlockHelper.ICON_ROTATION_MAP[1] = new byte[] { 1, 0, 2, 3, 4, 5 };
        BlockHelper.ICON_ROTATION_MAP[2] = new byte[] { 3, 2, 0, 1, 4, 5 };
        BlockHelper.ICON_ROTATION_MAP[3] = new byte[] { 3, 2, 1, 0, 5, 4 };
        BlockHelper.ICON_ROTATION_MAP[4] = new byte[] { 3, 2, 5, 4, 0, 1 };
        BlockHelper.ICON_ROTATION_MAP[5] = new byte[] { 3, 2, 4, 5, 1, 0 };
        BlockHelper.rotateType[Block.func_149682_b((Block)Blocks.field_150333_U)] = 2;
        BlockHelper.rotateType[Block.func_149682_b((Block)Blocks.field_150376_bx)] = 2;
        BlockHelper.rotateType[Block.func_149682_b((Block)Blocks.field_180389_cP)] = 2;
        BlockHelper.rotateType[Block.func_149682_b((Block)Blocks.field_185771_cX)] = 2;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150447_bR)] = 3;
        BlockHelper.rotateType[Block.func_149682_b((Block)Blocks.field_150486_ae)] = 3;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150476_ad)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150446_ar)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150389_bf)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150390_bg)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150387_bl)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150372_bz)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150485_bF)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150487_bG)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150481_bH)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_150370_cb)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_180396_cN)] = 1;
        BlockHelper.rotateType[Block.func_149682_b(Blocks.field_185769_cV)] = 1;
    }
    
    public static final class RotationType
    {
        public static final int STAIRS = 1;
        public static final int SLAB = 2;
        public static final int CHEST = 3;
        
        private RotationType() {
        }
    }
}
