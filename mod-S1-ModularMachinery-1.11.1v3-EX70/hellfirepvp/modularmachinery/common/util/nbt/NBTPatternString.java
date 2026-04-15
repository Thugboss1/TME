// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import net.minecraft.nbt.NBTBase;
import java.util.regex.Pattern;
import net.minecraft.nbt.NBTTagString;

public class NBTPatternString extends NBTTagString
{
    private final Pattern strPattern;
    
    public NBTPatternString(final String data) {
        this(data, Pattern.compile(data, 2));
    }
    
    private NBTPatternString(final String data, final Pattern strPattern) {
        super(data);
        this.strPattern = strPattern;
    }
    
    public NBTPatternString copy() {
        return new NBTPatternString(this.func_150285_a_(), this.strPattern);
    }
    
    public boolean testString(final String toTest) {
        return this.strPattern.matcher(toTest).matches();
    }
}
