// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.NonNullList;
import net.minecraft.stats.StatBase;
import net.minecraft.world.IWorldNameable;
import net.minecraft.block.Block;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockContainer;

public abstract class BlockMekanismContainer extends BlockContainer
{
    protected BlockMekanismContainer(final Material materialIn) {
        super(materialIn);
    }
    
    @Nonnull
    protected abstract ItemStack getDropItem(@Nonnull final IBlockState p0, @Nonnull final IBlockAccess p1, @Nonnull final BlockPos p2);
    
    public void func_180657_a(@Nonnull final World world, final EntityPlayer player, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final TileEntity te, @Nonnull final ItemStack stack) {
        final StatBase blockStats = StatList.func_188055_a((Block)this);
        if (blockStats != null) {
            player.func_71029_a(blockStats);
        }
        player.func_71020_j(0.005f);
        if (!world.field_72995_K) {
            final ItemStack dropItem = this.getDropItem(state, (IBlockAccess)world, pos);
            if (te instanceof IWorldNameable) {
                dropItem.func_151001_c(((IWorldNameable)te).func_70005_c_());
            }
            Block.func_180635_a(world, pos, dropItem);
        }
        world.func_175698_g(pos);
    }
    
    @Deprecated
    protected boolean func_149700_E() {
        return false;
    }
    
    public void getDrops(@Nonnull final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        drops.add((Object)this.getDropItem(state, world, pos));
    }
    
    public boolean removedByPlayer(@Nonnull final IBlockState state, final World world, @Nonnull final BlockPos pos, @Nonnull final EntityPlayer player, final boolean willHarvest) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, false);
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return this.getDropItem(state, (IBlockAccess)world, pos);
    }
}
