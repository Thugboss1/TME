// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting.impl;

import java.util.Iterator;
import com.zeitheron.hammercore.utils.charging.fe.FECharge;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.api.EnergyUnit;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.crafting.Ingredient;
import com.zeitheron.hammercore.api.crafting.IBaseIngredient;
import net.minecraft.util.NonNullList;
import com.zeitheron.hammercore.api.crafting.ICraftingResult;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.api.crafting.INameableRecipe;

public class BaseNameableRecipe implements INameableRecipe
{
    public final ResourceLocation id;
    public final ICraftingResult<?> output;
    public final NonNullList<IBaseIngredient> ingredients;
    
    public BaseNameableRecipe(final ResourceLocation id, final ICraftingResult<?> output, final NonNullList<IBaseIngredient> ingredients) {
        this.id = id;
        this.output = output;
        this.ingredients = ingredients;
    }
    
    @Override
    public ResourceLocation getRecipeName() {
        return this.id;
    }
    
    @Override
    public NonNullList<IBaseIngredient> getIngredients() {
        return this.ingredients;
    }
    
    @Override
    public ICraftingResult<?> getResult() {
        return this.output;
    }
    
    public static Builder builder(final ResourceLocation id) {
        return new Builder(id);
    }
    
    public static class Builder
    {
        private final ResourceLocation id;
        private final NonNullList<Ingredient> inputItems;
        private final NonNullList<FluidStack> inputFluid;
        private ICraftingResult<?> output;
        private double RF;
        
        public Builder(final ResourceLocation id) {
            this.inputItems = (NonNullList<Ingredient>)NonNullList.func_191196_a();
            this.inputFluid = (NonNullList<FluidStack>)NonNullList.func_191196_a();
            if (id == null) {
                throw new IllegalArgumentException("Recipe id must not be null!");
            }
            this.id = id;
        }
        
        public Builder addInput(final Ingredient ing) {
            this.inputItems.add((Object)ing);
            return this;
        }
        
        public Builder addInput(final String oredict) {
            this.inputItems.add((Object)new OreIngredient(oredict));
            return this;
        }
        
        public Builder addInput(final FluidStack stack) {
            this.inputFluid.add((Object)stack);
            return this;
        }
        
        public Builder setEnergy(final double amount, final EnergyUnit unit) {
            this.RF = unit.getInRF(amount);
            return this;
        }
        
        public Builder addEnergy(final double amount, final EnergyUnit unit) {
            this.RF += unit.getInRF(amount);
            return this;
        }
        
        public Builder withOutput(final ItemStack stack) {
            this.output = new ItemStackResult(stack);
            return this;
        }
        
        public Builder withOutput(final FluidStack stack) {
            this.output = new FluidStackResult(stack);
            return this;
        }
        
        public Builder withOutput(final int FE) {
            this.output = new ForgeEnergyResult(new FECharge(FE));
            return this;
        }
        
        public Builder withOutput(final ICraftingResult<?> stack) {
            this.output = stack;
            return this;
        }
        
        public double getEnergy(final EnergyUnit unit) {
            return unit.getFromRF(this.RF);
        }
        
        public BaseNameableRecipe build() {
            final NonNullList<IBaseIngredient> ings = (NonNullList<IBaseIngredient>)NonNullList.func_191196_a();
            if (this.RF > 0.0) {
                ings.add((Object)new EnergyIngredient(this.RF, EnergyUnit.RF));
            }
            for (final FluidStack stack : this.inputFluid) {
                ings.add((Object)new FluidStackIngredient(stack));
            }
            for (final Ingredient ing : this.inputItems) {
                ings.add((Object)new MCIngredient(ing));
            }
            return new BaseNameableRecipe(this.id, this.output, ings);
        }
    }
}
