// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.vanilla;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.vanilla.ILootFunction")
@ZenRegister
public interface ILootFunction
{
    @ZenMethod
    String getName();
    
    @ZenSetter("name")
    void setName(final String p0);
}
