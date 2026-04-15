// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.extrautils2;

import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import crafttweaker.api.item.IIngredient;
import com.blamejared.mtlib.helpers.StackHelper;
import com.rwtema.extrautils2.crafting.ResonatorRecipe;
import java.util.ArrayList;
import com.blamejared.mtlib.helpers.LogHelper;
import com.rwtema.extrautils2.tile.TileResonator;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.extrautils2.Resonator")
@ModOnly("extrautils2")
@ZenRegister
public class Resonator
{
    @ZenMethod
    public static void add(final IItemStack output, final IItemStack input, final int energy, @Optional final boolean addOwnerTag) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), InputHelper.toStack(input), energy, addOwnerTag));
    }
    
    @ZenMethod
    public static void remove(final IItemStack output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        private ItemStack input;
        private int energy;
        private boolean ownerTag;
        
        public Add(final ItemStack output, final ItemStack input, final int energy, final boolean ownerTag) {
            super("Resonator");
            this.output = output;
            this.input = input;
            this.energy = energy;
            this.ownerTag = ownerTag;
        }
        
        public void apply() {
            TileResonator.register(this.input, this.output, this.energy, this.ownerTag);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private IItemStack output;
        
        public Remove(final IItemStack output) {
            super("Resonator");
            this.output = output;
        }
        
        public void apply() {
            final List<ResonatorRecipe> list = new ArrayList<ResonatorRecipe>();
            for (final ResonatorRecipe recipe : TileResonator.resonatorRecipes) {
                if (StackHelper.matches((IIngredient)this.output, InputHelper.toIItemStack(recipe.output))) {
                    list.add(recipe);
                }
            }
            TileResonator.resonatorRecipes.removeAll(list);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((IIngredient)this.output);
        }
    }
}
