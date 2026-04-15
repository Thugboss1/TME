// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript.expand;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.DataList;
import java.util.Arrays;
import crafttweaker.api.data.IData;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("any[]")
@ZenRegister
public class ExpandAnyArray
{
    @ZenCaster
    public static IData asData(final IData[] values) {
        return new DataList(Arrays.asList(values), true);
    }
}
