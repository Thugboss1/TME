// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.recipe;

import io.github.phantamanta44.libnine.util.tuple.ITriple;
import io.github.phantamanta44.libnine.util.helper.OreDictUtils;
import java.util.Iterator;
import io.github.phantamanta44.libnine.LibNine;
import io.github.phantamanta44.threng.recipe.component.TriItemInput;
import java.util.Collection;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import io.github.phantamanta44.threng.recipe.base.component.TriItemRecipe;

public class EtchRecipe extends TriItemRecipe
{
    private static final IDisplayableMatcher<ItemStack> MATCH_REDSTONE;
    private static final IDisplayableMatcher<ItemStack> MATCH_SILICON;
    
    public EtchRecipe(final IDisplayableMatcher<ItemStack> top, final IDisplayableMatcher<ItemStack> bottom, final IDisplayableMatcher<ItemStack> middle, final ItemStack output) {
        super((Collection<IDisplayableMatcher<ItemStack>>)Arrays.asList(top, bottom, middle), output);
    }
    
    public EtchRecipe(final IDisplayableMatcher<ItemStack> middle, final ItemStack output) {
        this(EtchRecipe.MATCH_REDSTONE, EtchRecipe.MATCH_SILICON, middle, output);
    }
    
    @Override
    protected TriItemInput createInput(final Collection<IDisplayableMatcher<ItemStack>> input) {
        return new Input(input);
    }
    
    public static boolean isInputValidForSlot(final ItemStack stack, final int slot) {
        for (final EtchRecipe recipe : LibNine.PROXY.getRecipeManager().getRecipeList((Class)EtchRecipe.class).recipes()) {
            if (recipe.input().getInputs().get(slot).test((Object)stack)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        MATCH_REDSTONE = OreDictUtils.matchesOredict("dustRedstone");
        MATCH_SILICON = OreDictUtils.matchesOredict("itemSilicon");
    }
    
    public static class Input extends TriItemInput
    {
        public Input(final Collection<IDisplayableMatcher<ItemStack>> inputs) {
            super(inputs);
        }
        
        @Override
        public boolean matches(final ITriple<ItemStack, ItemStack, ItemStack> input) {
            return this.inputs.get(0).test(input.getA()) && this.inputs.get(1).test(input.getB()) && this.inputs.get(2).test(input.getC());
        }
    }
}
