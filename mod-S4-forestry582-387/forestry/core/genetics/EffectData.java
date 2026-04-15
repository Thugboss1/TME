// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.IEffectData;

public class EffectData implements IEffectData
{
    private final int[] intData;
    private final boolean[] boolData;
    
    public EffectData(final int intSize, final int boolSize) {
        this.intData = new int[intSize];
        this.boolData = new boolean[boolSize];
    }
    
    @Override
    public void setInteger(final int index, final int val) {
        this.intData[index] = val;
    }
    
    @Override
    public void setBoolean(final int index, final boolean val) {
        this.boolData[index] = val;
    }
    
    @Override
    public int getInteger(final int index) {
        return this.intData[index];
    }
    
    @Override
    public boolean getBoolean(final int index) {
        return this.boolData[index];
    }
    
    public int getIntSize() {
        return this.intData.length;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        return nbttagcompound;
    }
}
