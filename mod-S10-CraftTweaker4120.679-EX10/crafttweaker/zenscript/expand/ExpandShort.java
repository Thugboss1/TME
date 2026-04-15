// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript.expand;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.DataShort;
import crafttweaker.api.data.IData;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("short")
@ZenRegister
public class ExpandShort
{
    @ZenCaster
    public static IData asNBT(final short value) {
        return new DataShort(value);
    }
}
