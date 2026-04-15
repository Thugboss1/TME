// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript.expand;

import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.DataBool;
import crafttweaker.api.data.IData;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("bool")
@ZenRegister
public class ExpandBool
{
    @ZenCaster
    public static IData asData(final boolean value) {
        return new DataBool(value);
    }
}
