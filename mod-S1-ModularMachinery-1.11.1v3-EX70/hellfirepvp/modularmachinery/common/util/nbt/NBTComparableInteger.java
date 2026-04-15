// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagInt;

public class NBTComparableInteger extends NBTTagInt implements NBTComparableNumber
{
    private final ComparisonMode comparisonMode;
    
    public NBTComparableInteger(final ComparisonMode mode, final int data) {
        super(data);
        this.comparisonMode = mode;
    }
    
    public NBTComparableInteger copy() {
        return new NBTComparableInteger(this.comparisonMode, this.func_150287_d());
    }
    
    public boolean test(final NBTPrimitive nbtPrimitive) {
        return nbtPrimitive instanceof NBTTagInt && this.comparisonMode.testInt(this.func_150287_d(), nbtPrimitive.func_150287_d());
    }
}
