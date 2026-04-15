// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei.actions;

import mezz.jei.api.ingredients.VanillaTypes;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.mods.jei.JEIAddonPlugin;
import java.util.Collection;
import java.util.ArrayList;
import crafttweaker.api.item.IIngredient;
import java.util.Collections;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import java.util.List;
import crafttweaker.IAction;

public class DescribeAction implements IAction
{
    private final List<IItemStack> itemStacks;
    private final List<ILiquidStack> fluidStacks;
    private final String[] description;
    private final String name;
    
    @Deprecated
    public DescribeAction(final IItemStack stack, final String[] description) {
        this(Collections.singletonList(stack), description, stack.toString());
    }
    
    public DescribeAction(final List<? extends IIngredient> ingredients, final String[] description, final String name) {
        this.itemStacks = new ArrayList<IItemStack>();
        this.fluidStacks = new ArrayList<ILiquidStack>();
        ingredients.forEach(it -> {
            final List<ILiquidStack> liquids = it.getLiquids();
            if (liquids.isEmpty()) {
                this.itemStacks.addAll(it.getItems());
            }
            else {
                this.fluidStacks.addAll(liquids);
            }
            return;
        });
        this.description = description;
        this.name = name;
    }
    
    @Override
    public void apply() {
        if (!this.itemStacks.isEmpty()) {
            JEIAddonPlugin.modRegistry.addIngredientInfo((List)this.itemStacks.stream().map((Function<? super Object, ?>)CraftTweakerMC::getItemStack).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), VanillaTypes.ITEM, this.description);
        }
        if (!this.fluidStacks.isEmpty()) {
            JEIAddonPlugin.modRegistry.addIngredientInfo((List)this.fluidStacks.stream().map((Function<? super Object, ?>)CraftTweakerMC::getLiquidStack).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), VanillaTypes.FLUID, this.description);
        }
    }
    
    @Override
    public String describe() {
        return "Adding description in JEI for: " + this.name;
    }
}
