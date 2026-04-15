// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript.expand;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.DataIntArray;
import crafttweaker.api.data.IData;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("int[]")
@ZenRegister
public class ExpandIntArray
{
    @ZenCaster
    public static IData asData(final int[] values) {
        return new DataIntArray(values, true);
    }
}
