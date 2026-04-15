// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagLong;

public class NBTComparableLong extends NBTTagLong implements NBTComparableNumber
{
    private final ComparisonMode comparisonMode;
    
    public NBTComparableLong(final ComparisonMode mode, final long data) {
        super(data);
        this.comparisonMode = mode;
    }
    
    public NBTComparableLong copy() {
        return new NBTComparableLong(this.comparisonMode, this.func_150291_c());
    }
    
    public boolean test(final NBTPrimitive nbtPrimitive) {
        return nbtPrimitive instanceof NBTTagLong && this.comparisonMode.testLong(this.func_150291_c(), nbtPrimitive.func_150291_c());
    }
}
