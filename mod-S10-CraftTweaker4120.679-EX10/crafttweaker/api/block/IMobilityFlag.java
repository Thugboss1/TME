// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.block;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.block.IMobilityFlag")
@ZenRegister
public interface IMobilityFlag
{
    @ZenMethod
    boolean matches(final IMobilityFlag p0);
    
    Object getInternal();
}
