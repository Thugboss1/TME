// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei;

import binnie.extratrees.blocks.decor.FenceType;
import binnie.extratrees.blocks.decor.FenceDescription;
import binnie.extratrees.wood.WoodManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;
import binnie.extratrees.integration.jei.multifence.MultiFenceRecipeRegistryPlugin;
import binnie.extratrees.integration.jei.distillery.DistilleryRecipeMaker;
import binnie.extratrees.integration.jei.brewery.BreweryRecipeMaker;
import binnie.extratrees.integration.jei.fruitpress.FruitPressRecipeMaker;
import java.util.Collection;
import binnie.extratrees.integration.jei.lumbermill.LumbermillRecipeMaker;
import binnie.extratrees.machines.ExtraTreeMachine;
import mezz.jei.api.IModRegistry;
import binnie.extratrees.integration.jei.distillery.DistilleryRecipeCategory;
import binnie.extratrees.integration.jei.brewery.BreweryRecipeCategory;
import binnie.extratrees.integration.jei.fruitpress.FruitPressRecipeCategory;
import binnie.extratrees.integration.jei.lumbermill.LumbermillRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import binnie.extratrees.modules.ModuleAlcohol;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import binnie.extratrees.modules.ModuleWood;
import forestry.api.core.ForestryAPI;
import mezz.jei.api.ISubtypeRegistry;
import binnie.core.integration.jei.Drawables;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class ExtraTreesJeiPlugin implements IModPlugin
{
    public static IJeiHelpers jeiHelpers;
    public static IGuiHelper guiHelper;
    public static Drawables drawables;
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        if (ForestryAPI.moduleManager.isModuleEnabled("extratrees", "extratrees.wood")) {
            subtypeRegistry.registerSubtypeInterpreter(Item.func_150898_a((Block)ModuleWood.blockMultiFence), itemStack -> {
                final FenceDescription desc = WoodManager.getFenceDescription(itemStack);
                if (desc != null) {
                    final FenceType type = WoodManager.getFenceType(itemStack);
                    return type + ":" + desc.getPlankType().getDesignMaterialName().toLowerCase() + ':' + desc.getSecondaryPlankType().getDesignMaterialName().toLowerCase();
                }
                return Integer.toString(itemStack.func_77952_i());
            });
        }
        if (ForestryAPI.moduleManager.isModuleEnabled("extratrees", "extratrees.alcohol")) {
            subtypeRegistry.registerSubtypeInterpreter((Item)ModuleAlcohol.drink, itemStack -> {
                final String glassware = ModuleAlcohol.drink.getGlassware(itemStack).getName();
                final FluidStack fluidStack = FluidUtil.getFluidContained(itemStack);
                if (fluidStack == null) {
                    return glassware;
                }
                return glassware + ':' + fluidStack.getFluid().getName();
            });
        }
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        ExtraTreesJeiPlugin.jeiHelpers = registry.getJeiHelpers();
        ExtraTreesJeiPlugin.guiHelper = ExtraTreesJeiPlugin.jeiHelpers.getGuiHelper();
        ExtraTreesJeiPlugin.drawables = Drawables.getDrawables(ExtraTreesJeiPlugin.guiHelper);
        if (ForestryAPI.moduleManager.isModuleEnabled("extratrees", "extratrees.machines")) {
            registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new LumbermillRecipeCategory(), (IRecipeCategory)new FruitPressRecipeCategory(), (IRecipeCategory)new BreweryRecipeCategory(), (IRecipeCategory)new DistilleryRecipeCategory() });
        }
    }
    
    public void register(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        if (ForestryAPI.moduleManager.isModuleEnabled("extratrees", "extratrees.machines")) {
            registry.addRecipeCatalyst((Object)ExtraTreeMachine.Lumbermill.get(1), new String[] { "binnie.extratrees.lumbermill" });
            registry.addRecipeCatalyst((Object)ExtraTreeMachine.Press.get(1), new String[] { "binnie.extratrees.fruitpress" });
            registry.addRecipeCatalyst((Object)ExtraTreeMachine.BREWERY.get(1), new String[] { "binnie.extratrees.brewing" });
            registry.addRecipeCatalyst((Object)ExtraTreeMachine.Distillery.get(1), new String[] { "binnie.extratrees.distilling" });
            registry.addRecipes((Collection)LumbermillRecipeMaker.create(jeiHelpers), "binnie.extratrees.lumbermill");
            registry.addRecipes((Collection)FruitPressRecipeMaker.create(), "binnie.extratrees.fruitpress");
            registry.addRecipes((Collection)BreweryRecipeMaker.create(), "binnie.extratrees.brewing");
            registry.addRecipes((Collection)DistilleryRecipeMaker.create(), "binnie.extratrees.distilling");
        }
        if (ForestryAPI.moduleManager.isModuleEnabled("extratrees", "extratrees.wood")) {
            registry.addRecipeRegistryPlugin((IRecipeRegistryPlugin)new MultiFenceRecipeRegistryPlugin());
        }
    }
}
