// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import java.util.Iterator;
import crafttweaker.mc1120.furnace.MCFurnaceManager;
import crafttweaker.api.item.IItemStack;
import crafttweaker.mc1120.furnace.SetFuelPattern;
import crafttweaker.IAction;

public class ActionSetFuel implements IAction
{
    private final SetFuelPattern pattern;
    
    public ActionSetFuel(final SetFuelPattern pattern) {
        this.pattern = pattern;
    }
    
    @Override
    public void apply() {
        for (final IItemStack stack : this.pattern.getPattern().getItems()) {
            MCFurnaceManager.fuelMap.put(stack, this.pattern.getValue());
        }
    }
    
    @Override
    public String describe() {
        return "Setting fuel for " + this.pattern.getPattern();
    }
}
