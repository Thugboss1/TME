// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.item.IMutableItemStack")
@ZenRegister
public interface IMutableItemStack extends IItemStack
{
    @ZenMethod
    void shrink(final int p0);
    
    @ZenMethod
    void grow(final int p0);
    
    @ZenMethod
    boolean attemptDamageItem(final int p0, @Optional final IPlayer p1);
    
    @ZenMethod
    IItemStack copy();
}
