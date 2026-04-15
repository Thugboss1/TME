// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.item.ItemEnchantedBook;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.enchantment.Enchantment;
import java.util.Map;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Items;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

class DischantEnergyRecipe extends EnergyBaseRecipe
{
    @Override
    public int getEnergyOutput(@Nonnull final ItemStack stack) {
        if (!stack.func_77948_v() && stack.func_77973_b() != Items.field_151134_bR) {
            return 0;
        }
        final Map<Enchantment, Integer> enchantments = EnchantmentHelper.func_82781_a(stack);
        if (enchantments.isEmpty()) {
            return 0;
        }
        double amount = 0.0;
        for (final Map.Entry<Enchantment, Integer> entry : enchantments.entrySet()) {
            final Enchantment enchantment = entry.getKey();
            if (enchantment == null) {
                continue;
            }
            final int rawLevel = entry.getValue();
            final int level = 1 + rawLevel;
            final int weight = enchantment.func_77324_c().func_185270_a();
            final double v = Math.sqrt(Math.min(level, enchantment.func_77325_b()) / (double)enchantment.func_77325_b()) * enchantment.func_77325_b() * level * enchantment.func_77325_b();
            amount += v / Math.sqrt(weight) * Math.max(1, enchantment.func_77321_a(rawLevel));
        }
        return (int)Math.ceil(amount) * 400;
    }
    
    @Override
    protected float getEnergyRate(@Nonnull final ItemStack stack) {
        return 40.0f;
    }
    
    @Nonnull
    @Override
    public Collection<ItemStack> getInputValues() {
        final ImmutableList.Builder<ItemStack> builder = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
        for (final Enchantment enchantment : Enchantment.field_185264_b) {
            for (int i = enchantment.func_77319_d(); i <= enchantment.func_77325_b(); ++i) {
                final ImmutableList.Builder<ItemStack> builder2 = builder;
                final ItemEnchantedBook itemEnchantedBook = (ItemEnchantedBook)Items.field_151134_bR;
                builder2.add((Object)ItemEnchantedBook.func_92111_a(new EnchantmentData(enchantment, i)));
            }
        }
        return (Collection<ItemStack>)builder.build();
    }
    
    @Override
    public List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> getJEIInputItemExamples() {
        final List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> list = new ArrayList<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>>();
        for (final Enchantment enchantment : Enchantment.field_185264_b) {
            final ImmutableList.Builder<ItemStack> builder = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
            for (int i = enchantment.func_77319_d(); i <= enchantment.func_77325_b(); ++i) {
                final ImmutableList.Builder<ItemStack> builder2 = builder;
                final ItemEnchantedBook itemEnchantedBook = (ItemEnchantedBook)Items.field_151134_bR;
                builder2.add((Object)ItemEnchantedBook.func_92111_a(new EnchantmentData(enchantment, i)));
            }
            list.add((Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>)Pair.of((Object)ImmutableMap.of((Object)this.inputSlot, (Object)builder.build()), (Object)ImmutableMap.of()));
        }
        return list;
    }
}
