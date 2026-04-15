// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.IEventHasResult")
@ZenRegister
public interface IEventHasResult
{
    @ZenGetter("result")
    String getResult();
    
    @ZenMethod("deny")
    void setDenied();
    
    @ZenMethod("default")
    void setDefault();
    
    @ZenMethod("allow")
    void setAllowed();
}
