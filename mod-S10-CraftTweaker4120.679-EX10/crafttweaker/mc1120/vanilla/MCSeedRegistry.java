// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.vanilla;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.mc1120.util.CraftTweakerHacks;
import crafttweaker.mc1120.actions.ActionRemoveSeed;
import crafttweaker.api.item.IIngredient;
import crafttweaker.mc1120.actions.ActionAddSeed;
import crafttweaker.mc1120.CraftTweaker;
import crafttweaker.api.item.WeightedItemStack;
import net.minecraft.util.WeightedRandom;
import java.util.List;
import crafttweaker.api.vanilla.ISeedRegistry;

public class MCSeedRegistry implements ISeedRegistry
{
    public static final List<WeightedRandom.Item> SEEDS;
    
    @Override
    public void addSeed(final WeightedItemStack item) {
        CraftTweaker.LATE_ACTIONS.add(new ActionAddSeed(item));
    }
    
    @Override
    public void removeSeed(final IIngredient pattern) {
        CraftTweaker.LATE_ACTIONS.add(new ActionRemoveSeed(pattern));
    }
    
    @Override
    public List<WeightedItemStack> getSeeds() {
        final List<? extends WeightedRandom.Item> entries = MCSeedRegistry.SEEDS;
        return entries.stream().map(entry -> new WeightedItemStack(CraftTweakerMC.getIItemStack(CraftTweakerHacks.getSeedEntrySeed(entry)), (float)entry.field_76292_a)).collect((Collector<? super Object, ?, List<WeightedItemStack>>)Collectors.toList());
    }
    
    static {
        SEEDS = CraftTweakerHacks.getSeeds();
    }
}
