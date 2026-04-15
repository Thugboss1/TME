// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.dynamo;

import gnu.trove.iterator.TObjectIntIterator;
import cofh.redstoneflux.api.IEnergyContainerItem;
import cofh.core.util.helpers.EnergyHelper;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import cofh.core.inventory.ComparableItemStack;
import gnu.trove.map.hash.TObjectIntHashMap;

public class EnervationManager
{
    private static TObjectIntHashMap<ComparableItemStack> fuelMap;
    public static int DEFAULT_ENERGY;
    public static final int ENCHANT_ENERGY = 5000;
    
    public static Set<ComparableItemStack> getFuels() {
        return (Set<ComparableItemStack>)ImmutableSet.copyOf((Collection)EnervationManager.fuelMap.keySet());
    }
    
    public static int getEnchantEnergy(final ItemStack stack) {
        final Map<Enchantment, Integer> enchants = EnchantmentHelper.func_82781_a(stack);
        int enchantRF = 0;
        for (final Enchantment enchant : enchants.keySet()) {
            enchantRF += enchant.func_77321_a((int)enchants.get(enchant));
        }
        enchantRF += enchants.size() * (enchants.size() + 1) / 2;
        enchantRF *= 5000;
        return enchantRF;
    }
    
    public static int getFuelEnergy(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        final int energy = EnervationManager.fuelMap.get((Object)new ComparableItemStack(stack));
        if (energy > 0) {
            return energy;
        }
        if (EnergyHelper.isEnergyContainerItem(stack)) {
            final IEnergyContainerItem container = (IEnergyContainerItem)stack.func_77973_b();
            return container.extractEnergy(stack, container.getEnergyStored(stack), true);
        }
        return 0;
    }
    
    public static void refresh() {
        final TObjectIntHashMap<ComparableItemStack> tempMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(EnervationManager.fuelMap.size());
        final TObjectIntIterator<ComparableItemStack> it = (TObjectIntIterator<ComparableItemStack>)EnervationManager.fuelMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempMap.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        EnervationManager.fuelMap.clear();
        EnervationManager.fuelMap = tempMap;
    }
    
    public static boolean addFuel(final ItemStack stack, final int energy) {
        if (stack.func_190926_b() || energy < 2000 || energy > 200000000) {
            return false;
        }
        if (EnervationManager.fuelMap.containsKey((Object)new ComparableItemStack(stack))) {
            return false;
        }
        EnervationManager.fuelMap.put((Object)new ComparableItemStack(stack), energy);
        return true;
    }
    
    public static boolean removeFuel(final ItemStack stack) {
        EnervationManager.fuelMap.remove((Object)new ComparableItemStack(stack));
        return true;
    }
    
    static {
        EnervationManager.fuelMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
        EnervationManager.DEFAULT_ENERGY = 64000;
    }
}
