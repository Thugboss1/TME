// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.init.Items;
import cofh.thermalfoundation.item.ItemFertilizer;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
import cofh.core.util.helpers.ItemHelper;

public class PluginThaumcraft extends PluginTEBase
{
    public static final String MOD_ID = "thaumcraft";
    public static final String MOD_NAME = "Thaumcraft";
    
    public PluginThaumcraft() {
        super("thaumcraft", "Thaumcraft");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack clusterIron = this.getItemStack("cluster", 1, 0);
        final ItemStack clusterGold = this.getItemStack("cluster", 1, 1);
        final ItemStack clusterCopper = this.getItemStack("cluster", 1, 2);
        final ItemStack clusterTin = this.getItemStack("cluster", 1, 3);
        final ItemStack clusterSilver = this.getItemStack("cluster", 1, 4);
        final ItemStack clusterLead = this.getItemStack("cluster", 1, 5);
        final ItemStack clusterCinnabar = this.getItemStack("cluster", 1, 6);
        final ItemStack clusterQuartz = this.getItemStack("cluster", 1, 7);
        final ItemStack saplingGreatwood = this.getItemStack("sapling_greatwood");
        final ItemStack saplingSilverwood = this.getItemStack("sapling_silverwood");
        final ItemStack logGreatwood = this.getItemStack("log_greatwood");
        final ItemStack logSilverwood = this.getItemStack("log_silverwood");
        final ItemStack cinderpearl = this.getItemStack("cinderpearl");
        final ItemStack quicksilver = this.getItemStack("quicksilver");
        final ItemStack shimmerleaf = this.getItemStack("shimmerleaf");
        final ItemStack vishroom = this.getItemStack("vishroom");
        int energy = 1500;
        FurnaceManager.addRecipe(energy, clusterIron, ItemHelper.getOre("ingotIron", 2));
        FurnaceManager.addRecipe(energy, clusterGold, ItemHelper.getOre("ingotGold", 2));
        FurnaceManager.addRecipe(energy, clusterCopper, ItemHelper.getOre("ingotCopper", 2));
        FurnaceManager.addRecipe(energy, clusterTin, ItemHelper.getOre("ingotTin", 2));
        FurnaceManager.addRecipe(energy, clusterSilver, ItemHelper.getOre("ingotSilver", 2));
        FurnaceManager.addRecipe(energy, clusterLead, ItemHelper.getOre("ingotLead", 2));
        FurnaceManager.addRecipe(energy, clusterCinnabar, ItemHelper.cloneStack(quicksilver, 2));
        FurnaceManager.addRecipe(energy, clusterQuartz, ItemHelper.getOre("gemQuartz", 2));
        energy = 2000;
        FurnaceManager.addRecipe(energy, ItemMaterial.crystalCinnabar, quicksilver);
        energy = 3000;
        PulverizerManager.addRecipe(energy, clusterIron, ItemHelper.getOre("dustIron", 3), ItemHelper.getOre("dustNickel"), 20);
        PulverizerManager.addRecipe(energy, clusterGold, ItemHelper.getOre("dustGold", 3), ItemMaterial.crystalCinnabar, 20);
        PulverizerManager.addRecipe(energy, clusterCopper, ItemHelper.getOre("dustCopper", 3), ItemHelper.getOre("dustGold"), 20);
        PulverizerManager.addRecipe(energy, clusterTin, ItemHelper.getOre("dustTin", 3), ItemHelper.getOre("dustIron"), 20);
        PulverizerManager.addRecipe(energy, clusterSilver, ItemHelper.getOre("dustSilver", 3), ItemHelper.getOre("dustLead"), 20);
        PulverizerManager.addRecipe(energy, clusterLead, ItemHelper.getOre("dustLead", 3), ItemHelper.getOre("dustSilver"), 20);
        PulverizerManager.addRecipe(energy, clusterCinnabar, ItemHelper.cloneStack(quicksilver, 3), ItemMaterial.crystalCinnabar, 25);
        PulverizerManager.addRecipe(energy, clusterQuartz, ItemHelper.getOre("gemQuartz", 4));
        InsolatorManager.addDefaultTreeRecipe(saplingGreatwood, ItemHelper.cloneStack(logGreatwood, 6), saplingGreatwood);
        InsolatorManager.addDefaultTreeRecipe(saplingSilverwood, ItemHelper.cloneStack(logSilverwood, 6), saplingSilverwood);
        InsolatorManager.addDefaultRecipe(vishroom, ItemHelper.cloneStack(vishroom, 2), ItemStack.field_190927_a, 0);
        InsolatorManager.addRecipe(120000, 4000, cinderpearl, ItemFertilizer.fertilizerFlux, new ItemStack(Items.field_151065_br), cinderpearl, 100);
        InsolatorManager.addRecipe(120000, 4000, shimmerleaf, ItemFertilizer.fertilizerFlux, quicksilver, shimmerleaf, 100);
    }
}
