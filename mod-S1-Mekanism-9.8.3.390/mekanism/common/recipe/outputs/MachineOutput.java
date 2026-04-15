// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.outputs;

import net.minecraft.nbt.NBTTagCompound;

public abstract class MachineOutput<OUTPUT extends MachineOutput<OUTPUT>>
{
    public abstract OUTPUT copy();
    
    public abstract void load(final NBTTagCompound p0);
}
