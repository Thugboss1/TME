// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.tooltip;

import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.item.ITooltipFunction")
public interface ITooltipFunction
{
    String process(final IItemStack p0);
}
