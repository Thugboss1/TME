// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.player.IPlayer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.recipes.ICraftingInventory")
@ZenRegister
public interface ICraftingInventory
{
    @ZenGetter("player")
    IPlayer getPlayer();
    
    @ZenGetter("size")
    int getSize();
    
    @ZenGetter("width")
    int getWidth();
    
    @ZenGetter("height")
    int getHeight();
    
    @ZenGetter("stackCount")
    int getStackCount();
    
    @ZenMethod
    IItemStack getStack(final int p0);
    
    @ZenMethod
    IItemStack getStack(final int p0, final int p1);
    
    @ZenMethod
    void setStack(final int p0, final int p1, final IItemStack p2);
    
    @ZenMethod
    void setStack(final int p0, final IItemStack p1);
    
    @ZenGetter("items")
    IItemStack[][] getItems();
    
    @ZenGetter("itemArray")
    IItemStack[] getItemArray();
    
    Object getInternal();
}
