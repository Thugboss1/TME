// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.block;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.item.ItemStack;
import cofh.redstoneflux.api.IEnergyContainerItem;
import cofh.core.util.helpers.EnergyHelper;
import cofh.redstoneflux.impl.EnergyStorage;
import cofh.redstoneflux.api.IEnergyReceiver;
import cofh.api.tileentity.IEnergyInfo;

public abstract class TilePowered extends TileReconfigurable implements IEnergyInfo, IEnergyReceiver
{
    protected EnergyStorage energyStorage;
    
    public TilePowered() {
        this.energyStorage = new EnergyStorage(0);
    }
    
    public boolean smallStorage() {
        return false;
    }
    
    protected boolean hasEnergy(final int energy) {
        return this.energyStorage.getEnergyStored() >= energy;
    }
    
    protected int getEnergySpace() {
        return this.energyStorage.getMaxEnergyStored() - this.energyStorage.getEnergyStored();
    }
    
    protected boolean hasChargeSlot() {
        return true;
    }
    
    protected void chargeEnergy() {
        if (!this.hasChargeSlot()) {
            return;
        }
        final int chargeSlot = this.getChargeSlot();
        if (EnergyHelper.isEnergyContainerItem(this.inventory[chargeSlot])) {
            final int energyRequest = Math.min(this.energyStorage.getMaxReceive(), this.energyStorage.getMaxEnergyStored() - this.energyStorage.getEnergyStored());
            this.energyStorage.receiveEnergy(((IEnergyContainerItem)this.inventory[chargeSlot].func_77973_b()).extractEnergy(this.inventory[chargeSlot], energyRequest, false), false);
            if (this.inventory[chargeSlot].func_190916_E() <= 0) {
                this.inventory[chargeSlot] = ItemStack.field_190927_a;
            }
        }
        else if (EnergyHelper.isEnergyHandler(this.inventory[chargeSlot])) {
            final int energyRequest = Math.min(this.energyStorage.getMaxReceive(), this.energyStorage.getMaxEnergyStored() - this.energyStorage.getEnergyStored());
            this.energyStorage.receiveEnergy(((IEnergyStorage)this.inventory[chargeSlot].getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)).extractEnergy(energyRequest, false), false);
            if (this.inventory[chargeSlot].func_190916_E() <= 0) {
                this.inventory[chargeSlot] = ItemStack.field_190927_a;
            }
        }
    }
    
    public int getChargeSlot() {
        return this.inventory.length - 1;
    }
    
    public final void setEnergyStored(final int quantity) {
        this.energyStorage.setEnergyStored(quantity);
    }
    
    public cofh.redstoneflux.api.IEnergyStorage getEnergyStorage() {
        return (cofh.redstoneflux.api.IEnergyStorage)this.energyStorage;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.energyStorage.readFromNBT(nbt);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        this.energyStorage.writeToNBT(nbt);
        return nbt;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.isActive);
        payload.addInt(this.energyStorage.getMaxEnergyStored());
        payload.addInt(this.energyStorage.getEnergyStored());
        return payload;
    }
    
    @Override
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addInt(this.energyStorage.getEnergyStored());
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.isActive = payload.getBool();
        this.energyStorage.setCapacity(payload.getInt());
        this.energyStorage.setEnergyStored(payload.getInt());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.energyStorage.setEnergyStored(payload.getInt());
    }
    
    @Override
    public int getInfoEnergyPerTick() {
        return 0;
    }
    
    @Override
    public int getInfoMaxEnergyPerTick() {
        return 0;
    }
    
    @Override
    public int getInfoEnergyStored() {
        return this.energyStorage.getEnergyStored();
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return this.energyStorage.receiveEnergy(maxReceive, simulate);
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return this.energyStorage.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return this.energyStorage.getMaxEnergyStored();
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return this.energyStorage.getMaxEnergyStored() > 0;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return capability == CapabilityEnergy.ENERGY || super.hasCapability(capability, from);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)new IEnergyStorage() {
                public int receiveEnergy(final int maxReceive, final boolean simulate) {
                    return TilePowered.this.receiveEnergy(from, maxReceive, simulate);
                }
                
                public int extractEnergy(final int maxExtract, final boolean simulate) {
                    return 0;
                }
                
                public int getEnergyStored() {
                    return TilePowered.this.getEnergyStored(from);
                }
                
                public int getMaxEnergyStored() {
                    return TilePowered.this.getMaxEnergyStored(from);
                }
                
                public boolean canExtract() {
                    return false;
                }
                
                public boolean canReceive() {
                    return true;
                }
            });
        }
        return super.getCapability(capability, from);
    }
}
