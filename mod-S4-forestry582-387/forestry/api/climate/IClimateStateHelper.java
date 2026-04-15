// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import net.minecraft.nbt.NBTTagCompound;

public interface IClimateStateHelper
{
    IClimateState create(final float p0, final float p1);
    
    IClimateState create(final float p0, final float p1, final boolean p2);
    
    IClimateState create(final IClimateState p0);
    
    IClimateState create(final IClimateState p0, final boolean p1);
    
    IClimateState create(final ClimateType p0, final float p1);
    
    IClimateState create(final NBTTagCompound p0);
    
    IClimateState create(final NBTTagCompound p0, final boolean p1);
    
    NBTTagCompound writeToNBT(final NBTTagCompound p0, final IClimateState p1);
    
    IClimateState checkState(final IClimateState p0);
    
    IClimateState clamp(final IClimateState p0);
    
    IClimateState absent();
    
    IClimateState min();
    
    IClimateState max();
    
    IClimateState zero();
    
    IClimateState mutableZero();
}
