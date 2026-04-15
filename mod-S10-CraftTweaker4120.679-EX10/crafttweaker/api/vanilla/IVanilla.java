// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.vanilla;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("vanilla.IVanilla")
@ZenRegister
public interface IVanilla
{
    @ZenGetter("seeds")
    ISeedRegistry getSeeds();
}
