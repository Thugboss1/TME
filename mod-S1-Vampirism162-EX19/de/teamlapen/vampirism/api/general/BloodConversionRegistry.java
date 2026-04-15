// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.general;

import java.util.HashMap;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.function.Function;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class BloodConversionRegistry
{
    private static final Map<ResourceLocation, Integer> blood_items;
    private static final Map<ResourceLocation, Function<ItemStack, Integer>> blood_item_special;
    private static final Map<String, Float> fluids;
    
    public static int getImpureBloodValue(@Nonnull final ItemStack item) {
        if (BloodConversionRegistry.blood_item_special.containsKey(item.func_77973_b().getRegistryName())) {
            return BloodConversionRegistry.blood_item_special.get(item.func_77973_b().getRegistryName()).apply(item);
        }
        if (BloodConversionRegistry.blood_items.containsKey(item.func_77973_b().getRegistryName())) {
            return BloodConversionRegistry.blood_items.get(item.func_77973_b().getRegistryName());
        }
        return 0;
    }
    
    public static float getFluidBloodConversionFactor(final String fluidname) {
        if (BloodConversionRegistry.fluids.containsKey(fluidname)) {
            return BloodConversionRegistry.fluids.get(fluidname);
        }
        return 0.0f;
    }
    
    public static int getFluidBloodEquivalent(final String fluid, final int amount) {
        return (int)(getFluidBloodConversionFactor(fluid) * amount);
    }
    
    @Nullable
    public static FluidStack getFluidBloodEquivalent(final FluidStack fluidStack) {
        final String name = fluidStack.getFluid().getName();
        final int conv = getFluidBloodEquivalent(name, fluidStack.amount);
        if (conv == 0) {
            return null;
        }
        return new FluidStack(FluidRegistry.getFluid("vampirismblood"), conv);
    }
    
    public static void registerFluidConversionRatio(final String fluidname, final float ratio) {
        BloodConversionRegistry.fluids.put(fluidname, ratio);
    }
    
    public static void registerItem(final ResourceLocation itemId, final int amount) {
        BloodConversionRegistry.blood_items.put(itemId, amount);
    }
    
    public static void registerItem(final ResourceLocation itemId, final Function<ItemStack, Integer> function) {
        BloodConversionRegistry.blood_item_special.put(itemId, function);
    }
    
    static {
        blood_items = new HashMap<ResourceLocation, Integer>();
        blood_item_special = new HashMap<ResourceLocation, Function<ItemStack, Integer>>();
        fluids = new HashMap<String, Float>();
    }
}
