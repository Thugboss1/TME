// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;

public class BlockIESlab<E extends Enum<E> & IBlockEnum> extends BlockIETileProvider<E>
{
    public static final PropertyInteger prop_SlabType;
    
    public BlockIESlab(final String name, final Material material, final PropertyEnum<E> property) {
        super(name, material, property, ItemBlockIESlabs.class, new Object[] { BlockIESlab.prop_SlabType });
        this.setAllNotNormalBlock();
        this.field_149783_u = true;
    }
    
    @Override
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.func_176221_a(state, world, pos);
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityIESlab) {
            return state.func_177226_a((IProperty)BlockIESlab.prop_SlabType, (Comparable)((TileEntityIESlab)tile).slabType);
        }
        return state;
    }
    
    @Override
    public TileEntity createBasicTE(final World worldIn, final E meta) {
        return new TileEntityIESlab();
    }
    
    @Override
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    @Override
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity tile, final ItemStack stack) {
        if (tile instanceof TileEntityIESlab && !player.field_71075_bZ.field_75098_d) {
            func_180635_a(world, pos, new ItemStack((Block)this, (((TileEntityIESlab)tile).slabType == 2) ? 2 : 1, this.func_176201_c(state)));
            return;
        }
        super.func_180657_a(world, player, pos, state, tile, stack);
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityIESlab) {
            final int type = ((TileEntityIESlab)te).slabType;
            if (type == 0) {
                return side == EnumFacing.DOWN;
            }
            if (type == 1) {
                return side == EnumFacing.UP;
            }
        }
        return true;
    }
    
    @Override
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityIESlab)) {
            return BlockFaceShape.SOLID;
        }
        final int type = ((TileEntityIESlab)te).slabType;
        if (type == 2) {
            return BlockFaceShape.SOLID;
        }
        if ((type == 0 && side == EnumFacing.DOWN) || (type == 1 && side == EnumFacing.UP)) {
            return BlockFaceShape.SOLID;
        }
        return BlockFaceShape.UNDEFINED;
    }
    
    @Override
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityIESlab)) {
            return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);
        }
        final int type = ((TileEntityIESlab)te).slabType;
        if (type == 0) {
            return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);
        }
        if (type == 1) {
            return new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 1.0);
        }
        return BlockIESlab.field_185505_j;
    }
    
    static {
        prop_SlabType = PropertyInteger.func_177719_a("slabtype", 0, 2);
    }
}
