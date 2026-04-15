// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.dynamo;

import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraftforge.fluids.Fluid;
import java.util.Arrays;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.ComparableItemStack;
import java.util.Set;
import java.util.List;
import java.util.Map;

public class ReactantManager
{
    private static Map<List<Integer>, Reaction> reactionMap;
    private static Set<ComparableItemStack> validReactants;
    private static Set<String> validFluids;
    private static Set<ComparableItemStack> validReactantsElemental;
    private static Set<String> validFluidsElemental;
    public static int DEFAULT_ENERGY;
    
    public static Reaction getReaction(final ItemStack reactant, final FluidStack fluid) {
        return (reactant.func_190926_b() || fluid == null) ? null : ReactantManager.reactionMap.get(Arrays.asList(new ComparableItemStack(reactant).hashCode(), fluid.getFluid().getName().hashCode()));
    }
    
    public static Reaction getReaction(final ItemStack reactant, final Fluid fluid) {
        return (reactant.func_190926_b() || fluid == null) ? null : ReactantManager.reactionMap.get(Arrays.asList(new ComparableItemStack(reactant).hashCode(), fluid.getName().hashCode()));
    }
    
    public static boolean reactionExists(final ItemStack reactant, final FluidStack fluid) {
        return getReaction(reactant, fluid) != null;
    }
    
    public static boolean reactionExists(final ItemStack reactant, final Fluid fluid) {
        return getReaction(reactant, fluid) != null;
    }
    
    public static boolean reactionExistsElemental(final ItemStack reactant, final Fluid fluid) {
        return validReactantElemental(reactant) && validFluidElemental(fluid);
    }
    
    public static Reaction[] getReactionList() {
        return ReactantManager.reactionMap.values().toArray(new Reaction[ReactantManager.reactionMap.size()]);
    }
    
    public static boolean validReactant(final ItemStack reactant) {
        return !reactant.func_190926_b() && ReactantManager.validReactants.contains(new ComparableItemStack(reactant));
    }
    
    public static boolean validReactantElemental(final ItemStack reactant) {
        return !reactant.func_190926_b() && ReactantManager.validReactantsElemental.contains(new ComparableItemStack(reactant));
    }
    
    public static boolean validFluid(final FluidStack fluid) {
        return fluid != null && ReactantManager.validFluids.contains(fluid.getFluid().getName());
    }
    
    public static boolean validFluidElemental(final FluidStack fluid) {
        return fluid != null && ReactantManager.validFluidsElemental.contains(fluid.getFluid().getName());
    }
    
    public static boolean validFluidElemental(final Fluid fluid) {
        return fluid != null && ReactantManager.validFluidsElemental.contains(fluid.getName());
    }
    
    public static void refresh() {
        final Map<List<Integer>, Reaction> tempReactionMap = (Map<List<Integer>, Reaction>)new Object2ObjectOpenHashMap(ReactantManager.reactionMap.size());
        final Set<ComparableItemStack> tempSet = (Set<ComparableItemStack>)new ObjectOpenHashSet();
        final Set<ComparableItemStack> tempSet2 = (Set<ComparableItemStack>)new ObjectOpenHashSet();
        for (final Map.Entry<List<Integer>, Reaction> entry : ReactantManager.reactionMap.entrySet()) {
            final Reaction tempReaction = entry.getValue();
            final ComparableItemStack reactant = new ComparableItemStack(tempReaction.reactant);
            tempReactionMap.put(Arrays.asList(reactant.hashCode(), tempReaction.getFluidName().hashCode()), tempReaction);
            tempSet.add(reactant);
            if (ReactantManager.validFluidsElemental.contains(tempReaction.getFluidName())) {
                tempSet2.add(reactant);
            }
        }
        ReactantManager.reactionMap.clear();
        ReactantManager.reactionMap = tempReactionMap;
        ReactantManager.validReactants.clear();
        ReactantManager.validReactants = tempSet;
        ReactantManager.validReactantsElemental.clear();
        ReactantManager.validReactantsElemental = tempSet2;
    }
    
    public static boolean addReaction(final ItemStack reactant, final Fluid fluid, final int energy) {
        if (reactant.func_190926_b() || fluid == null || energy < 10000 || energy > 200000000) {
            return false;
        }
        if (reactionExists(reactant, fluid)) {
            return false;
        }
        final Reaction reaction = new Reaction(reactant, fluid, energy);
        ReactantManager.reactionMap.put(Arrays.asList(new ComparableItemStack(reactant).hashCode(), fluid.getName().hashCode()), reaction);
        ReactantManager.validReactants.add(new ComparableItemStack(reactant));
        ReactantManager.validFluids.add(fluid.getName());
        return true;
    }
    
    public static boolean addElementalReaction(final ItemStack reactant, final Fluid fluid, final int energy) {
        if (addReaction(reactant, fluid, energy)) {
            ReactantManager.validReactantsElemental.add(new ComparableItemStack(reactant));
            ReactantManager.validFluidsElemental.add(fluid.getName());
            return true;
        }
        return false;
    }
    
    public static boolean removeReaction(final ItemStack reactant, final Fluid fluid) {
        return ReactantManager.reactionMap.remove(Arrays.asList(new ComparableItemStack(reactant).hashCode(), fluid.getName().hashCode())) != null;
    }
    
    public static boolean removeElementalReaction(final ItemStack reactant, final Fluid fluid) {
        ReactantManager.validReactantsElemental.remove(new ComparableItemStack(reactant));
        ReactantManager.validFluidsElemental.remove(fluid.getName());
        return true;
    }
    
    static {
        ReactantManager.reactionMap = (Map<List<Integer>, Reaction>)new Object2ObjectOpenHashMap();
        ReactantManager.validReactants = (Set<ComparableItemStack>)new ObjectOpenHashSet();
        ReactantManager.validFluids = (Set<String>)new ObjectOpenHashSet();
        ReactantManager.validReactantsElemental = (Set<ComparableItemStack>)new ObjectOpenHashSet();
        ReactantManager.validFluidsElemental = (Set<String>)new ObjectOpenHashSet();
        ReactantManager.DEFAULT_ENERGY = 100000;
    }
    
    public static class Reaction
    {
        final ItemStack reactant;
        final Fluid fluid;
        final int energy;
        
        Reaction(final ItemStack reactant, final Fluid fluid, final int energy) {
            this.reactant = reactant;
            this.fluid = fluid;
            this.energy = energy;
        }
        
        public ItemStack getReactant() {
            return this.reactant;
        }
        
        public Fluid getFluid() {
            return this.fluid;
        }
        
        public String getFluidName() {
            return this.fluid.getName();
        }
        
        public int getEnergy() {
            return this.energy;
        }
    }
}
