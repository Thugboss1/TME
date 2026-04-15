// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.container;

import stanhebben.zenscript.annotations.ZenCaster;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.IterableSimple;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.api.item.IItemStack;

@ZenClass("crafttweaker.container.IContainer")
@IterableSimple("crafttweaker.item.IItemStack")
@ZenRegister
public interface IContainer extends Iterable<IItemStack>
{
    @ZenGetter("containerSize")
    int getContainerSize();
    
    @ZenMethod
    IItemStack getStack(final int p0);
    
    @ZenMethod
    void setStack(final int p0, final IItemStack p1);
    
    @ZenMethod
    @ZenCaster
    String asString();
    
    Object getInternal();
}
