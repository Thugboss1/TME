// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.mods;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.IterableSimple;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.mods.ILoadedMods")
@IterableSimple("crafttweaker.mods.IMod")
@ZenRegister
public interface ILoadedMods extends Iterable<IMod>
{
    @ZenOperator(OperatorType.CONTAINS)
    @ZenMethod
    boolean contains(final String p0);
    
    @ZenOperator(OperatorType.INDEXGET)
    IMod get(final String p0);
}
