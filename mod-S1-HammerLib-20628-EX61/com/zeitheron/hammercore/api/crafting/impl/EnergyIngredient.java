// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting.impl;

import com.zeitheron.hammercore.api.EnergyUnit;
import com.zeitheron.hammercore.api.crafting.IEnergyIngredient;

public class EnergyIngredient implements IEnergyIngredient<Double>
{
    public double x;
    public EnergyUnit unit;
    
    public EnergyIngredient(final double x, final EnergyUnit unit) {
        this.x = x;
        this.unit = unit;
    }
    
    @Override
    public Double getAmount() {
        return this.x;
    }
    
    @Override
    public EnergyUnit getUnit() {
        return this.unit;
    }
}
