// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.power;

import net.minecraft.nbt.NBTTagCompound;
import binnie.core.machines.IMachine;

public abstract class ComponentProcess extends ComponentProcessIndefinate implements IProcessTimed
{
    private float progressAmount;
    
    public ComponentProcess(final IMachine machine) {
        super(machine, 0.0f);
        this.progressAmount = 0.0f;
    }
    
    @Override
    public float getEnergyPerTick() {
        return (float)(this.getProcessEnergy() / this.getProcessLength());
    }
    
    @Override
    public float getProgressPerTick() {
        return 100.0f / this.getProcessLength();
    }
    
    @Override
    protected void onStartTask() {
        this.progressAmount += 0.01f;
    }
    
    @Override
    protected void onCancelTask() {
        this.progressAmount = 0.0f;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.progressAmount >= 100.0f) {
            this.onFinishTask();
            this.progressAmount = 0.0f;
        }
    }
    
    public void alterProgress(final float f) {
        this.progressAmount += f;
    }
    
    @Override
    protected void progressTick() {
        super.progressTick();
        this.alterProgress(this.getProgressPerTick());
    }
    
    public boolean inProgress() {
        return this.progressAmount > 0.0f;
    }
    
    @Override
    public float getProgress() {
        return this.progressAmount;
    }
    
    public void setProgress(final float f) {
        this.progressAmount = f;
    }
    
    protected void onFinishTask() {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.progressAmount = nbt.func_74760_g("progress");
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt1) {
        final NBTTagCompound nbt2 = super.writeToNBT(nbt1);
        nbt2.func_74776_a("progress", this.progressAmount);
        return nbt2;
    }
    
    @Override
    public abstract int getProcessLength();
    
    @Override
    public abstract int getProcessEnergy();
}
