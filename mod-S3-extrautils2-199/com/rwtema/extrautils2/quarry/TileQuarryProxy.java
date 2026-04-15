// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import net.minecraft.block.Block;
import com.rwtema.extrautils2.power.energy.EmptyEnergyHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.energy.IEnergyStorage;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.tile.XUTile;

public class TileQuarryProxy extends XUTile
{
    NBTSerializable.NBTEnum<EnumFacing> facing;
    Boolean powered;
    
    public TileQuarryProxy() {
        this.facing = this.registerNBT("facing", new NBTSerializable.NBTEnum<EnumFacing>(EnumFacing.DOWN));
        this.powered = null;
    }
    
    public TileQuarryProxy(final EnumFacing facing) {
        this.facing = this.registerNBT("facing", new NBTSerializable.NBTEnum<EnumFacing>(EnumFacing.DOWN));
        this.powered = null;
        this.facing.value = facing;
    }
    
    @Nullable
    public TileQuarry getParent() {
        final EnumFacing value = this.facing.value;
        if (this.field_145850_b == null || this.field_174879_c == null) {
            return null;
        }
        final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(value));
        if (tile instanceof TileQuarry) {
            return (TileQuarry)tile;
        }
        return null;
    }
    
    @Nullable
    @Override
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        return this.getEnergyHandler();
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileQuarry parent = this.getParent();
        return parent != null && parent.onBlockActivated(worldIn, pos.func_177972_a((EnumFacing)this.facing.value), worldIn.func_180495_p(pos.func_177972_a((EnumFacing)this.facing.value)), playerIn, hand, heldItem, side, hitX, hitY, hitZ);
    }
    
    public IEnergyStorage getEnergyHandler() {
        final TileQuarry parent = this.getParent();
        if (parent != null) {
            return (IEnergyStorage)parent.energy;
        }
        return (IEnergyStorage)EmptyEnergyHandler.INSTANCE;
    }
    
    @Override
    public void onNeighborBlockChange(final World worldIn, final BlockPos pos, final IBlockState state, final Block neighborBlock) {
        this.powered = (worldIn.func_175687_A(pos) > 0);
        final TileQuarry parent = this.getParent();
        if (parent != null) {
            parent.redstoneDirty = true;
        }
    }
    
    public boolean isPowered() {
        if (this.powered == null) {
            this.powered = (this.field_145850_b.func_175687_A(this.field_174879_c) > 0);
        }
        return this.powered;
    }
}
