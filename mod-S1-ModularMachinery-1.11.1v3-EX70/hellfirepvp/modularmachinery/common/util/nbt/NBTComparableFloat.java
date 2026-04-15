// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagFloat;

public class NBTComparableFloat extends NBTTagFloat implements NBTComparableNumber
{
    private final ComparisonMode comparisonMode;
    
    public NBTComparableFloat(final ComparisonMode mode, final float data) {
        super(data);
        this.comparisonMode = mode;
    }
    
    public NBTComparableFloat copy() {
        return new NBTComparableFloat(this.comparisonMode, this.func_150288_h());
    }
    
    public boolean test(final NBTPrimitive nbtPrimitive) {
        return nbtPrimitive instanceof NBTTagFloat && this.comparisonMode.testFloat(this.func_150288_h(), nbtPrimitive.func_150288_h());
    }
}
