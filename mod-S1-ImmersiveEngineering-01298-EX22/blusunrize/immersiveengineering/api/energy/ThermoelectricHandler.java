// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy;

import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import java.util.HashMap;

public class ThermoelectricHandler
{
    public static HashMap<IngredientStack, Integer> temperatureMap;
    
    public static void registerSource(final IngredientStack source, final int value) {
        ThermoelectricHandler.temperatureMap.put(source, value);
    }
    
    public static void registerSourceInKelvin(final String source, final int value) {
        registerSource(new IngredientStack(source), value);
    }
    
    public static void registerSourceInCelsius(final String source, final int value) {
        registerSource(new IngredientStack(source), value + 273);
    }
    
    public static void registerSourceInFarenheit(final String source, final int value) {
        registerSource(new IngredientStack(source), (int)Math.round((value - 32) / 1.8 + 273.0));
    }
    
    public static int getTemperature(final Block block, final int meta) {
        final ItemStack stack = new ItemStack(block, 1, meta);
        if (!stack.func_190926_b()) {
            for (final Map.Entry<IngredientStack, Integer> entry : ThermoelectricHandler.temperatureMap.entrySet()) {
                if (entry.getKey().matchesItemStackIgnoringSize(stack)) {
                    return entry.getValue();
                }
            }
        }
        return -1;
    }
    
    public static Map<String, Integer> getThermalValuesSorted(final boolean inverse) {
        final HashMap<String, Integer> existingMap = new HashMap<String, Integer>();
        for (final IngredientStack ingr : ThermoelectricHandler.temperatureMap.keySet()) {
            final ItemStack example = ingr.getExampleStack();
            if (!example.func_190926_b()) {
                existingMap.put(example.func_82833_r(), ThermoelectricHandler.temperatureMap.get(ingr));
            }
        }
        return ApiUtils.sortMap(existingMap, inverse);
    }
    
    static {
        ThermoelectricHandler.temperatureMap = new HashMap<IngredientStack, Integer>();
    }
}
