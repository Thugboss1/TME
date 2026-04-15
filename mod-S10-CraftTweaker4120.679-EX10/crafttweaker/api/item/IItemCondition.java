// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.item.IItemCondition")
@ZenRegister
public interface IItemCondition
{
    boolean matches(final IItemStack p0);
}
