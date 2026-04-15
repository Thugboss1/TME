// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.block;

import crafttweaker.api.world.IBlockAccess;
import crafttweaker.api.creativetabs.ICreativeTab;
import crafttweaker.api.world.IFacing;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.world.IExplosion;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.world.IWorld;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.block.IBlockDefinition")
@ZenRegister
public interface IBlockDefinition
{
    @ZenGetter("id")
    String getId();
    
    @ZenGetter("displayName")
    String getDisplayName();
    
    Object getInternal();
    
    @ZenSetter("lightOpacity")
    void setLightOpacity(final int p0);
    
    @ZenGetter("lightOpacity")
    @ZenMethod
    default float getLightOpacity() {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IBlockDefinition::getLightOpacity()");
        return 0.0f;
    }
    
    @ZenMethod
    default float getLightOpacity(final IBlockState state) {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IBlockDefinition::getLightOpacity(state)");
        return 0.0f;
    }
    
    @ZenMethod
    default float getLightOpacity(final IBlockState state, final IWorld world, final IBlockPos pos) {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IBlockDefinition::getLightOpacity(state, world, pos)");
        return 0.0f;
    }
    
    @ZenSetter("lightLevel")
    void setLightLevel(final float p0);
    
    @ZenGetter("lightLevel")
    @ZenMethod
    default float getLightLevel() {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IBlockDefinition::getLightLevel()");
        return 0.0f;
    }
    
    @ZenMethod
    default float getLightLevel(final IBlockState state) {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IBlockDefinition::getLightLevel(state)");
        return 0.0f;
    }
    
    @ZenMethod
    default float getLightLevel(final IBlockState state, final IWorld world, final IBlockPos pos) {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IBlockDefinition::getLightLevel(state, world, pos)");
        return 0.0f;
    }
    
    @ZenSetter("resistance")
    void setResistance(final float p0);
    
    @ZenGetter("resistance")
    @ZenMethod
    default float getResistance() {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IBlockDefinition::getResistance()");
        return 0.0f;
    }
    
    @ZenMethod
    default float getResistance(final IWorld world, final IBlockPos pos, final IEntity entity, final IExplosion explosion) {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IBlockDefinition::getResistance(world, pos, entity, explosion)");
        return 0.0f;
    }
    
    @ZenSetter("hardness")
    void setHardness(final float p0);
    
    @ZenGetter("hardness")
    float getHardness();
    
    @ZenMethod
    void setUnbreakable();
    
    @ZenGetter("tickRandomly")
    boolean getTickRandomly();
    
    @ZenSetter("tickRandomly")
    void setTickRandomly(final boolean p0);
    
    @Deprecated
    void setHarvestLevel(final String p0, final int p1);
    
    @ZenMethod
    default void setHarvestLevel(final String toolClass, final int level, @Optional final IBlockState state) {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IBlockDefinition::setHarvestLevel!");
    }
    
    @ZenGetter("harvestLevel")
    @ZenMethod
    int getHarvestLevel();
    
    @ZenMethod
    default int getHarvestLevel(final IBlockState state) {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + "doesn't override IBlockDefinition::setHarvestLevel! It is a bug!");
        return 0;
    }
    
    @ZenGetter("harvestTool")
    @ZenMethod
    String getHarvestTool();
    
    @ZenMethod
    default String getHarvestTool(final IBlockState state) {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + "doesn't override IBlockDefinition::setHarvestTool! It is a bug!");
        return "";
    }
    
    @ZenMethod
    int tickRate(final IWorld p0);
    
    @ZenMethod
    boolean canPlaceBlockOnSide(final IWorld p0, final IBlockPos p1, final IFacing p2);
    
    @ZenMethod
    boolean canPlaceBlockAt(final IWorld p0, final IBlockPos p1);
    
    @ZenGetter
    boolean canSpawnInBlock();
    
    @ZenGetter("unlocalizedName")
    String getUnlocalizedName();
    
    @ZenGetter("creativeTab")
    ICreativeTab getCreativeTabToDisplayOn();
    
    @ZenSetter("creativeTab")
    void setCreativeTab(final ICreativeTab p0);
    
    @ZenGetter("defaultState")
    IBlockState getDefaultState();
    
    @ZenMethod
    float getSlipperiness(final IBlockState p0, final IBlockAccess p1, final IBlockPos p2, @Optional final IEntity p3);
    
    @ZenSetter("defaultSlipperiness")
    void setDefaultSlipperiness(final float p0);
    
    @ZenMethod
    default IBlockState getStateFromMeta(final int meta) {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IBlockDefinition::getStateFromMeta!");
        return this.getDefaultState();
    }
    
    @ZenMethod
    default boolean isToolEffective(final String type, final IBlockState state) {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + "doesn't override IBlockDefinition::isToolEffective! It is a bug!");
        return false;
    }
}
