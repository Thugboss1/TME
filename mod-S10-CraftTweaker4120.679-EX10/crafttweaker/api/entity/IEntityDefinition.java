// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import crafttweaker.util.IntegerRange;
import java.util.Map;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.world.IWorld;
import java.util.List;
import crafttweaker.api.item.WeightedItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityDefinition")
@ZenRegister
public interface IEntityDefinition
{
    @ZenGetter("id")
    String getId();
    
    @ZenGetter("name")
    String getName();
    
    @ZenMethod
    void addDrop(final IItemStack p0, @Optional final int p1, @Optional final int p2, @Optional final float p3);
    
    @ZenMethod
    void addDrop(final WeightedItemStack p0, @Optional final int p1, @Optional final int p2);
    
    @ZenMethod
    void addDropFunction(final IEntityDropFunction p0);
    
    @ZenMethod
    void addPlayerOnlyDrop(final IItemStack p0, @Optional final int p1, @Optional final int p2, @Optional final float p3);
    
    @ZenMethod
    void addPlayerOnlyDrop(final WeightedItemStack p0, @Optional final int p1, @Optional final int p2);
    
    @ZenMethod
    void removeDrop(final IItemStack p0);
    
    @ZenMethod
    void clearDrops();
    
    @ZenGetter("drops")
    List<IEntityDrop> getDrops();
    
    @ZenMethod
    IEntity createEntity(final IWorld p0);
    
    @ZenMethod
    IEntity spawnEntity(final IWorld p0, final IBlockPos p1);
    
    @Deprecated
    Map<IItemStack, IntegerRange> getDropsToAdd();
    
    @Deprecated
    Map<IItemStack, IntegerRange> getDropsToAddPlayerOnly();
    
    List<IItemStack> getDropsToRemove();
    
    boolean shouldClearDrops();
    
    Object getInternal();
    
    List<IEntityDropFunction> getDropFunctions();
}
