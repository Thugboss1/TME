// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagDouble;

public class NBTComparableDouble extends NBTTagDouble implements NBTComparableNumber
{
    private final ComparisonMode comparisonMode;
    
    public NBTComparableDouble(final ComparisonMode mode, final double data) {
        super(data);
        this.comparisonMode = mode;
    }
    
    public NBTComparableDouble copy() {
        return new NBTComparableDouble(this.comparisonMode, this.func_150286_g());
    }
    
    public boolean test(final NBTPrimitive nbtPrimitive) {
        return nbtPrimitive instanceof NBTTagDouble && this.comparisonMode.testDouble(this.func_150286_g(), nbtPrimitive.func_150286_g());
    }
}
