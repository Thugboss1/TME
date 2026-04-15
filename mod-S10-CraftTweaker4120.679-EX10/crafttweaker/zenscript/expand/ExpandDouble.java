// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript.expand;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.DataDouble;
import crafttweaker.api.data.IData;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("double")
@ZenRegister
public class ExpandDouble
{
    @ZenCaster
    public static IData asData(final double value) {
        return new DataDouble(value);
    }
}
