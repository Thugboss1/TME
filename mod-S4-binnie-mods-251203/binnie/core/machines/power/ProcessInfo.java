// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.power;

import net.minecraft.nbt.NBTTagCompound;
import forestry.api.core.INbtWritable;
import forestry.api.core.INbtReadable;

public class ProcessInfo implements INbtReadable, INbtWritable
{
    private float currentProgress;
    private int processEnergy;
    private int processTime;
    private float energyPerTick;
    
    public ProcessInfo(final IProcess process) {
        this.currentProgress = 0.0f;
        this.processEnergy = 0;
        this.processTime = 0;
        this.energyPerTick = 0.0f;
        this.energyPerTick = process.getEnergyPerTick();
        if (process instanceof IProcessTimed) {
            final IProcessTimed time = (IProcessTimed)process;
            this.currentProgress = time.getProgress();
            this.processEnergy = time.getProcessEnergy();
            this.processTime = time.getProcessLength();
        }
        else {
            this.currentProgress = (process.isInProgress() ? 100.0f : 0.0f);
        }
    }
    
    public ProcessInfo() {
        this.currentProgress = 0.0f;
        this.processEnergy = 0;
        this.processTime = 0;
        this.energyPerTick = 0.0f;
    }
    
    public float getCurrentProgress() {
        return this.currentProgress;
    }
    
    public int getProcessEnergy() {
        return this.processEnergy;
    }
    
    public int getProcessTime() {
        return this.processTime;
    }
    
    public float getEnergyPerTick() {
        return this.energyPerTick;
    }
    
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        this.energyPerTick = nbttagcompound.func_74760_g("ept");
        this.processEnergy = nbttagcompound.func_74762_e("e");
        this.processTime = nbttagcompound.func_74762_e("t");
        this.currentProgress = nbttagcompound.func_74760_g("p");
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74776_a("ept", this.energyPerTick);
        nbttagcompound.func_74776_a("p", this.currentProgress);
        nbttagcompound.func_74768_a("e", this.processEnergy);
        nbttagcompound.func_74768_a("t", this.processTime);
        return nbttagcompound;
    }
}
