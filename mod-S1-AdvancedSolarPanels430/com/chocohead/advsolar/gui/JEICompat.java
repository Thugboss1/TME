// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.gui;

import java.util.Iterator;
import java.util.ArrayList;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import net.minecraft.client.Minecraft;
import ic2.api.recipe.IRecipeInput;
import ic2.core.init.Localization;
import com.chocohead.advsolar.AdvancedSolarPanels;
import ic2.core.recipe.RecipeInputOreDict;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import ic2.api.recipe.MachineRecipe;
import ic2.jeiIntegration.recipe.machine.IORecipeWrapper;
import mezz.jei.api.IGuiHelper;
import ic2.core.block.ITeBlock;
import ic2.jeiIntegration.recipe.machine.DynamicCategory;
import java.util.Collection;
import mezz.jei.api.recipe.IRecipeCategory;
import ic2.jeiIntegration.recipe.machine.IRecipeWrapperGenerator;
import com.chocohead.advsolar.IMolecularTransformerRecipeManager;
import ic2.jeiIntegration.recipe.machine.IORecipeCategory;
import com.chocohead.advsolar.tiles.TEs;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public final class JEICompat implements IModPlugin
{
    public void register(final IModRegistry registry) {
        registry.addRecipeClickArea((Class)TransparentDynamicGUI.class, 23, 48, 10, 15, new String[] { TEs.molecular_transformer.getName() });
        this.addMachineRecipes(registry, (ic2.jeiIntegration.recipe.machine.IORecipeCategory<IMolecularTransformerRecipeManager>)new MolecularTransformerCategory(registry.getJeiHelpers().getGuiHelper()), MolecularTransformerRecipeWrapper.RECIPE_WRAPPER);
    }
    
    private <T> void addMachineRecipes(final IModRegistry registry, final IORecipeCategory<T> category, final IRecipeWrapperGenerator<T> wrappergen) {
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)category });
        registry.addRecipes((Collection)wrappergen.getRecipeList((IORecipeCategory)category), category.getUid());
        registry.addRecipeCatalyst((Object)category.getBlockStack(), new String[] { category.getUid() });
    }
    
    public static class CustomHeightDynamicCategory<T> extends DynamicCategory<T>
    {
        protected final int height;
        
        public CustomHeightDynamicCategory(final ITeBlock block, final T recipeManager, final IGuiHelper guiHelper, final int height) {
            super(block, (Object)recipeManager, guiHelper);
            this.height = height;
        }
        
        public int getHeight() {
            return this.height;
        }
    }
    
    protected static class MolecularTransformerCategory extends CustomHeightDynamicCategory<IMolecularTransformerRecipeManager>
    {
        public MolecularTransformerCategory(final IGuiHelper guiHelper) {
            super((ITeBlock)TEs.molecular_transformer, IMolecularTransformerRecipeManager.RECIPES, guiHelper, 63);
        }
        
        protected int getProcessSpeed(final String name) {
            if ("progress".equals(name)) {
                return 50;
            }
            return super.getProcessSpeed(name);
        }
    }
    
    protected static class MolecularTransformerRecipeWrapper extends IORecipeWrapper
    {
        public static final IRecipeWrapperGenerator<IMolecularTransformerRecipeManager> RECIPE_WRAPPER;
        protected final String input;
        protected final String output;
        protected final String totalEU;
        
        MolecularTransformerRecipeWrapper(final MachineRecipe<IMolecularTransformerRecipeManager.Input, ItemStack> container, final IORecipeCategory<?> category) {
            super(((IMolecularTransformerRecipeManager.Input)container.getInput()).input, (Collection)Collections.singletonList(container.getOutput()), (IORecipeCategory)category);
            final IRecipeInput input = ((IMolecularTransformerRecipeManager.Input)container.getInput()).input;
            String inputText;
            if (!input.getInputs().isEmpty()) {
                inputText = input.getInputs().get(0).func_82833_r();
            }
            else if (input instanceof RecipeInputOreDict) {
                inputText = ((RecipeInputOreDict)input).input;
            }
            else {
                AdvancedSolarPanels.log.warn("Unexpected empty recipe input: " + input + " (" + input.getClass() + ')');
                inputText = "Empty " + input.getClass().getSimpleName();
            }
            this.input = Localization.translate("advanced_solar_panels.gui.input") + ' ' + inputText;
            this.output = Localization.translate("advanced_solar_panels.gui.output") + ' ' + ((ItemStack)container.getOutput()).func_82833_r();
            this.totalEU = String.format("%s %,d %s", Localization.translate("advanced_solar_panels.gui.energyPerOperation"), ((IMolecularTransformerRecipeManager.Input)container.getInput()).totalEU, Localization.translate("ic2.generic.text.EU"));
        }
        
        public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
            final int space = 5;
            int x = 5;
            minecraft.field_71466_p.func_78279_b(this.input, 42, x, recipeWidth - 42, 16777215);
            x += minecraft.field_71466_p.func_78267_b(this.input, recipeWidth - 42) + 5;
            minecraft.field_71466_p.func_78279_b(this.output, 42, x, recipeWidth - 42, 16777215);
            x += minecraft.field_71466_p.func_78267_b(this.output, recipeWidth - 42) + 5;
            minecraft.field_71466_p.func_78276_b(this.totalEU, 42, x, 16777215);
        }
        
        static {
            RECIPE_WRAPPER = (IRecipeWrapperGenerator)new IRecipeWrapperGenerator<IMolecularTransformerRecipeManager>() {
                public List<IRecipeWrapper> getRecipeList(final IORecipeCategory<IMolecularTransformerRecipeManager> category) {
                    final List<IRecipeWrapper> recipes = new ArrayList<IRecipeWrapper>();
                    for (final MachineRecipe<IMolecularTransformerRecipeManager.Input, ItemStack> container : IMolecularTransformerRecipeManager.RECIPES.getRecipes()) {
                        recipes.add((IRecipeWrapper)new MolecularTransformerRecipeWrapper(container, category));
                    }
                    return recipes;
                }
            };
        }
    }
}
