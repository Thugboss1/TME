// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript.expand;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.DataByteArray;
import crafttweaker.api.data.IData;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("byte[]")
@ZenRegister
public class ExpandByteArray
{
    @ZenCaster
    public static IData asData(final byte[] values) {
        return new DataByteArray(values, true);
    }
}
