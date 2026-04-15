// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.recipes;

import java.util.Collection;
import javax.annotation.Nonnull;
import org.apache.commons.lang3.Validate;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.rwtema.extrautils2.api.machine.RecipeBuilder;
import javax.annotation.Nullable;
import gnu.trove.map.TObjectFloatMap;
import java.util.function.Predicate;
import java.util.Set;
import java.util.HashMap;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import org.apache.commons.lang3.tuple.Pair;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import gnu.trove.map.hash.TObjectFloatHashMap;
import com.rwtema.extrautils2.api.machine.MachineSlot;
import gnu.trove.map.TObjectIntMap;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import java.util.Map;
import com.rwtema.extrautils2.api.machine.Machine;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;

public class GenericMachineRecipe implements IMachineRecipe
{
    protected final Machine machine;
    protected final Map<MachineSlotItem, List<ItemStack>> inputItemStackMap;
    protected final Map<MachineSlotFluid, List<String>> inputFluidStackMap;
    protected final Map<MachineSlotItem, List<ItemStack>> outputItemStackMap;
    protected final Map<MachineSlotFluid, String> outputFluidStackMap;
    protected final TObjectIntMap<MachineSlot> inputAmountMap;
    protected final TObjectIntMap<MachineSlot> outputAmountMap;
    protected final TObjectFloatHashMap<MachineSlot> outputProbabilities;
    protected boolean hasMultipleOutputs;
    protected int energyOutput;
    protected int processingTime;
    
    public GenericMachineRecipe(final Machine machine, final Map<MachineSlotItem, List<ItemStack>> inputItemStackMap, final Map<MachineSlotFluid, List<String>> inputFluidStackMap, final Map<MachineSlotItem, List<ItemStack>> outputItemStackMap, final Map<MachineSlotFluid, String> outputFluidStackMap, final TObjectIntMap<MachineSlot> inputAmountMap, final TObjectIntMap<MachineSlot> outputAmountMap, final int processingTime, final int energyOutput, final TObjectFloatHashMap<MachineSlot> outputProbabilities) {
        this.machine = machine;
        this.inputItemStackMap = (Map<MachineSlotItem, List<ItemStack>>)ImmutableMap.copyOf((Map)inputItemStackMap);
        this.inputFluidStackMap = (Map<MachineSlotFluid, List<String>>)ImmutableMap.copyOf((Map)inputFluidStackMap);
        this.outputItemStackMap = (Map<MachineSlotItem, List<ItemStack>>)ImmutableMap.copyOf((Map)outputItemStackMap);
        this.outputFluidStackMap = (Map<MachineSlotFluid, String>)ImmutableMap.copyOf((Map)outputFluidStackMap);
        this.outputAmountMap = outputAmountMap;
        this.processingTime = processingTime;
        this.energyOutput = energyOutput;
        this.inputAmountMap = inputAmountMap;
        this.hasMultipleOutputs = !outputItemStackMap.values().stream().allMatch(itemStacks -> itemStacks.size() <= 1 && itemStacks instanceof ImmutableList);
        this.outputProbabilities = outputProbabilities;
    }
    
