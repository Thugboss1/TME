// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.energy;

import cofh.redstoneflux.api.IEnergyHandler;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.energy.CapabilityEnergy;
import cofh.redstoneflux.api.IEnergyProvider;
import net.minecraft.util.EnumFacing;
import cofh.thermaldynamics.duct.ConnectionType;
import cofh.thermaldynamics.duct.tiles.IDuctHolder;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.tiles.TileDuctEnergy;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.redstoneflux.api.IEnergyStorage;
import cofh.redstoneflux.api.IEnergyReceiver;
import cofh.thermaldynamics.duct.tiles.DuctUnit;

public class DuctUnitEnergy extends DuctUnit<DuctUnitEnergy, GridEnergy, IEnergyReceiver> implements IEnergyStorage
{
    public int energyForGrid;
    public int lastStoredValue;
    byte internalSideCounter;
    private int transferLimit;
    private int capacity;
    
    public DuctUnitEnergy(final TileGrid parent, final Duct duct, final int transferLimit, final int capacity) {
        super(parent, duct);
        this.energyForGrid = 0;
        this.lastStoredValue = 0;
        this.transferLimit = transferLimit;
        this.capacity = capacity;
    }
    
    public DuctUnitEnergy(final TileDuctEnergy parent, final Duct duct) {
        super(parent, duct);
        this.energyForGrid = 0;
        this.lastStoredValue = 0;
        this.transferLimit = GridEnergy.XFER[duct.type];
        this.capacity = GridEnergy.CAPACITY[duct.type];
    }
    
    @Override
    protected IEnergyReceiver[] createTileCache() {
        return (IEnergyReceiver[])new Cache[6];
    }
    
    @Override
    protected DuctUnitEnergy[] createDuctCache() {
        return new DuctUnitEnergy[6];
    }
    
    @Nonnull
    @Override
    public DuctToken<DuctUnitEnergy, GridEnergy, IEnergyReceiver> getToken() {
        return DuctToken.ENERGY;
    }
    
    @Override
    public GridEnergy createGrid() {
        return new GridEnergy(this.world(), this.getTransferLimit(), this.getCapacity());
    }
    
    @Override
    protected void handleTileSideUpdate(@Nullable final TileEntity tile, @Nullable final IDuctHolder holder, final byte side, @Nonnull final ConnectionType type, final byte oppositeSide) {
        this.nodeMask &= (byte)~(1 << side);
        this.inputMask &= (byte)~(1 << side);
        this.setSideToNone(side);
        if (tile == null || !type.allowEnergy) {
            if (this.isInputTile(tile, side)) {
                this.inputMask |= (byte)(1 << side);
                this.nodeMask |= (byte)(1 << side);
            }
            return;
        }
        if (holder != null && !holder.isSideBlocked(oppositeSide)) {
            final DuctUnit<DuctUnitEnergy, GridEnergy, IEnergyReceiver> adjDuct = holder.getDuct(this.getToken());
            if (adjDuct != null && this.canConnectToOtherDuct(adjDuct, side, oppositeSide) && adjDuct.canConnectToOtherDuct(this, oppositeSide, side)) {
                ((DuctUnitEnergy[])this.ductCache)[side] = adjDuct.cast();
                return;
            }
        }
        this.loadSignificantCache(tile, side);
    }
    
