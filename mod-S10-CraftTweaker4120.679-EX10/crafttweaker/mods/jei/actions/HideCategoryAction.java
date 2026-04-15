// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei.actions;

import crafttweaker.mods.jei.JEI;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;

public class HideCategoryAction implements IAction
{
    private final String name;
    
    public HideCategoryAction(final String name) {
        this.name = name;
    }
    
    @Override
    public void apply() {
        if (this.name == null || this.name.isEmpty()) {
            CraftTweakerAPI.logError("Cannot hide null category!");
            return;
        }
        JEI.HIDDEN_CATEGORIES.add(this.name);
    }
    
    @Override
    public String describe() {
        return "Hiding category in JEI: " + this.name;
    }
}
