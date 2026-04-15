// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import java.io.Closeable;

@ZenClass("crafttweaker.event.IEventHandler")
@ZenRegister
public interface IEventHandle extends Closeable
{
    @ZenMethod
    void close();
}
