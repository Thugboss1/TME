// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting.impl;

import com.zeitheron.hammercore.utils.charging.fe.FECharge;
import com.zeitheron.hammercore.api.crafting.ICraftingResult;

public class ForgeEnergyResult implements ICraftingResult<FECharge>
{
    protected FECharge output;
    
    public ForgeEnergyResult(final FECharge output) {
        this.output = output;
    }
    
    @Override
    public FECharge getBaseOutput() {
        return this.output.copy();
    }
    
    @Override
    public Class<FECharge> getType() {
        return FECharge.class;
    }
}