    @Override
    public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitEnergy, GridEnergy, IEnergyReceiver> adjDuct, final byte side, final byte oppositeSide) {
        return this.getTransferLimit() == adjDuct.cast().getTransferLimit();
    }
    
    @Nullable
    public Cache cacheTile(@Nonnull final TileEntity tile, final byte side) {
        final EnumFacing facing = EnumFacing.field_82609_l[side ^ 0x1];
        if (tile instanceof IEnergyReceiver) {
            final IEnergyReceiver receiver = (IEnergyReceiver)tile;
            if (receiver.canConnectEnergy(facing) || tile instanceof IDuctHolder) {
                return new Cache(receiver);
            }
        }
        if (tile instanceof IEnergyProvider) {
            final IEnergyProvider provider = (IEnergyProvider)tile;
            if (provider.canConnectEnergy(facing) || tile instanceof IDuctHolder) {
                return new Cache(provider);
            }
        }
        if (tile.hasCapability(CapabilityEnergy.ENERGY, facing)) {
            final net.minecraftforge.energy.IEnergyStorage capability = (net.minecraftforge.energy.IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, facing);
            if (capability != null) {
                if (capability.canReceive()) {
                    final IEnergyReceiver capReceiver = (IEnergyReceiver)new IEnergyReceiver() {
                        public net.minecraftforge.energy.IEnergyStorage getStorage(final EnumFacing facing1) {
                            if (tile.hasCapability(CapabilityEnergy.ENERGY, facing1)) {
                                return (net.minecraftforge.energy.IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, facing1);
                            }
                            return null;
                        }
                        
                        public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
                            final net.minecraftforge.energy.IEnergyStorage storage = this.getStorage(from);
                            return (storage == null) ? 0 : storage.receiveEnergy(maxReceive, simulate);
                        }
                        
                        public int getEnergyStored(final EnumFacing from) {
                            final net.minecraftforge.energy.IEnergyStorage storage = this.getStorage(from);
                            return (storage == null) ? 0 : storage.getEnergyStored();
                        }
                        
                        public int getMaxEnergyStored(final EnumFacing from) {
                            final net.minecraftforge.energy.IEnergyStorage storage = this.getStorage(from);
                            return (storage == null) ? 0 : storage.getMaxEnergyStored();
                        }
                        
                        public boolean canConnectEnergy(final EnumFacing from) {
                            return true;
                        }
                    };
                    return new Cache(capReceiver);
                }
                final IEnergyProvider capProvider = (IEnergyProvider)new IEnergyProvider() {
                    public net.minecraftforge.energy.IEnergyStorage getStorage(final EnumFacing facing1) {
                        if (tile.hasCapability(CapabilityEnergy.ENERGY, facing1)) {
                            return (net.minecraftforge.energy.IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, facing1);
                        }
                        return null;
                    }
                    
                    public int extractEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
                        final net.minecraftforge.energy.IEnergyStorage storage = this.getStorage(from);
                        return (storage == null) ? 0 : storage.extractEnergy(maxReceive, simulate);
                    }
                    
                    public int getEnergyStored(final EnumFacing from) {
                        final net.minecraftforge.energy.IEnergyStorage storage = this.getStorage(from);
                        return (storage == null) ? 0 : storage.getEnergyStored();
                    }
                    
                    public int getMaxEnergyStored(final EnumFacing from) {
                        final net.minecraftforge.energy.IEnergyStorage storage = this.getStorage(from);
                        return (storage == null) ? 0 : storage.getMaxEnergyStored();
                    }
                    
                    public boolean canConnectEnergy(final EnumFacing from) {
                        return true;
                    }
                };
                return new Cache(capProvider);
            }
        }
        return null;
    }
    
    @Override
    public boolean tickPass(final int pass) {
        return super.tickPass(pass) && this.sendEnergy();
    }
    
    public boolean sendEnergy() {
        final int power = ((GridEnergy)this.grid).getSendableEnergy();
        final int usedPower = this.transmitEnergy(power, false);
        ((GridEnergy)this.grid).useEnergy(usedPower);
        return true;
    }
    
    public int getEnergyForGrid() {
        return this.energyForGrid;
    }
    
    public void setEnergyForGrid(final int energy) {
        this.energyForGrid = energy;
    }
    
    public int transmitEnergy(final int energy, final boolean simulate) {
        int usedEnergy = 0;
        for (byte i = this.internalSideCounter; i < 6 && usedEnergy < energy; ++i) {
            if (((IEnergyReceiver[])this.tileCache)[i] != null) {
                final IEnergyReceiver receiver = ((IEnergyReceiver[])this.tileCache)[i];
                if (receiver.canConnectEnergy(EnumFacing.field_82609_l[i ^ 0x1])) {
                    usedEnergy += this.sendEnergy(receiver, energy - usedEnergy, i, simulate);
                }
                if (!simulate && usedEnergy >= energy) {
                    this.internalSideCounter = this.tickInternalSideCounter(i + 1);
                    break;
                }
            }
        }
        for (byte i = 0; i < this.internalSideCounter && usedEnergy < energy; ++i) {
            if (((IEnergyReceiver[])this.tileCache)[i] != null) {
                final IEnergyReceiver receiver = ((IEnergyReceiver[])this.tileCache)[i];
                if (receiver.canConnectEnergy(EnumFacing.field_82609_l[i ^ 0x1])) {
                    usedEnergy += this.sendEnergy(receiver, energy - usedEnergy, i, simulate);
                }
                if (!simulate && usedEnergy >= energy) {
                    this.internalSideCounter = this.tickInternalSideCounter(i + 1);
                    break;
                }
            }
        }
        return usedEnergy;
    }
    
    public int getTransferLimit() {
        return this.transferLimit;
    }
    
    public int getCapacity() {
        return this.capacity;
    }
    
    protected int sendEnergy(final IEnergyReceiver receiver, final int maxReceive, final byte side, final boolean simulate) {
        return receiver.receiveEnergy(EnumFacing.field_82609_l[side ^ 0x1], maxReceive, simulate);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.energyForGrid = nbt.func_74762_e("Energy");
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        if (this.grid != null) {
            if (this.isNode()) {
                nbt.func_74768_a("Energy", this.lastStoredValue = ((GridEnergy)this.grid).getNodeShare(this));
            }
        }
        else if (this.energyForGrid > 0) {
            nbt.func_74768_a("Energy", this.energyForGrid);
        }
        else {
            this.energyForGrid = 0;
        }
        return nbt;
    }
    
    public boolean canExtract() {
        return false;
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return (this.grid != null) ? ((GridEnergy)this.grid).receiveEnergy(maxReceive, simulate) : 0;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored() {
        return (this.grid != null) ? ((GridEnergy)this.grid).myStorage.getEnergyStored() : 0;
    }
    
    public int getMaxEnergyStored() {
        return (this.grid != null) ? ((GridEnergy)this.grid).myStorage.getMaxEnergyStored() : 0;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY;
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        return (T)CapabilityEnergy.ENERGY.cast((Object)new net.minecraftforge.energy.IEnergyStorage() {
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return DuctUnitEnergy.this.receiveEnergy(maxReceive, simulate);
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                return 0;
            }
            
            public int getEnergyStored() {
                return DuctUnitEnergy.this.getEnergyStored();
            }
            
            public int getMaxEnergyStored() {
                return DuctUnitEnergy.this.getMaxEnergyStored();
            }
            
            public boolean canExtract() {
                return false;
            }
            
            public boolean canReceive() {
                return true;
            }
        });
    }
    
    public static class Cache implements IEnergyReceiver, IEnergyProvider
    {
        public IEnergyHandler handler;
        public IEnergyReceiver receiver;
        public IEnergyProvider provider;
        
        public Cache(final IEnergyReceiver receiver) {
            this.handler = (IEnergyHandler)receiver;
            this.receiver = receiver;
            if (receiver instanceof IEnergyProvider) {
                this.provider = (IEnergyProvider)receiver;
            }
        }
        
        public Cache(final IEnergyProvider provider) {
            this.handler = (IEnergyHandler)provider;
            this.provider = provider;
            if (provider instanceof IEnergyReceiver) {
                this.receiver = (IEnergyReceiver)provider;
            }
        }
        
        public boolean canConnectEnergy(final EnumFacing from) {
            return this.handler.canConnectEnergy(from);
        }
        
        public int getEnergyStored(final EnumFacing from) {
            return this.handler.getEnergyStored(from);
        }
        
        public int getMaxEnergyStored(final EnumFacing from) {
            return this.handler.getMaxEnergyStored(from);
        }
        
        public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
            return (this.receiver == null) ? 0 : this.receiver.receiveEnergy(from, maxReceive, simulate);
        }
        
        public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
            return (this.provider == null) ? 0 : this.provider.extractEnergy(from, maxExtract, simulate);
        }
    }
}