    @Override
    public List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> getJEIInputItemExamples() {
        if (!this.inputItemStackMap.isEmpty() && this.inputItemStackMap.values().stream().noneMatch(itemStacks -> itemStacks != null && !itemStacks.isEmpty())) {
            return (List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>>)ImmutableList.of();
        }
        if (!this.outputItemStackMap.isEmpty() && this.outputItemStackMap.values().stream().noneMatch(itemStacks -> itemStacks != null && !itemStacks.isEmpty())) {
            return (List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>>)ImmutableList.of();
        }
        if (!this.inputFluidStackMap.isEmpty() && this.inputFluidStackMap.values().stream().noneMatch(s -> s != null && s.stream().anyMatch(t -> t != null && FluidRegistry.isFluidRegistered(t)))) {
            return (List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>>)ImmutableList.of();
        }
        if (!this.outputFluidStackMap.isEmpty() && this.outputFluidStackMap.values().stream().noneMatch(s -> s != null && FluidRegistry.isFluidRegistered(s))) {
            return (List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>>)ImmutableList.of();
        }
        final ImmutableMap.Builder<MachineSlotFluid, List<FluidStack>> builder = (ImmutableMap.Builder<MachineSlotFluid, List<FluidStack>>)ImmutableMap.builder();
        this.inputFluidStackMap.forEach((machineSlotFluid, fluidStacks) -> {
            final int amount = this.inputAmountMap.get((Object)machineSlotFluid);
            builder.put((Object)machineSlotFluid, fluidStacks.stream().map(t -> FluidRegistry.isFluidRegistered(t) ? FluidRegistry.getFluidStack(t, amount) : null).collect(Collectors.toList()));
            return;
        });
        final ImmutableMap.Builder<MachineSlotItem, List<ItemStack>> builder2 = (ImmutableMap.Builder<MachineSlotItem, List<ItemStack>>)ImmutableMap.builder();
        this.inputItemStackMap.forEach((machineSlotItem, itemStacks) -> {
            final int amount2 = this.inputAmountMap.get((Object)machineSlotItem);
            final List<ItemStack> collect = (List<ItemStack>)itemStacks.stream().map(stack -> ItemHandlerHelper.copyStackWithSize(stack, amount)).collect(Collectors.toList());
            builder1.put((Object)machineSlotItem, (Object)collect);
            return;
        });
        return (List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>>)ImmutableList.of((Object)Pair.of((Object)builder2.build(), (Object)builder.build()));
    }
    
    @Override
    public boolean allowInputItem(final MachineSlotItem slot, final ItemStack stack, final Map<MachineSlotItem, ItemStack> existingItems, final Map<MachineSlotFluid, FluidStack> existingFluids) {
        return this.checkForValidOutput() && this.matchesSlotItem(slot, stack) && this.checkExistingItems(existingItems, existingFluids);
    }
    
    public boolean checkExistingItems(final Map<MachineSlotItem, ItemStack> existingItems, final Map<MachineSlotFluid, FluidStack> existingFluids) {
        for (final Map.Entry<MachineSlotItem, ItemStack> entry : existingItems.entrySet()) {
            if (StackHelper.isNonNull(entry.getValue()) && !this.matchesSlotItem(entry.getKey(), entry.getValue())) {
                return false;
            }
        }
        for (final Map.Entry<MachineSlotFluid, FluidStack> entry2 : existingFluids.entrySet()) {
            if (!this.matchesSlotFluid(entry2.getKey(), entry2.getValue())) {
                return false;
            }
        }
        return true;
    }
    
