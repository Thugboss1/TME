// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.modules;

import binnie.extratrees.liquid.Cocktail;
import binnie.extratrees.alcohol.ICocktailIngredientProvider;
import binnie.extratrees.api.recipes.IDistilleryManager;
import binnie.core.liquid.FluidType;
import java.util.Iterator;
import java.util.List;
import binnie.extratrees.api.recipes.IFruitPressManager;
import binnie.extratrees.api.recipes.IBreweryManager;
import binnie.core.liquid.IFluidDefinition;
import binnie.extratrees.items.ExtraTreeItems;
import binnie.core.Binnie;
import java.util.Objects;
import forestry.api.recipes.ISqueezerRecipe;
import binnie.extratrees.items.Food;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraftforge.oredict.OreDictionary;
import forestry.core.fluids.Fluids;
import forestry.api.recipes.RecipeManagers;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.alcohol.GlasswareType;
import binnie.core.Mods;
import forestry.api.core.ForestryAPI;
import binnie.extratrees.api.recipes.ExtraTreesRecipeManager;
import binnie.core.liquid.IDrinkLiquid;
import binnie.core.liquid.DrinkManager;
import binnie.extratrees.alcohol.drink.DrinkLiquid;
import binnie.extratrees.liquid.Liqueur;
import binnie.extratrees.liquid.Spirit;
import binnie.extratrees.liquid.Alcohol;
import binnie.extratrees.liquid.Juice;
import net.minecraft.item.Item;
import binnie.extratrees.ExtraTrees;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import binnie.extratrees.items.ItemDrink;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "extratrees.alcohol", containerID = "extratrees", name = "Alcohol", unlocalizedDescription = "extratrees.module.alcohol")
public class ModuleAlcohol extends BlankModule
{
    @Nullable
    public static ItemDrink drink;
    @Nullable
    public static Block blockDrink;
    
    public ModuleAlcohol() {
        super("extratrees", "extratrees.core");
    }
    
    public void registerItemsAndBlocks() {
        ModuleAlcohol.drink = new ItemDrink();
        ExtraTrees.proxy.registerItem((Item)ModuleAlcohol.drink);
    }
    
    public void preInit() {
        this.registerLiquids(Juice.values());
        this.registerLiquids(Alcohol.values());
        this.registerLiquids(Spirit.values());
        this.registerLiquids(Liqueur.values());
        DrinkManager.registerDrinkLiquid(new DrinkLiquid("Water", 13421823, 0.1f, 0.0f, "water"));
    }
    
