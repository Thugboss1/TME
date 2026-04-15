// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.util;

import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.events.IEventHandler")
@ZenRegister
public interface IEventHandler<T>
{
    void handle(final T p0);
}
