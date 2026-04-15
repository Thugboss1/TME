// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import java.util.Random;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityKeyButton;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import com.jaquadro.minecraft.storagedrawers.core.ModCreativeTabs;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.Block;

public class BlockKeyButton extends Block implements ITileEntityProvider
{
    public static final PropertyDirection FACING;
    public static final PropertyBool POWERED;
    public static final PropertyEnum<EnumKeyType> VARIANT;
    private static final double U3 = 0.1875;
    private static final double U13 = 0.8125;
    protected static final AxisAlignedBB AABB_DOWN_OFF;
    protected static final AxisAlignedBB AABB_UP_OFF;
    protected static final AxisAlignedBB AABB_NORTH_OFF;
    protected static final AxisAlignedBB AABB_SOUTH_OFF;
    protected static final AxisAlignedBB AABB_WEST_OFF;
    protected static final AxisAlignedBB AABB_EAST_OFF;
    protected static final AxisAlignedBB AABB_DOWN_ON;
    protected static final AxisAlignedBB AABB_UP_ON;
    protected static final AxisAlignedBB AABB_NORTH_ON;
    protected static final AxisAlignedBB AABB_SOUTH_ON;
    protected static final AxisAlignedBB AABB_WEST_ON;
    protected static final AxisAlignedBB AABB_EAST_ON;
    
