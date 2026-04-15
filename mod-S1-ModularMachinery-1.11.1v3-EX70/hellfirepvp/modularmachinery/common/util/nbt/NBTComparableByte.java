// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagByte;

public class NBTComparableByte extends NBTTagByte implements NBTComparableNumber
{
    private final ComparisonMode comparisonMode;
    
    public NBTComparableByte(final ComparisonMode mode, final byte data) {
        super(data);
        this.comparisonMode = mode;
    }
    
    public NBTComparableByte copy() {
        return new NBTComparableByte(this.comparisonMode, this.func_150290_f());
    }
    
    public boolean test(final NBTPrimitive nbtPrimitive) {
        return nbtPrimitive instanceof NBTTagByte && this.comparisonMode.testByte(this.func_150290_f(), nbtPrimitive.func_150290_f());
    }
}
