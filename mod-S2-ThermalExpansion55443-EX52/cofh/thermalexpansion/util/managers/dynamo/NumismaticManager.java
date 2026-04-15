// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.dynamo;

import gnu.trove.iterator.TObjectIntIterator;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import cofh.core.inventory.ComparableItemStack;
import gnu.trove.map.hash.TObjectIntHashMap;

public class NumismaticManager
{
    private static TObjectIntHashMap<ComparableItemStack> fuelMap;
    private static TObjectIntHashMap<ComparableItemStack> gemFuelMap;
    public static int DEFAULT_ENERGY;
    
    public static Set<ComparableItemStack> getFuels() {
        return (Set<ComparableItemStack>)ImmutableSet.copyOf((Collection)NumismaticManager.fuelMap.keySet());
    }
    
    public static Set<ComparableItemStack> getGemFuels() {
        return (Set<ComparableItemStack>)ImmutableSet.copyOf((Collection)NumismaticManager.gemFuelMap.keySet());
    }
    
    public static int getFuelEnergy(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        return NumismaticManager.fuelMap.get((Object)new ComparableItemStack(stack));
    }
    
    public static int getGemFuelEnergy(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        return NumismaticManager.gemFuelMap.get((Object)new ComparableItemStack(stack));
    }
    
    public static void refresh() {
        final TObjectIntHashMap<ComparableItemStack> tempMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(NumismaticManager.fuelMap.size());
        final TObjectIntHashMap<ComparableItemStack> tempMap2 = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(NumismaticManager.gemFuelMap.size());
        TObjectIntIterator<ComparableItemStack> it = (TObjectIntIterator<ComparableItemStack>)NumismaticManager.fuelMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempMap.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        it = (TObjectIntIterator<ComparableItemStack>)NumismaticManager.gemFuelMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempMap2.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        NumismaticManager.fuelMap.clear();
        NumismaticManager.fuelMap = tempMap;
        NumismaticManager.gemFuelMap.clear();
        NumismaticManager.gemFuelMap = tempMap2;
    }
    
    public static boolean addFuel(final ItemStack stack, final int energy) {
        if (stack.func_190926_b() || energy < 2000 || energy > 200000000) {
            return false;
        }
        if (NumismaticManager.fuelMap.containsKey((Object)new ComparableItemStack(stack))) {
            return false;
        }
        NumismaticManager.fuelMap.put((Object)new ComparableItemStack(stack), energy);
        return true;
    }
    
    public static boolean addGemFuel(final ItemStack stack, final int energy) {
        if (stack.func_190926_b() || energy < 2000 || energy > 200000000) {
            return false;
        }
        if (NumismaticManager.gemFuelMap.containsKey((Object)new ComparableItemStack(stack))) {
            return false;
        }
        NumismaticManager.gemFuelMap.put((Object)new ComparableItemStack(stack), energy);
        return true;
    }
    
    public static boolean removeFuel(final ItemStack stack) {
        NumismaticManager.fuelMap.remove((Object)new ComparableItemStack(stack));
        return true;
    }
    
    public static boolean removeGemFuel(final ItemStack stack) {
        NumismaticManager.gemFuelMap.remove((Object)new ComparableItemStack(stack));
        return true;
    }
    
    static {
        NumismaticManager.fuelMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
        NumismaticManager.gemFuelMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
        NumismaticManager.DEFAULT_ENERGY = 30000;
    }
}
