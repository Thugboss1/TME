// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles.base;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import gregtech.api.util.GTUtility;
import gregtech.common.ConfigHolder;
import net.minecraft.util.EnumFacing;
import hellfirepvp.modularmachinery.common.machine.IOType;
import net.minecraftforge.fml.common.Optional;
import gregtech.api.capability.IEnergyContainer;

@Optional.Interface(iface = "gregtech.api.capability.IEnergyContainer", modid = "gregtech")
public class GTEnergyContainer implements IEnergyContainer
{
    private final TileEnergyHatch hatch;
    private final IOType ioType;
    
    public GTEnergyContainer(final TileEnergyHatch hatch, final IOType ioType) {
        this.hatch = hatch;
        this.ioType = ioType;
    }
    
    @Optional.Method(modid = "gregtech")
    public long acceptEnergyFromNetwork(final EnumFacing side, final long voltage, final long amperage) {
        if (this.ioType == IOType.INPUT && amperage > 0L && voltage > 0L) {
            final long availableSpace = this.hatch.getMaxEnergy() / 4L - this.hatch.getCurrentEnergy() / 4L;
            final long maxAmperage = Math.min(this.getInputAmperage(), amperage);
            if (voltage > this.getInputVoltage()) {
                if (ConfigHolder.doExplosions) {
                    final BlockPos pos = this.hatch.func_174877_v();
                    this.hatch.func_145831_w().func_72876_a((Entity)null, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, (float)GTUtility.getTierByVoltage(voltage), true);
                }
                return maxAmperage;
            }
            if (availableSpace >= voltage) {
                final long acceptingAmperage = Math.min(availableSpace / voltage, maxAmperage);
                if (acceptingAmperage > 0L) {
                    this.hatch.setCurrentEnergy(this.hatch.getCurrentEnergy() + acceptingAmperage * voltage * 4L);
                    this.hatch.markForUpdate();
                    return acceptingAmperage;
                }
            }
        }
        return 0L;
    }
    
    @Optional.Method(modid = "gregtech")
    public boolean inputsEnergy(final EnumFacing side) {
        return this.ioType == IOType.INPUT;
    }
    
    @Optional.Method(modid = "gregtech")
    public boolean outputsEnergy(final EnumFacing side) {
        return this.ioType == IOType.OUTPUT;
    }
    
    @Optional.Method(modid = "gregtech")
    public long changeEnergy(final long differenceAmount) {
        final long oldEnergyStored = this.hatch.getCurrentEnergy() / 4L;
        final long maxCapacity = this.hatch.getMaxEnergy() / 4L;
        long newEnergyStored = (maxCapacity - oldEnergyStored < differenceAmount) ? maxCapacity : (oldEnergyStored + differenceAmount);
        if (newEnergyStored < 0L) {
            newEnergyStored = 0L;
        }
        this.hatch.setCurrentEnergy(newEnergyStored * 4L);
        return newEnergyStored - oldEnergyStored;
    }
    
    @Optional.Method(modid = "gregtech")
    public long getEnergyStored() {
        return this.hatch.getCurrentEnergy() / 4L;
    }
    
    @Optional.Method(modid = "gregtech")
    public long getEnergyCapacity() {
        return this.hatch.getMaxEnergy() / 4L;
    }
    
    @Optional.Method(modid = "gregtech")
    public long getOutputAmperage() {
        return (this.ioType == IOType.OUTPUT) ? this.hatch.getTier().getGtAmperage() : 0L;
    }
    
    @Optional.Method(modid = "gregtech")
    public long getOutputVoltage() {
        return (this.ioType == IOType.OUTPUT) ? this.hatch.getTier().getGTEnergyTransferVoltage() : 0L;
    }
    
    @Optional.Method(modid = "gregtech")
    public long getInputAmperage() {
        return (this.ioType == IOType.INPUT) ? this.hatch.getTier().getGtAmperage() : 0L;
    }
    
    @Optional.Method(modid = "gregtech")
    public long getInputVoltage() {
        return (this.ioType == IOType.INPUT) ? this.hatch.getTier().getGTEnergyTransferVoltage() : 0L;
    }
}
