// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.block;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.world.IFacing;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.world.IBlockAccess;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.block.IBlockProperties")
@ZenRegister
public interface IBlockProperties
{
    @ZenMethod
    int getLightValue(final IBlockAccess p0, final IBlockPos p1);
    
    @ZenGetter("canProvidePower")
    boolean canProvidePower();
    
    @ZenMethod
    int getWeakPower(final IBlockAccess p0, final IBlockPos p1, final IFacing p2);
    
    @ZenMethod
    int getComparatorInputOverride(final IWorld p0, final IBlockPos p1);
    
    @ZenGetter("mobilityFlag")
    IMobilityFlag getMobilityFlag();
    
    @ZenGetter("material")
    IMaterial getMaterial();
    
    @ZenMethod
    boolean canEntitySpawn(final IEntity p0);
    
    @ZenGetter("causesSuffocation")
    boolean causesSuffocation();
    
    @ZenMethod
    boolean doesSideBlockRendering(final IBlockAccess p0, final IBlockPos p1, final IFacing p2);
    
    @ZenMethod
    IBlockState getActualState(final IBlockAccess p0, final IBlockPos p1);
    
    @ZenMethod
    float getBlockHardness(final IWorld p0, final IBlockPos p1);
    
    @ZenMethod
    int getLightOpacity(final IBlockAccess p0, final IBlockPos p1);
    
    @ZenMethod
    float getPlayerRelativeBlockHardness(final IPlayer p0, final IWorld p1, final IBlockPos p2);
    
    @ZenMethod
    int getStrongPower(final IBlockAccess p0, final IBlockPos p1, final IFacing p2);
    
    @ZenGetter("hasCustomBreakingProgress")
    boolean hasCustomBreakingProgress();
    
    @ZenGetter("blockNormalCube")
    boolean isBlockNormalCube();
    
    @ZenGetter("fullBlock")
    boolean isFullBlock();
    
    @ZenGetter("fullCube")
    boolean isFullCube();
    
    @ZenGetter("normalCube")
    boolean isNormalCube();
    
    @ZenGetter("opaqueCube")
    boolean isOpaqueCube();
    
    @ZenMethod
    boolean isSideSolid(final IBlockAccess p0, final IBlockPos p1, final IFacing p2);
    
    @ZenGetter("useNeighborBrightness")
    boolean useNeighborBrightness();
    
    Object getInternal();
}
