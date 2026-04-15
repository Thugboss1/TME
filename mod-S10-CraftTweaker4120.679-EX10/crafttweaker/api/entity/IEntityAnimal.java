// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityAnimal")
@ZenRegister
public interface IEntityAnimal extends IEntityAgeable
{
    @ZenMethod
    boolean isBreedingItem(final IItemStack p0);
    
    @ZenMethod
    void setInLove(@Optional final IPlayer p0);
    
    @ZenGetter("loveCause")
    IPlayer getLoveCause();
    
    @ZenGetter
    boolean isInLove();
    
    @ZenMethod
    void resetInLove();
    
    @ZenMethod
    boolean canMateWith(final IEntityAnimal p0);
}
