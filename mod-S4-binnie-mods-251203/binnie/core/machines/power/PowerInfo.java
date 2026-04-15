// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.power;

import net.minecraft.nbt.NBTTagCompound;
import forestry.api.core.INbtWritable;
import forestry.api.core.INbtReadable;

public class PowerInfo implements INbtReadable, INbtWritable
{
    private float currentEnergy;
    private float maxEnergy;
    
    public PowerInfo(final IPoweredMachine machine, final float currentInput) {
        this.currentEnergy = 0.0f;
        this.maxEnergy = 0.0f;
        this.currentEnergy = (float)machine.getInterface().getEnergy(PowerSystem.RF);
        this.maxEnergy = (float)machine.getInterface().getCapacity(PowerSystem.RF);
    }
    
    public PowerInfo() {
        this.currentEnergy = 0.0f;
        this.maxEnergy = 0.0f;
    }
    
    public int getStoredEnergy() {
        return (int)this.currentEnergy;
    }
    
    public int getMaxEnergy() {
        return (int)this.maxEnergy;
    }
    
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        this.currentEnergy = (float)nbttagcompound.func_74762_e("current");
        this.maxEnergy = (float)nbttagcompound.func_74762_e("max");
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("current", this.getStoredEnergy());
        nbttagcompound.func_74768_a("max", this.getMaxEnergy());
        return nbttagcompound;
    }
}
