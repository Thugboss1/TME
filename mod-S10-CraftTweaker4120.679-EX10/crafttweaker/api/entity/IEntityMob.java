// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.player.IPlayer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityMob")
@ZenRegister
public interface IEntityMob extends IEntityCreature
{
    @ZenMethod
    boolean isPreventingPlayerRest(final IPlayer p0);
}
