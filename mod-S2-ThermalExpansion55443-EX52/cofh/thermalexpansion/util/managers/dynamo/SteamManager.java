// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.dynamo;

import gnu.trove.iterator.TObjectIntIterator;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import cofh.core.inventory.ComparableItemStack;
import gnu.trove.map.hash.TObjectIntHashMap;

public class SteamManager
{
    private static TObjectIntHashMap<ComparableItemStack> fuelMap;
    public static int DEFAULT_ENERGY;
    
    public static Set<ComparableItemStack> getFuels() {
        return (Set<ComparableItemStack>)ImmutableSet.copyOf((Collection)SteamManager.fuelMap.keySet());
    }
    
    public static int getFuelEnergy(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b().hasContainerItem(stack)) {
            return 0;
        }
        int energy = SteamManager.fuelMap.get((Object)new ComparableItemStack(stack));
        if (energy > 0) {
            return energy;
        }
        energy = TileEntityFurnace.func_145952_a(stack) * 10;
        if (energy >= 3000) {
            return energy;
        }
        return 0;
    }
    
    public static void refresh() {
        final TObjectIntHashMap<ComparableItemStack> tempMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(SteamManager.fuelMap.size());
        final TObjectIntIterator<ComparableItemStack> it = (TObjectIntIterator<ComparableItemStack>)SteamManager.fuelMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempMap.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        SteamManager.fuelMap.clear();
        SteamManager.fuelMap = tempMap;
    }
    
    public static boolean addFuel(final ItemStack stack, final int energy) {
        if (stack.func_190926_b() || energy < 2000 || energy > 200000000) {
            return false;
        }
        if (SteamManager.fuelMap.containsKey((Object)new ComparableItemStack(stack))) {
            return false;
        }
        SteamManager.fuelMap.put((Object)new ComparableItemStack(stack), energy);
        return true;
    }
    
    public static boolean removeFuel(final ItemStack stack) {
        SteamManager.fuelMap.remove((Object)new ComparableItemStack(stack));
        return true;
    }
    
    static {
        SteamManager.fuelMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
        SteamManager.DEFAULT_ENERGY = 16000;
    }
}
