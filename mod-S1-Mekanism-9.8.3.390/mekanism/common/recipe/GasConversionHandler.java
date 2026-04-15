// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe;

import java.util.HashMap;
import mekanism.common.util.MekanismUtils;
import mekanism.common.tier.GasTankTier;
import java.util.Collections;
import mekanism.api.gas.IGasItem;
import java.util.function.BiFunction;
import javax.annotation.Nullable;
import java.util.function.Predicate;
import mekanism.api.gas.GasTank;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import mekanism.common.recipe.ingredients.OredictMekIngredient;
import mekanism.common.recipe.ingredients.ItemStackMekIngredient;
import javax.annotation.Nonnull;
import mekanism.common.MekanismFluids;
import net.minecraft.init.Items;
import mekanism.api.gas.GasStack;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.ingredients.IMekanismIngredient;
import java.util.List;
import mekanism.api.gas.Gas;
import java.util.Map;

public class GasConversionHandler
{
    private static final Map<Gas, List<IMekanismIngredient<ItemStack>>> gasToIngredients;
    private static final Map<IMekanismIngredient<ItemStack>, GasStack> ingredientToGas;
    
    public static void addDefaultGasMappings() {
        addGasMapping(new ItemStack(Items.field_151145_ak), MekanismFluids.Oxygen, 10);
        addGasMapping("dustSulfur", MekanismFluids.SulfuricAcid, 2);
        addGasMapping("dustSalt", MekanismFluids.HydrogenChloride, 2);
        addGasMapping("ingotOsmium", MekanismFluids.LiquidOsmium, 200);
        addGasMapping("blockOsmium", MekanismFluids.LiquidOsmium, 1800);
    }
    
    public static boolean addGasMapping(@Nonnull final ItemStack stack, @Nonnull final Gas gas, final int amount) {
        return addGasMapping(new ItemStackMekIngredient(stack), new GasStack(gas, amount));
    }
    
    public static boolean addGasMapping(@Nonnull final String oreDict, @Nonnull final Gas gas, final int amount) {
        return addGasMapping(new OredictMekIngredient(oreDict), new GasStack(gas, amount));
    }
    
    public static boolean addGasMapping(@Nonnull final IMekanismIngredient<ItemStack> ingredient, @Nonnull final GasStack gasStack) {
        final Gas gas = gasStack.getGas();
        if (gas == null || gasStack.amount <= 0) {
            return false;
        }
        final List<IMekanismIngredient<ItemStack>> ingredients = GasConversionHandler.gasToIngredients.computeIfAbsent(gas, k -> new ArrayList());
        ingredients.add(ingredient);
        return GasConversionHandler.ingredientToGas.put(ingredient, gasStack) == null;
    }
    
    public static int removeGasMapping(@Nonnull final IMekanismIngredient<ItemStack> ingredient, @Nonnull final GasStack gasStack) {
        final Gas gas = gasStack.getGas();
        if (gas != null && gasStack.amount > 0 && GasConversionHandler.gasToIngredients.containsKey(gas)) {
            final List<IMekanismIngredient<ItemStack>> ingredients = GasConversionHandler.gasToIngredients.get(gas);
            final List<IMekanismIngredient<ItemStack>> toRemove = new ArrayList<IMekanismIngredient<ItemStack>>();
            for (final IMekanismIngredient<ItemStack> stored : ingredients) {
                if (stored.equals(ingredient)) {
                    toRemove.add(stored);
                    GasConversionHandler.ingredientToGas.remove(stored);
                }
            }
            if (ingredients.size() == toRemove.size()) {
                GasConversionHandler.gasToIngredients.remove(gas);
            }
            else {
                ingredients.removeAll(toRemove);
            }
            return toRemove.size();
        }
        return 0;
    }
    
    public static void removeAllGasMappings() {
        GasConversionHandler.gasToIngredients.clear();
        GasConversionHandler.ingredientToGas.clear();
    }
    
    @Nullable
    public static GasStack getItemGas(final ItemStack itemStack, final GasTank gasTank, final Predicate<Gas> isValidGas) {
        return getItemGas(itemStack, gasTank.getNeeded(), (gas, quantity) -> {
            if (gas != null && gasTank.canReceive(gas) && isValidGas.test(gas)) {
                return new GasStack(gas, quantity);
            }
            else {
                return null;
            }
        });
    }
    
    @Nullable
    public static GasStack getItemGas(final ItemStack itemStack, final int needed, final BiFunction<Gas, Integer, GasStack> getIfValid) {
        if (itemStack.func_77973_b() instanceof IGasItem) {
            final IGasItem item = (IGasItem)itemStack.func_77973_b();
            final GasStack gas = item.getGas(itemStack);
            if (gas != null && item.canProvideGas(itemStack, gas.getGas())) {
                final int amount = Math.min(needed, Math.min(gas.amount, item.getRate(itemStack)));
                if (amount > 0) {
                    final GasStack gasStack = getIfValid.apply(gas.getGas(), amount);
                    if (gasStack != null) {
                        return gasStack;
                    }
                }
            }
        }
        for (final Map.Entry<IMekanismIngredient<ItemStack>, GasStack> entry : GasConversionHandler.ingredientToGas.entrySet()) {
            if (entry.getKey().contains(itemStack)) {
                final GasStack gasStack2 = getIfValid.apply(entry.getValue().getGas(), entry.getValue().amount);
                if (gasStack2 != null) {
                    return gasStack2;
                }
                continue;
            }
        }
        return null;
    }
    
    public static List<ItemStack> getStacksForGas(final Gas type) {
        if (type == null) {
            return Collections.emptyList();
        }
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        stacks.add(MekanismUtils.getFullGasTank(GasTankTier.BASIC, type));
        final List<IMekanismIngredient<ItemStack>> ingredients = GasConversionHandler.gasToIngredients.get(type);
        if (ingredients == null) {
            return stacks;
        }
        for (final IMekanismIngredient<ItemStack> ingredient : ingredients) {
            stacks.addAll(ingredient.getMatching());
        }
        return stacks;
    }
    
    static {
        gasToIngredients = new HashMap<Gas, List<IMekanismIngredient<ItemStack>>>();
        ingredientToGas = new HashMap<IMekanismIngredient<ItemStack>, GasStack>();
    }
}
