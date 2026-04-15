// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.enchantments;

import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.enchantments.IEnchantmentDefinition")
@ZenRegister
public interface IEnchantmentDefinition
{
    @ZenGetter("id")
    int getID();
    
    @ZenGetter("registryName")
    String getRegistryName();
    
    @ZenGetter("name")
    String getName();
    
    @ZenSetter("name")
    void setName(final String p0);
    
    @ZenMethod
    boolean canApply(final IItemStack p0);
    
    @ZenMethod
    boolean canApplyAtEnchantmentTable(final IItemStack p0);
    
    @ZenGetter("maxLevel")
    int getMaxLevel();
    
    @ZenGetter("minLevel")
    int getMinLevel();
    
    @ZenMethod
    int getMaxEnchantability(final int p0);
    
    @ZenMethod
    int getMinEnchantability(final int p0);
    
    @ZenMethod
    String getTranslatedName(final int p0);
    
    @ZenGetter
    boolean isAllowedOnBooks();
    
    @ZenMethod
    boolean isCompatibleWith(final IEnchantmentDefinition p0);
    
    @ZenGetter
    boolean isCurse();
    
    @ZenGetter
    boolean isTreasureEnchantment();
    
    @ZenOperator(OperatorType.MUL)
    @ZenMethod
    IEnchantment makeEnchantment(final int p0);
    
    @ZenOperator(OperatorType.COMPARE)
    int compare(final IEnchantmentDefinition p0);
    
    Object getInternal();
}
