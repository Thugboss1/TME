// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.IHasCancellationResult")
@ZenRegister
public interface IHasCancellationResult
{
    @ZenGetter("cancellationResult")
    String getCancellationResult();
    
    @ZenSetter("cancellationResult")
    void setCancellationResult(final String p0);
}
