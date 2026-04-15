// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.game;

import net.minecraft.potion.Potion;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraft.util.text.translation.LanguageMap;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.mc1120.actions.ActionSetTranslation;
import java.util.Collection;
import crafttweaker.mc1120.brackets.BracketHandlerEnchantments;
import crafttweaker.api.enchantments.IEnchantmentDefinition;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import crafttweaker.mc1120.entity.MCEntityDefinition;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import crafttweaker.mc1120.potions.MCPotion;
import crafttweaker.mc1120.brackets.BracketHandlerPotion;
import crafttweaker.api.potions.IPotion;
import java.util.ArrayList;
import crafttweaker.api.world.IBiome;
import crafttweaker.mc1120.brackets.BracketHandlerLiquid;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.mc1120.liquid.MCLiquidDefinition;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import crafttweaker.api.liquid.ILiquidDefinition;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.block.Block;
import crafttweaker.api.block.IBlockDefinition;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import crafttweaker.mc1120.item.MCItemDefinition;
import net.minecraft.item.Item;
import crafttweaker.mc1120.brackets.BracketHandlerItem;
import crafttweaker.api.item.IItemDefinition;
import crafttweaker.IAction;
import crafttweaker.api.entity.IEntityDefinition;
import java.util.List;
import java.util.Map;
import crafttweaker.api.game.IGame;

public class MCGame implements IGame
{
    public static final MCGame INSTANCE;
    private static final Map<String, String> TRANSLATIONS;
    private static final List<IEntityDefinition> ENTITY_DEFINITIONS;
    public static final List<IAction> TRANSLATION_ACTIONS;
    
    private MCGame() {
    }
    
    @Override
    public List<IItemDefinition> getItems() {
        return BracketHandlerItem.getItemNames().keySet().stream().map(item -> new MCItemDefinition(item, BracketHandlerItem.getItemNames().get(item))).collect((Collector<? super Object, ?, List<IItemDefinition>>)Collectors.toList());
    }
    
    @Override
    public List<IBlockDefinition> getBlocks() {
        return (List)Block.field_149771_c.func_148742_b().stream().map(block -> CraftTweakerMC.getBlockDefinition((Block)Block.field_149771_c.func_82594_a((Object)block))).collect(Collectors.toList());
    }
    
    @Override
    public List<ILiquidDefinition> getLiquids() {
        return (List)FluidRegistry.getRegisteredFluids().entrySet().stream().map(entry -> new MCLiquidDefinition(entry.getValue())).collect(Collectors.toList());
    }
    
    @Override
    public ILiquidStack getLiquid(final String name) {
        return BracketHandlerLiquid.getLiquid(name);
    }
    
    @Override
    public List<IBiome> getBiomes() {
        final List<IBiome> result = new ArrayList<IBiome>();
        for (final IBiome biome : CraftTweakerMC.biomes) {
            if (biome != null) {
                result.add(biome);
            }
        }
        return result;
    }
    
    @Override
    public List<IPotion> getPotions() {
        final ArrayList<IPotion> potions = new ArrayList<IPotion>();
        BracketHandlerPotion.getPotionNames().forEach((s, potion) -> potions.add(new MCPotion(potion)));
        return potions;
    }
    
    @Override
    public List<IEntityDefinition> getEntities() {
        if (MCGame.ENTITY_DEFINITIONS.isEmpty()) {
            ForgeRegistries.ENTITIES.forEach(entry -> MCGame.ENTITY_DEFINITIONS.add(new MCEntityDefinition(entry)));
        }
        return MCGame.ENTITY_DEFINITIONS;
    }
    
    @Override
    public IEntityDefinition getEntity(final String entityName) {
        final Iterator<IEntityDefinition> iterator = this.getEntities().iterator();
        IEntityDefinition ent = null;
        while (iterator.hasNext()) {
            ent = iterator.next();
            if (ent.getName().equalsIgnoreCase(entityName)) {
                return ent;
            }
        }
        boolean needsReloading = false;
        for (final ResourceLocation res : ForgeRegistries.ENTITIES.getKeys()) {
            if (res.func_110623_a().equalsIgnoreCase(entityName)) {
                needsReloading = true;
                break;
            }
        }
        if (needsReloading) {
            MCGame.ENTITY_DEFINITIONS.clear();
            ForgeRegistries.ENTITIES.forEach(entry -> MCGame.ENTITY_DEFINITIONS.add(new MCEntityDefinition(entry)));
        }
        return this.getEntities().stream().filter(ent -> ent.getName().equals(entityName)).findFirst().orElse(null);
    }
    
    @Override
    public List<IEnchantmentDefinition> getEnchantments() {
        return new ArrayList<IEnchantmentDefinition>(BracketHandlerEnchantments.enchantments.values());
    }
    
    @Override
    public void setLocalization(final String key, final String value) {
        final ActionSetTranslation action = new ActionSetTranslation(null, key, value);
        MCGame.TRANSLATION_ACTIONS.add(action);
        CraftTweakerAPI.apply(action);
    }
    
    @Override
    public void setLocalization(final String lang, final String key, final String value) {
        final ActionSetTranslation action = new ActionSetTranslation(lang, key, value);
        MCGame.TRANSLATION_ACTIONS.add(action);
        CraftTweakerAPI.apply(action);
    }
    
    @Override
    public String localize(final String key) {
        return LanguageMap.field_74817_a.func_74805_b(key);
    }
    
    @Override
    public String localize(final String key, final String lang) {
        return this.localize(key);
    }
    
    public static Map<String, String> getTRANSLATIONS() {
        return MCGame.TRANSLATIONS;
    }
    
    static {
        INSTANCE = new MCGame();
        TRANSLATIONS = LanguageMap.field_74817_a.field_74816_c;
        ENTITY_DEFINITIONS = new ArrayList<IEntityDefinition>();
        TRANSLATION_ACTIONS = new ArrayList<IAction>();
    }
}
