// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.gas;

import mekanism.api.gas.GasStack;
import mekanism.api.gas.Gas;

public class CraftTweakerGasDefinition implements IGasDefinition
{
    private final Gas gas;
    
    public CraftTweakerGasDefinition(final Gas gas) {
        this.gas = gas;
    }
    
    @Override
    public IGasStack asStack(final int mb) {
        return new CraftTweakerGasStack(new GasStack(this.gas, mb));
    }
    
    @Override
    public String getName() {
        return this.gas.getName();
    }
    
    @Override
    public String getDisplayName() {
        return this.gas.getLocalizedName();
    }
}
