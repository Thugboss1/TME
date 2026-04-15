// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import cofh.thermalexpansion.util.managers.machine.SmelterManager;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import cofh.core.util.helpers.ItemHelper;

public class PluginEnderIO extends PluginTEBase
{
    public static final String MOD_ID = "enderio";
    public static final String MOD_NAME = "Ender IO";
    
    public PluginEnderIO() {
        super("enderio", "Ender IO");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack simpleChassi = ItemHelper.getOre("itemSimpleMachineChassi");
        final ItemStack machineChassi = ItemHelper.getOre("itemMachineChassi");
        final ItemStack soulChassi = ItemHelper.getOre("itemSoulMachineChassi");
        final ItemStack dyeMachine = ItemHelper.getOre("dyeMachine");
        final ItemStack dyeSoulMachine = ItemHelper.getOre("dyeSoulMachine");
        final ItemStack enderpearl = new ItemStack(Items.field_151079_bi);
        final ItemStack silicon = ItemHelper.getOre("itemSilicon");
        final ItemStack soulsand = new ItemStack(Blocks.field_150425_aM);
        final ItemStack dustGold = ItemHelper.getOre("dustGold");
        final ItemStack dustIron = ItemHelper.getOre("dustIron");
        final ItemStack dustObsidian = ItemHelper.getOre("dustObsidian", 4);
        final ItemStack dustRedstone = ItemHelper.getOre("dustRedstone");
        final ItemStack dustSteel = ItemHelper.getOre("dustSteel");
        final ItemStack dustEnergeticAlloy = ItemHelper.getOre("dustEnergeticAlloy");
        final ItemStack ingotGold = ItemHelper.getOre("ingotGold");
        final ItemStack ingotIron = ItemHelper.getOre("ingotIron");
        final ItemStack ingotSteel = ItemHelper.getOre("ingotSteel");
        final ItemStack ingotConductiveIron = ItemHelper.getOre("ingotConductiveIron");
        final ItemStack ingotDarkSteel = ItemHelper.getOre("ingotDarkSteel");
        final ItemStack ingotElectricalSteel = ItemHelper.getOre("ingotElectricalSteel");
        final ItemStack ingotEnergeticAlloy = ItemHelper.getOre("ingotEnergeticAlloy");
        final ItemStack ingotPulsatingIron = ItemHelper.getOre("ingotPulsatingIron");
        final ItemStack ingotSoularium = ItemHelper.getOre("ingotSoularium");
        final ItemStack ingotVibrantAlloy = ItemHelper.getOre("ingotVibrantAlloy");
        SmelterManager.addRecipe(3600, simpleChassi, dyeMachine, machineChassi);
        SmelterManager.addRecipe(3600, simpleChassi, dyeSoulMachine, soulChassi);
        SmelterManager.addRecipe(4400, dustIron, dustRedstone, ingotConductiveIron);
        SmelterManager.addRecipe(4800, ingotIron, dustRedstone, ingotConductiveIron);
        SmelterManager.addRecipe(8400, dustIron, enderpearl, ingotPulsatingIron);
        SmelterManager.addRecipe(9600, ingotIron, enderpearl, ingotPulsatingIron);
        SmelterManager.addRecipe(8400, dustGold, soulsand, ingotSoularium);
        SmelterManager.addRecipe(9600, ingotGold, soulsand, ingotSoularium);
        SmelterManager.addRecipe(8400, dustEnergeticAlloy, enderpearl, ingotVibrantAlloy);
        SmelterManager.addRecipe(9600, ingotEnergeticAlloy, enderpearl, ingotVibrantAlloy);
        SmelterManager.addRecipe(8400, dustSteel, silicon, ingotElectricalSteel);
        SmelterManager.addRecipe(9600, ingotSteel, silicon, ingotElectricalSteel);
        SmelterManager.addRecipe(16800, dustSteel, dustObsidian, ingotDarkSteel);
        SmelterManager.addRecipe(19200, ingotSteel, dustObsidian, ingotDarkSteel);
    }
}
