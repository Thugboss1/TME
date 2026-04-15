// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript.expand;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.DataFloat;
import crafttweaker.api.data.IData;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("float")
@ZenRegister
public class ExpandFloat
{
    @ZenCaster
    public static IData asData(final float value) {
        return new DataFloat(value);
    }
}
