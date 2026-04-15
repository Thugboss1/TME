// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.world.IWorld;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.EnchantmentLevelSetEvent")
@ZenRegister
public interface EnchantmentLevelSetEvent extends IEventPositionable
{
    @ZenGetter("world")
    IWorld getWorld();
    
    @ZenGetter("enchantRow")
    int getEnchantRow();
    
    @ZenGetter("power")
    int getPower();
    
    @ZenGetter("item")
    IItemStack getItem();
    
    @ZenGetter("originalLevel")
    int getOriginalLevel();
    
    @ZenGetter("level")
    int getLevel();
    
    @ZenSetter("level")
    void setLevel(final int p0);
}
