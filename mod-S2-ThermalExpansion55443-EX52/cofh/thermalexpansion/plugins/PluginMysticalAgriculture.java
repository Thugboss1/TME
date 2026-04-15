// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.ThermalExpansion;

public class PluginMysticalAgriculture extends PluginTEBase
{
    public static final String MOD_ID = "mysticalagriculture";
    public static final String MOD_NAME = "Mystical Agriculture";
    public int secondaryChanceBase;
    public int secondaryChanceRich;
    public int secondaryChanceFlux;
    
    public PluginMysticalAgriculture() {
        super("mysticalagriculture", "Mystical Agriculture");
        this.secondaryChanceBase = 100;
        this.secondaryChanceRich = 105;
        this.secondaryChanceFlux = 110;
    }
    
    @Override
    public void preInitDelegate() {
        final String category = "Plugins.Mystical Agriculture";
        String comment = "Secondary chance for seeds when using Phyto-Gro.";
        this.secondaryChanceBase = ThermalExpansion.CONFIG.getConfiguration().getInt("BaseSecondaryChance", category, this.secondaryChanceBase, 0, 150, comment);
        comment = "Secondary chance for seeds when using Rich Phyto-Gro.";
        this.secondaryChanceRich = ThermalExpansion.CONFIG.getConfiguration().getInt("RichSecondaryChance", category, this.secondaryChanceRich, 0, 150, comment);
        comment = "Secondary chance for seeds when using Fluxed Phyto-Gro.";
        this.secondaryChanceFlux = ThermalExpansion.CONFIG.getConfiguration().getInt("FluxedSecondaryChance", category, this.secondaryChanceFlux, 0, 150, comment);
    }
    
    @Override
    public void initializeDelegate() {
        final String[] names = { "stone", "dirt", "nature", "wood", "water", "ice", "fire", "dye", "nether", "coal", "iron", "nether_quartz", "glowstone", "redstone", "obsidian", "gold", "lapis_lazuli", "end", "experience", "diamond", "emerald", "zombie", "pig", "chicken", "cow", "sheep", "slime", "skeleton", "creeper", "spider", "rabbit", "guardian", "blaze", "ghast", "enderman", "wither_skeleton", "rubber", "silicon", "sulfur", "aluminum", "copper", "saltpeter", "tin", "bronze", "zinc", "brass", "silver", "lead", "graphite", "steel", "nickel", "constantan", "electrum", "invar", "mithril", "tungsten", "titanium", "uranium", "chrome", "platinum", "iridium", "ruby", "sapphire", "peridot", "amber", "topaz", "malachite", "tanzanite", "blizz", "blitz", "basalz", "signalum", "lumium", "enderium", "fluxed_electrum", "hop_graphite", "aluminum_brass", "knightslime", "ardite", "cobalt", "manyullyn", "grains_of_infinity", "electrical_steel", "redstone_alloy", "conductive_iron", "soularium", "dark_steel", "pulsating_iron", "energetic_alloy", "vibrant_alloy", "end_steel", "mystical_flower", "manasteel", "elementium", "terrasteel", "quicksilver", "thaumium", "void_metal", "dawnstone", "uranium_238", "iridium_ore", "osmium", "glowstone_ingot", "refined_obsidian", "aquarium", "cold_iron", "star_steel", "adamantine", "marble", "limestone", "basalt", "apatite", "electrotine", "alumite", "steeleaf", "ironwood", "knightmetal", "fiery_ingot", "meteoric_iron", "desh", "coralium", "abyssalnite", "dreadium", "slimy_bone", "syrmorite", "octine", "valonite", "thorium", "boron", "lithium", "magnesium", "black_quartz", "menril", "vinteum", "chimerite", "blue_topaz", "moonstone", "sunstone", "aquamarine", "starmetal", "rock_crystal", "ender_biotite", "slate", "dark_gem", "compressed_iron", "ender_amethyst", "draconium", "yellorium", "sky_stone", "certus_quartz", "fluix", "press", "quartz_enriched_iron" };
        final ItemStack essenceInferium = this.getItemStack("crafting", 1, 0);
        final ItemStack shardProsperity = this.getItemStack("crafting", 1, 5);
        final int energy = 4000;
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("oreInferium"), ItemHelper.cloneStack(essenceInferium, 4));
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("oreNetherInferium"), ItemHelper.cloneStack(essenceInferium, 5));
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("oreEndInferium"), ItemHelper.cloneStack(essenceInferium, 6));
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("oreProsperity"), ItemHelper.cloneStack(shardProsperity, 4));
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("oreNetherProsperity"), ItemHelper.cloneStack(shardProsperity, 5));
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("oreEndProsperity"), ItemHelper.cloneStack(shardProsperity, 6));
        for (final String name : names) {
            final ItemStack seeds = this.getSeeds(name);
            final ItemStack essence = this.getEssence(name);
            InsolatorManager.addDefaultRecipe(9600, 2400, seeds, essence, seeds, this.secondaryChanceBase, this.secondaryChanceRich, this.secondaryChanceFlux, InsolatorManager.Type.STANDARD);
        }
        for (int i = 1; i <= 5; ++i) {
            final ItemStack seeds2 = this.getSeeds("tier" + i + "_inferium");
            InsolatorManager.addDefaultRecipe(4800 * i, 4800, seeds2, this.getItemStack("crafting", i, 0), seeds2, this.secondaryChanceBase, this.secondaryChanceRich, this.secondaryChanceFlux, InsolatorManager.Type.STANDARD);
        }
    }
    
    protected ItemStack getSeeds(final String name) {
        return this.getItemStack(this.modId, name + "_seeds", 1, 0);
    }
    
    protected ItemStack getEssence(final String name) {
        return this.getItemStack(this.modId, name + "_essence", 1, 0);
    }
}
