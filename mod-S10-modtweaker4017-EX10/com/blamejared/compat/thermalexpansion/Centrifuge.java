// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import cofh.core.util.helpers.ItemHelper;
import java.util.Collection;
import java.util.ArrayList;
import cofh.thermalfoundation.init.TFFluids;
import crafttweaker.CraftTweakerAPI;
import cofh.thermalexpansion.item.ItemMorb;
import com.blamejared.mtlib.helpers.LogHelper;
import java.util.List;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Arrays;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import crafttweaker.api.entity.IEntityDefinition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.Centrifuge")
@ModOnly("thermalexpansion")
@ZenRegister
public class Centrifuge
{
    @ZenMethod
    public static void addRecipe(final WeightedItemStack[] outputs, final IItemStack input, final ILiquidStack fluid, final int energy) {
        final IItemStack[] items = new IItemStack[outputs.length];
        final Integer[] chances = new Integer[outputs.length];
        for (int i = 0; i < outputs.length; ++i) {
            items[i] = outputs[i].getStack();
            chances[i] = (int)outputs[i].getPercent();
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStacks(items), chances, InputHelper.toStack(input), energy, InputHelper.toFluid(fluid)));
    }
    
    @ZenMethod
    public static void addRecipeMob(final String entityId, final WeightedItemStack[] outputs, final ILiquidStack fluid, int energy, final int xp) {
        final IItemStack[] items = new IItemStack[outputs.length];
        final Integer[] chances = new Integer[outputs.length];
        if (energy <= 0) {
            energy = 4000;
        }
        for (int i = 0; i < outputs.length; ++i) {
            items[i] = outputs[i].getStack();
            chances[i] = (int)outputs[i].getPercent();
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddMob(InputHelper.toStacks(items), chances, entityId, energy, InputHelper.toFluid(fluid), xp));
    }
    
    @ZenMethod
    public static void addRecipeMob(final IEntityDefinition entity, final WeightedItemStack[] outputs, final ILiquidStack fluid, final int energy, final int xp) {
        addRecipeMob(entity.getId(), outputs, fluid, energy, xp);
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input)));
    }
    
    @ZenMethod
    public static void removeRecipeMob(final String entityId) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveMob(entityId));
    }
    
    @ZenMethod
    public static void removeRecipeMob(final IEntityDefinition entity) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveMob(entity.getId()));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack[] outputs;
        private Integer[] chances;
        private ItemStack input;
        private int energy;
        private FluidStack fluid;
        
        public Add(final ItemStack[] outputs, final Integer[] chances, final ItemStack input, final int energy, final FluidStack fluid) {
            super("Centrifuge");
            this.outputs = outputs;
            this.chances = chances;
            this.input = input;
            this.energy = energy;
            this.fluid = fluid;
        }
        
        public void apply() {
            CentrifugeManager.addRecipe(this.energy, this.input, (List)Arrays.asList(this.outputs), (List)Arrays.asList(this.chances), this.fluid);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input);
        }
    }
    
    private static class AddMob extends BaseAction
    {
        private ItemStack[] outputs;
        private Integer[] chances;
        private String entityId;
        private int energy;
        private FluidStack fluid;
        private int xp;
        
        public AddMob(final ItemStack[] outputs, final Integer[] chances, final String entityId, final int energy, final FluidStack fluid, final int xp) {
            super("Centrifuge");
            this.outputs = outputs;
            this.chances = chances;
            this.entityId = entityId;
            this.energy = energy;
            this.fluid = fluid;
            this.xp = xp;
        }
        
        public void apply() {
            if (!ItemMorb.validMobs.contains(this.entityId)) {
                CraftTweakerAPI.logError("Not a valid morb entity: " + this.entityId);
                return;
            }
            if (this.fluid == null) {
                this.fluid = new FluidStack(TFFluids.fluidExperience, this.xp * 20);
            }
            final ArrayList<ItemStack> outputStandard = new ArrayList<ItemStack>(Arrays.asList(this.outputs));
            final ArrayList<ItemStack> outputReusable = new ArrayList<ItemStack>(Arrays.asList(this.outputs));
            final ArrayList<Integer> chanceStandard = new ArrayList<Integer>(Arrays.asList(this.chances));
            final ArrayList<Integer> chanceReusable = new ArrayList<Integer>(Arrays.asList(this.chances));
            outputStandard.add(ItemHelper.cloneStack(ItemMorb.morbStandard));
            outputReusable.add(ItemHelper.cloneStack(ItemMorb.morbReusable));
            chanceStandard.add(25);
            chanceReusable.add(100);
            CentrifugeManager.addRecipeMob(this.energy, ItemMorb.setTag(ItemHelper.cloneStack(ItemMorb.morbStandard), this.entityId, false), (List)outputStandard, (List)chanceStandard, this.fluid);
            CentrifugeManager.addRecipeMob(this.energy, ItemMorb.setTag(ItemHelper.cloneStack(ItemMorb.morbReusable), this.entityId, false), (List)outputReusable, (List)chanceReusable, this.fluid);
        }
        
        protected String getRecipeInfo() {
            return this.entityId;
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack input;
        
        public Remove(final ItemStack input) {
            super("Centrifuge");
            this.input = input;
        }
        
        public void apply() {
            if (!CentrifugeManager.recipeExists(this.input)) {
                CraftTweakerAPI.logError("No Centrifuge recipe exists for: " + this.input);
                return;
            }
            CentrifugeManager.removeRecipe(this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input);
        }
    }
    
    private static class RemoveMob extends BaseAction
    {
        private String entityId;
        
        public RemoveMob(final String entityId) {
            super("Centrifuge");
            this.entityId = entityId;
        }
        
        public void apply() {
            final ItemStack standard = ItemMorb.setTag(ItemHelper.cloneStack(ItemMorb.morbStandard), this.entityId, false);
            final ItemStack reusable = ItemMorb.setTag(ItemHelper.cloneStack(ItemMorb.morbReusable), this.entityId, false);
            if (!CentrifugeManager.recipeExistsMob(standard) && !CentrifugeManager.recipeExistsMob(reusable)) {
                CraftTweakerAPI.logError("No Centrifuge mob recipe exists for entity: " + this.entityId);
                return;
            }
            if (CentrifugeManager.recipeExistsMob(standard)) {
                CentrifugeManager.removeRecipeMob(standard);
            }
            if (CentrifugeManager.recipeExistsMob(reusable)) {
                CentrifugeManager.removeRecipeMob(reusable);
            }
        }
        
        protected String getRecipeInfo() {
            return this.entityId;
        }
    }
}
