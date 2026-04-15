// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import net.minecraft.block.state.BlockStateContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.model.Box;
import java.util.Collection;
import com.rwtema.extrautils2.backend.model.BoxModel;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.tile.TilePower;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.power.Freq;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.power.IPower;
import com.rwtema.extrautils2.power.PowerManager;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.backend.XUBlock;

public class BlockTransferHolder extends XUBlock
{
    private static IBlockState holderState;
    
    public BlockTransferHolder() {
        super(Material.field_151571_B, MapColor.field_151665_m);
        BlockTransferHolder.holderState = this.func_176223_P();
    }
    
    public static boolean placePipe(final World world, final BlockPos pos, final EntityPlayer player) {
        final IBlockState blockState = world.func_180495_p(pos);
        if (blockState != BlockTransferHolder.holderState) {
            return blockState.func_177230_c().func_176200_f((IBlockAccess)world, pos) && world.func_175656_a(pos, (IBlockState)BlockTransferPipe.stateBuilder.defaultState);
        }
        TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileTransferHolder)) {
            world.func_175713_t(pos);
            tile = world.func_175625_s(pos);
        }
        final TileTransferHolder holder = (TileTransferHolder)tile;
        if (!world.field_72995_K && !PowerManager.canUse(player, holder)) {
            return false;
        }
        if (holder.centerPipe != null) {
            return false;
        }
        holder.centerPipe = (IBlockState)BlockTransferPipe.stateBuilder.defaultState;
        holder.markForUpdate();
        return true;
    }
    
    public static boolean placeGrocket(final EntityPlayer player, final World world, final BlockPos pos, final Grocket grocket, final EnumFacing facing) {
        final IBlockState blockState = world.func_180495_p(pos);
        if (blockState == BlockTransferHolder.holderState) {
            TileEntity tile = world.func_175625_s(pos);
            if (!(tile instanceof TileTransferHolder)) {
                world.func_175713_t(pos);
                tile = world.func_175625_s(pos);
            }
            final TileTransferHolder holder = (TileTransferHolder)tile;
            if (!world.field_72995_K && !PowerManager.canUse(player, holder)) {
                return false;
            }
            if (holder.grockets[facing.ordinal()] != null) {
                return false;
            }
            holder.addGrocket(player, grocket, facing);
            holder.markForUpdate();
            return true;
        }
        else {
            if (BlockTransferPipe.stateBuilder.genericPipeStates.contains(blockState)) {
                world.func_175656_a(pos, BlockTransferHolder.holderState);
                world.func_175713_t(pos);
                final TileTransferHolder tileEntity = (TileTransferHolder)world.func_175625_s(pos);
                if (!world.field_72995_K) {
                    tileEntity.frequency = Freq.getBasePlayerFreq((EntityPlayerMP)player);
                }
                tileEntity.addGrocket(player, grocket, facing);
                tileEntity.centerPipe = blockState;
                tileEntity.markForUpdate();
                return true;
            }
            if (blockState.func_177230_c().func_176200_f((IBlockAccess)world, pos)) {
                world.func_175656_a(pos, BlockTransferHolder.holderState);
                final TileTransferHolder tileEntity = (TileTransferHolder)world.func_175625_s(pos);
                if (!world.field_72995_K) {
                    tileEntity.frequency = Freq.getBasePlayerFreq((EntityPlayerMP)player);
                }
                tileEntity.addGrocket(player, grocket, facing);
                tileEntity.markForUpdate();
                return true;
            }
            return false;
        }
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator.Builder(this).addMetaProperty(TilePower.ENABLED_STATE).build();
    }
    
    public boolean isToolEffective(final String type, @Nonnull final IBlockState state) {
        return true;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final EntityPlayer player) {
        return true;
    }
    
    @Nonnull
    @Override
    public BoxModel getWorldModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        if (world != null && pos != null) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileTransferHolder) {
                final TileTransferHolder transferHolder = (TileTransferHolder)tileEntity;
                BoxModel worldModel = transferHolder.worldModel;
                if (worldModel != null) {
                    return worldModel;
                }
                worldModel = new BoxModel();
                final IBlockState centerPipe = transferHolder.centerPipe;
                if (centerPipe != null) {
                    worldModel.addAll(BlockTransferPipe.stateBuilder.mainBlock.getWorldModel(world, pos, centerPipe));
                }
                final Grocket[] grockets = transferHolder.grockets;
                for (final EnumFacing facing : EnumFacing.values()) {
                    final Grocket grocket = grockets[facing.ordinal()];
                    if (grocket != null) {
                        worldModel.addAll(grocket.getWorldModel(facing));
                    }
                }
                return worldModel;
            }
        }
        return new BoxModel(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public BoxModel getRenderModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (!(tileEntity instanceof TileTransferHolder)) {
            return new BoxModel(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        }
        final TileTransferHolder transferHolder = (TileTransferHolder)tileEntity;
        BoxModel worldModel = transferHolder.worldModel;
        if (worldModel != null) {
            return worldModel;
        }
        worldModel = new BoxModel();
        final IBlockState centerPipe = transferHolder.centerPipe;
        if (centerPipe != null) {
            worldModel.addAll(BlockTransferPipe.stateBuilder.mainBlock.getRenderModel(world, pos, centerPipe));
        }
        final Grocket[] grockets = transferHolder.grockets;
        for (final EnumFacing facing : EnumFacing.values()) {
            final Grocket grocket = grockets[facing.ordinal()];
            if (grocket != null) {
                worldModel.addAll(grocket.getWorldModel(facing));
            }
        }
        return worldModel;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileTransferHolder();
    }
    
    @Nonnull
    @Override
    public BoxModel getInventoryModel(@Nullable final ItemStack item) {
        return BoxModel.newStandardBlock("transfernodes/pipes");
    }
    
    @Override
    public void func_180657_a(@Nonnull final World worldIn, final EntityPlayer player, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final TileEntity te, final ItemStack stack) {
        if (te instanceof TileTransferHolder) {
            final TileTransferHolder holder = (TileTransferHolder)te;
            if (holder.centerPipe != null) {
                func_180635_a(worldIn, pos, XU2Entries.pipe.newStack());
            }
            for (final Grocket grocket : holder.grockets) {
                if (grocket != null) {
                    for (final ItemStack itemStack : grocket.getDrops()) {
                        if (StackHelper.isNonNull(itemStack)) {
                            func_180635_a(worldIn, pos, itemStack);
                        }
                    }
                }
            }
        }
        else {
            super.func_180657_a(worldIn, player, pos, state, te, stack);
        }
    }
    
    @Nonnull
    @Override
    public List<ItemStack> getDrops(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileTransferHolder) {
            final TileTransferHolder holder = (TileTransferHolder)tileEntity;
            if (holder.centerPipe != null) {
                list.add(XU2Entries.pipe.newStack());
            }
            for (final Grocket grocket : holder.grockets) {
                if (grocket != null) {
                    list.addAll(grocket.getDrops());
                }
            }
        }
        return list;
    }
    
    public String func_149739_a() {
        return "tile.ExtraUtils2:pipe.pipe.container";
    }
}
