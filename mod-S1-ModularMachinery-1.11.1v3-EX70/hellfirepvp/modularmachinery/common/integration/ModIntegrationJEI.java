// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration;

import java.util.HashMap;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridFluid;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridFluidGas;
import mezz.jei.api.IJeiRuntime;
import java.util.List;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import hellfirepvp.modularmachinery.common.integration.recipe.DynamicRecipeWrapper;
import java.util.ArrayList;
import hellfirepvp.modularmachinery.common.crafting.RecipeRegistry;
import hellfirepvp.modularmachinery.common.integration.preview.StructurePreviewWrapper;
import hellfirepvp.modularmachinery.common.item.ItemBlueprint;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.lib.BlocksMM;
import mezz.jei.api.IModRegistry;
import java.util.Iterator;
import hellfirepvp.modularmachinery.common.machine.MachineRegistry;
import hellfirepvp.modularmachinery.common.integration.preview.CategoryStructurePreview;
import mezz.jei.api.recipe.IRecipeCategory;
import hellfirepvp.modularmachinery.common.integration.recipe.RecipeLayoutHelper;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import net.minecraftforge.fml.common.Optional;
import hellfirepvp.modularmachinery.ModularMachinery;
import hellfirepvp.modularmachinery.common.base.Mods;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridFluidRenderer;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridStackHelper;
import com.google.common.collect.Lists;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import net.minecraft.item.Item;
import hellfirepvp.modularmachinery.common.lib.ItemsMM;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IStackHelper;
import hellfirepvp.modularmachinery.common.integration.recipe.CategoryDynamicRecipe;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import java.util.Map;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class ModIntegrationJEI implements IModPlugin
{
    public static final String CATEGORY_PREVIEW = "modularmachinery.preview";
    private static Map<DynamicMachine, CategoryDynamicRecipe> recipeCategories;
    public static IStackHelper stackHelper;
    public static IJeiHelpers jeiHelpers;
    public static IIngredientRegistry ingredientRegistry;
    public static IRecipeRegistry recipeRegistry;
    
    public static String getCategoryStringFor(final DynamicMachine machine) {
        return "modularmachinery.recipes." + machine.getRegistryName().func_110623_a();
    }
    
    public static CategoryDynamicRecipe getCategory(final DynamicMachine machine) {
        return ModIntegrationJEI.recipeCategories.get(machine);
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        subtypeRegistry.registerSubtypeInterpreter((Item)ItemsMM.blueprint, s -> {
            final DynamicMachine machine = ItemBlueprint.getAssociatedMachine(s);
            if (machine == null) {
                return "";
            }
            return machine.getRegistryName().toString();
        });
    }
    
    public void registerIngredients(final IModIngredientRegistration registry) {
        try {
            registry.register(() -> HybridFluid.class, (Collection)Lists.newArrayList(), (IIngredientHelper)new HybridStackHelper(), (IIngredientRenderer)new HybridFluidRenderer());
            if (Mods.MEKANISM.isPresent()) {
                this.registerHybridGas(registry);
            }
        }
        catch (final Exception exc) {
            ModularMachinery.log.warn("Error setting up HybridFluid JEI registration! Check the log after this for more details! Report this error!");
            exc.printStackTrace();
            throw exc;
        }
    }
    
    @Optional.Method(modid = "mekanism")
    private void registerHybridGas(final IModIngredientRegistration registry) {
        registry.register(() -> HybridFluidGas.class, (Collection)Lists.newArrayList(), (IIngredientHelper)new HybridStackHelper(), (IIngredientRenderer)new HybridFluidRenderer());
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        ModIntegrationJEI.jeiHelpers = registry.getJeiHelpers();
        RecipeLayoutHelper.init();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new CategoryStructurePreview() });
        for (final DynamicMachine machine : MachineRegistry.getRegistry()) {
            final CategoryDynamicRecipe recipe = new CategoryDynamicRecipe(machine);
            ModIntegrationJEI.recipeCategories.put(machine, recipe);
            registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)recipe });
        }
    }
    
    public void register(final IModRegistry registry) {
        ModIntegrationJEI.jeiHelpers = registry.getJeiHelpers();
        ModIntegrationJEI.ingredientRegistry = registry.getIngredientRegistry();
        RecipeLayoutHelper.init();
        registry.addRecipeCatalyst((Object)new ItemStack((Block)BlocksMM.blockController), new String[] { "modularmachinery.preview" });
        for (final DynamicMachine machine : MachineRegistry.getRegistry()) {
            final ItemStack stack = new ItemStack((Item)ItemsMM.blueprint);
            ItemBlueprint.setAssociatedMachine(stack, machine);
            registry.addRecipeCatalyst((Object)stack, new String[] { getCategoryStringFor(machine) });
        }
        final List<StructurePreviewWrapper> previews = Lists.newArrayList();
        for (final DynamicMachine machine2 : MachineRegistry.getRegistry()) {
            previews.add(new StructurePreviewWrapper(machine2));
        }
        registry.addRecipes((Collection)previews, "modularmachinery.preview");
        for (final DynamicMachine machine2 : MachineRegistry.getRegistry()) {
            final Iterable<MachineRecipe> recipes = RecipeRegistry.getRegistry().getRecipesFor(machine2);
            final List<DynamicRecipeWrapper> recipeWrappers = new ArrayList<DynamicRecipeWrapper>();
            for (final MachineRecipe recipe : recipes) {
                recipeWrappers.add(new DynamicRecipeWrapper(recipe));
            }
            registry.addRecipes((Collection)recipeWrappers, getCategoryStringFor(machine2));
        }
    }
    
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
        ModIntegrationJEI.recipeRegistry = jeiRuntime.getRecipeRegistry();
    }
    
    static {
        ModIntegrationJEI.recipeCategories = new HashMap<DynamicMachine, CategoryDynamicRecipe>();
    }
}
