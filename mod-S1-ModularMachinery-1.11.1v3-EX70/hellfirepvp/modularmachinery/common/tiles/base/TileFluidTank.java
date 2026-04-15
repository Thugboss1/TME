// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles.base;

import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import hellfirepvp.modularmachinery.common.util.HybridGasTank;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import hellfirepvp.modularmachinery.common.base.Mods;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import hellfirepvp.modularmachinery.common.block.prop.FluidHatchSize;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.util.HybridTank;
import net.minecraftforge.fml.common.Optional;
import mekanism.api.gas.ITubeConnection;
import mekanism.api.gas.IGasHandler;

@Optional.InterfaceList({ @Optional.Interface(modid = "mekanism", iface = "mekanism.api.gas.IGasHandler"), @Optional.Interface(modid = "mekanism", iface = "mekanism.api.gas.ITubeConnection") })
public abstract class TileFluidTank extends TileColorableMachineComponent implements MachineComponentTile, IGasHandler, ITubeConnection
{
    private HybridTank tank;
    private IOType ioType;
    private FluidHatchSize hatchSize;
    
    public TileFluidTank() {
    }
    
    public TileFluidTank(final FluidHatchSize size, final IOType type) {
        this.tank = size.buildTank(this, type == IOType.INPUT, type == IOType.OUTPUT);
        this.hatchSize = size;
        this.ioType = type;
    }
    
    public HybridTank getTank() {
        return this.tank;
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || (Mods.MEKANISM.isPresent() && this.checkMekanismGasCapabilitiesPresence(capability, facing)) || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)this.tank;
        }
        if (Mods.MEKANISM.isPresent() && this.checkMekanismGasCapabilities(capability, facing)) {
            return (T)this;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    @Optional.Method(modid = "mekanism")
    private boolean checkMekanismGasCapabilitiesPresence(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return this.checkMekanismGasCapabilities(capability, facing);
    }
    
    @Optional.Method(modid = "mekanism")
    private boolean checkMekanismGasCapabilities(final Capability<?> capability, @Nullable final EnumFacing facing) {
        final String gasType = IGasHandler.class.getName().intern();
        final String tubeConnectionName = ITubeConnection.class.getName().intern();
        return capability != null && (capability.getName().equals(gasType) || capability.getName().equals(tubeConnectionName));
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound compound) {
        super.readCustomNBT(compound);
        this.ioType = (compound.func_74767_n("input") ? IOType.INPUT : IOType.OUTPUT);
        this.hatchSize = FluidHatchSize.values()[MathHelper.func_76125_a(compound.func_74762_e("size"), 0, FluidHatchSize.values().length - 1)];
        final HybridTank newTank = this.hatchSize.buildTank(this, this.ioType == IOType.INPUT, this.ioType == IOType.OUTPUT);
        final NBTTagCompound tankTag = compound.func_74775_l("tank");
        newTank.readFromNBT(tankTag);
        this.tank = newTank;
        if (Mods.MEKANISM.isPresent()) {
            this.readMekGasData(tankTag);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound compound) {
        super.writeCustomNBT(compound);
        compound.func_74757_a("input", this.ioType == IOType.INPUT);
        compound.func_74768_a("size", this.hatchSize.ordinal());
        final NBTTagCompound tankTag = new NBTTagCompound();
        this.tank.writeToNBT(tankTag);
        if (Mods.MEKANISM.isPresent()) {
            this.writeMekGasData(tankTag);
        }
        compound.func_74782_a("tank", (NBTBase)tankTag);
    }
    
    @Nullable
    @Override
    public MachineComponent provideComponent() {
        return new MachineComponent.FluidHatch(this.ioType) {
            @Override
            public HybridTank getContainerProvider() {
                return TileFluidTank.this.tank;
            }
        };
    }
    
    @Optional.Method(modid = "mekanism")
    public boolean canTubeConnect(final EnumFacing side) {
        return true;
    }
    
    @Optional.Method(modid = "mekanism")
    private void writeMekGasData(final NBTTagCompound compound) {
        if (this.tank instanceof HybridGasTank) {
            ((HybridGasTank)this.tank).writeGasToNBT(compound);
        }
    }
    
    @Optional.Method(modid = "mekanism")
    private void readMekGasData(final NBTTagCompound compound) {
        if (this.tank instanceof HybridGasTank) {
            ((HybridGasTank)this.tank).readGasFromNBT(compound);
        }
    }
    
    @Optional.Method(modid = "mekanism")
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        if (this.tank instanceof HybridGasTank) {
            return ((HybridGasTank)this.tank).receiveGas(side, stack, doTransfer);
        }
        return 0;
    }
    
    @Optional.Method(modid = "mekanism")
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        if (this.tank instanceof HybridGasTank) {
            return ((HybridGasTank)this.tank).drawGas(side, amount, doTransfer);
        }
        return null;
    }
    
    @Optional.Method(modid = "mekanism")
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return this.tank instanceof HybridGasTank && ((HybridGasTank)this.tank).canReceiveGas(side, type);
    }
    
    @Optional.Method(modid = "mekanism")
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return this.tank instanceof HybridGasTank && ((HybridGasTank)this.tank).canDrawGas(side, type);
    }
}