    public void doInit() {
        final IBreweryManager breweryManager = ExtraTreesRecipeManager.breweryManager;
        final IFruitPressManager fruitPressManager = ExtraTreesRecipeManager.fruitPressManager;
        if (ForestryAPI.moduleManager.isModuleEnabled("forestry", "apiculture")) {
            final ItemStack wax = Mods.Forestry.stack("beeswax");
            final ItemStack waxCast = Mods.Forestry.stackWildcard("wax_cast");
            for (final GlasswareType glasswareType : GlasswareType.values()) {
                final ItemStack result = ModuleAlcohol.drink.getStack(glasswareType, null, 8);
                final Object[] recipe = glasswareType.getRecipePattern(wax.func_77973_b());
                RecipeManagers.fabricatorManager.addRecipe(waxCast, Fluids.GLASS.getFluid(glasswareType.getRecipeGlassCost()), result, recipe);
            }
        }
        if (fruitPressManager != null) {
            for (final Juice juice : Juice.values()) {
                final String oreDict = juice.getSqueezing();
                final List<ItemStack> ores = new ArrayList<ItemStack>((Collection<? extends ItemStack>)OreDictionary.getOres(oreDict));
                for (final Food food : Food.values()) {
                    if (food.getOres().contains(oreDict)) {
                        ores.add(food.get(1));
                    }
                }
                for (final ItemStack stack : ores) {
                    for (final ISqueezerRecipe entry : RecipeManagers.squeezerManager.recipes()) {
                        final ItemStack input = (ItemStack)entry.getResources().get(0);
                        final FluidStack output = entry.getFluidOutput();
                        if (!ItemStack.func_77989_b(stack, input) && !OreDictionary.itemMatches(input, stack, true)) {
                            continue;
                        }
                        int amount = output.amount;
                        if (Objects.equals(output.getFluid().getName(), "seedoil")) {
                            amount *= 2;
                        }
                        fruitPressManager.addRecipe(stack, juice.get(amount));
                    }
                }
            }
        }
        if (breweryManager != null) {
            for (final Alcohol alcohol : Alcohol.values()) {
                final FluidType type = alcohol.getType();
                for (final String fermentLiquid : alcohol.getFermentationLiquid()) {
                    final FluidStack fluid = Binnie.LIQUID.getFluidStack(fermentLiquid);
                    if (fluid != null) {
                        breweryManager.addRecipe(fluid, type.get());
                    }
                }
            }
            breweryManager.addGrainRecipe("seedBarley", Alcohol.Ale.get(), "cropHops");
            breweryManager.addGrainRecipe("seedBarley", Alcohol.Lager.get(), "cropHops", ExtraTreeItems.LAGER_YEAST.get(1));
            breweryManager.addGrainRecipe("seedRoasted", Alcohol.Stout.get(), "cropHops");
            breweryManager.addGrainRecipe("seedCorn", Alcohol.CornBeer.get(), "cropHops");
            breweryManager.addGrainRecipe("seedRye", Alcohol.RyeBeer.get(), "cropHops");
            breweryManager.addGrainRecipe("seedWheat", Alcohol.WheatBeer.get(), "cropHops");
            breweryManager.addGrainRecipe("seedBarley", Alcohol.Barley.get());
            breweryManager.addGrainRecipe("seedCorn", Alcohol.Corn.get());
            breweryManager.addGrainRecipe("seedRye", Alcohol.Rye.get());
            breweryManager.addGrainRecipe("seedWheat", Alcohol.Wheat.get());
        }
        this.addDistillery(Alcohol.Apple, Spirit.AppleBrandy, Spirit.AppleLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Pear, Spirit.PearBrandy, Spirit.PearLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Apricot, Spirit.ApricotBrandy, Spirit.ApricotLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Banana, Spirit.FruitBrandy, Spirit.FruitLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Cherry, Spirit.CherryBrandy, Spirit.CherryLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Elderberry, Spirit.ElderberryBrandy, Spirit.ElderberryLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Peach, Spirit.FruitBrandy, Spirit.FruitLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Plum, Spirit.PlumBrandy, Spirit.FruitLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Carrot, Spirit.FruitBrandy, Spirit.Vodka, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.WhiteWine, Spirit.Brandy, Spirit.Brandy, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.RedWine, Spirit.Brandy, Spirit.Brandy, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.SparklingWine, Spirit.Brandy, Spirit.Brandy, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Agave, Spirit.Tequila, Spirit.Tequila, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Potato, Spirit.FruitBrandy, Spirit.Vodka, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Citrus, Spirit.CitrusBrandy, Spirit.FruitLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Cranberry, Spirit.FruitBrandy, Spirit.FruitLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Pineapple, Spirit.FruitBrandy, Spirit.FruitLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Tomato, Spirit.FruitBrandy, Spirit.FruitLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Fruit, Spirit.FruitBrandy, Spirit.FruitLiquor, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Barley, Spirit.Whiskey, Spirit.Vodka, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Wheat, Spirit.WheatWhiskey, Spirit.Vodka, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Rye, Spirit.RyeWhiskey, Spirit.Vodka, Spirit.NeutralSpirit);
        this.addDistillery(Alcohol.Corn, Spirit.CornWhiskey, Spirit.Vodka, Spirit.NeutralSpirit);
    }
    
    private void addDistillery(final IFluidDefinition source, final IFluidDefinition singleDistilled, final IFluidDefinition doubleDistilled, final IFluidDefinition tripleDistilled) {
        final int inAmount = 1000;
        final int outAmount1 = 800;
        final int outAmount2 = 400;
        final int outAmount3 = 200;
        final IDistilleryManager distilleryManager = ExtraTreesRecipeManager.distilleryManager;
        distilleryManager.addRecipe(source.get(1000), singleDistilled.get(800), 0);
        distilleryManager.addRecipe(source.get(1000), doubleDistilled.get(400), 1);
        distilleryManager.addRecipe(source.get(1000), tripleDistilled.get(200), 2);
        distilleryManager.addRecipe(singleDistilled.get(1000), doubleDistilled.get(400), 0);
        distilleryManager.addRecipe(singleDistilled.get(1000), tripleDistilled.get(200), 1);
        distilleryManager.addRecipe(doubleDistilled.get(1000), tripleDistilled.get(400), 0);
    }
    
    private <L extends IFluidDefinition & ICocktailIngredientProvider> void registerLiquids(final L[] liquids) {
        Binnie.LIQUID.createLiquids(liquids);
        Cocktail.registerIngredients(liquids);
    }
}
