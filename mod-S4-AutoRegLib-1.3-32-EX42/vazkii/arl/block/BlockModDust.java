// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.block;

import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyEnum;
import vazkii.arl.interf.IBlockColorProvider;

public abstract class BlockModDust extends BlockMod implements IBlockColorProvider
{
    public static final PropertyEnum<EnumAttachPosition> NORTH;
    public static final PropertyEnum<EnumAttachPosition> EAST;
    public static final PropertyEnum<EnumAttachPosition> SOUTH;
    public static final PropertyEnum<EnumAttachPosition> WEST;
    protected static final AxisAlignedBB[] WIRE_AABB;
    
    public BlockModDust(final String name) {
        super(name, Material.field_151594_q, new String[0]);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockModDust.NORTH, (Comparable)EnumAttachPosition.NONE).func_177226_a((IProperty)BlockModDust.EAST, (Comparable)EnumAttachPosition.NONE).func_177226_a((IProperty)BlockModDust.SOUTH, (Comparable)EnumAttachPosition.NONE).func_177226_a((IProperty)BlockModDust.WEST, (Comparable)EnumAttachPosition.NONE));
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockModDust.WIRE_AABB[getAABBIndex(state.func_185899_b(source, pos))];
    }
    
    private static int getAABBIndex(final IBlockState state) {
        int i = 0;
        final boolean north = state.func_177229_b((IProperty)BlockModDust.NORTH) != EnumAttachPosition.NONE;
        final boolean east = state.func_177229_b((IProperty)BlockModDust.EAST) != EnumAttachPosition.NONE;
        final boolean south = state.func_177229_b((IProperty)BlockModDust.SOUTH) != EnumAttachPosition.NONE;
        final boolean west = state.func_177229_b((IProperty)BlockModDust.WEST) != EnumAttachPosition.NONE;
        if (north || (south && !east && !west)) {
            i |= 1 << EnumFacing.NORTH.func_176736_b();
        }
        if (east || (west && !north && !south)) {
            i |= 1 << EnumFacing.EAST.func_176736_b();
        }
        if (south || (north && !east && !west)) {
            i |= 1 << EnumFacing.SOUTH.func_176736_b();
        }
        if (west || (east && !north && !south)) {
            i |= 1 << EnumFacing.WEST.func_176736_b();
        }
        return i;
    }
    
    @Nonnull
    public IBlockState func_176221_a(@Nonnull IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        state = state.func_177226_a((IProperty)BlockModDust.WEST, (Comparable)this.getAttachPosition(worldIn, pos, EnumFacing.WEST));
        state = state.func_177226_a((IProperty)BlockModDust.EAST, (Comparable)this.getAttachPosition(worldIn, pos, EnumFacing.EAST));
        state = state.func_177226_a((IProperty)BlockModDust.NORTH, (Comparable)this.getAttachPosition(worldIn, pos, EnumFacing.NORTH));
        state = state.func_177226_a((IProperty)BlockModDust.SOUTH, (Comparable)this.getAttachPosition(worldIn, pos, EnumFacing.SOUTH));
        return state;
    }
    
    protected EnumAttachPosition getAttachPosition(final IBlockAccess worldIn, final BlockPos pos, final EnumFacing direction) {
        final BlockPos blockpos = pos.func_177972_a(direction);
        final IBlockState iblockstate = worldIn.func_180495_p(pos.func_177972_a(direction));
        if (!this.canConnectTo(worldIn.func_180495_p(blockpos), direction, worldIn, blockpos) && (iblockstate.func_185915_l() || !this.canConnectUpwardsTo(worldIn, blockpos.func_177977_b()))) {
            final IBlockState iblockstate2 = worldIn.func_180495_p(pos.func_177984_a());
            if (!iblockstate2.func_185915_l()) {
                final boolean flag = worldIn.func_180495_p(blockpos).isSideSolid(worldIn, blockpos, EnumFacing.UP) || worldIn.func_180495_p(blockpos).func_177230_c() == Blocks.field_150426_aN;
                if (flag && this.canConnectUpwardsTo(worldIn, blockpos.func_177984_a())) {
                    if (iblockstate.func_185898_k()) {
                        return EnumAttachPosition.UP;
                    }
                    return EnumAttachPosition.SIDE;
                }
            }
            return EnumAttachPosition.NONE;
        }
        return EnumAttachPosition.SIDE;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, @Nonnull final IBlockAccess worldIn, @Nonnull final BlockPos pos) {
        return null;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176196_c(final World worldIn, @Nonnull final BlockPos pos) {
        return worldIn.func_180495_p(pos.func_177977_b()).isSideSolid((IBlockAccess)worldIn, pos.func_177977_b(), EnumFacing.UP) || worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150426_aN;
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (!worldIn.field_72995_K && !this.func_176196_c(worldIn, pos)) {
            this.func_176226_b(worldIn, pos, state, 0);
            worldIn.func_175698_g(pos);
        }
    }
    
    protected boolean canConnectUpwardsTo(final IBlockAccess worldIn, final BlockPos pos) {
        return this.canConnectTo(worldIn.func_180495_p(pos), null, worldIn, pos);
    }
    
    protected boolean canConnectTo(final IBlockState blockState, @Nullable final EnumFacing side, final IBlockAccess world, final BlockPos pos) {
        final Block block = blockState.func_177230_c();
        return block == this;
    }
    
    @Nonnull
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, @Nonnull final IBlockState state) {
        return new ItemStack(this.func_180660_a(state, worldIn.field_73012_v, 0));
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P();
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @Nonnull
    public IBlockState func_185499_a(@Nonnull final IBlockState state, final Rotation rot) {
        switch (rot) {
            case CLOCKWISE_180: {
                return state.func_177226_a((IProperty)BlockModDust.NORTH, state.func_177229_b((IProperty)BlockModDust.SOUTH)).func_177226_a((IProperty)BlockModDust.EAST, state.func_177229_b((IProperty)BlockModDust.WEST)).func_177226_a((IProperty)BlockModDust.SOUTH, state.func_177229_b((IProperty)BlockModDust.NORTH)).func_177226_a((IProperty)BlockModDust.WEST, state.func_177229_b((IProperty)BlockModDust.EAST));
            }
            case COUNTERCLOCKWISE_90: {
                return state.func_177226_a((IProperty)BlockModDust.NORTH, state.func_177229_b((IProperty)BlockModDust.EAST)).func_177226_a((IProperty)BlockModDust.EAST, state.func_177229_b((IProperty)BlockModDust.SOUTH)).func_177226_a((IProperty)BlockModDust.SOUTH, state.func_177229_b((IProperty)BlockModDust.WEST)).func_177226_a((IProperty)BlockModDust.WEST, state.func_177229_b((IProperty)BlockModDust.NORTH));
            }
            case CLOCKWISE_90: {
                return state.func_177226_a((IProperty)BlockModDust.NORTH, state.func_177229_b((IProperty)BlockModDust.WEST)).func_177226_a((IProperty)BlockModDust.EAST, state.func_177229_b((IProperty)BlockModDust.NORTH)).func_177226_a((IProperty)BlockModDust.SOUTH, state.func_177229_b((IProperty)BlockModDust.EAST)).func_177226_a((IProperty)BlockModDust.WEST, state.func_177229_b((IProperty)BlockModDust.SOUTH));
            }
            default: {
                return state;
            }
        }
    }
    
    @Nonnull
    public IBlockState func_185471_a(@Nonnull final IBlockState state, final Mirror mirrorIn) {
        switch (mirrorIn) {
            case LEFT_RIGHT: {
                return state.func_177226_a((IProperty)BlockModDust.NORTH, state.func_177229_b((IProperty)BlockModDust.SOUTH)).func_177226_a((IProperty)BlockModDust.SOUTH, state.func_177229_b((IProperty)BlockModDust.NORTH));
            }
            case FRONT_BACK: {
                return state.func_177226_a((IProperty)BlockModDust.EAST, state.func_177229_b((IProperty)BlockModDust.WEST)).func_177226_a((IProperty)BlockModDust.WEST, state.func_177229_b((IProperty)BlockModDust.EAST));
            }
            default: {
                return super.func_185471_a(state, mirrorIn);
            }
        }
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockModDust.NORTH, (IProperty)BlockModDust.EAST, (IProperty)BlockModDust.SOUTH, (IProperty)BlockModDust.WEST });
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos blockPos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a((Block)this);
    }
    
    public abstract int getColor(final IBlockAccess p0, final IBlockState p1, final BlockPos p2, final int p3);
    
    @Override
    public IBlockColor getBlockColor() {
        return (state, world, pos, tint) -> this.getColor(world, state, pos, tint);
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return (stack, tint) -> 16777215;
    }
    
    static {
        NORTH = PropertyEnum.func_177709_a("north", (Class)EnumAttachPosition.class);
        EAST = PropertyEnum.func_177709_a("east", (Class)EnumAttachPosition.class);
        SOUTH = PropertyEnum.func_177709_a("south", (Class)EnumAttachPosition.class);
        WEST = PropertyEnum.func_177709_a("west", (Class)EnumAttachPosition.class);
        WIRE_AABB = new AxisAlignedBB[] { new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.0625, 0.8125), new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.0625, 1.0), new AxisAlignedBB(0.0, 0.0, 0.1875, 0.8125, 0.0625, 0.8125), new AxisAlignedBB(0.0, 0.0, 0.1875, 0.8125, 0.0625, 1.0), new AxisAlignedBB(0.1875, 0.0, 0.0, 0.8125, 0.0625, 0.8125), new AxisAlignedBB(0.1875, 0.0, 0.0, 0.8125, 0.0625, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.8125, 0.0625, 0.8125), new AxisAlignedBB(0.0, 0.0, 0.0, 0.8125, 0.0625, 1.0), new AxisAlignedBB(0.1875, 0.0, 0.1875, 1.0, 0.0625, 0.8125), new AxisAlignedBB(0.1875, 0.0, 0.1875, 1.0, 0.0625, 1.0), new AxisAlignedBB(0.0, 0.0, 0.1875, 1.0, 0.0625, 0.8125), new AxisAlignedBB(0.0, 0.0, 0.1875, 1.0, 0.0625, 1.0), new AxisAlignedBB(0.1875, 0.0, 0.0, 1.0, 0.0625, 0.8125), new AxisAlignedBB(0.1875, 0.0, 0.0, 1.0, 0.0625, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 0.8125), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0) };
    }
    
    protected enum EnumAttachPosition implements BlockMetaVariants.EnumBase
    {
        UP, 
        SIDE, 
        NONE;
    }
}
