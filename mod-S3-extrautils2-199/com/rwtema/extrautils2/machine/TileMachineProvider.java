// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import com.rwtema.extrautils2.transfernodes.FacingHelper;
import java.util.LinkedHashSet;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.transfernodes.Upgrade;
import com.rwtema.extrautils2.tile.RedstoneState;
import net.minecraftforge.energy.IEnergyStorage;
import com.rwtema.extrautils2.power.energy.PublicEnergyWrapper;

public class TileMachineProvider extends TileMachine
{
    PublicEnergyWrapper.Extract extract;
    
    public TileMachineProvider() {
        this.extract = new PublicEnergyWrapper.Extract((IEnergyStorage)this.storage);
    }
    
    @Override
    public void process() {
        switch (this.redstone_state.value) {
            case OPERATE_REDSTONE_ON: {
                if (!this.powered.value) {
                    this.setInactive();
                    return;
                }
                break;
            }
            case OPERATE_REDSTONE_OFF: {
                if (this.powered.value) {
                    this.setInactive();
                    return;
                }
                break;
            }
            case OPERATE_REDSTONE_PULSE: {
                if (this.pulses.value == 0) {
                    this.setInactive();
                    return;
                }
                break;
            }
        }
        this.sendEnergy();
        if (!this.active || this.machine.getRunError(this.field_145850_b, this.field_174879_c, this, this.speed) != null) {
            this.setInactive();
            return;
        }
        for (int n = 1 + this.upgrades.getLevel(Upgrade.SPEED), i = 0; i < n; ++i) {
            if (this.totalTime > 0) {
                final int energyAtTime1 = (int)(this.energyOutput * this.processTime / this.totalTime);
                final int energyAtTime2 = (int)(this.energyOutput * Math.min((float)this.totalTime, this.processTime + this.speed) / this.totalTime);
                if (!this.processEnergy(energyAtTime2 - energyAtTime1)) {
                    this.setInactive();
                    if (this.field_145850_b.func_82737_E() % 20L == 0L) {
                        ++this.processTime;
                        if (this.processTime >= this.totalTime) {
                            this.processTime = 0.0f;
                            this.totalTime = 0;
                            this.energyOutput = 0;
                        }
                    }
                    return;
                }
                this.setActive();
                if (i == 0) {
                    this.machine.processingTick(this, this.curRecipe, this.processTime, n);
                }
                this.processTime += this.speed;
                if (this.processTime >= this.totalTime) {
                    this.processTime = 0.0f;
                    this.totalTime = 0;
                    this.energyOutput = 0;
                }
            }
            else {
                this.processRecipeInput();
                if (this.curRecipe == null) {
                    this.setInactive();
                    return;
                }
                this.totalTime = this.curRecipe.getProcessingTime(this.itemInputMap, this.fluidInputMap);
                this.energyOutput = this.curRecipe.getEnergyOutput(this.itemInputMap, this.fluidInputMap);
                this.processTime = 0.0f;
                if (this.totalTime == 0 && !this.processEnergy(this.energyOutput)) {
                    this.setInactive();
                    return;
                }
                this.setActive();
                this.consumeInputs();
                if (this.pulses.value > 0) {
                    final NBTSerializable.Int pulses = this.pulses;
                    --pulses.value;
                }
            }
        }
    }
    
    @Nullable
    @Override
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        return (IEnergyStorage)((this.machine != null) ? this.extract : null);
    }
    
    public void sendEnergy() {
        if (this.storage.getEnergyStored() <= 0) {
            return;
        }
        int maxSend = Math.min(this.machine.energyTransferLimit * (1 + this.upgrades.getLevel(Upgrade.SPEED)), this.storage.getEnergyStored());
        if (maxSend <= 0) {
            return;
        }
        final int sent = 0;
        final LinkedHashSet<IEnergyStorage> receivers = new LinkedHashSet<IEnergyStorage>();
        for (final EnumFacing facing : FacingHelper.randOrders[this.field_145850_b.field_73012_v.nextInt(12)]) {
            final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
            if (tileEntity != null) {
                final IEnergyStorage storage = CapGetter.energyReceiver.getInterface((ICapabilityProvider)tileEntity, facing.func_176734_d());
                if (storage != null) {
                    receivers.add(storage);
                }
            }
        }
        if (receivers.isEmpty()) {
            return;
        }
        final int toSend = maxSend / receivers.size();
        if (toSend > 0) {
            for (final IEnergyStorage receiver : receivers) {
                final int energy = receiver.receiveEnergy(toSend, false);
                maxSend -= energy;
                this.storage.modifyEnergyStored(-energy);
                if (maxSend <= 0) {
                    break;
                }
            }
        }
        for (final IEnergyStorage receiver : receivers) {
            final int energy = receiver.receiveEnergy(maxSend, false);
            maxSend -= energy;
            this.storage.modifyEnergyStored(-energy);
            if (maxSend <= 0) {
                break;
            }
        }
        this.func_70296_d();
    }
    
    protected boolean processEnergy(final int amount) {
        if (amount == 0) {
            return true;
        }
        final int curStored = this.storage.receiveEnergy(amount, true);
        if (curStored == amount) {
            this.storage.receiveEnergy(amount, false);
            return true;
        }
        return false;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound nbt = super.func_189515_b(compound);
        nbt.func_74768_a("TotalTime", this.totalTime);
        nbt.func_74768_a("EnergyOutput", this.energyOutput);
        return nbt;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.totalTime = nbt.func_74762_e("TotalTime");
        this.energyOutput = nbt.func_74762_e("EnergyOutput");
    }
}
