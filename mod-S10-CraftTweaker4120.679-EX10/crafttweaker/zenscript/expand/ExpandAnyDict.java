// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript.expand;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.DataMap;
import crafttweaker.api.data.IData;
import java.util.Map;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("any[any]")
@ZenRegister
public class ExpandAnyDict
{
    @ZenCaster
    public static IData asData(final Map<String, IData> values) {
        return new DataMap(values, true);
    }
}
