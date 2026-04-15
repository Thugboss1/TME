// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting;

import com.zeitheron.hammercore.api.EnergyUnit;

public interface IEnergyIngredient<T extends Number> extends IBaseIngredient
{
    T getAmount();
    
    default Object getMeta() {
        return null;
    }
    
    default double getStackCost(final IngredientStack<? extends IEnergyIngredient<?>> stack) {
        return ((IEnergyIngredient)stack.ingredient).getRFCost() * stack.amount;
    }
    
    default double getRFCost() {
        if (this.getAmount() == null) {
            return 0.0;
        }
        return EnergyUnit.FE.convertFrom(this.getAmount().doubleValue(), this.getUnit());
    }
    
    default EnergyUnit getUnit() {
        return EnergyUnit.FE;
    }
}
