// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles.base;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagCompound;
import gregtech.api.capability.GregtechCapabilities;
import hellfirepvp.modularmachinery.common.base.Mods;
import net.minecraftforge.energy.CapabilityEnergy;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import hellfirepvp.modularmachinery.common.tiles.TileEnergyInputHatch;
import hellfirepvp.modularmachinery.common.tiles.TileEnergyOutputHatch;
import hellfirepvp.modularmachinery.common.util.MiscUtils;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.block.prop.EnergyHatchSize;
import net.minecraftforge.fml.common.Optional;
import hellfirepvp.modularmachinery.common.util.IEnergyHandler;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.ITickable;

@Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyStorage", modid = "redstoneflux")
public abstract class TileEnergyHatch extends TileColorableMachineComponent implements ITickable, IEnergyStorage, IEnergyHandler, MachineComponentTile, cofh.redstoneflux.api.IEnergyStorage
{
    protected long energy;
    protected EnergyHatchSize size;
    private GTEnergyContainer energyContainer;
    
    public TileEnergyHatch() {
        this.energy = 0L;
    }
    
    public TileEnergyHatch(final EnergyHatchSize size, final IOType ioType) {
        this.energy = 0L;
        this.size = size;
        this.energyContainer = new GTEnergyContainer(this, ioType);
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        if (!this.canReceive()) {
            return 0;
        }
        int insertable = (this.energy + maxReceive > this.size.maxEnergy) ? this.convertDownEnergy(this.size.maxEnergy - this.energy) : maxReceive;
        insertable = Math.min(insertable, this.convertDownEnergy(this.size.transferLimit));
        if (!simulate) {
            this.energy = MiscUtils.clamp(this.energy + insertable, 0L, this.size.maxEnergy);
            this.markForUpdate();
        }
        return insertable;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        if (!this.canExtract()) {
            return 0;
        }
        int extractable = (this.energy - maxExtract < 0L) ? this.convertDownEnergy(this.energy) : maxExtract;
        extractable = Math.min(extractable, this.convertDownEnergy(this.size.transferLimit));
        if (!simulate) {
            this.energy = MiscUtils.clamp(this.energy - extractable, 0L, this.size.maxEnergy);
            this.markForUpdate();
        }
        return extractable;
    }
    
    public int getEnergyStored() {
        return this.convertDownEnergy(this.energy);
    }
    
    public int getMaxEnergyStored() {
        return this.convertDownEnergy(this.size.maxEnergy);
    }
    
    public boolean canExtract() {
        return this instanceof TileEnergyOutputHatch;
    }
    
    public boolean canReceive() {
        return this instanceof TileEnergyInputHatch;
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)this;
        }
        if (Mods.GREGTECH.isPresent() && capability == this.getGTEnergyCapability()) {
            return (T)this.energyContainer;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    @Optional.Method(modid = "gregtech")
    private Capability<?> getGTEnergyCapability() {
        return (Capability<?>)GregtechCapabilities.CAPABILITY_ENERGY_CONTAINER;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound compound) {
        super.readCustomNBT(compound);
        final NBTBase energyTag = compound.func_74781_a("energy");
        if (energyTag instanceof NBTPrimitive) {
            this.energy = ((NBTPrimitive)energyTag).func_150291_c();
        }
        this.size = EnergyHatchSize.values()[compound.func_74762_e("hatchSize")];
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound compound) {
        super.writeCustomNBT(compound);
        compound.func_74772_a("energy", this.energy);
        compound.func_74768_a("hatchSize", this.size.ordinal());
    }
    
    protected int convertDownEnergy(final long energy) {
        return (energy >= 2147483647L) ? Integer.MAX_VALUE : ((int)energy);
    }
    
    public EnergyHatchSize getTier() {
        return this.size;
    }
    
    public long getCurrentEnergy() {
        return this.energy;
    }
    
    public void setCurrentEnergy(final long energy) {
        this.energy = MiscUtils.clamp(energy, 0L, this.getMaxEnergy());
        this.markForUpdate();
    }
    
    public long getMaxEnergy() {
        return this.size.maxEnergy;
    }
}
