// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.crafttweaker;

import appeng.api.features.IInscriberRegistry;
import java.util.function.Consumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import appeng.api.features.IInscriberRecipe;
import stanhebben.zenscript.annotations.ZenMethod;
import appeng.api.features.IInscriberRecipeBuilder;
import java.util.Iterator;
import crafttweaker.IAction;
import appeng.api.features.InscriberProcessType;
import appeng.api.AEApi;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.appliedenergistics2.Inscriber")
public class InscriberRecipes
{
    private InscriberRecipes() {
    }
    
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final boolean inscribe, @Optional final IIngredient top, @Optional final IIngredient bottom) {
        final java.util.Optional<Collection<ItemStack>> inStacks = CTModule.toStacks(input);
        if (!inStacks.isPresent()) {
            return;
        }
        final Collection<ItemStack> topList = CTModule.toStacks(top).orElse(Collections.singleton(ItemStack.field_190927_a));
        final Collection<ItemStack> bottomList = CTModule.toStacks(bottom).orElse(Collections.singleton(ItemStack.field_190927_a));
        for (final ItemStack topStack : topList) {
            for (final ItemStack bottomStack : bottomList) {
                final IInscriberRecipeBuilder builder = AEApi.instance().registries().inscriber().builder();
                builder.withProcessType(inscribe ? InscriberProcessType.INSCRIBE : InscriberProcessType.PRESS).withOutput(CTModule.toStack(output)).withInputs(inStacks.get());
                if (!topStack.func_190926_b()) {
                    builder.withTopOptional(topStack);
                }
                if (!bottomStack.func_190926_b()) {
                    builder.withBottomOptional(bottomStack);
                }
                CTModule.MODIFICATIONS.add((IAction)new Add(builder.build()));
            }
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        CTModule.MODIFICATIONS.add((IAction)new Remove((ItemStack)output.getInternal()));
    }
    
    private static class Add implements IAction
    {
        private final IInscriberRecipe entry;
        
        private Add(final IInscriberRecipe entry) {
            this.entry = entry;
        }
        
        public void apply() {
            AEApi.instance().registries().inscriber().addRecipe(this.entry);
        }
        
        public String describe() {
            return "Adding Inscriber Entry for " + this.entry.getOutput().func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack stack;
        
        private Remove(final ItemStack stack) {
            this.stack = stack;
        }
        
        public void apply() {
            final IInscriberRegistry inscriber = AEApi.instance().registries().inscriber();
            inscriber.getRecipes().stream().filter(r -> r.getOutput().func_77969_a(this.stack)).collect((Collector<? super IInscriberRecipe, ?, List<? super IInscriberRecipe>>)Collectors.toList()).forEach((Consumer<? super Object>)inscriber::removeRecipe);
        }
        
        public String describe() {
            return "Removing Inscriber Entry for " + this.stack.func_82833_r();
        }
    }
}
