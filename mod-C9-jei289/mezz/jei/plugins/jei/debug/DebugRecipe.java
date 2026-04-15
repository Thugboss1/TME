// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.jei.debug;

import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.IIngredientFilter;
import mezz.jei.api.IJeiRuntime;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.entity.EntityPlayerSP;
import mezz.jei.plugins.jei.JEIInternalPlugin;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import java.util.Collections;
import mezz.jei.plugins.jei.ingredients.DebugIngredient;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import java.util.List;
import java.util.Arrays;
import mezz.jei.api.ingredients.VanillaTypes;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.client.config.HoverChecker;
import net.minecraftforge.fml.client.config.GuiButtonExt;
import mezz.jei.api.recipe.IRecipeWrapper;

public class DebugRecipe implements IRecipeWrapper
{
    private final GuiButtonExt button;
    private final HoverChecker buttonHoverChecker;
    private boolean hiddenRecipes;
    
    public DebugRecipe() {
        (this.button = new GuiButtonExt(0, 110, 30, "test")).func_175211_a(40);
        this.buttonHoverChecker = new HoverChecker((GuiButton)this.button, 0);
    }
    
    @Override
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.button.func_191745_a(minecraft, mouseX, mouseY, minecraft.func_184121_ak());
    }
    
    @Override
    public void getIngredients(final IIngredients ingredients) {
        final FluidStack water = new FluidStack(FluidRegistry.WATER, 1000 + (int)(Math.random() * 1000.0));
        final FluidStack lava = new FluidStack(FluidRegistry.LAVA, 1000 + (int)(Math.random() * 1000.0));
        ingredients.setInputs(VanillaTypes.FLUID, (List<FluidStack>)Arrays.asList(water, lava));
        ingredients.setInput(VanillaTypes.ITEM, new ItemStack(Items.field_151055_y));
        ingredients.setInputLists(DebugIngredient.TYPE, (List<List<DebugIngredient>>)Collections.singletonList((List<T>)Arrays.asList(new DebugIngredient(0), new DebugIngredient(1))));
        ingredients.setOutputs(DebugIngredient.TYPE, (List<DebugIngredient>)Arrays.asList(new DebugIngredient(2), new DebugIngredient(3)));
    }
    
    public List<FluidStack> getFluidInputs() {
        return Arrays.asList(new FluidStack(FluidRegistry.WATER, 1000 + (int)(Math.random() * 1000.0)), new FluidStack(FluidRegistry.LAVA, 1000 + (int)(Math.random() * 1000.0)));
    }
    
    @Override
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        final List<String> tooltipStrings = new ArrayList<String>();
        if (this.buttonHoverChecker.checkHover(mouseX, mouseY)) {
            tooltipStrings.add("button tooltip!");
        }
        else {
            tooltipStrings.add(TextFormatting.BOLD + "tooltip debug");
        }
        tooltipStrings.add(mouseX + ", " + mouseY);
        return tooltipStrings;
    }
    
    @Override
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        if (mouseButton == 0 && this.button.func_146116_c(minecraft, mouseX, mouseY)) {
            final EntityPlayerSP player = minecraft.field_71439_g;
            if (player != null) {
                final GuiScreen screen = (GuiScreen)new GuiInventory((EntityPlayer)player);
                minecraft.func_147108_a(screen);
            }
            final IJeiRuntime runtime = JEIInternalPlugin.jeiRuntime;
            if (runtime != null) {
                final IIngredientFilter ingredientFilter = runtime.getIngredientFilter();
                final String filterText = ingredientFilter.getFilterText();
                ingredientFilter.setFilterText(filterText + " test");
                final IRecipeRegistry recipeRegistry = runtime.getRecipeRegistry();
                if (!this.hiddenRecipes) {
                    recipeRegistry.hideRecipeCategory("minecraft.crafting");
                    this.hiddenRecipes = true;
                }
                else {
                    recipeRegistry.unhideRecipeCategory("minecraft.crafting");
                    this.hiddenRecipes = false;
                }
            }
            return true;
        }
        return false;
    }
}
