// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.tileentity.IMobSpawnerBaseLogic;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.world.IWorld;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.EntityLivingSpawnEvent")
@ZenRegister
public interface EntityLivingSpawnEvent extends ILivingEvent
{
    @ZenGetter("world")
    IWorld getWorld();
    
    @ZenGetter("x")
    float getX();
    
    @ZenGetter("y")
    float getY();
    
    @ZenGetter("z")
    float getZ();
    
    @ZenMethod
    void allow();
    
    @ZenMethod
    void deny();
    
    @ZenMethod
    void pass();
    
    @ZenClass("crafttweaker.event.EntityLivingExtendedSpawnEvent")
    @ZenRegister
    public interface EntityLivingExtendedSpawnEvent extends EntityLivingSpawnEvent
    {
        @ZenGetter("spawner")
        IMobSpawnerBaseLogic getSpawner();
    }
}
