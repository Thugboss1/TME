// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.mods;

import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.mods.IMod")
public interface IMod
{
    @ZenGetter("id")
    String getId();
    
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("version")
    String getVersion();
    
    @ZenGetter("description")
    String getDescription();
    
    @ZenGetter("items")
    IItemStack[] getItems();
}
