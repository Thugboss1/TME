// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import forestry.api.genetics.IFlowerRegistry;
import net.minecraft.block.Block;
import forestry.api.apiculture.FlowerManager;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.RecipeManagers;
import forestry.core.fluids.Fluids;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import forestry.core.ModuleCore;
import forestry.farming.FarmRegistry;
import forestry.api.core.ForestryAPI;
import forestry.modules.ModuleHelper;
import forestry.api.modules.ForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "biomes.o.plenty", name = "BiomesOPlenty", author = "Nirek", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.biomesoplenty.description")
public class PluginBiomesOPlenty extends CompatPlugin
{
    public PluginBiomesOPlenty() {
        super("BiomesOPlenty", "biomesoplenty");
    }
    
    @Override
    public void doInit() {
        if (ModuleHelper.isEnabled("apiculture")) {
            this.addFlowers();
        }
        if (ModuleHelper.isEnabled("farming")) {
            this.addFarmCrops();
        }
    }
    
    @Override
    public void registerRecipes() {
        final int amount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
        if (ModuleHelper.isEnabled("factory")) {
            this.addSqueezerRecipes();
        }
    }
    
    private void addFarmCrops() {
        final FarmRegistry registry = FarmRegistry.getInstance();
    }
    
    private void addSqueezerRecipes() {
        final ItemStack mulch = new ItemStack((Item)ModuleCore.getItems().mulch);
        final FluidStack juice = Fluids.JUICE.getFluid(200);
        if (juice == null) {
            return;
        }
        final String[] array;
        final String[] fruits = array = new String[] { "persommon", "berries", "peach", "pear" };
        for (final String fruit : array) {
            final ItemStack fruitStack = this.getItemStack(fruit);
            if (fruitStack != null) {
                RecipeManagers.squeezerManager.addRecipe(10, fruitStack, juice, mulch, 20);
            }
        }
    }
    
    private void addFlowers() {
        final Block flower_0 = this.getBlock("flower_0");
        final IFlowerRegistry registry = FlowerManager.flowerRegistry;
        if (flower_0 != null) {
            registry.registerPlantableFlower(flower_0.func_176203_a(0), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(1), 1.0, "flowersVanilla", "flowersSnow", "flowersMushrooms");
            registry.registerPlantableFlower(flower_0.func_176203_a(2), 1.0, "flowersNether");
            registry.registerPlantableFlower(flower_0.func_176203_a(3), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(4), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(5), 1.0, "flowersVanilla", "flowersSnow", "flowersJungle");
            registry.registerPlantableFlower(flower_0.func_176203_a(6), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(7), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(8), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(9), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(10), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(11), 1.0, "flowersCacti");
            registry.registerPlantableFlower(flower_0.func_176203_a(12), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(13), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(14), 1.0, "flowersVanilla", "flowersSnow");
            registry.registerPlantableFlower(flower_0.func_176203_a(15), 1.0, "flowersNether");
        }
        final Block flower_2 = this.getBlock("flower_1");
        if (flower_2 != null) {
            for (int i = 0; i < 6; ++i) {
                registry.registerPlantableFlower(flower_2.func_176203_a(i), 1.0, "flowersVanilla", "flowersSnow");
            }
        }
        final Block mushroom = this.getBlock("mushroom");
        if (mushroom != null) {
            for (int j = 0; j < 6; ++j) {
                registry.registerPlantableFlower(mushroom.func_176203_a(j), 1.0, "flowersMushrooms");
            }
            registry.registerPlantableFlower(mushroom.func_176203_a(3), 1.0, "flowersNether");
        }
        final Block plant_1 = this.getBlock("plant_1");
        if (plant_1 != null) {
            registry.registerPlantableFlower(plant_1.func_176203_a(6), 1.0, "flowersCacti");
        }
    }
    
    @Override
    public void registerBackpackItems() {
        this.addBlocksToBackpack("forestry.digger", "grass", "dirt", "sandstone", "dried_sand", "mud", "ash_block");
    }
}
