// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import crafttweaker.mc1120.vanilla.MCSeedRegistry;
import crafttweaker.mc1120.util.CraftTweakerHacks;
import crafttweaker.api.item.WeightedItemStack;
import net.minecraft.util.WeightedRandom;
import crafttweaker.api.item.IItemStack;
import crafttweaker.IAction;

public class ActionAddSeed implements IAction
{
    private final IItemStack item;
    private final WeightedRandom.Item entry;
    
    public ActionAddSeed(final WeightedItemStack item) {
        this.item = item.getStack();
        this.entry = CraftTweakerHacks.constructSeedEntry(item);
    }
    
    @Override
    public void apply() {
        MCSeedRegistry.SEEDS.add(this.entry);
    }
    
    @Override
    public String describe() {
        return "Adding seed entry " + this.item;
    }
}
