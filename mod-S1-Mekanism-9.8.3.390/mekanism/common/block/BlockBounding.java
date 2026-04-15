// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import mekanism.common.tile.TileEntityAdvancedBoundingBlock;
import net.minecraft.util.math.Vec3i;
import mekanism.common.base.IBoundingBlock;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.properties.IProperty;
import javax.annotation.Nonnull;
import mekanism.common.block.states.BlockStateBounding;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.tile.TileEntityBoundingBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;

public class BlockBounding extends Block
{
    @Nullable
    private static BlockPos getMainBlockPos(final IBlockAccess world, final BlockPos thisPos) {
        final TileEntity te = world.func_175625_s(thisPos);
        if (te instanceof TileEntityBoundingBlock && !thisPos.equals((Object)((TileEntityBoundingBlock)te).getMainPos())) {
            return ((TileEntityBoundingBlock)te).getMainPos();
        }
        return null;
    }
    
    private static void removeMainBlock(final World world, final BlockPos thisPos) {
        final BlockPos mainPos = getMainBlockPos((IBlockAccess)world, thisPos);
        if (mainPos != null) {
            final IBlockState state = world.func_180495_p(mainPos);
            if (!state.func_177230_c().isAir(state, (IBlockAccess)world, mainPos)) {
                world.func_175698_g(mainPos);
            }
        }
    }
    
    public BlockBounding() {
        super(Material.field_151573_f);
        this.func_149711_c(3.5f);
        this.func_149752_b(8.0f);
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateBounding(this);
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockStateBounding.advancedProperty, (Comparable)(meta > 0));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)BlockStateBounding.advancedProperty)) ? 1 : 0;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final BlockPos mainPos = getMainBlockPos((IBlockAccess)world, pos);
        if (mainPos == null) {
            return false;
        }
        final IBlockState state2 = world.func_180495_p(mainPos);
        return state2.func_177230_c().func_180639_a(world, mainPos, state2, player, hand, side, hitX, hitY, hitZ);
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        removeMainBlock(world, pos);
        super.func_180663_b(world, pos, state);
        world.func_175713_t(pos);
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        final BlockPos mainPos = getMainBlockPos((IBlockAccess)world, pos);
        if (mainPos == null) {
            return ItemStack.field_190927_a;
        }
        final IBlockState state2 = world.func_180495_p(mainPos);
        return state2.func_177230_c().getPickBlock(state2, target, world, mainPos, player);
    }
    
    public boolean removedByPlayer(@Nonnull final IBlockState state, final World world, @Nonnull final BlockPos pos, @Nonnull final EntityPlayer player, final boolean willHarvest) {
        if (willHarvest) {
            return true;
        }
        removeMainBlock(world, pos);
        return super.removedByPlayer(state, world, pos, player, false);
    }
    
    public void getDrops(@Nonnull final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        final BlockPos mainPos = getMainBlockPos(world, pos);
        if (mainPos == null) {
            return;
        }
        final IBlockState state2 = world.func_180495_p(mainPos);
        state2.func_177230_c().getDrops((NonNullList)drops, world, mainPos, state2, fortune);
    }
    
    public void func_180657_a(@Nonnull final World world, final EntityPlayer player, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final TileEntity te, final ItemStack stack) {
        super.func_180657_a(world, player, pos, state, te, stack);
        world.func_175698_g(pos);
    }
    
    @Deprecated
    protected boolean func_149700_E() {
        return false;
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        final TileEntityBoundingBlock tileEntity = (TileEntityBoundingBlock)world.func_175625_s(pos);
        if (tileEntity != null) {
            tileEntity.onNeighborChange(state.func_177230_c());
        }
        final BlockPos mainPos = getMainBlockPos((IBlockAccess)world, pos);
        if (mainPos != null) {
            final IBlockState state2 = world.func_180495_p(mainPos);
            state2.func_177230_c().func_189540_a(state2, world, mainPos, neighborBlock, neighborPos);
        }
    }
    
    @Deprecated
    public float func_180647_a(final IBlockState state, @Nonnull final EntityPlayer player, @Nonnull final World world, @Nonnull final BlockPos pos) {
        final BlockPos mainPos = getMainBlockPos((IBlockAccess)world, pos);
        if (mainPos == null) {
            return super.func_180647_a(state, player, world, pos);
        }
        final IBlockState state2 = world.func_180495_p(mainPos);
        return state2.func_177230_c().func_180647_a(state2, player, world, mainPos);
    }
    
    @Nonnull
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    @Deprecated
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        final BlockPos mainPos = getMainBlockPos(world, pos);
        if (mainPos != null) {
            final TileEntity tile = world.func_175625_s(mainPos);
            if (tile instanceof IBoundingBlock) {
                return ((IBoundingBlock)tile).getOffsetBlockFaceShape(face, (Vec3i)pos.func_177973_b((Vec3i)mainPos));
            }
        }
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        if (state.func_177229_b((IProperty)BlockStateBounding.advancedProperty)) {
            return new TileEntityAdvancedBoundingBlock();
        }
        return new TileEntityBoundingBlock();
    }
}
