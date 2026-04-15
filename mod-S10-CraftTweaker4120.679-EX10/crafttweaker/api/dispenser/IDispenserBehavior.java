// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.dispenser;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.dispenser.IDispenserBehavior")
@FunctionalInterface
public interface IDispenserBehavior
{
    @ZenMethod
    IItemStack apply(final IBlockSource p0, final IItemStack p1);
}
