// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.enchantments;

import java.util.Map;
import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.IData;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.enchantments.IEnchantment")
@ZenRegister
public interface IEnchantment
{
    @ZenGetter("definition")
    IEnchantmentDefinition getDefinition();
    
    @ZenCaster
    @ZenMethod
    IData makeTag();
    
    @ZenCaster
    @ZenMethod
    IData makeBookTag();
    
    @ZenCaster
    @ZenMethod
    IItemStack makeBook();
    
    @ZenGetter("level")
    int getLevel();
    
    @ZenSetter("level")
    void setLevel(final int p0);
    
    @ZenGetter("displayName")
    String displayName();
    
    Map<String, IData> makeTagInternal();
    
    Object makeNBTInternal();
}
