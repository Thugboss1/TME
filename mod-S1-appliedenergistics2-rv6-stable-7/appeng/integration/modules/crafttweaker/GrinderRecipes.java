// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.crafttweaker;

import appeng.api.features.IGrinderRecipe;
import stanhebben.zenscript.annotations.ZenMethod;
import appeng.api.features.IGrinderRecipeBuilder;
import java.util.Iterator;
import crafttweaker.IAction;
import appeng.api.AEApi;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.appliedenergistics2.Grinder")
public class GrinderRecipes
{
    private GrinderRecipes() {
    }
    
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final int turns, @Optional final IItemStack secondary1Output, @Optional final Float secondary1Chance, @Optional final IItemStack secondary2Output, @Optional final Float secondary2Chance) {
        final Collection<ItemStack> inStacks = CTModule.toStacks(input).orElse((Collection<ItemStack>)Collections.emptySet());
        for (final ItemStack inStack : inStacks) {
            final IGrinderRecipeBuilder builder = AEApi.instance().registries().grinder().builder();
            builder.withInput(inStack).withOutput(CTModule.toStack(output)).withTurns(turns);
            final ItemStack s1 = CTModule.toStack(secondary1Output);
            if (!s1.func_190926_b()) {
                builder.withFirstOptional(s1, (secondary1Chance == null) ? 1.0f : secondary1Chance);
            }
            final ItemStack s2 = CTModule.toStack(secondary2Output);
            if (!s2.func_190926_b()) {
                builder.withFirstOptional(s2, (secondary2Chance == null) ? 1.0f : secondary2Chance);
            }
            CTModule.MODIFICATIONS.add((IAction)new Add(builder.build()));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient input) {
        for (final ItemStack inStack : CTModule.toStacks(input).orElse(Collections.emptySet())) {
            CTModule.MODIFICATIONS.add((IAction)new Remove(inStack));
        }
    }
    
    private static class Add implements IAction
    {
        private final IGrinderRecipe entry;
        
        private Add(final IGrinderRecipe entry) {
            this.entry = entry;
        }
        
        public void apply() {
            AEApi.instance().registries().grinder().addRecipe(this.entry);
        }
        
        public String describe() {
            return "Adding Grinder Entry for " + this.entry.getInput().func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack stack;
        
        private Remove(final ItemStack stack) {
            this.stack = stack;
        }
        
        public void apply() {
            final IGrinderRecipe recipe = AEApi.instance().registries().grinder().getRecipeForInput(this.stack);
            if (recipe != null) {
                AEApi.instance().registries().grinder().removeRecipe(recipe);
            }
        }
        
        public String describe() {
            return "Removing Grinder Entry for " + this.stack.func_82833_r();
        }
    }
}
