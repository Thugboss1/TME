// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import javax.annotation.Nullable;
import com.rwtema.extrautils2.power.energy.PublicEnergyWrapper;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import java.util.Collections;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.IEnergyStorage;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.datastructures.LazySideMask;
import com.rwtema.extrautils2.utils.datastructures.ISimpleBitSet;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.power.energy.XUEnergyStorage;
import net.minecraft.util.ITickable;

public abstract class TileCell extends XUTile implements ITickable
{
    public XUEnergyStorage storage;
    public NBTSerializable.Int extractLimit;
    public NBTSerializable.Int receiveLimit;
    public ISimpleBitSet inputFlag;
    public ISimpleBitSet outputFlag;
    int recievedThisTick;
    int extractedThisTick;
    LazySideMask.HasCap.Energy sideMask;
    
    public TileCell() {
        this.storage = this.registerNBT("energy", this.createEnergyStorage());
        this.extractLimit = new NBTSerializable.Int(this.getMaxLimits());
        this.receiveLimit = new NBTSerializable.Int(this.getMaxLimits());
        this.inputFlag = this.registerNBT("sideFlag", new NBTSerializable.BitsSmall((byte)63));
        this.outputFlag = this.registerNBT("sideFlag", new NBTSerializable.BitsSmall((byte)63));
        this.recievedThisTick = 0;
        this.extractedThisTick = 0;
        this.sideMask = new LazySideMask.HasCap.Energy();
    }
    
    @Override
    public void onNeighborBlockChange(final World worldIn, final BlockPos pos, final IBlockState state, final Block neighborBlock) {
        super.onNeighborBlockChange(worldIn, pos, state, neighborBlock);
        this.sideMask.invalidateAll();
    }
    
    protected abstract int getMaxLimits();
    
    public void resetTick() {
        this.recievedThisTick = 0;
        this.extractedThisTick = 0;
    }
    
    public void func_73660_a() {
        if (!this.outputFlag.isEmpty() && this.storage.getEnergyStored() > 0 && this.extractedThisTick < this.extractLimit.value) {
            final ArrayList<IEnergyStorage> storages = new ArrayList<IEnergyStorage>();
            for (final EnumFacing facing : EnumFacing.values()) {
                if (this.outputFlag.get(facing.ordinal())) {
                    final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
                    if (tileEntity != null) {
                        final IEnergyStorage energyStorage = CapGetter.energyReceiver.getInterface((ICapabilityProvider)tileEntity, facing.func_176734_d());
                        if (energyStorage != null && energyStorage.canReceive()) {
                            storages.add(energyStorage);
                        }
                    }
                }
            }
            if (!storages.isEmpty()) {
                final int size = storages.size();
                if (size > 1) {
                    final int divEnergy = Math.min(this.storage.getEnergyStored(), this.extractLimit.value - this.extractedThisTick) / size;
                    if (divEnergy > 0) {
                        for (final IEnergyStorage energyStorage2 : storages) {
                            this.sendEnergy(energyStorage2, Math.min(divEnergy, this.storage.getEnergyStored()));
                        }
                    }
                    Collections.shuffle(storages);
                }
                for (final IEnergyStorage energyStorage3 : storages) {
                    final int toSend = Math.min(this.storage.getEnergyStored(), this.extractLimit.value - this.extractedThisTick) / size;
                    if (toSend <= 0) {
                        break;
                    }
                    this.sendEnergy(energyStorage3, toSend);
                }
            }
        }
        this.resetTick();
    }
    
    protected void sendEnergy(final IEnergyStorage energyStorage, final int toSend) {
        final int received = energyStorage.receiveEnergy(toSend, false);
        this.extractedThisTick += this.storage.extractEnergy(received, false);
    }
    
    @Nonnull
    protected abstract XUEnergyStorage createEnergyStorage();
    
    @Nullable
    @Override
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        if (this.inputFlag.get(facing.ordinal())) {
            if (this.outputFlag.get(facing.ordinal())) {
                return (IEnergyStorage)this.storage;
            }
            return (IEnergyStorage)new PublicEnergyWrapper.Receive((IEnergyStorage)this.storage);
        }
        else {
            if (this.outputFlag.get(facing.ordinal())) {
                return (IEnergyStorage)new PublicEnergyWrapper.Extract((IEnergyStorage)this.storage);
            }
            return (IEnergyStorage)new PublicEnergyWrapper.View((IEnergyStorage)this.storage);
        }
    }
    
    public static class SurvivalCell extends TileCell
    {
        @Override
        protected int getMaxLimits() {
            return 1000;
        }
        
        @Nonnull
        @Override
        protected XUEnergyStorage createEnergyStorage() {
            return new XUEnergyStorage(100000);
        }
    }
    
    private class StorageInteraction implements IEnergyStorage
    {
        boolean canExtract;
        boolean canReceive;
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            if (!this.canReceive) {
                return 0;
            }
            final int maxPossible = TileCell.this.receiveLimit.value - TileCell.this.recievedThisTick;
            if (maxPossible <= 0) {
                return 0;
            }
            return TileCell.this.storage.receiveEnergy(Math.min(maxReceive, maxPossible), simulate);
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            if (!this.canReceive) {
                return 0;
            }
            final int maxPossible = TileCell.this.extractLimit.value - TileCell.this.extractedThisTick;
            if (maxPossible <= 0) {
                return 0;
            }
            return TileCell.this.storage.extractEnergy(Math.min(maxPossible, maxExtract), simulate);
        }
        
        public int getEnergyStored() {
            return TileCell.this.storage.getEnergyStored();
        }
        
        public int getMaxEnergyStored() {
            return TileCell.this.storage.getMaxEnergyStored();
        }
        
        public boolean canExtract() {
            return this.canExtract;
        }
        
        public boolean canReceive() {
            return this.canReceive;
        }
    }
}
