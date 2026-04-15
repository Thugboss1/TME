// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy;

import net.minecraft.util.math.MathHelper;
import javax.annotation.Nullable;
import buildcraft.api.mj.IMjRedstoneReceiver;
import buildcraft.api.mj.IMjReceiver;
import buildcraft.api.mj.IMjReadable;
import buildcraft.api.mj.IMjPassiveProvider;
import buildcraft.api.mj.IMjConnector;
import net.darkhax.tesla.api.ITeslaHolder;
import net.darkhax.tesla.api.ITeslaConsumer;
import net.darkhax.tesla.api.ITeslaProducer;
import net.minecraftforge.energy.IEnergyStorage;
import forestry.energy.compat.mj.MjConnectorWrapper;
import forestry.energy.compat.mj.MjReadableWrapper;
import forestry.energy.compat.mj.MjRedstoneReceiverWrapper;
import forestry.energy.compat.mj.MjReceiverWrapper;
import forestry.energy.compat.mj.MjPassiveProviderWrapper;
import forestry.energy.compat.tesla.TeslaHolderWrapper;
import forestry.energy.compat.tesla.TeslaConsumerWrapper;
import forestry.energy.compat.tesla.TeslaProducerWrapper;
import forestry.energy.compat.EnergyStorageWrapper;
import forestry.energy.compat.mj.MjHelper;
import forestry.energy.compat.tesla.TeslaHelper;
import net.minecraftforge.energy.CapabilityEnergy;
import forestry.core.config.Config;
import net.minecraftforge.common.capabilities.Capability;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.core.INbtWritable;
import forestry.api.core.INbtReadable;
import forestry.core.network.IStreamable;
import net.minecraftforge.energy.EnergyStorage;

public class EnergyManager extends EnergyStorage implements IStreamable, INbtReadable, INbtWritable
{
    private EnergyTransferMode externalMode;
    
    public EnergyManager(final int maxTransfer, final int capacity) {
        super(EnergyHelper.scaleForDifficulty(capacity), EnergyHelper.scaleForDifficulty(maxTransfer), EnergyHelper.scaleForDifficulty(maxTransfer));
        this.externalMode = EnergyTransferMode.BOTH;
    }
    
    public void setExternalMode(final EnergyTransferMode externalMode) {
        this.externalMode = externalMode;
    }
    
    public EnergyTransferMode getExternalMode() {
        return this.externalMode;
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        int energy;
        if (nbt.func_74764_b("EnergyManager")) {
            final NBTTagCompound energyManagerNBT = nbt.func_74775_l("EnergyManager");
            final NBTTagCompound energyStorageNBT = energyManagerNBT.func_74775_l("EnergyStorage");
            energy = energyStorageNBT.func_74762_e("Energy");
        }
        else {
            energy = nbt.func_74762_e("Energy");
        }
        this.setEnergyStored(energy);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("Energy", this.energy);
        return nbt;
    }
    
    public void writeData(final PacketBufferForestry data) {
        data.func_150787_b(this.energy);
    }
    
    public void readData(final PacketBufferForestry data) {
        final int energyStored = data.func_150792_a();
        this.setEnergyStored(energyStored);
    }
    
    public int getMaxEnergyReceived() {
        return this.maxReceive;
    }
    
    public void drainEnergy(final int amount) {
        this.setEnergyStored(this.energy - amount);
    }
    
    public void generateEnergy(final int amount) {
        this.setEnergyStored(this.energy + amount);
    }
    
    public void setEnergyStored(final int energyStored) {
        this.energy = energyStored;
        if (this.energy > this.capacity) {
            this.energy = this.capacity;
        }
        else if (this.energy < 0) {
            this.energy = 0;
        }
    }
    
    public boolean hasCapability(final Capability<?> capability) {
        return (Config.enableRF && capability == CapabilityEnergy.ENERGY) || (Config.enableTesla && this.hasTeslaCapability(capability)) || (Config.enableMJ && this.hasMjCapability(capability));
    }
    
    private boolean hasTeslaCapability(final Capability<?> capability) {
        return (capability == TeslaHelper.TESLA_PRODUCER && this.externalMode.canExtract()) || (capability == TeslaHelper.TESLA_CONSUMER && this.externalMode.canReceive()) || capability == TeslaHelper.TESLA_HOLDER;
    }
    
    private boolean hasMjCapability(final Capability<?> capability) {
        return capability == MjHelper.CAP_READABLE || capability == MjHelper.CAP_CONNECTOR || (capability == MjHelper.CAP_PASSIVE_PROVIDER && this.externalMode.canExtract()) || (capability == MjHelper.CAP_REDSTONE_RECEIVER && this.externalMode.canReceive()) || (capability == MjHelper.CAP_RECEIVER && this.externalMode.canReceive());
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability) {
        if (!this.hasCapability(capability)) {
            return null;
        }
        if (capability == CapabilityEnergy.ENERGY) {
            final IEnergyStorage energyStorage = (IEnergyStorage)new EnergyStorageWrapper(this, this.externalMode);
            return (T)CapabilityEnergy.ENERGY.cast((Object)energyStorage);
        }
        if (TeslaHelper.isTeslaCapability(capability)) {
            final Capability<ITeslaProducer> teslaProducer = TeslaHelper.TESLA_PRODUCER;
            final Capability<ITeslaConsumer> teslaConsumer = TeslaHelper.TESLA_CONSUMER;
            final Capability<ITeslaHolder> teslaHolder = TeslaHelper.TESLA_HOLDER;
            if (capability == teslaProducer && this.externalMode.canExtract()) {
                return (T)teslaProducer.cast((Object)new TeslaProducerWrapper(this));
            }
            if (capability == teslaConsumer && this.externalMode.canReceive()) {
                return (T)teslaConsumer.cast((Object)new TeslaConsumerWrapper(this));
            }
            if (capability == teslaHolder) {
                return (T)teslaHolder.cast((Object)new TeslaHolderWrapper(this));
            }
        }
        else if (MjHelper.isMjCapability(capability)) {
            final Capability<IMjConnector> mjConnector = MjHelper.CAP_CONNECTOR;
            final Capability<IMjPassiveProvider> mjPassiveProvider = MjHelper.CAP_PASSIVE_PROVIDER;
            final Capability<IMjReadable> mjReadable = MjHelper.CAP_READABLE;
            final Capability<IMjReceiver> mjReceiver = MjHelper.CAP_RECEIVER;
            final Capability<IMjRedstoneReceiver> mjRedstoneReceiver = MjHelper.CAP_REDSTONE_RECEIVER;
            if (capability == mjPassiveProvider && this.externalMode.canExtract()) {
                return (T)mjPassiveProvider.cast((Object)new MjPassiveProviderWrapper(this));
            }
            if (capability == mjReceiver && this.externalMode.canReceive()) {
                return (T)mjReceiver.cast((Object)new MjReceiverWrapper(this));
            }
            if (capability == mjRedstoneReceiver && this.externalMode.canReceive()) {
                return (T)mjRedstoneReceiver.cast((Object)new MjRedstoneReceiverWrapper(this));
            }
            if (capability == mjReadable) {
                return (T)mjReadable.cast((Object)new MjReadableWrapper(this));
            }
            if (capability == mjConnector) {
                return (T)mjConnector.cast((Object)new MjConnectorWrapper(this));
            }
        }
        return null;
    }
    
    public int calculateRedstone() {
        return MathHelper.func_76141_d(this.energy / (float)this.capacity * 14.0f) + ((this.energy > 0) ? 1 : 0);
    }
}
