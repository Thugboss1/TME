// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.world;

import crafttweaker.api.item.IItemStack;
import crafttweaker.api.player.IPlayer;
import java.util.ArrayList;
import java.util.List;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.data.IData;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.block.IBlock;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.util.Position3f;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.world.IWorld")
@ZenRegister
public interface IWorld extends IBlockAccess
{
    @ZenMethod
    int getBrightness(final IBlockPos p0);
    
    @ZenMethod
    int getBrightness(final int p0, final int p1, final int p2);
    
    @ZenMethod
    IBiome getBiome(final Position3f p0);
    
    @ZenMethod
    IBiome getBiome(final IBlockPos p0);
    
    @ZenGetter("worldInfo")
    @ZenMethod
    IWorldInfo getWorldInfo();
    
    @ZenGetter("remote")
    @ZenMethod
    boolean isRemote();
    
    @ZenGetter("raining")
    @ZenMethod
    boolean isRaining();
    
    @ZenGetter("dayTime")
    @ZenMethod
    boolean isDayTime();
    
    @ZenGetter("time")
    @ZenMethod
    long getWorldTime();
    
    @ZenGetter("surfaceWorld")
    @ZenMethod
    boolean isSurfaceWorld();
    
    @ZenGetter("moonPhase")
    @ZenMethod
    int getMoonPhase();
    
    @ZenGetter("dimension")
    @ZenMethod
    int getDimension();
    
    @ZenGetter("dimensionType")
    @ZenMethod
    String getDimensionType();
    
    @ZenMethod
    IBlock getBlock(final int p0, final int p1, final int p2);
    
    @ZenMethod
    IBlock getBlock(final IBlockPos p0);
    
    @ZenGetter("worldType")
    @ZenMethod
    String getWorldType();
    
    @ZenMethod
    boolean setBlockState(final IBlockState p0, final IBlockPos p1);
    
    @ZenMethod
    boolean setBlockState(final IBlockState p0, final IData p1, final IBlockPos p2);
    
    @ZenGetter("provider")
    @ZenMethod
    IWorldProvider getProvider();
    
    Object getInternal();
    
    @ZenMethod
    boolean spawnEntity(final IEntity p0);
    
    @ZenMethod
    default void removeEntity(final IEntity entity) {
        CraftTweakerAPI.logError(this.getClass().getName() + " does not override IWorld.removeEntity, tell the author to fix that.");
    }
    
    @ZenMethod
    default IRayTraceResult rayTraceBlocks(final IVector3d begin, final IVector3d ray, @Optional final boolean stopOnLiquid, @Optional final boolean ignoreBlockWithoutBoundingBox, @Optional(valueBoolean = true) final boolean returnLastUncollidableBlock) {
        CraftTweakerAPI.logError(this.getClass().getName() + " does not override IWorld.getRayTrace, tell the author to fix that.");
        return null;
    }
    
    @ZenMethod
    default List<IEntity> getEntitiesInArea(final Position3f start, @Optional final Position3f end) {
        CraftTweakerAPI.logError(this.getClass().getName() + " does not override IWorld.getEntitiesInArea, tell the author to fix that.");
        return new ArrayList<IEntity>();
    }
    
    @ZenMethod
    default IItemStack getPickedBlock(final IBlockPos pos, final IRayTraceResult rayTraceResult, final IPlayer player) {
        CraftTweakerAPI.logError(this.getClass().getName() + " does not override IWorld.getPickedBlock, tell the author to fix that.");
        return null;
    }
    
    @ZenMethod
    default IExplosion createExplosion(final IEntity exploder, final double x, final double y, final double z, final float strength, final boolean causesFire, final boolean damagesTerrain) {
        CraftTweakerAPI.logError(this.getClass().getName() + " does not override IWorld.createExplosion, tell the author to fix that.");
        return null;
    }
    
    @ZenMethod
    default IExplosion performExplosion(final IEntity exploder, final double x, final double y, final double z, final float strength, final boolean causesFire, final boolean damagesTerrain) {
        CraftTweakerAPI.logError(this.getClass().getName() + " does not override IWorld.performExplosion, tell the author to fix that.");
        return null;
    }
    
    @ZenMethod
    default IExplosion performExplosion(final IExplosion explosion) {
        CraftTweakerAPI.logError(this.getClass().getName() + " does not override IWorld.performExplosion, tell the author to fix that.");
        return null;
    }
}
