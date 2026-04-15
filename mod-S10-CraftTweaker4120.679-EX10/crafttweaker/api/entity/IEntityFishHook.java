// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityFishHook")
@ZenRegister
public interface IEntityFishHook extends IEntity
{
    @ZenMethod
    @ZenGetter("state")
    String getState();
    
    @ZenMethod
    @ZenSetter("state")
    void setState(final String p0);
    
    @ZenMethod
    @ZenGetter("caughtEntity")
    IEntity getCaughtEntity();
    
    @ZenMethod
    @ZenSetter("caughtEntity")
    void setCaughtEntity(final IEntity p0);
    
    @ZenMethod
    @ZenGetter("angler")
    IPlayer getAngler();
    
    @ZenMethod
    @ZenSetter("lureSpeed")
    void setLureSpeed(final int p0);
    
    @ZenMethod
    @ZenSetter("luck")
    void setLuck(final int p0);
}
