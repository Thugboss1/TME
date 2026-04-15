// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world.expand;

import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.mc1120.world.MCWorldProvider;
import crafttweaker.api.world.IWorldProvider;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.world.IWorldProvider")
@ZenRegister
public class ExpandWorldProvider
{
    @ZenMethodStatic
    public static IWorldProvider getFromID(final int id) {
        return new MCWorldProvider(id);
    }
}
