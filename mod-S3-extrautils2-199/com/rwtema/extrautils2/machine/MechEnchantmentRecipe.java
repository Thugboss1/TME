// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import java.util.function.ToIntFunction;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.rwtema.extrautils2.api.machine.MachineSlot;
import gnu.trove.map.TObjectIntMap;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.math.MathHelper;
import com.google.common.collect.Lists;
import javax.annotation.Nonnull;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Random;
import com.rwtema.extrautils2.utils.XURandom;
import java.util.Iterator;
import net.minecraft.enchantment.Enchantment;
import net.minecraftforge.oredict.OreDictionary;
import com.rwtema.extrautils2.compatibility.StackHelper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import java.util.Map;
import org.apache.commons.lang3.tuple.Pair;
import com.rwtema.extrautils2.api.machine.XUMachineEnchanter;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;

public class MechEnchantmentRecipe implements IMachineRecipe
{
    public final int processing_time;
    final EnchantType enchantType;
    final MachineSlotItem input;
    final MachineSlotItem input_lapis;
    final MachineSlotItem output;
    final List<ItemStack> ores;
    
    public MechEnchantmentRecipe(final int processing_time, final List<ItemStack> ores, final EnchantType enchantType) {
        this(enchantType, XUMachineEnchanter.INPUT, XUMachineEnchanter.INPUT_LAPIS, XUMachineEnchanter.OUTPUT, processing_time, ores);
    }
    
    public MechEnchantmentRecipe(final EnchantType enchantType, final MachineSlotItem input, final MachineSlotItem input_lapis, final MachineSlotItem output, final int processing_time, final List<ItemStack> ores) {
        this.enchantType = enchantType;
        this.input = input;
        this.input_lapis = input_lapis;
        this.output = output;
        this.processing_time = processing_time;
        this.ores = ores;
    }
    
