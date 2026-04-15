// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.game;

import crafttweaker.api.enchantments.IEnchantmentDefinition;
import crafttweaker.api.entity.IEntityDefinition;
import crafttweaker.api.potions.IPotion;
import crafttweaker.api.world.IBiome;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.liquid.ILiquidDefinition;
import crafttweaker.api.block.IBlockDefinition;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemDefinition;
import java.util.List;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.game.IGame")
@ZenRegister
public interface IGame
{
    @ZenGetter("items")
    List<IItemDefinition> getItems();
    
    @ZenGetter("blocks")
    List<IBlockDefinition> getBlocks();
    
    @ZenGetter("liquids")
    List<ILiquidDefinition> getLiquids();
    
    @ZenMethod
    ILiquidStack getLiquid(final String p0);
    
    @ZenGetter("biomes")
    List<IBiome> getBiomes();
    
    @ZenGetter("potions")
    List<IPotion> getPotions();
    
    @ZenGetter("entities")
    List<IEntityDefinition> getEntities();
    
    @ZenMethod
    IEntityDefinition getEntity(final String p0);
    
    @ZenGetter("enchantments")
    List<IEnchantmentDefinition> getEnchantments();
    
    @ZenMethod
    void setLocalization(final String p0, final String p1);
    
    @ZenMethod
    void setLocalization(final String p0, final String p1, final String p2);
    
    @ZenMethod
    String localize(final String p0);
    
    @ZenMethod
    String localize(final String p0, final String p1);
}
