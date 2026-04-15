// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.enchantments.IEnchantmentDefinition;
import crafttweaker.api.enchantments.IEnchantment;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.block.IBlockDefinition;
import crafttweaker.api.oredict.IOreDictEntry;
import java.util.List;
import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.block.IBlock;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.data.IData;
import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.item.IItemStack")
@ZenRegister
public interface IItemStack extends IIngredient
{
    @ZenGetter("definition")
    IItemDefinition getDefinition();
    
    @ZenGetter("isItemBlock")
    default boolean isItemBlock() {
        CraftTweakerAPI.logError("Class " + this.getClass().getCanonicalName() + " doesn't override IItemStack::isItemBlock!");
        return false;
    }
    
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("displayName")
    String getDisplayName();
    
    @ZenSetter("displayName")
    void setDisplayName(final String p0);
    
    @ZenGetter("maxStackSize")
    int getMaxStackSize();
    
    @ZenSetter("maxStackSize")
    void setMaxStackSize(final int p0);
    
    @ZenGetter("hardness")
    float getBlockHardness();
    
    @ZenSetter("hardness")
    void setBlockHardness(final float p0);
    
    @ZenGetter("damage")
    int getDamage();
    
    @ZenGetter("maxDamage")
    int getMaxDamage();
    
    @ZenSetter("maxDamage")
    void setMaxDamage(final int p0);
    
    @ZenGetter("tag")
    IData getTag();
    
    @ZenGetter("liquid")
    ILiquidStack getLiquid();
    
    @ZenMethod
    IItemStack amount(final int p0);
    
    @ZenOperator(OperatorType.MOD)
    WeightedItemStack percent(final float p0);
    
    @ZenMethod
    WeightedItemStack weight(final float p0);
    
    @ZenMethod
    IIngredient anyDamage();
    
    @ZenMethod
    IItemStack withDamage(final int p0);
    
    @ZenOperator(OperatorType.MUL)
    @ZenMethod
    IItemStack withAmount(final int p0);
    
    @ZenMethod
    IItemStack anyAmount();
    
    @ZenMethod
    default IItemStack withTag(final IData tag, @Optional(valueBoolean = true) final boolean matchTagExact) {
        CraftTweakerAPI.logError("Default method IItemStack#WithTag is not overwritten in " + this.getClass() + " please report to the author!");
        return this.withTag(tag);
    }
    
    @ZenGetter("matchTagExact")
    default boolean getMatchTagExact() {
        CraftTweakerAPI.logError("Default method IItemStack#getMatchTagExact is not overwritten in " + this.getClass() + " please report to the author!");
        return true;
    }
    
    @Deprecated
    IItemStack withTag(final IData p0);
    
    @ZenMethod
    IItemStack withEmptyTag();
    
    @ZenMethod
    IItemStack removeTag(final String p0);
    
    @ZenMethod
    default IItemStack updateTag(final IData tagUpdate, @Optional(valueBoolean = true) final boolean matchTagExact) {
        CraftTweakerAPI.logError("Default method IItemStack#updateTag is not overwritten in " + this.getClass() + " please report to the author!");
        return this.updateTag(tagUpdate);
    }
    
    @Deprecated
    IItemStack updateTag(final IData p0);
    
    @ZenCaster
    @ZenMethod
    IBlock asBlock();
    
    @ZenGetter("ores")
    List<IOreDictEntry> getOres();
    
    @ZenMethod
    IItemStack withDisplayName(final String p0);
    
    @ZenMethod
    IItemStack withLore(final String[] p0);
    
    @ZenGetter("toolClasses")
    List<String> getToolClasses();
    
    @ZenGetter("itemEnchantability")
    int getItemEnchantability();
    
    @ZenGetter("containerItem")
    IItemStack getContainerItem();
    
    @ZenGetter("isBeaconPayment")
    boolean isBeaconPayment();
    
    @ZenMethod
    boolean canPlaceOn(final IBlockDefinition p0);
    
    @ZenMethod
    boolean canDestroy(final IBlockDefinition p0);
    
    @ZenMethod
    boolean canHarvestBlock(final IBlockState p0);
    
    @ZenGetter("repairCost")
    int getRepairCost();
    
    @ZenSetter("repairCost")
    void setRepairCost(final int p0);
    
    @ZenGetter("canEditBlocks")
    boolean canEditBlocks();
    
    @ZenGetter("isOnItemFrame")
    boolean isOnItemFrame();
    
    @ZenGetter("isEnchanted")
    boolean isItemEnchanted();
    
    @ZenGetter("isDamaged")
    boolean isItemDamaged();
    
    @ZenGetter("isDamageable")
    boolean isDamageable();
    
    @ZenGetter("isStackable")
    boolean isStackable();
    
    @ZenMethod
    void addEnchantment(final IEnchantment p0);
    
    @ZenMethod
    boolean canApplyAtEnchantingTable(final IEnchantmentDefinition p0);
    
    @ZenGetter("enchantments")
    List<IEnchantment> getEnchantments();
    
    @ZenGetter("isEnchantable")
    boolean isItemEnchantable();
    
    @ZenGetter("hasEffect")
    boolean hasEffect();
    
    @ZenGetter("hasDisplayName")
    boolean hasDisplayName();
    
    @ZenMethod
    void clearCustomName();
    
    @ZenGetter("hasTag")
    boolean hasTag();
    
    @ZenMethod
    void damageItem(final int p0, final IEntity p1);
    
    @ZenGetter("metadata")
    int getMetadata();
    
    @ZenGetter("hasSubtypes")
    boolean getHasSubtypes();
    
    @ZenMethod
    float getStrengthAgainstBlock(final IBlockState p0);
    
    @ZenMethod
    IItemStack splitStack(final int p0);
    
    @ZenGetter("isEmpty")
    boolean isEmpty();
    
    @ZenGetter("burnTime")
    int getItemBurnTime();
    
    @ZenGetter("showsDurabilityBar")
    boolean showsDurabilityBar();
    
    @ZenGetter("hasCustomEntity")
    boolean hasCustomEntity();
    
    @ZenGetter("hasContainerItem")
    boolean hasContainerItem();
    
    @ZenMethod
    IEntityItem createEntityItem(final IWorld p0, final int p1, final int p2, final int p3);
    
    @ZenMethod
    default IEntityItem createEntityItem(final IWorld world, final float x, final float y, final float z) {
        return this.createEntityItem(world, (int)x, (int)y, (int)z);
    }
    
    @ZenMethod
    IEntityItem createEntityItem(final IWorld p0, final IBlockPos p1);
    
    @ZenMethod
    default IMutableItemStack mutable() {
        CraftTweakerAPI.logError("Default method IItemStack#mutable is not overwritten in " + this.getClass() + " please report to the author!");
        return null;
    }
    
    @ZenGetter("isFood")
    default boolean isFood() {
        return false;
    }
    
    @ZenGetter("saturation")
    default float getSaturation() {
        return 0.0f;
    }
    
    @ZenGetter("healAmount")
    default int getHealAmount() {
        return 0;
    }
    
    @ZenMethod
    default int getHarvestLevel(final String toolClass) {
        return -1;
    }
    
    @ZenMethod
    default int getHarvestLevel(final String toolClass, final IPlayer player, final IBlockState blockState) {
        return -1;
    }
}
