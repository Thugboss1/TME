// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei.actions;

import java.util.Collection;
import java.util.Collections;
import crafttweaker.api.minecraft.CraftTweakerMC;
import mezz.jei.api.ingredients.VanillaTypes;
import crafttweaker.mods.jei.JEIAddonPlugin;
import crafttweaker.api.item.IItemStack;
import crafttweaker.IAction;

public class AddItemAction implements IAction
{
    private final IItemStack stack;
    
    public AddItemAction(final IItemStack stack) {
        this.stack = stack;
    }
    
    @Override
    public void apply() {
        JEIAddonPlugin.itemRegistry.addIngredientsAtRuntime(VanillaTypes.ITEM, (Collection)Collections.singletonList(CraftTweakerMC.getItemStack(this.stack)));
    }
    
    @Override
    public String describe() {
        return String.format("Adding %s to JEI", this.stack);
    }
}
