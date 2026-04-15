// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript.expand;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.DataByte;
import crafttweaker.api.data.IData;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("byte")
@ZenRegister
public class ExpandByte
{
    @ZenCaster
    public static IData asData(final byte value) {
        return new DataByte(value);
    }
}
