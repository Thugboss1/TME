// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.IEventCancelable")
@ZenRegister
public interface IEventCancelable
{
    @ZenMethod
    @ZenGetter("canceled")
    boolean isCanceled();
    
    @ZenMethod
    default void cancel() {
        this.setCanceled(true);
    }
    
    @ZenSetter("canceled")
    void setCanceled(final boolean p0);
}
