// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.transfernodes.Upgrade;
import com.rwtema.extrautils2.tile.RedstoneState;
import net.minecraftforge.energy.IEnergyStorage;
import com.rwtema.extrautils2.power.energy.PublicEnergyWrapper;

public class TileMachineReceiver extends TileMachine
{
    PublicEnergyWrapper.Receive receive;
    
    public TileMachineReceiver() {
        this.receive = new PublicEnergyWrapper.Receive((IEnergyStorage)this.storage);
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
        if (!this.active || this.machine.getRunError(this.field_145850_b, this.field_174879_c, this, this.speed) != null) {
            this.setInactive();
            return;
        }
        for (int n = 1 + this.upgrades.getLevel(Upgrade.SPEED), i = 0; i < n; ++i) {
            this.processRecipeInput();
            if (this.curRecipe == null) {
                this.setInactive();
                this.processTime = 0.0f;
                return;
            }
            this.totalTime = this.curRecipe.getProcessingTime(this.itemInputMap, this.fluidInputMap);
            this.energyOutput = this.curRecipe.getEnergyOutput(this.itemInputMap, this.fluidInputMap);
            boolean success;
            if (this.totalTime <= 0) {
                success = this.processEnergy(this.energyOutput);
            }
            else {
                final int energyAtTime1 = (int)(this.energyOutput * this.processTime / this.totalTime);
                final int energyAtTime2 = (int)(this.energyOutput * Math.min((float)this.totalTime, this.processTime + this.speed) / this.totalTime);
                success = this.processEnergy(energyAtTime2 - energyAtTime1);
            }
            if (!success) {
                if (this.processTime > 0.0f && this.field_145850_b.func_82737_E() % 20L == 0L) {
                    --this.processTime;
                }
                this.setInactive();
                return;
            }
            this.setActive();
            if (i == 0) {
                this.machine.processingTick(this, this.curRecipe, this.processTime, n);
            }
            this.processTime += this.speed;
            if (this.processTime >= this.totalTime) {
                this.processTime = 0.0f;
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
        return (IEnergyStorage)((this.machine != null) ? this.receive : null);
    }
    
    protected boolean processEnergy(final int amount) {
        if (this.storage.extractEnergy(amount, true) != amount) {
            return false;
        }
        this.storage.extractEnergy(amount, false);
        return true;
    }
}
