// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.base;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.util.IStringSerializable;

public class BlockEnumWall<E extends Enum<E> & IStringSerializable> extends BlockEnum<E>
{
    public static final PropertyBool UP;
    public static final PropertyBool NORTH;
    public static final PropertyBool EAST;
    public static final PropertyBool SOUTH;
    public static final PropertyBool WEST;
    protected static final AxisAlignedBB[] AABB_BY_INDEX;
    protected static final AxisAlignedBB[] CLIP_AABB_BY_INDEX;
    
    public BlockEnumWall(final Material material, final Class<E> enumClass, final String propName) {
        super(material, enumClass, propName);
    }
    
    public BlockEnumWall(final Material material, final Class<E> enumClass) {
        this(material, enumClass, "type");
    }
    
    @Override
    protected BlockStateContainer createStateContainer() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)this.getProperty(), (IProperty)BlockEnumWall.UP, (IProperty)BlockEnumWall.NORTH, (IProperty)BlockEnumWall.EAST, (IProperty)BlockEnumWall.SOUTH, (IProperty)BlockEnumWall.WEST }).build();
    }
    
    public AxisAlignedBB func_185496_a(IBlockState state, final IBlockAccess source, final BlockPos pos) {
        state = state.func_185899_b(source, pos);
        return BlockEnumWall.AABB_BY_INDEX[getAABBIndex(state)];
    }
    
    public AxisAlignedBB func_180646_a(IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        blockState = blockState.func_185899_b(worldIn, pos);
        return BlockEnumWall.CLIP_AABB_BY_INDEX[getAABBIndex(blockState)];
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176205_b(final IBlockAccess worldIn, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    private boolean canConnectTo(final IBlockAccess worldIn, final BlockPos pos) {
        final IBlockState worldState = worldIn.func_180495_p(pos);
        final Block block = worldState.func_177230_c();
        return block != Blocks.field_180401_cv && (block == this || block instanceof BlockFenceGate || (worldState.func_185904_a().func_76218_k() && worldState.func_185917_h() && worldState.func_185904_a() != Material.field_151572_C));
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return side != EnumFacing.DOWN || super.func_176225_a(blockState, blockAccess, pos, side);
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final boolean canNorth = this.canConnectTo(worldIn, pos.func_177978_c());
        final boolean canEast = this.canConnectTo(worldIn, pos.func_177974_f());
        final boolean canSouth = this.canConnectTo(worldIn, pos.func_177968_d());
        final boolean canWest = this.canConnectTo(worldIn, pos.func_177976_e());
        final boolean flag4 = (canNorth && !canEast && canSouth && !canWest) || (!canNorth && canEast && !canSouth && canWest);
        return state.func_177226_a((IProperty)BlockEnumWall.UP, (Comparable)(!flag4 || !worldIn.func_175623_d(pos.func_177984_a()))).func_177226_a((IProperty)BlockEnumWall.NORTH, (Comparable)canNorth).func_177226_a((IProperty)BlockEnumWall.EAST, (Comparable)canEast).func_177226_a((IProperty)BlockEnumWall.SOUTH, (Comparable)canSouth).func_177226_a((IProperty)BlockEnumWall.WEST, (Comparable)canWest);
    }
    
    protected ItemStack func_180643_i(final IBlockState state) {
        return new ItemStack((Block)this, 1, this.func_180651_a(state));
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return super.func_176201_c(state);
    }
    
    private static int getAABBIndex(final IBlockState state) {
        int i = 0;
        if (state.func_177229_b((IProperty)BlockEnumWall.NORTH)) {
            i |= 1 << EnumFacing.NORTH.func_176736_b();
        }
        if (state.func_177229_b((IProperty)BlockEnumWall.EAST)) {
            i |= 1 << EnumFacing.EAST.func_176736_b();
        }
        if (state.func_177229_b((IProperty)BlockEnumWall.SOUTH)) {
            i |= 1 << EnumFacing.SOUTH.func_176736_b();
        }
        if (state.func_177229_b((IProperty)BlockEnumWall.WEST)) {
            i |= 1 << EnumFacing.WEST.func_176736_b();
        }
        return i;
    }
    
    static {
        UP = PropertyBool.func_177716_a("up");
        NORTH = PropertyBool.func_177716_a("north");
        EAST = PropertyBool.func_177716_a("east");
        SOUTH = PropertyBool.func_177716_a("south");
        WEST = PropertyBool.func_177716_a("west");
        AABB_BY_INDEX = new AxisAlignedBB[] { new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.0, 0.75), new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.25, 0.75, 1.0, 0.75), new AxisAlignedBB(0.0, 0.0, 0.25, 0.75, 1.0, 1.0), new AxisAlignedBB(0.25, 0.0, 0.0, 0.75, 1.0, 0.75), new AxisAlignedBB(0.3125, 0.0, 0.0, 0.6875, 0.875, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.75, 1.0, 0.75), new AxisAlignedBB(0.0, 0.0, 0.0, 0.75, 1.0, 1.0), new AxisAlignedBB(0.25, 0.0, 0.25, 1.0, 1.0, 0.75), new AxisAlignedBB(0.25, 0.0, 0.25, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.3125, 1.0, 0.875, 0.6875), new AxisAlignedBB(0.0, 0.0, 0.25, 1.0, 1.0, 1.0), new AxisAlignedBB(0.25, 0.0, 0.0, 1.0, 1.0, 0.75), new AxisAlignedBB(0.25, 0.0, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.75), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0) };
        CLIP_AABB_BY_INDEX = new AxisAlignedBB[] { BlockEnumWall.AABB_BY_INDEX[0].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[1].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[2].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[3].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[4].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[5].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[6].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[7].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[8].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[9].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[10].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[11].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[12].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[13].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[14].func_186666_e(1.5), BlockEnumWall.AABB_BY_INDEX[15].func_186666_e(1.5) };
    }
}