    @Override
    public List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> getJEIInputItemExamples() {
        return (List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>>)ImmutableList.of((Object)Pair.of((Object)ImmutableMap.builder().put((Object)this.input, (Object)ImmutableList.of((Object)Items.field_151041_m, (Object)Items.field_151038_n, (Object)Items.field_151053_p, (Object)Items.field_151040_l, (Object)Items.field_151037_a, (Object)Items.field_151036_c, (Object)Items.field_151030_Z, (Object)Items.field_151028_Y, (Object)Items.field_151167_ab, (Object)Items.field_151165_aa, (Object)Items.field_151010_B, (Object)Items.field_151011_C, (Object[])new Item[] { Items.field_151006_E, (Item)Items.field_151171_ah, (Item)Items.field_151169_ag, (Item)Items.field_151151_aj, (Item)Items.field_151149_ai, Items.field_151048_u, Items.field_151047_v, Items.field_151056_x, (Item)Items.field_151163_ad, (Item)Items.field_151161_ac, (Item)Items.field_151175_af, (Item)Items.field_151173_ae }).stream().map(ItemStack::new).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList())).put((Object)this.input_lapis, (Object)this.ores).build(), (Object)ImmutableMap.of()));
    }
    
    @Override
    public boolean allowInputItem(final MachineSlotItem slot, final ItemStack stack, final Map<MachineSlotItem, ItemStack> existingItems, final Map<MachineSlotFluid, FluidStack> existingFluids) {
        return this.isValidStack(slot, stack);
    }
    
    private boolean isValidStack(final MachineSlotItem slot, final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return false;
        }
        if (slot == this.input_lapis) {
            for (final ItemStack ore : this.ores) {
                if (OreDictionary.itemMatches(ore, stack, false)) {
                    return true;
                }
            }
        }
        else if (slot == this.input) {
            if (stack.func_77973_b() == Items.field_151122_aG) {
                return true;
            }
            if (!stack.func_77956_u() || stack.func_77973_b().getItemEnchantability(stack) <= 0) {
                return false;
            }
            for (final Enchantment enchantment : Enchantment.field_185264_b) {
                if (!enchantment.func_185261_e() && enchantment.canApplyAtEnchantingTable(stack)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
    
    @Override
    public boolean allowInputFluid(final MachineSlotFluid slot, final FluidStack stack, final Map<MachineSlotItem, ItemStack> existingItems, final Map<MachineSlotFluid, FluidStack> existingFluids) {
        return false;
    }
    
    @Override
    public boolean matches(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.isValidStack(this.input_lapis, inputItems.get(this.input_lapis)) && this.isValidStack(this.input, inputItems.get(this.input));
    }
    
    @Override
    public Map<MachineSlotItem, ItemStack> getItemOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        ItemStack stack = inputItems.get(this.input).func_77946_l();
        final int level = 1;
        stack = this.enchant(stack, level, XURandom.rand);
        return (Map<MachineSlotItem, ItemStack>)ImmutableMap.of((Object)this.output, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Map<MachineSlotItem, ItemStack> getItemOutputsJEI(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        ItemStack stack = inputItems.get(this.input).func_77946_l();
        final long currentTimeMillis = System.currentTimeMillis() / 20000L + inputItems.get(this.input).hashCode();
        stack = this.enchant(stack, 1, new Random(currentTimeMillis));
        return (Map<MachineSlotItem, ItemStack>)ImmutableMap.of((Object)this.output, (Object)stack);
    }
    
    @Nonnull
    private ItemStack enchant(ItemStack stack, final int level, final Random random) {
        final List<Enchantment> list = this.buildList(stack, level, random);
        final boolean flag = stack.func_77973_b() == Items.field_151122_aG;
        if (flag) {
            stack = new ItemStack(Items.field_151134_bR);
        }
        for (final Enchantment enchantment : list) {
            if (flag) {
                final ItemEnchantedBook itemEnchantedBook = (ItemEnchantedBook)Items.field_151134_bR;
                ItemEnchantedBook.func_92115_a(stack, new EnchantmentData(enchantment, this.enchantType.getLevel.applyAsInt(enchantment)));
            }
            else {
                stack.func_77966_a(enchantment, this.enchantType.getLevel.applyAsInt(enchantment));
            }
        }
        return stack;
    }
    
    @Nonnull
    private List<Enchantment> buildList(final ItemStack stack, int level, final Random random) {
        final List<Enchantment> list = Lists.newArrayList();
        final Item item = stack.func_77973_b();
        final int i = item.getItemEnchantability(stack);
        if (i <= 0) {
            return list;
        }
        level = level + 1 + random.nextInt(i / 4 + 1) + random.nextInt(i / 4 + 1);
        final float mult = (random.nextFloat() + random.nextFloat() - 1.0f) * 0.15f;
        level = MathHelper.func_76125_a(Math.round(level + level * mult), 1, Integer.MAX_VALUE);
        final List<EnchantmentEntry> list2 = this.getEnchantmentDatas(stack);
        if (!list2.isEmpty()) {
            Enchantment enchantment = ((EnchantmentEntry)WeightedRandom.func_76271_a(random, (List)list2)).enchantment;
            list.add(enchantment);
            while (random.nextInt(50) <= level) {
                CompatHelper.removeIncompatibleEnchantments(list2, enchantment);
                if (list2.isEmpty()) {
                    break;
                }
                enchantment = ((EnchantmentEntry)WeightedRandom.func_76271_a(random, (List)list2)).enchantment;
                list.add(enchantment);
                level /= 2;
            }
        }
        return list;
    }
    
    @Nonnull
    private List<EnchantmentEntry> getEnchantmentDatas(final ItemStack stack) {
        final List<EnchantmentEntry> list = Lists.newArrayList();
        final boolean flag = stack.func_77973_b() == Items.field_151122_aG;
        for (final Enchantment enchantment : Enchantment.field_185264_b) {
            if (!enchantment.func_185261_e() && (enchantment.canApplyAtEnchantingTable(stack) || (flag && enchantment.isAllowedOnBooks()))) {
                list.add(new EnchantmentEntry(enchantment));
            }
        }
        return list;
    }
    
    @Override
    public Map<MachineSlotFluid, FluidStack> getFluidOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return (Map<MachineSlotFluid, FluidStack>)ImmutableMap.of();
    }
    
    @Override
    public int getEnergyOutput(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.processing_time * 2;
    }
    
    @Override
    public int getProcessingTime(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.processing_time;
    }
    
    @Override
    public TObjectIntMap<MachineSlot> getAmountToConsume(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final TObjectIntHashMap<MachineSlot> toConsume = (TObjectIntHashMap<MachineSlot>)new TObjectIntHashMap();
        toConsume.put((Object)this.input, 1);
        toConsume.put((Object)this.input_lapis, 1);
        return (TObjectIntMap<MachineSlot>)toConsume;
    }
    
    public enum EnchantType
    {
        LOWEST(Enchantment::func_77319_d), 
        HIGHEST(Enchantment::func_77325_b);
        
        final ToIntFunction<Enchantment> getLevel;
        
        private EnchantType(final ToIntFunction<Enchantment> getLevel) {
            this.getLevel = getLevel;
        }
    }
    
    public static class EnchantmentEntry extends WeightedRandom.Item
    {
        public final Enchantment enchantment;
        
        public EnchantmentEntry(final Enchantment enchantment) {
            super(getRarity(enchantment));
            this.enchantment = enchantment;
        }
        
        private static int getRarity(final Enchantment enchantment) {
            final float weight = (float)(100 * enchantment.func_77324_c().func_185270_a());
            final float v = 1.0f - MathHelper.func_76131_a((enchantment.func_77321_a(0) - 1) / 30.0f, 0.0f, 1.0f);
            return Math.max(1, (int)(v * weight));
        }
    }
}
