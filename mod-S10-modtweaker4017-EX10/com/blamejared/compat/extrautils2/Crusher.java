// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.extrautils2;

import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import java.util.Iterator;
import crafttweaker.api.item.IIngredient;
import com.blamejared.mtlib.helpers.StackHelper;
import java.util.Map;
import java.util.List;
import org.apache.commons.lang3.tuple.Pair;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;
import java.util.ArrayList;
import com.blamejared.mtlib.helpers.LogHelper;
import com.rwtema.extrautils2.api.machine.XUMachineCrusher;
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

@ZenClass("mods.extrautils2.Crusher")
@ModOnly("extrautils2")
@ZenRegister
public class Crusher
{
    @ZenMethod
    public static void add(final IItemStack output, final IItemStack input, @Optional final IItemStack secondaryOutput, @Optional final float secondaryChance) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), InputHelper.toStack(input), InputHelper.toStack(secondaryOutput), secondaryChance));
    }
    
    @ZenMethod
    public static void remove(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(input));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        private ItemStack input;
        private ItemStack secondaryOutput;
        private float secondaryChance;
        
        public Add(final ItemStack output, final ItemStack input, final ItemStack secondaryOutput, final float secondaryChance) {
            super("Crusher");
            this.output = output;
            this.input = input;
            this.secondaryOutput = secondaryOutput;
            this.secondaryChance = secondaryChance;
            if (!secondaryOutput.func_190926_b() && secondaryChance <= 0.0f) {
                this.secondaryChance = 100.0f;
            }
        }
        
        public void apply() {
            XUMachineCrusher.addRecipe(this.input, this.output, this.secondaryOutput, this.secondaryChance);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private IItemStack input;
        
        public Remove(final IItemStack input) {
            super("Crusher");
            this.input = input;
        }
        
        public void apply() {
            final List<IMachineRecipe> toRemove = new ArrayList<IMachineRecipe>();
            for (final IMachineRecipe recipe : XUMachineCrusher.INSTANCE.recipes_registry) {
                for (final Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>> mapMapPair : recipe.getJEIInputItemExamples()) {
                    for (final ItemStack stack : ((Map)mapMapPair.getKey()).get(XUMachineCrusher.INPUT)) {
                        if (StackHelper.matches((IIngredient)this.input, InputHelper.toIItemStack(stack))) {
                            toRemove.add(recipe);
                        }
                    }
                }
            }
            for (final IMachineRecipe iMachineRecipe : toRemove) {
                XUMachineCrusher.INSTANCE.recipes_registry.removeRecipe(iMachineRecipe);
            }
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((IIngredient)this.input);
        }
    }
}
