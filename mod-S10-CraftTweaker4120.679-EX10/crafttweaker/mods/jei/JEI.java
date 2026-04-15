// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei;

import java.util.HashSet;
import java.util.LinkedList;
import crafttweaker.mods.jei.actions.AddItemAction;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import crafttweaker.mods.jei.actions.DescribeAction;
import java.util.Collections;
import crafttweaker.api.oredict.IOreDictEntry;
import java.util.Iterator;
import crafttweaker.mc1120.recipes.MCRecipeManager;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.mods.jei.actions.HideFluidAction;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.mods.jei.actions.HideAction;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.mods.jei.actions.HideCategoryAction;
import crafttweaker.CraftTweakerAPI;
import net.minecraftforge.fluids.FluidStack;
import java.util.Set;
import net.minecraft.item.ItemStack;
import crafttweaker.IAction;
import java.util.List;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.jei.JEI")
@ZenRegister
@ModOnly("jei")
public class JEI
{
    public static List<IAction> LATE_ACTIONS_PRE;
    public static List<IAction> LATE_ACTIONS_POST;
    public static List<ItemStack> HIDDEN_ITEMS;
    public static Set<String> HIDDEN_CATEGORIES;
    public static List<FluidStack> HIDDEN_LIQUIDS;
    public static List<IAction> DESCRIPTIONS;
    
    @ZenMethod
    public static void hideCategory(final String name) {
        if (name == null || name.isEmpty()) {
            CraftTweakerAPI.logError("Unable to hide null or empty name! " + name);
            return;
        }
        JEI.LATE_ACTIONS_PRE.add(new HideCategoryAction(name));
    }
    
    @ZenMethod
    public static void hide(final IItemStack stack) {
        if (stack == null) {
            CraftTweakerAPI.logError("Unable to hide null itemstack! " + stack);
            return;
        }
        JEI.LATE_ACTIONS_PRE.add(new HideAction(stack));
    }
    
    @ZenMethod
    public static void hide(final ILiquidStack stack) {
        if (stack == null) {
            CraftTweakerAPI.logError("Unable to hide null fluidstack! " + stack);
            return;
        }
        JEI.LATE_ACTIONS_PRE.add(new HideFluidAction(stack));
    }
    
    @ZenMethod
    public static void removeAndHide(final IIngredient output, @Optional final boolean nbtMatch) {
        MCRecipeManager.actionRemoveRecipesNoIngredients.addOutput(output, nbtMatch);
        for (final IItemStack stack : output.getItems()) {
            if (stack == null) {
                CraftTweakerAPI.logError("Unable to hide null itemstack! " + stack + ", from:" + output);
            }
            else {
                JEI.LATE_ACTIONS_PRE.add(new HideAction(stack));
            }
        }
    }
    
    @Deprecated
    public static void addDescription(final IItemStack stack, final String... description) {
        addDescription((IIngredient)stack, description);
    }
    
    @Deprecated
    public static void addDescription(final IItemStack[] stack, final String... description) {
        addDescription((IIngredient[])stack, description);
    }
    
    @Deprecated
    public static void addDescription(final IOreDictEntry dict, final String... description) {
        addDescription((IIngredient)dict, description);
    }
    
    @Deprecated
    public static void addDescription(final ILiquidStack stack, final String... description) {
        addDescription((IIngredient)stack, description);
    }
    
    @ZenMethod
    public static void addDescription(final IIngredient ingredient, final String... description) {
        JEI.DESCRIPTIONS.add(new DescribeAction(Collections.singletonList(ingredient), description, ingredient.toCommandString()));
    }
    
    @ZenMethod
    public static void addDescription(final IIngredient[] ingredients, final String... description) {
        JEI.DESCRIPTIONS.add(new DescribeAction(Arrays.asList(ingredients), description, Arrays.stream(ingredients).map((Function<? super IIngredient, ?>)IIngredient::toCommandString).collect((Collector<? super Object, ?, String>)Collectors.joining(", ", "[", "]"))));
    }
    
    @ZenMethod
    public static void addItem(final IItemStack stack) {
        JEI.LATE_ACTIONS_POST.add(new AddItemAction(stack));
    }
    
    static {
        JEI.LATE_ACTIONS_PRE = new LinkedList<IAction>();
        JEI.LATE_ACTIONS_POST = new LinkedList<IAction>();
        JEI.HIDDEN_ITEMS = new LinkedList<ItemStack>();
        JEI.HIDDEN_CATEGORIES = new HashSet<String>();
        JEI.HIDDEN_LIQUIDS = new LinkedList<FluidStack>();
        JEI.DESCRIPTIONS = new LinkedList<IAction>();
    }
}