    public BlockKeyButton(final String registryName, final String blockName) {
        super(Material.field_151594_q);
        this.func_149711_c(5.0f);
        this.func_149663_c(blockName);
        this.setRegistryName(registryName);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149647_a(ModCreativeTabs.tabStorageDrawers);
        this.func_149675_a(true);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockKeyButton.FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)BlockKeyButton.POWERED, (Comparable)false).func_177226_a((IProperty)BlockKeyButton.VARIANT, (Comparable)EnumKeyType.DRAWER));
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockKeyButton.field_185506_k;
    }
    
    public int func_149738_a(final World worldIn) {
        return 5;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }
    
    public boolean func_176198_a(final World worldIn, final BlockPos pos, final EnumFacing side) {
        return canPlaceBlock(worldIn, pos, side.func_176734_d());
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        for (final EnumFacing facing : EnumFacing.values()) {
            if (canPlaceBlock(worldIn, pos, facing)) {
                return true;
            }
        }
        return false;
    }
    
    protected static boolean canPlaceBlock(final World world, final BlockPos pos, final EnumFacing facing) {
        final BlockPos blockPos = pos.func_177972_a(facing);
        return world.func_180495_p(blockPos).isSideSolid((IBlockAccess)world, blockPos, facing.func_176734_d());
    }
    
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        if (canPlaceBlock(world, pos, facing.func_176734_d())) {
            return this.func_176203_a(meta).func_177226_a((IProperty)BlockKeyButton.FACING, (Comparable)facing).func_177226_a((IProperty)BlockKeyButton.POWERED, (Comparable)false);
        }
        return this.func_176203_a(meta).func_177226_a((IProperty)BlockKeyButton.FACING, (Comparable)EnumFacing.DOWN).func_177226_a((IProperty)BlockKeyButton.POWERED, (Comparable)false);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, @Nonnull final ItemStack stack) {
        final TileEntityKeyButton tile = this.getTileEntity((IBlockAccess)worldIn, pos);
        if (tile != null) {
            tile.setDirection((EnumFacing)state.func_177229_b((IProperty)BlockKeyButton.FACING));
        }
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public void func_189540_a(IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        state = this.func_176221_a(state, (IBlockAccess)worldIn, pos);
        if (this.checkForDrop(worldIn, pos, state) && !canPlaceBlock(worldIn, pos, ((EnumFacing)state.func_177229_b((IProperty)BlockKeyButton.FACING)).func_176734_d())) {
            this.func_176226_b(worldIn, pos, state, 0);
            worldIn.func_175698_g(pos);
        }
    }
    
    private boolean checkForDrop(final World world, final BlockPos pos, final IBlockState state) {
        if (this.func_176196_c(world, pos)) {
            return true;
        }
        this.func_176226_b(world, pos, state, 0);
        world.func_175698_g(pos);
        return false;
    }
    
    public AxisAlignedBB func_185496_a(IBlockState state, final IBlockAccess source, final BlockPos pos) {
        state = this.func_176221_a(state, source, pos);
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockKeyButton.FACING);
        final boolean powered = (boolean)state.func_177229_b((IProperty)BlockKeyButton.POWERED);
        switch (facing) {
            case EAST: {
                return powered ? BlockKeyButton.AABB_EAST_ON : BlockKeyButton.AABB_EAST_OFF;
            }
            case WEST: {
                return powered ? BlockKeyButton.AABB_WEST_ON : BlockKeyButton.AABB_WEST_OFF;
            }
            case SOUTH: {
                return powered ? BlockKeyButton.AABB_SOUTH_ON : BlockKeyButton.AABB_SOUTH_OFF;
            }
            case NORTH: {
                return powered ? BlockKeyButton.AABB_NORTH_ON : BlockKeyButton.AABB_NORTH_OFF;
            }
            case UP: {
                return powered ? BlockKeyButton.AABB_UP_ON : BlockKeyButton.AABB_UP_OFF;
            }
            case DOWN: {
                return powered ? BlockKeyButton.AABB_DOWN_ON : BlockKeyButton.AABB_DOWN_OFF;
            }
            default: {
                return BlockKeyButton.field_185506_k;
            }
        }
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        state = this.func_176221_a(state, (IBlockAccess)worldIn, pos);
        if (state.func_177229_b((IProperty)BlockKeyButton.POWERED)) {
            return true;
        }
        final TileEntityKeyButton tile = this.getTileEntity((IBlockAccess)worldIn, pos);
        if (tile != null) {
            tile.setPowered(true);
        }
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockKeyButton.POWERED, (Comparable)true), 3);
        worldIn.func_175704_b(pos, pos);
        worldIn.func_184133_a(playerIn, pos, SoundEvents.field_187839_fV, SoundCategory.BLOCKS, 0.3f, 0.6f);
        this.notifyNeighbors(worldIn, pos, (EnumFacing)state.func_177229_b((IProperty)BlockKeyButton.FACING));
        worldIn.func_175684_a(pos, (Block)this, this.func_149738_a(worldIn));
        final BlockPos targetPos = pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)BlockKeyButton.FACING)).func_176734_d());
        final Block target = worldIn.func_180495_p(targetPos).func_177230_c();
        if (target instanceof BlockController) {
            final BlockController controller = (BlockController)target;
            controller.toggle(worldIn, targetPos, playerIn, (EnumKeyType)state.func_177229_b((IProperty)BlockKeyButton.VARIANT));
        }
        else if (target instanceof BlockSlave) {
            final BlockSlave slave = (BlockSlave)target;
            slave.toggle(worldIn, targetPos, playerIn, (EnumKeyType)state.func_177229_b((IProperty)BlockKeyButton.VARIANT));
        }
        return true;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, IBlockState state) {
        state = this.func_176221_a(state, (IBlockAccess)worldIn, pos);
        if (state.func_177229_b((IProperty)BlockKeyButton.POWERED)) {
            this.notifyNeighbors(worldIn, pos, (EnumFacing)state.func_177229_b((IProperty)BlockKeyButton.FACING));
        }
        worldIn.func_175713_t(pos);
        super.func_180663_b(worldIn, pos, state);
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        super.func_189539_a(state, worldIn, pos, id, param);
        final TileEntity tile = worldIn.func_175625_s(pos);
        return tile != null && tile.func_145842_c(id, param);
    }
    
    @Nonnull
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileEntityKeyButton();
    }
    
    public TileEntityKeyButton getTileEntity(final IBlockAccess blockAccess, final BlockPos pos) {
        final TileEntity tile = blockAccess.func_175625_s(pos);
        return (tile instanceof TileEntityKeyButton) ? tile : null;
    }
    
    public int func_180656_a(IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        blockState = this.func_176221_a(blockState, blockAccess, pos);
        return blockState.func_177229_b((IProperty)BlockKeyButton.POWERED) ? 15 : 0;
    }
    
    public int func_176211_b(IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        blockState = this.func_176221_a(blockState, blockAccess, pos);
        return blockState.func_177229_b((IProperty)BlockKeyButton.POWERED) ? ((blockState.func_177229_b((IProperty)BlockKeyButton.FACING) == side) ? 15 : 0) : 0;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public void func_180645_a(final World worldIn, final BlockPos pos, final IBlockState state, final Random random) {
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, IBlockState state, final Random rand) {
        state = this.func_176221_a(state, (IBlockAccess)worldIn, pos);
        if (worldIn.field_72995_K || !(boolean)state.func_177229_b((IProperty)BlockKeyButton.POWERED)) {
            return;
        }
        final TileEntityKeyButton tile = this.getTileEntity((IBlockAccess)worldIn, pos);
        if (tile != null) {
            tile.setPowered(false);
        }
        worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BlockKeyButton.POWERED, (Comparable)false));
        this.notifyNeighbors(worldIn, pos, (EnumFacing)state.func_177229_b((IProperty)BlockKeyButton.FACING));
        worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187837_fU, SoundCategory.BLOCKS, 0.3f, 0.5f);
        worldIn.func_175704_b(pos, pos);
    }
    
    private void notifyNeighbors(final World worldIn, final BlockPos pos, final EnumFacing facing) {
        worldIn.func_175685_c(pos, (Block)this, false);
        worldIn.func_175685_c(pos.func_177972_a(facing.func_176734_d()), (Block)this, false);
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)BlockKeyButton.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)BlockKeyButton.FACING)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        return state.func_185907_a(mirrorIn.func_185800_a((EnumFacing)state.func_177229_b((IProperty)BlockKeyButton.FACING)));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockKeyButton.FACING, (IProperty)BlockKeyButton.POWERED, (IProperty)BlockKeyButton.VARIANT });
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntityKeyButton tile = this.getTileEntity(worldIn, pos);
        if (tile == null) {
            return state;
        }
        return state.func_177226_a((IProperty)BlockKeyButton.FACING, (Comparable)tile.getDirection()).func_177226_a((IProperty)BlockKeyButton.POWERED, (Comparable)tile.isPowered());
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockKeyButton.VARIANT, (Comparable)EnumKeyType.byMetadata(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumKeyType)state.func_177229_b((IProperty)BlockKeyButton.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final EnumKeyType type : EnumKeyType.values()) {
            list.add((Object)new ItemStack((Block)this, 1, type.getMetadata()));
        }
    }
    
    static {
        FACING = PropertyDirection.func_177714_a("facing");
        POWERED = PropertyBool.func_177716_a("powered");
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)EnumKeyType.class);
        AABB_DOWN_OFF = new AxisAlignedBB(0.1875, 0.875, 0.1875, 0.8125, 1.0, 0.8125);
        AABB_UP_OFF = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.125, 0.8125);
        AABB_NORTH_OFF = new AxisAlignedBB(0.1875, 0.1875, 0.875, 0.8125, 0.8125, 1.0);
        AABB_SOUTH_OFF = new AxisAlignedBB(0.1875, 0.1875, 0.0, 0.8125, 0.8125, 0.125);
        AABB_WEST_OFF = new AxisAlignedBB(0.875, 0.1875, 0.1875, 1.0, 0.8125, 0.8125);
        AABB_EAST_OFF = new AxisAlignedBB(0.0, 0.1875, 0.1875, 0.125, 0.8125, 0.8125);
        AABB_DOWN_ON = new AxisAlignedBB(0.1875, 0.937, 0.1875, 0.8125, 1.0, 0.8125);
        AABB_UP_ON = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.0625, 0.8125);
        AABB_NORTH_ON = new AxisAlignedBB(0.1875, 0.1875, 0.937, 0.8125, 0.8125, 1.0);
        AABB_SOUTH_ON = new AxisAlignedBB(0.1875, 0.1875, 0.0, 0.8125, 0.8125, 0.0625);
        AABB_WEST_ON = new AxisAlignedBB(0.937, 0.1875, 0.1875, 1.0, 0.8125, 0.8125);
        AABB_EAST_ON = new AxisAlignedBB(0.0, 0.1875, 0.1875, 0.0625, 0.8125, 0.8125);
    }
}
