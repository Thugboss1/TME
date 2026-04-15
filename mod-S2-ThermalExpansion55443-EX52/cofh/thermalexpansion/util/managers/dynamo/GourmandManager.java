// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.dynamo;

import gnu.trove.iterator.TObjectIntIterator;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import cofh.core.inventory.ComparableItemStack;
import gnu.trove.map.hash.TObjectIntHashMap;

public class GourmandManager
{
    private static TObjectIntHashMap<ComparableItemStack> fuelMap;
    public static int DEFAULT_ENERGY;
    
    public static Set<ComparableItemStack> getFuels() {
        return (Set<ComparableItemStack>)ImmutableSet.copyOf((Collection)GourmandManager.fuelMap.keySet());
    }
    
    public static int getFuelEnergy(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b().hasContainerItem(stack)) {
            return 0;
        }
        final int energy = GourmandManager.fuelMap.get((Object)new ComparableItemStack(stack));
        if (energy > 0) {
            return energy;
        }
        if (stack.func_77973_b() instanceof ItemFood) {
            final ItemFood food = (ItemFood)stack.func_77973_b();
            final int foodEnergy = food.func_150905_g(stack) * GourmandManager.DEFAULT_ENERGY;
            final int satEnergy = (int)(food.func_150906_h(stack) * foodEnergy * 2.0f);
            return foodEnergy + satEnergy;
        }
        return 0;
    }
    
    public static int getPaleoFuelEnergy(final ItemStack stack) {
        return getFuelEnergy(stack);
    }
    
    public static void refresh() {
        final TObjectIntHashMap<ComparableItemStack> tempMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(GourmandManager.fuelMap.size());
        final TObjectIntIterator<ComparableItemStack> it = (TObjectIntIterator<ComparableItemStack>)GourmandManager.fuelMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempMap.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        GourmandManager.fuelMap.clear();
        GourmandManager.fuelMap = tempMap;
    }
    
    public static boolean addFuel(final ItemStack stack, final int energy) {
        if (stack.func_190926_b() || energy < 2000 || energy > 200000000) {
            return false;
        }
        if (GourmandManager.fuelMap.containsKey((Object)new ComparableItemStack(stack))) {
            return false;
        }
        GourmandManager.fuelMap.put((Object)new ComparableItemStack(stack), energy);
        return true;
    }
    
    public static boolean removeFuel(final ItemStack stack) {
        GourmandManager.fuelMap.remove((Object)new ComparableItemStack(stack));
        return true;
    }
    
    static {
        GourmandManager.fuelMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
        GourmandManager.DEFAULT_ENERGY = 2000;
    }
}
