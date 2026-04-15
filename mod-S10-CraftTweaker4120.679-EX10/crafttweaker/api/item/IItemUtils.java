// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import crafttweaker.api.entity.IEntityDefinition;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.data.IData;
import crafttweaker.api.enchantments.IEnchantment;
import crafttweaker.api.potions.IPotionEffect;
import stanhebben.zenscript.annotations.ZenMethod;

public interface IItemUtils
{
    @ZenMethod
    IItemStack createPotion(final Object[]... p0);
    
    @ZenMethod
    IItemStack createPotion(final IPotionEffect... p0);
    
    @ZenMethod
    IItemStack enchantItem(final IItemStack p0, final IEnchantment... p1);
    
    @ZenMethod
    IItemStack createEnchantedBook(final IEnchantment... p0);
    
    @ZenMethod
    IData combineEnchantments(final String p0, final IEnchantment... p1);
    
    @ZenMethod
    IData combineEnchantments(final IEnchantment... p0);
    
    @ZenMethod
    IItemStack[] getItemsByRegexRegistryName(final String p0);
    
    @ZenMethod
    IItemStack getItem(final String p0, @Optional final int p1);
    
    @ZenMethod
    IItemStack[] getItemsByRegexUnlocalizedName(final String p0);
    
    @ZenMethod
    IItemStack createSpawnEgg(final IEntityDefinition p0, @Optional final IData p1);
}
