// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.power;

import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.event.EnergyTileLoadEvent;
import ic2.api.energy.tile.IEnergyTile;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.world.World;
import binnie.core.Mods;
import javax.annotation.Nonnull;
import buildcraft.api.mj.IMjConnector;
import binnie.core.util.MjHelper;
import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraft.util.EnumFacing;
import binnie.core.triggers.TriggerPower;
import binnie.core.triggers.TriggerData;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.machines.IMachine;
import java.util.LinkedList;
import net.minecraftforge.fml.common.Optional;
import binnie.core.machines.component.IInteraction;
import binnie.core.machines.component.IBuildcraft;
import binnie.core.machines.MachineComponent;

@Optional.Interface(iface = "binnie.core.machines.component.IBuildcraft.TriggerProvider", modid = "buildcraftlib")
public class ComponentPowerReceptor extends MachineComponent implements IPoweredMachine, IBuildcraft.TriggerProvider, IInteraction.ChunkUnload, IInteraction.Invalidation
{
    private static final int inputAverageTicks = 20;
    private final float previousPower;
    private final LinkedList<Float> inputs;
    private boolean registeredToIC2EnergyNet;
    private final PowerInterface container;
    
    public ComponentPowerReceptor(final IMachine machine) {
        this(machine, 1000);
    }
    
    public ComponentPowerReceptor(final IMachine machine, final int storage) {
        super(machine);
        this.registeredToIC2EnergyNet = false;
        this.previousPower = 0.0f;
        this.inputs = new LinkedList<Float>();
        this.container = new PowerInterface(storage);
        if (!this.registeredToIC2EnergyNet) {
            this.addToEnergyNet();
        }
    }
    
    public static int getInputAverageTicks() {
        return 20;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        super.readFromNBT(nbttagcompound);
        this.container.readFromNBT(nbttagcompound);
        if (!this.registeredToIC2EnergyNet) {
            this.addToEnergyNet();
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound2) {
        final NBTTagCompound nbttagcompound3 = super.writeToNBT(nbttagcompound2);
        this.container.writeToNBT(nbttagcompound3);
        return nbttagcompound3;
    }
    
    @Override
    public void onUpdate() {
        if (!this.registeredToIC2EnergyNet && !this.getMachine().getTileEntity().func_145837_r()) {
            this.addToEnergyNet();
        }
    }
    
    @Override
    public PowerInfo getPowerInfo() {
        return new PowerInfo(this, 0.0f);
    }
    
    @Optional.Method(modid = "buildcraftlib")
    @Override
    public final void getTriggers(final List<TriggerData> triggers) {
        triggers.add(TriggerPower.powerNone(this));
        triggers.add(TriggerPower.powerLow(this));
        triggers.add(TriggerPower.powerMedium(this));
        triggers.add(TriggerPower.powerHigh(this));
        triggers.add(TriggerPower.powerFull(this));
    }
    
    @Optional.Method(modid = "ic2")
    public double getDemandedEnergy() {
        return this.container.getEnergySpace(PowerSystem.EU);
    }
    
    @Optional.Method(modid = "ic2")
    public int getSinkTier() {
        return 4;
    }
    
    @Optional.Method(modid = "ic2")
    public double injectEnergy(final EnumFacing directionFrom, final double amount, final double voltage) {
        this.container.addEnergy(PowerSystem.EU, amount, true);
        return 0.0;
    }
    
    @Optional.Method(modid = "ic2")
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing direction) {
        return this.acceptsPowerSystem(PowerSystem.EU);
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long extractPower(final long min, final long max, final boolean simulate) {
        final int max2 = MjHelper.microToRf(max);
        final int actualMin = (int)this.container.useEnergy(PowerSystem.RF, max2, true);
        if (actualMin < min) {
            return 0L;
        }
        return MjHelper.rfToMicro((int)this.container.useEnergy(PowerSystem.RF, max2, !simulate));
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long getStored() {
        return MjHelper.rfToMicro((int)this.container.getEnergy(PowerSystem.RF));
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long getCapacity() {
        return MjHelper.rfToMicro((int)this.container.getCapacity(PowerSystem.RF));
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long getPowerRequested() {
        return MjHelper.rfToMicro((int)Math.min(this.container.getEnergySpace(PowerSystem.RF), this.container.getCapacity(PowerSystem.RF) - this.container.getEnergy(PowerSystem.RF)));
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long receivePower(final long microJoules, final boolean simulate) {
        return microJoules - MjHelper.rfToMicro((int)this.container.addEnergy(PowerSystem.RF, MjHelper.microToRf(microJoules), !simulate));
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public boolean canConnect(@Nonnull final IMjConnector other) {
        return true;
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return (int)this.container.addEnergy(PowerSystem.RF, maxReceive, !simulate);
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return this.container.useEnergy(maxExtract, simulate);
    }
    
    public int getEnergyStored() {
        return (int)this.container.getEnergy(PowerSystem.RF);
    }
    
    public int getMaxEnergyStored() {
        return (int)this.container.getCapacity(PowerSystem.RF);
    }
    
    @Override
    public boolean canReceive() {
        return this.acceptsPowerSystem(PowerSystem.RF);
    }
    
    public boolean canExtract() {
        return false;
    }
    
    @Override
    public PowerInterface getInterface() {
        return this.container;
    }
    
    private boolean acceptsPowerSystem(final PowerSystem system) {
        return true;
    }
    
    @Override
    public void onInvalidation() {
        this.removeFromEnergyNet();
    }
    
    @Override
    public void onChunkUnload() {
        this.removeFromEnergyNet();
    }
    
    private void addToEnergyNet() {
        final World world = this.getMachine().getWorld();
        if (world == null || world.field_72995_K) {
            return;
        }
        if (Mods.IC2.active()) {
            this.do_addToEnergyNet();
        }
    }
    
    private void removeFromEnergyNet() {
        final World world = this.getMachine().getWorld();
        if (world == null || world.field_72995_K) {
            return;
        }
        if (Mods.IC2.active()) {
            this.do_removeFromEnergyNet();
        }
    }
    
    @Optional.Method(modid = "ic2")
    private void do_addToEnergyNet() {
        MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)this.getMachine().getTileEntity()));
        this.registeredToIC2EnergyNet = true;
    }
    
    @Optional.Method(modid = "ic2")
    private void do_removeFromEnergyNet() {
        MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent((IEnergyTile)this.getMachine().getTileEntity()));
        this.registeredToIC2EnergyNet = false;
    }
    
    public float getPreviousPower() {
        return this.previousPower;
    }
    
    public LinkedList<Float> getInputs() {
        return this.inputs;
    }
}
