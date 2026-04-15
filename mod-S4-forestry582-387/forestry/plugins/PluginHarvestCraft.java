// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import forestry.core.items.ItemRegistryCore;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.fluids.Fluid;
import forestry.api.farming.IFarmRegistry;
import forestry.core.ModuleFluids;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.api.fuels.MoistenerFuel;
import forestry.api.fuels.FuelManager;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.init.Blocks;
import forestry.core.ModuleCore;
import net.minecraft.block.properties.IProperty;
import forestry.farming.logic.farmables.FarmableAgingCrop;
import forestry.api.farming.IFarmable;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.RecipeManagers;
import forestry.core.fluids.Fluids;
import net.minecraft.block.properties.PropertyInteger;
import forestry.api.core.ForestryAPI;
import com.google.common.collect.ImmutableList;
import forestry.modules.ModuleHelper;
import forestry.api.modules.ForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "harvestcraft", name = "HarvestCraft", author = "Nirek", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.harvestcraft.description")
public class PluginHarvestCraft extends CompatPlugin
{
    public PluginHarvestCraft() {
        super("HarvestCraft", "harvestcraft");
    }
    
    @Override
    public void registerRecipes() {
        final boolean farmingModuleEnabled = ModuleHelper.isEnabled("farming");
        final ImmutableList<String> berries = (ImmutableList<String>)ImmutableList.of((Object)"cranberry", (Object)"blackberry", (Object)"blueberry", (Object)"raspberry", (Object)"strawberry");
        final ImmutableList<String> fruits = (ImmutableList<String>)ImmutableList.of((Object)"pineapple", (Object)"cactusfruit", (Object)"cantaloupe", (Object)"grape", (Object)"kiwi", (Object)"chilipepper");
        final ImmutableList<String> treeFruits = (ImmutableList<String>)ImmutableList.of((Object)"banana", (Object)"dragonfruit", (Object)"lemon", (Object)"lime", (Object)"mango", (Object)"orange", (Object)"papaya", (Object)"peach", (Object)"pear", (Object)"plum", (Object)"pomegranate", (Object)"starfruit", (Object[])new String[] { "apricot", "date", "fig", "grapefruit", "persimmon", "avocado", "coconut", "durian" });
        final ImmutableList<String> trees = (ImmutableList<String>)ImmutableList.of((Object)"nutmeg", (Object)"olive", (Object)"peppercorn");
        final ImmutableList<String> treesSpecial = (ImmutableList<String>)ImmutableList.of((Object)"cinnamon", (Object)"maple", (Object)"paperbark", (Object)"vanillabean", (Object)"apple");
        final ImmutableList<String> herbs = (ImmutableList<String>)ImmutableList.of((Object)"garlic");
        final ImmutableList<String> spices = (ImmutableList<String>)ImmutableList.of((Object)"ginger", (Object)"spiceleaf");
        final ImmutableList<String> vegetables = (ImmutableList<String>)ImmutableList.of((Object)"asparagus", (Object)"bean", (Object)"beet", (Object)"broccoli", (Object)"cauliflower", (Object)"celery", (Object)"leek", (Object)"lettuce", (Object)"onion", (Object)"parsnip", (Object)"radish", (Object)"rutabaga", (Object[])new String[] { "scallion", "soybean", "sweetpotato", "turnip", "whitemushroom", "artichoke", "bellpepper", "brusselsprout", "cabbage", "corn", "cucumber", "eggplant", "okra", "peas", "rhubarb", "seaweed", "tomato", "wintersquash", "zucchini", "bambooshoot", "spinach" });
        final ImmutableList<String> grains = (ImmutableList<String>)ImmutableList.of((Object)"barley", (Object)"oats", (Object)"rye");
        final ImmutableList<String> cropNuts = (ImmutableList<String>)ImmutableList.of((Object)"peanut");
        final ImmutableList<String> nuts = (ImmutableList<String>)ImmutableList.of((Object)"walnut", (Object)"almond", (Object)"cashew", (Object)"chestnut", (Object)"pecan", (Object)"pistachio", (Object)"cherry");
        final ImmutableList.Builder<String> genericCropsBuilder = (ImmutableList.Builder<String>)ImmutableList.builder();
        genericCropsBuilder.add((Object[])new String[] { "cotton", "rice", "tealeaf", "coffeebean", "candleberry" });
        genericCropsBuilder.addAll((Iterable)herbs);
        genericCropsBuilder.addAll((Iterable)spices);
        final IFarmRegistry farmRegistry = ForestryAPI.farmRegistry;
        final ImmutableList<String> genericCrops = (ImmutableList<String>)genericCropsBuilder.build();
        final ImmutableList.Builder<String> plants = (ImmutableList.Builder<String>)ImmutableList.builder();
        int juiceAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.apple") / 25;
        final int seedamount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
        final int wheatamount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.compost.wheat");
        final PropertyInteger plantAGE = PropertyInteger.func_177719_a("age", 0, 3);
        final PropertyInteger fruitAGE = PropertyInteger.func_177719_a("age", 0, 2);
        juiceAmount = Math.max(juiceAmount, 1);
        final Fluid juice = Fluids.JUICE.getFluid();
        final Fluid seedOil = Fluids.SEED_OIL.getFluid();
        for (final String berryName : berries) {
            final ItemStack berry = this.getItemStack(berryName + "item");
            final ItemStack berrySeed = this.getItemStack(berryName + "seeditem");
            final Block berryBlock = this.getBlock("pam" + berryName + "crop");
            if (berry != null && juice != null) {
                RecipeManagers.squeezerManager.addRecipe(10, berry, new FluidStack(juice, juiceAmount));
            }
            if (berrySeed != null && seedOil != null) {
                RecipeManagers.squeezerManager.addRecipe(10, berrySeed, new FluidStack(seedOil, seedamount));
            }
            if (farmingModuleEnabled && berrySeed != null && berryBlock != null) {
                farmRegistry.registerFarmables("farmCrops", new FarmableAgingCrop(berrySeed, berryBlock, (IProperty<Integer>)plantAGE, 3, 0));
            }
            plants.add((Object)berryName);
        }
        juiceAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.apple");
        for (final String fruitName : fruits) {
            final ItemStack fruit = this.getItemStack(fruitName + "item");
            final ItemStack fruitSeed = this.getItemStack(fruitName + "seeditem");
            final Block fruitBlock = this.getBlock("pam" + fruitName + "crop");
            if (fruit != null && juice != null) {
                RecipeManagers.squeezerManager.addRecipe(10, fruit, new FluidStack(juice, juiceAmount));
            }
            if (fruitSeed != null && seedOil != null) {
                RecipeManagers.squeezerManager.addRecipe(10, fruitSeed, new FluidStack(seedOil, seedamount));
            }
            if (farmingModuleEnabled && fruitSeed != null && fruitBlock != null) {
                farmRegistry.registerFarmables("farmCrops", new FarmableAgingCrop(fruitSeed, fruitBlock, (IProperty<Integer>)plantAGE, 3, 0));
            }
            plants.add((Object)fruitName);
        }
        juiceAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.apple") / 2;
        juiceAmount = Math.max(juiceAmount, 1);
        for (final String vegetableName : vegetables) {
            final ItemStack vegetable = this.getItemStack(vegetableName + "item");
            final ItemStack vegetableSeed = this.getItemStack(vegetableName + "seeditem");
            final Block vegetableBlock = this.getBlock("pam" + vegetableName + "crop");
            if (vegetable != null && juice != null) {
                RecipeManagers.squeezerManager.addRecipe(10, vegetable, new FluidStack(juice, juiceAmount));
            }
            if (vegetableSeed != null && seedOil != null) {
                RecipeManagers.squeezerManager.addRecipe(10, vegetableSeed, new FluidStack(seedOil, seedamount));
            }
            if (farmingModuleEnabled && vegetableSeed != null && vegetableBlock != null) {
                farmRegistry.registerFarmables("farmCrops", new FarmableAgingCrop(vegetableSeed, vegetableBlock, (IProperty<Integer>)plantAGE, 3, 0));
            }
            plants.add((Object)vegetableName);
        }
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        for (final String grainName : grains) {
            final ItemStack grain = this.getItemStack(grainName + "item");
            final ItemStack grainSeed = this.getItemStack(grainName + "seeditem");
            final Block grainBlock = this.getBlock("pam" + grainName + "crop");
            if (grain != null && wheatamount > 0) {
                RecipeUtil.addRecipe("pam_compost_" + grainName, coreItems.compost.getItemStack(wheatamount), " X ", "X#X", " X ", '#', Blocks.field_150346_d, 'X', grain);
                FuelManager.moistenerResource.put(grain, new MoistenerFuel(grain, coreItems.mouldyWheat.getItemStack(), 0, 300));
            }
            if (grainSeed != null && seedOil != null) {
                RecipeManagers.squeezerManager.addRecipe(10, grainSeed, new FluidStack(seedOil, seedamount));
                RecipeManagers.moistenerManager.addRecipe(grainSeed, new ItemStack((Block)Blocks.field_150391_bh), 5000);
            }
            if (farmingModuleEnabled && grainSeed != null && grainBlock != null) {
                farmRegistry.registerFarmables("farmCrops", new FarmableAgingCrop(grainSeed, grainBlock, (IProperty<Integer>)plantAGE, 3, 0));
            }
            plants.add((Object)grainName);
        }
        for (final String treeFruitName : treeFruits) {
            final ItemStack treeFruit = this.getItemStack(treeFruitName + "item");
            final Block treeFruitBlock = this.getBlock("pam" + treeFruitName);
            if (farmingModuleEnabled && treeFruitBlock != null) {
                farmRegistry.registerFarmables("farmOrchard", new FarmableAgingCrop(ItemStack.field_190927_a, treeFruitBlock, (IProperty<Integer>)fruitAGE, 2, 0));
            }
            if (treeFruit != null && juice != null) {
                RecipeManagers.squeezerManager.addRecipe(10, treeFruit, new FluidStack(juice, juiceAmount));
            }
            plants.add((Object)treeFruitName);
        }
        for (final String treeName : trees) {
            final Block fruitBlock2 = this.getBlock("pam" + treeName);
            if (farmingModuleEnabled && fruitBlock2 != null) {
                farmRegistry.registerFarmables("farmOrchard", new FarmableAgingCrop(ItemStack.field_190927_a, fruitBlock2, (IProperty<Integer>)fruitAGE, 2, 0));
            }
            plants.add((Object)treeName);
        }
        for (final String treeName : treesSpecial) {
            final Block fruitBlock2 = this.getBlock("pam" + treeName);
            if (farmingModuleEnabled && fruitBlock2 != null) {
                farmRegistry.registerFarmables("farmOrchard", new FarmableAgingCrop(ItemStack.field_190927_a, fruitBlock2, (IProperty<Integer>)fruitAGE, 2, 0));
            }
        }
        for (String seedPrefix : genericCrops) {
            final String cropName = seedPrefix;
            if (seedPrefix.equals("tealeaf")) {
                seedPrefix = "tea";
            }
            if (seedPrefix.equals("coffeebean")) {
                seedPrefix = "coffee";
            }
            final ItemStack genericCropSeed = this.getItemStack(seedPrefix + "seeditem");
            final Block genericCropBlock = this.getBlock("pam" + cropName + "crop");
            if (genericCropSeed != null && seedOil != null) {
                RecipeManagers.squeezerManager.addRecipe(10, genericCropSeed, new FluidStack(seedOil, seedamount));
            }
            if (farmingModuleEnabled && genericCropSeed != null && genericCropBlock != null) {
                farmRegistry.registerFarmables("farmCrops", new FarmableAgingCrop(genericCropSeed, genericCropBlock, (IProperty<Integer>)plantAGE, 3, 0));
            }
            plants.add((Object)cropName);
        }
        final ItemStack mustardCropSeed = this.getItemStack("mustardseeditem");
        final Block mustardCropBlock = this.getBlock("pammustardseedscrop");
        final ItemStack mustardFruit = this.getItemStack("mustardseedsitem");
        if (mustardCropSeed != null && seedOil != null) {
            RecipeManagers.squeezerManager.addRecipe(10, mustardCropSeed, new FluidStack(seedOil, seedamount));
        }
        if (farmingModuleEnabled && mustardCropSeed != null && mustardCropBlock != null) {
            farmRegistry.registerFarmables("farmCrops", new FarmableAgingCrop(mustardCropSeed, mustardCropBlock, (IProperty<Integer>)plantAGE, 3, 0));
        }
        if (mustardFruit != null) {
            RecipeUtil.addFermenterRecipes(mustardFruit, ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.wheat"), Fluids.BIOMASS);
        }
        for (final String plantName : plants.build()) {
            final ItemStack plant = this.getItemStack(plantName + "item");
            if (plant != null) {
                RecipeUtil.addFermenterRecipes(plant, ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.wheat"), Fluids.BIOMASS);
            }
        }
        for (final String cropnutName : cropNuts) {
            final ItemStack cropnut = this.getItemStack(cropnutName + "item");
            final ItemStack cropnutSeed = this.getItemStack(cropnutName + "seeditem");
            final Block cropnutBlock = this.getBlock("pam" + cropnutName + "crop");
            if (cropnutSeed != null && seedOil != null) {
                RecipeManagers.squeezerManager.addRecipe(10, cropnutSeed, new FluidStack(seedOil, seedamount));
            }
            if (farmingModuleEnabled && cropnutSeed != null && cropnutBlock != null) {
                farmRegistry.registerFarmables("farmCrops", new FarmableAgingCrop(cropnutSeed, cropnutBlock, (IProperty<Integer>)plantAGE, 3, 0));
            }
            if (cropnut != null && seedOil != null) {
                RecipeManagers.squeezerManager.addRecipe(20, cropnut, new FluidStack(seedOil, 12 * seedamount));
            }
        }
        for (final String nutName : nuts) {
            final ItemStack nut = this.getItemStack(nutName + "item");
            final Block nutBlock = this.getBlock("pam" + nutName);
            if (farmingModuleEnabled && nutBlock != null) {
                farmRegistry.registerFarmables("farmOrchard", new FarmableAgingCrop(ItemStack.field_190927_a, nutBlock, (IProperty<Integer>)fruitAGE, 2, 0));
            }
            if (nut != null && seedOil != null) {
                RecipeManagers.squeezerManager.addRecipe(20, nut, new FluidStack(seedOil, 15 * seedamount));
            }
        }
        if (ModuleHelper.isEnabled("apiculture")) {
            final ItemStack hcHoneyItem = this.getItemStack("honeyitem");
            final FluidStack honey = Fluids.FOR_HONEY.getFluid(100);
            if (hcHoneyItem != null && honey != null) {
                RecipeManagers.squeezerManager.addRecipe(10, hcHoneyItem, honey);
            }
            final ItemStack hcBeeswaxItem = this.getItemStack("beeswaxitem");
            if (hcBeeswaxItem != null) {
                RecipeUtil.addRecipe("pam_wax_capsule", ModuleFluids.getItems().waxCapsuleEmpty.getItemStack(ForestryAPI.activeMode.getIntegerSetting("recipe.output.capsule")), "XXX ", 'X', hcBeeswaxItem);
            }
        }
    }
}
