// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.tileentity;

import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.data.IData;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntityDefinition;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.tileentity.IMobSpawnerBaseLogic")
@ZenRegister
public interface IMobSpawnerBaseLogic
{
    @ZenGetter("entityDefinition")
    default IEntityDefinition getEntityDefinition() {
        return null;
    }
    
    @ZenSetter("entityDefinition")
    void setEntityDefinition(final IEntityDefinition p0);
    
    @ZenMethod
    void updateSpawner();
    
    @ZenGetter("nbtData")
    IData getNbtData();
    
    @ZenSetter("nbtData")
    void setNbtData(final IData p0);
    
    @ZenMethod
    void setDelayToMin();
    
    @ZenGetter("world")
    IWorld getWorld();
    
    @ZenGetter("blockPos")
    IBlockPos getBlockPos();
}
