// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import net.minecraft.item.ItemStack;
import net.minecraft.util.WeightedRandom;
import java.util.Iterator;
import java.util.Collection;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.mc1120.util.CraftTweakerHacks;
import crafttweaker.mc1120.vanilla.MCSeedRegistry;
import java.util.ArrayList;
import java.util.List;
import crafttweaker.api.item.IIngredient;
import crafttweaker.IAction;

public class ActionRemoveSeed implements IAction
{
    private final IIngredient pattern;
    private final List<Object> removed;
    
    public ActionRemoveSeed(final IIngredient ingredient) {
        this.pattern = ingredient;
        this.removed = new ArrayList<Object>();
    }
    
    @Override
    public void apply() {
        this.removed.clear();
        for (final Object entry : MCSeedRegistry.SEEDS) {
            final ItemStack itemStack = CraftTweakerHacks.getSeedEntrySeed(entry);
            if (this.pattern.matches(CraftTweakerMC.getIItemStackForMatching(itemStack))) {
                this.removed.add(entry);
            }
        }
        MCSeedRegistry.SEEDS.removeAll(this.removed);
    }
    
    @Override
    public String describe() {
        return "Removing seeds " + this.pattern;
    }
}