    public boolean matchesSlotItem(final MachineSlotItem slot, final ItemStack stack) {
        final List<ItemStack> stackList = this.inputItemStackMap.get(slot);
        if (slot.optional && stackList == null) {
            return true;
        }
        for (final ItemStack itemStack : stackList) {
            if (OreDictionary.itemMatches(stack, itemStack, false)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean allowInputFluid(final MachineSlotFluid slot, final FluidStack stack, final Map<MachineSlotItem, ItemStack> existingItems, final Map<MachineSlotFluid, FluidStack> existingFluids) {
        return this.checkForValidOutput() && this.matchesSlotFluid(slot, stack) && this.checkExistingItems(existingItems, existingFluids);
    }
    
    public boolean matchesSlotFluid(final MachineSlotFluid slot, final FluidStack stack) {
        if (stack != null && this.inputFluidStackMap.containsKey(slot)) {
            for (final String fluidName : this.inputFluidStackMap.get(slot)) {
                if (fluidName != null && fluidName.matches(stack.getFluid().getName())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean matches(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        if (!this.checkForValidOutput()) {
            return false;
        }
        for (final MachineSlotItem slotItem : this.machine.itemInputs) {
            final ItemStack stack = inputItems.get(slotItem);
            if (StackHelper.isNull(stack)) {
                if (!slotItem.optional || this.inputItemStackMap.get(slotItem) != null) {
                    return false;
                }
                continue;
            }
            else {
                if (!this.matchesSlotItem(slotItem, stack) || this.inputAmountMap.get((Object)slotItem) > StackHelper.getStacksize(stack)) {
                    return false;
                }
                continue;
            }
        }
        for (final MachineSlotFluid slotFluid : this.machine.fluidInputs) {
            final FluidStack stack2 = inputFluids.get(slotFluid);
            if (stack2 == null) {
                if (!slotFluid.optional || this.inputFluidStackMap.get(slotFluid) != null) {
                    return false;
                }
                continue;
            }
            else {
                if (!this.matchesSlotFluid(slotFluid, stack2) || this.inputAmountMap.get((Object)slotFluid) > stack2.amount) {
                    return false;
                }
                continue;
            }
        }
        return true;
    }
    
    private boolean checkForValidOutput() {
        return (this.outputItemStackMap.isEmpty() || !this.outputItemStackMap.values().stream().noneMatch(itemStacks -> itemStacks != null && !itemStacks.isEmpty())) && (this.outputFluidStackMap.isEmpty() || !this.outputFluidStackMap.values().stream().noneMatch(s -> s != null && FluidRegistry.isFluidRegistered(s)));
    }
    
    @Override
    public Map<MachineSlotItem, ItemStack> getItemOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final HashMap<MachineSlotItem, ItemStack> map = new HashMap<MachineSlotItem, ItemStack>();
        if (this.hasMultipleOutputs) {
            final Set<String> mods = inputItems.values().stream().filter(StackHelper::isNonNull).map(stack -> stack.func_77973_b().getRegistryName().func_110624_b()).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
            this.outputItemStackMap.forEach((machineSlotItem, itemStacks) -> {
                int size = this.outputAmountMap.get((Object)machineSlotItem);
                if (size < 0) {
                    size = 0;
                }
                ItemStack bestStack = StackHelper.empty();
                if (size > 0) {
                    itemStacks.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final ItemStack stack2 = iterator.next();
                        if (StackHelper.isNull(bestStack)) {
                            bestStack = stack2;
                        }
                        else {
                            final String resourceDomain = stack2.func_77973_b().getRegistryName().func_110624_b();
                            if ("minecraft".equals(resourceDomain) || mods.contains(resourceDomain)) {
                                bestStack = stack2;
                                break;
                            }
                            else {
                                continue;
                            }
                        }
                    }
                }
                map.put(machineSlotItem, this.makeSafe(ItemHandlerHelper.copyStackWithSize(bestStack, size)));
                return;
            });
        }
        else {
            this.outputItemStackMap.forEach((machineSlotItem, stack) -> {
                int size2 = this.outputAmountMap.get((Object)machineSlotItem);
                if (size2 < 0) {
                    size2 = 0;
                }
                map.put(machineSlotItem, this.makeSafe(ItemHandlerHelper.copyStackWithSize((ItemStack)stack.stream().findAny().orElse(null), size2)));
                return;
            });
        }
        return map;
    }
    
    private ItemStack makeSafe(final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return StackHelper.empty();
        }
        if (stack.func_77952_i() == 32767) {
            stack.func_77964_b(0);
        }
        return stack;
    }
    
    @Override
    public Map<MachineSlotFluid, FluidStack> getFluidOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final HashMap<MachineSlotFluid, FluidStack> map = new HashMap<MachineSlotFluid, FluidStack>();
        this.outputFluidStackMap.forEach((machineSlotFluid, s) -> {
            final FluidStack fluidStack = map.put(machineSlotFluid, (s != null && FluidRegistry.isFluidRegistered(s)) ? FluidRegistry.getFluidStack(s, this.outputAmountMap.get((Object)machineSlotFluid)) : null);
            return;
        });
        return map;
    }
    
    @Override
    public int getEnergyOutput(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.energyOutput;
    }
    
    @Override
    public int getProcessingTime(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.processingTime;
    }
    
    @Override
    public TObjectIntMap<MachineSlot> getAmountToConsume(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.inputAmountMap;
    }
    
    @Nullable
    @Override
    public TObjectFloatMap<MachineSlot> getProbabilityModifier(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return (TObjectFloatMap<MachineSlot>)this.outputProbabilities;
    }
    
    public static class Builder implements RecipeBuilder
    {
        protected final HashMap<MachineSlotItem, List<ItemStack>> inputItemStackMap;
        protected final HashMap<MachineSlotFluid, List<String>> inputFluidStackMap;
        protected final HashMap<MachineSlotItem, List<ItemStack>> outputItemStackMap;
        protected final HashMap<MachineSlotFluid, String> outputFluidStackMap;
        protected final TObjectIntHashMap<MachineSlot> inputAmountMap;
        protected final Machine machine;
        protected final TObjectIntMap<MachineSlot> outputAmountMap;
        protected final TObjectFloatHashMap<MachineSlot> outputProbabilities;
        protected int energy;
        protected int processingTime;
        
        public Builder(final Machine machine) {
            this.inputItemStackMap = new HashMap<MachineSlotItem, List<ItemStack>>();
            this.inputFluidStackMap = new HashMap<MachineSlotFluid, List<String>>();
            this.outputItemStackMap = new HashMap<MachineSlotItem, List<ItemStack>>();
            this.outputFluidStackMap = new HashMap<MachineSlotFluid, String>();
            this.inputAmountMap = (TObjectIntHashMap<MachineSlot>)new TObjectIntHashMap();
            this.outputAmountMap = (TObjectIntMap<MachineSlot>)new TObjectIntHashMap();
            this.outputProbabilities = (TObjectFloatHashMap<MachineSlot>)new TObjectFloatHashMap();
            this.machine = machine;
            this.energy = machine.defaultEnergy;
            this.processingTime = machine.defaultProcessingTime;
        }
        
        @Override
        public RecipeBuilder setEnergy(final int amount) {
            Validate.isTrue(amount >= 0);
            this.energy = amount;
            return this;
        }
        
        @Override
        public RecipeBuilder setProcessingTime(final int time) {
            Validate.isTrue(time > 0, "Negative/Zero processing times are not allowed %s", (long)time);
            this.processingTime = time;
            return this;
        }
        
        @Override
        public RecipeBuilder setRFRate(final int energy, final float rfRate) {
            this.setEnergy(energy);
            this.setProcessingTime((int)Math.ceil(energy / rfRate));
            return this;
        }
        
        @Override
        public RecipeBuilder setItemInput(@Nonnull final MachineSlotItem slot, @Nonnull final ItemStack input) {
            return this.setItemInput(slot, input, StackHelper.getStacksize(input));
        }
        
        @Override
        public RecipeBuilder setItemInput(@Nonnull final MachineSlotItem slot, @Nonnull final ItemStack input, final int n) {
            Validate.isTrue(n > 0, "n=%s must be positive", (long)n);
            this.inputItemStackMap.put(slot, (List<ItemStack>)ImmutableList.of((Object)input.func_77946_l()));
            this.inputAmountMap.put((Object)slot, n);
            return this;
        }
        
        @Override
        public RecipeBuilder setItemInput(@Nonnull final MachineSlotItem slot, @Nonnull final String string, final int n) {
            Validate.isTrue(n > 0, "n=%s must be positive", (long)n);
            this.inputItemStackMap.put(slot, (List<ItemStack>)OreDictionary.getOres(string));
            this.inputAmountMap.put((Object)slot, n);
            return this;
        }
        
        @Override
        public RecipeBuilder setItemInput(@Nonnull final MachineSlotItem slot, @Nonnull final List<ItemStack> stacks, final int n) {
            Validate.isTrue(n > 0, "n=%s must be positive", (long)n);
            this.inputItemStackMap.put(slot, stacks);
            this.inputAmountMap.put((Object)slot, n);
            return this;
        }
        
        @Override
        public RecipeBuilder setItemOutput(@Nonnull final MachineSlotItem slot, final ItemStack stack) {
            if (StackHelper.isNonNull(stack)) {
                this.outputItemStackMap.put(slot, (List<ItemStack>)ImmutableList.of((Object)stack));
                this.outputAmountMap.put((Object)slot, StackHelper.getStacksize(stack));
            }
            else {
                this.outputAmountMap.put((Object)slot, 0);
            }
            return this;
        }
        
        @Override
        public RecipeBuilder setItemOutput(final MachineSlotItem slot, final ItemStack stack, final int amount) {
            if (StackHelper.isNonNull(stack)) {
                this.outputItemStackMap.put(slot, (List<ItemStack>)ImmutableList.of((Object)stack));
                this.outputAmountMap.put((Object)slot, amount);
            }
            else {
                this.outputAmountMap.put((Object)slot, 0);
            }
            return this;
        }
        
        @Override
        public RecipeBuilder setItemOutput(@Nonnull final MachineSlotItem slot, @Nonnull final String oreName, final int amount) {
            this.outputItemStackMap.put(slot, (List<ItemStack>)OreDictionary.getOres(oreName));
            this.outputAmountMap.put((Object)slot, amount);
            return this;
        }
        
        @Override
        public RecipeBuilder setItemOutput(@Nonnull final MachineSlotItem slot, @Nonnull final List<ItemStack> ores, final int amount) {
            this.outputItemStackMap.put(slot, ores);
            this.outputAmountMap.put((Object)slot, amount);
            return this;
        }
        
        @Override
        public RecipeBuilder setFluidInputFluidName(@Nonnull final MachineSlotFluid slot, @Nonnull final String fluidName, final int n) {
            Validate.isTrue(n > 0, "n=%s must be positive", (long)n);
            this.inputFluidStackMap.put(slot, (List<String>)ImmutableList.of((Object)fluidName));
            this.inputAmountMap.put((Object)slot, n);
            return this;
        }
        
        @Override
        public RecipeBuilder setFluidInputFluidStack(@Nonnull final MachineSlotFluid slot, @Nonnull final FluidStack input) {
            return this.setFluidInputFluidStack(slot, input, input.amount);
        }
        
        @Override
        public RecipeBuilder setFluidInputFluidStack(@Nonnull final MachineSlotFluid slot, @Nonnull final FluidStack input, final int n) {
            Validate.isTrue(n > 0, "n=%s must be positive", (long)n);
            this.inputFluidStackMap.put(slot, (List<String>)ImmutableList.of((Object)input.getFluid().getName()));
            this.inputAmountMap.put((Object)slot, n);
            return this;
        }
        
        @Override
        public RecipeBuilder setFluidInputFluidNameList(@Nonnull final MachineSlotFluid slot, @Nonnull final List<String> fluidNames, final int n) {
            Validate.isTrue(n > 0, "n=%s must be positive", (long)n);
            this.inputAmountMap.put((Object)slot, n);
            this.inputFluidStackMap.put(slot, (List<String>)ImmutableList.copyOf((Collection)fluidNames));
            return this;
        }
        
        @Override
        public RecipeBuilder setFluidInputFluidStackList(@Nonnull final MachineSlotFluid slot, @Nonnull final List<FluidStack> stacks, final int n) {
            Validate.isTrue(n > 0, "n=%s must be positive", (long)n);
            this.inputFluidStackMap.put(slot, stacks.stream().map(t -> t.getFluid().getName()).collect((Collector<? super Object, ?, List<String>>)Collectors.toList()));
            this.inputAmountMap.put((Object)slot, n);
            return this;
        }
        
        @Override
        public RecipeBuilder setFluidOutput(@Nonnull final MachineSlotFluid slot, final FluidStack stack) {
            return this.setFluidOutput(slot, stack, stack.amount);
        }
        
        @Override
        public RecipeBuilder setFluidOutput(@Nonnull final MachineSlotFluid slot, final FluidStack stack, final int amount) {
            return this.setFluidOutput(slot, stack.getFluid().getName(), amount);
        }
        
        @Override
        public RecipeBuilder setFluidOutput(@Nonnull final MachineSlotFluid slot, final String name, final int amount) {
            this.outputFluidStackMap.put(slot, name);
            this.outputAmountMap.put((Object)slot, amount);
            return this;
        }
        
        @Override
        public RecipeBuilder setProbability(@Nonnull final MachineSlot outputSlot, final float probability) {
            this.outputProbabilities.put((Object)outputSlot, probability);
            return this;
        }
        
        @Override
        public IMachineRecipe build() {
            if (this.processingTime < 0) {
                throw new IllegalArgumentException("processing time not set and has no default");
            }
            if (this.energy < 0) {
                throw new IllegalArgumentException("energy not set and has no default");
            }
            for (final MachineSlotItem slotItem : this.machine.itemInputs) {
                if (slotItem.optional) {
                    continue;
                }
                Validate.isTrue(this.inputItemStackMap.containsKey(slotItem), "Slot %s has no input", new Object[] { slotItem });
                Validate.isTrue(this.inputAmountMap.containsKey((Object)slotItem), "Slot %s was not assigned an amount", new Object[] { slotItem });
            }
            for (final MachineSlotFluid slotFluid : this.machine.fluidInputs) {
                if (slotFluid.optional) {
                    continue;
                }
                Validate.isTrue(this.inputFluidStackMap.containsKey(slotFluid), "Slot %s has no input", new Object[] { slotFluid });
                Validate.isTrue(this.inputAmountMap.containsKey((Object)slotFluid), "Slot %s was not assigned an amount", new Object[] { slotFluid });
            }
            for (final MachineSlotItem slotItem : this.machine.itemOutputs) {
                if (slotItem.optional) {
                    continue;
                }
                Validate.isTrue(this.outputItemStackMap.containsKey(slotItem), "Slot %s has no output", new Object[] { slotItem });
            }
            for (final MachineSlotFluid slotFluid : this.machine.fluidOutputs) {
                if (slotFluid.optional) {
                    continue;
                }
                Validate.isTrue(this.outputFluidStackMap.containsKey(slotFluid), "Slot %s has no output", new Object[] { slotFluid });
            }
            return this.getGenericMachineRecipe(this.machine, this.inputItemStackMap, this.inputFluidStackMap, this.outputItemStackMap, this.outputFluidStackMap, this.inputAmountMap, this.processingTime, this.energy, this.outputAmountMap, this.outputProbabilities);
        }
        
        @Nonnull
        @Override
        public Machine getMachine() {
            return this.machine;
        }
        
        @Nonnull
        protected GenericMachineRecipe getGenericMachineRecipe(final Machine machine, final HashMap<MachineSlotItem, List<ItemStack>> inputItemStackMap, final HashMap<MachineSlotFluid, List<String>> inputFluidStackMap, final Map<MachineSlotItem, List<ItemStack>> outputItemStackMap, final HashMap<MachineSlotFluid, String> outputFluidStackMap, final TObjectIntHashMap<MachineSlot> amount, final int processingTime, final int energyOutput, final TObjectIntMap<MachineSlot> outputAmountMap, final TObjectFloatHashMap<MachineSlot> outputProbabilities) {
            return new GenericMachineRecipe(machine, inputItemStackMap, inputFluidStackMap, outputItemStackMap, outputFluidStackMap, (TObjectIntMap<MachineSlot>)amount, outputAmountMap, processingTime, energyOutput, outputProbabilities);
        }
    }
}
