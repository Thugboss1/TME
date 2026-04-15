// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import net.minecraft.nbt.NBTTagCompound;
import forestry.api.circuits.ICircuitLibrary;
import net.minecraft.world.storage.WorldSavedData;

public class CircuitLibrary extends WorldSavedData implements ICircuitLibrary
{
    public CircuitLibrary(final String par1Str) {
        super(par1Str);
    }
    
    public void func_76184_a(final NBTTagCompound nbt) {
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound nbt) {
        return nbt;
    }
}
