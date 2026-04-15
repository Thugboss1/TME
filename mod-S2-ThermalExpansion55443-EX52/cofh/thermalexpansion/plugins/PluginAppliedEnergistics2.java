// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import cofh.thermalexpansion.util.managers.machine.ChargerManager;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;

public class PluginAppliedEnergistics2 extends PluginTEBase
{
    public static final String MOD_ID = "appliedenergistics2";
    public static final String MOD_NAME = "Applied Energistics 2";
    
    public PluginAppliedEnergistics2() {
        super("appliedenergistics2", "Applied Energistics 2");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack oreCertusQuartz = this.getItemStack("quartz_ore", 1);
        final ItemStack oreCertusQuartzCharged = this.getItemStack("charged_quartz_ore", 1);
        final ItemStack crystalCertusQuartz = this.getItemStack("material", 1, 0);
        final ItemStack crystalCertusQuartzCharged = this.getItemStack("material", 1, 1);
        final ItemStack crystalNetherQuartz = new ItemStack(Items.field_151128_bU);
        final ItemStack dustCertusQuartz = ItemHelper.getOre("dustCertusQuartz");
        final ItemStack dustNetherQuartz = ItemHelper.getOre("dustNetherQuartz");
        int energy = 4000;
        PulverizerManager.addRecipe(energy, new ItemStack(Items.field_151015_O), this.getItemStack("material", 1, 4));
        PulverizerManager.addRecipe(energy, this.getItemStack("sky_stone_block"), this.getItemStack("material", 1, 45));
        PulverizerManager.addRecipe(energy, oreCertusQuartz, ItemHelper.cloneStack(crystalCertusQuartz, 2), dustCertusQuartz, 10);
        PulverizerManager.addRecipe(energy, oreCertusQuartzCharged, ItemHelper.cloneStack(crystalCertusQuartzCharged, 2), dustCertusQuartz, 10);
        PulverizerManager.addRecipe(energy, crystalCertusQuartz, dustCertusQuartz);
        energy = 2000;
        PulverizerManager.addRecipe(energy, new ItemStack(Items.field_151079_bi), ItemHelper.getOre("dustEnderPearl"));
        PulverizerManager.addRecipe(energy, ItemHelper.getOre("crystalFluix"), ItemHelper.getOre("dustFluix"));
        PulverizerManager.addRecipe(energy, crystalNetherQuartz, dustNetherQuartz);
        energy = 6000;
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("certus_quartz_axe"), crystalCertusQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("certus_quartz_hoe"), crystalCertusQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("certus_quartz_spade"), crystalCertusQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("certus_quartz_pickaxe"), crystalCertusQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("certus_quartz_sword"), crystalCertusQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("certus_quartz_wrench"), crystalCertusQuartz, 2);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("certus_quartz_cutting_knife"), crystalCertusQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("nether_quartz_axe"), crystalNetherQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("nether_quartz_hoe"), crystalNetherQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("nether_quartz_spade"), crystalNetherQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("nether_quartz_pickaxe"), crystalNetherQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("nether_quartz_sword"), crystalNetherQuartz, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("nether_quartz_wrench"), crystalNetherQuartz, 2);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("nether_quartz_cutting_knife"), crystalNetherQuartz, 1);
        energy = 90000;
        final int water = 3000;
        InsolatorManager.addRecipe(energy, water, this.getItemStack("crystal_seed"), new ItemStack(Items.field_151114_aO), this.getItemStack("material", 1, 10));
        InsolatorManager.addRecipe(energy, water, this.getItemStack("crystal_seed", 1, 600), new ItemStack(Items.field_151114_aO), this.getItemStack("material", 1, 11));
        InsolatorManager.addRecipe(energy, water, this.getItemStack("crystal_seed", 1, 1200), new ItemStack(Items.field_151114_aO), this.getItemStack("material", 1, 12));
        energy = 8000;
        ChargerManager.addRecipe(energy, oreCertusQuartz, oreCertusQuartzCharged);
        ChargerManager.addRecipe(energy, crystalCertusQuartz, crystalCertusQuartzCharged);
    }
}
