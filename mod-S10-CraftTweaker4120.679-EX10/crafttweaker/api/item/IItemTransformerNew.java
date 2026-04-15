// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.item.IItemTransformerNew")
@ZenRegister
public interface IItemTransformerNew
{
    @ZenMethod
    IItemStack transform(final IItemStack p0);
}
