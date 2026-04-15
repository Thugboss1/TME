// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.player.IPlayer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.item.IItemTransformer")
@ZenRegister
public interface IItemTransformer
{
    @ZenMethod
    IItemStack transform(final IItemStack p0, final IPlayer p1);
}
