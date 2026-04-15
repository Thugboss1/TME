// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei.actions;

import net.minecraft.item.ItemStack;
import java.util.Collection;
import crafttweaker.mods.jei.JEIAddonPlugin;
import crafttweaker.mods.jei.JEI;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IItemStack;
import crafttweaker.IAction;

public class HideAction implements IAction
{
    private final IItemStack stack;
    
    public HideAction(final IItemStack stack) {
        this.stack = stack;
    }
    
    @Override
    public void apply() {
        if (this.stack == null) {
            CraftTweakerAPI.logError("Cannot hide null item!");
            return;
        }
        final ItemStack IStack = CraftTweakerMC.getItemStack(this.stack);
        JEI.HIDDEN_ITEMS.addAll(JEIAddonPlugin.getSubTypes(IStack));
    }
    
    @Override
    public String describe() {
        return "Hiding item in JEI: " + this.stack;
    }
}
