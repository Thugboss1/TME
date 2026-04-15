// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagShort;

public class NBTComparableShort extends NBTTagShort implements NBTComparableNumber
{
    private final ComparisonMode comparisonMode;
    
    public NBTComparableShort(final ComparisonMode mode, final short data) {
        super(data);
        this.comparisonMode = mode;
    }
    
    public NBTComparableShort copy() {
        return new NBTComparableShort(this.comparisonMode, this.func_150289_e());
    }
    
    public boolean test(final NBTPrimitive nbtPrimitive) {
        return nbtPrimitive instanceof NBTTagShort && this.comparisonMode.testShort(this.func_150289_e(), nbtPrimitive.func_150289_e());
    }
}
