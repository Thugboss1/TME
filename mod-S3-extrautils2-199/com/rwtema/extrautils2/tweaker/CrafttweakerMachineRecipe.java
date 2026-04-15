// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tweaker;

import gnu.trove.map.hash.TObjectIntHashMap;
import gnu.trove.map.TObjectIntMap;
import javax.annotation.Nullable;
import gnu.trove.map.hash.TObjectFloatHashMap;
import gnu.trove.map.TObjectFloatMap;
import crafttweaker.api.player.IPlayer;
import net.minecraft.util.ResourceLocation;
import java.util.function.Predicate;
import java.util.Objects;
import net.minecraftforge.registries.IForgeRegistryEntry;
import java.util.Set;
import java.util.HashMap;
import com.google.common.collect.UnmodifiableIterator;
import com.rwtema.extrautils2.compatibility.StackHelper;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import com.google.common.collect.ImmutableList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import com.google.common.collect.Iterables;
import java.util.Iterator;
import com.rwtema.extrautils2.api.machine.MachineSlot;
import crafttweaker.api.item.IIngredient;
import java.util.Map;
import com.rwtema.extrautils2.api.machine.Machine;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;

public class CrafttweakerMachineRecipe implements IMachineRecipe
{
    public final Machine machine;
    public final Map<String, IIngredient> inputs;
    public final Map<String, IIngredient> outputs;
    public final Map<String, Float> probabilities;
    public final int processingTime;
    public final int energy;
    
    public CrafttweakerMachineRecipe(final Machine machine, final Map<String, IIngredient> inputs, final Map<String, IIngredient> outputs, final Map<String, Float> probabilities, final int energy, final int processingTime) {
        this.machine = machine;
        this.inputs = inputs;
        this.outputs = outputs;
        this.probabilities = probabilities;
        this.processingTime = processingTime;
        this.energy = energy;
    }
    
    public <S extends MachineSlot> S getSlot(final String s, final Iterable<S> slotList) {
        for (final S s2 : slotList) {
            if (s2.name.equals(s)) {
                return s2;
            }
        }
        throw new IllegalStateException();
    }
    
    public MachineSlot getInputSlot(final String s) {
        return this.getSlot(s, (Iterable<MachineSlot>)Iterables.concat((Iterable)this.machine.itemInputs, (Iterable)this.machine.fluidInputs));
    }
    
    public MachineSlot getOutputSlot(final String s) {
        return this.getSlot(s, (Iterable<MachineSlot>)Iterables.concat((Iterable)this.machine.itemOutputs, (Iterable)this.machine.fluidOutputs));
    }
    
    @Override
    public List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> getJEIInputItemExamples() {
        final ImmutableMap.Builder<MachineSlotFluid, List<FluidStack>> fluidBuilder = (ImmutableMap.Builder<MachineSlotFluid, List<FluidStack>>)ImmutableMap.builder();
        final ImmutableMap.Builder<MachineSlotItem, List<ItemStack>> itemBuilder = (ImmutableMap.Builder<MachineSlotItem, List<ItemStack>>)ImmutableMap.builder();
        this.inputs.forEach((slot, ingredient) -> {
            final MachineSlot inputSlot = this.getInputSlot(slot);
            if (inputSlot instanceof MachineSlotItem) {
                final List<IItemStack> items = ingredient.getItems();
                if (items != null) {
                    itemBuilder.put((Object)inputSlot, (Object)items.stream().map((Function<? super Object, ?>)XUTweaker::createItemStack).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
            }
            else if (inputSlot instanceof MachineSlotFluid) {
                final List<ILiquidStack> liquids = ingredient.getLiquids();
                if (liquids != null) {
                    fluidBuilder.put((Object)inputSlot, (Object)liquids.stream().map((Function<? super Object, ?>)XUTweaker::createFluidStack).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
            }
            return;
        });
        return (List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>>)ImmutableList.of((Object)Pair.of((Object)itemBuilder.build(), (Object)fluidBuilder.build()));
    }
    
    @Override
    public boolean allowInputItem(final MachineSlotItem slot, final ItemStack stack, final Map<MachineSlotItem, ItemStack> existingItems, final Map<MachineSlotFluid, FluidStack> existingFluids) {
        return this.matchesSlotItem(slot, stack) && this.checkExistingItems(existingItems, existingFluids);
    }
    
    @Override
    public boolean allowInputFluid(final MachineSlotFluid slot, final FluidStack stack, final Map<MachineSlotItem, ItemStack> existingItems, final Map<MachineSlotFluid, FluidStack> existingFluids) {
        return this.matchesSlotFluid(slot, stack) && this.checkExistingItems(existingItems, existingFluids);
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
    
    public boolean matchesSlotFluid(final MachineSlotFluid slot, final FluidStack stack) {
        if (stack == null || !this.inputs.containsKey(slot.name)) {
            return false;
        }
        final IIngredient iIngredient = this.inputs.get(slot.name);
        return iIngredient.matches(XUTweaker.getILiquidStack(stack));
    }
    
    public boolean matchesSlotItem(final MachineSlotItem slot, final ItemStack stack) {
        if (stack == null || !this.inputs.containsKey(slot.name)) {
            return false;
        }
        final IIngredient iIngredient = this.inputs.get(slot.name);
        return iIngredient.matches(XUTweaker.getIItemStack(stack));
    }
    
    @Override
    public boolean matches(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        for (final MachineSlotItem slotItem : this.machine.itemInputs) {
            final ItemStack stack = inputItems.get(slotItem);
            if (StackHelper.isNull(stack)) {
                if (!slotItem.optional || this.inputs.containsKey(slotItem.name)) {
                    return false;
                }
                continue;
            }
            else {
                if (!this.matchesSlotItem(slotItem, stack) || this.getAmountToConsume(slotItem) > StackHelper.getStacksize(stack)) {
                    return false;
                }
                continue;
            }
        }
        for (final MachineSlotFluid slotFluid : this.machine.fluidInputs) {
            final FluidStack stack2 = inputFluids.get(slotFluid);
            if (stack2 == null) {
                if (!slotFluid.optional || this.inputs.containsKey(slotFluid.name)) {
                    return false;
                }
                continue;
            }
            else {
                if (!this.matchesSlotFluid(slotFluid, stack2) || this.getAmountToConsume(slotFluid) > stack2.amount) {
                    return false;
                }
                continue;
            }
        }
        return true;
    }
    
    private int getAmountToConsume(final MachineSlot slot) {
        final IIngredient iIngredient = this.inputs.get(slot.name);
        if (iIngredient == null) {
            return 1;
        }
        return iIngredient.getAmount();
    }
    
    @Override
    public Map<MachineSlotItem, ItemStack> getItemOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final HashMap<MachineSlotItem, ItemStack> map = new HashMap<MachineSlotItem, ItemStack>();
        this.outputs.forEach((s, ingredient) -> {
            final MachineSlot outputSlot = this.getOutputSlot(s);
            if (outputSlot instanceof MachineSlotItem) {
                final List<IItemStack> items = ingredient.getItems();
                if (items != null && !items.isEmpty()) {
                    ItemStack stack;
                    if (items.size() == 1) {
                        stack = XUTweaker.createItemStack(items.iterator().next());
                    }
                    else {
                        stack = ItemStack.field_190927_a;
                        final Set<String> collect = inputItems.values().stream().map((Function<? super Object, ?>)ItemStack::func_77973_b).map((Function<? super Object, ?>)IForgeRegistryEntry.Impl::getRegistryName).filter(Objects::nonNull).map((Function<? super Object, ?>)ResourceLocation::func_110624_b).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
                        items.iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final IItemStack item = iterator.next();
                            stack = XUTweaker.createItemStack(item);
                            if (collect.contains(Objects.requireNonNull(stack.func_77973_b().getRegistryName()).func_110624_b())) {
                                break;
                            }
                        }
                    }
                    map.put(outputSlot, Objects.requireNonNull(stack));
                }
            }
            return;
        });
        return map;
    }
    
    @Override
    public Map<MachineSlotFluid, FluidStack> getFluidOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final HashMap<MachineSlotFluid, FluidStack> map = new HashMap<MachineSlotFluid, FluidStack>();
        this.outputs.forEach((s, ingredient) -> {
            final MachineSlot outputSlot = this.getOutputSlot(s);
            if (outputSlot instanceof MachineSlotFluid) {
                final List<ILiquidStack> liquids = ingredient.getLiquids();
                if (liquids != null && !liquids.isEmpty()) {
                    final FluidStack stack = XUTweaker.createFluidStack(liquids.iterator().next());
                    map.put(outputSlot, stack);
                }
            }
            return;
        });
        return map;
    }
    
    @Override
    public int getEnergyOutput(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.energy;
    }
    
    @Override
    public int getProcessingTime(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.processingTime;
    }
    
    @Override
    public Map<MachineSlotItem, ItemStack> getContainerItems(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final Map<MachineSlotItem, ItemStack> map = new HashMap<MachineSlotItem, ItemStack>();
        this.machine.itemInputs.forEach(slot -> {
            final ItemStack itemStack = map.put(slot, ItemStack.field_190927_a);
            return;
        });
        for (final Map.Entry<MachineSlotItem, ItemStack> entry : inputItems.entrySet()) {
            final IIngredient iIngredient = this.inputs.get(entry.getKey().name);
            if (iIngredient != null && iIngredient.hasTransformers() && iIngredient instanceof IItemStack) {
                final IItemStack iItemStack = iIngredient.applyTransform((IItemStack)iIngredient, (IPlayer)null);
                if (iItemStack == null) {
                    continue;
                }
                map.put(entry.getKey(), XUTweaker.createItemStack(iItemStack));
            }
        }
        return map;
    }
    
    @Nullable
    @Override
    public TObjectFloatMap<MachineSlot> getProbabilityModifier(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final TObjectFloatMap<MachineSlot> map = (TObjectFloatMap<MachineSlot>)new TObjectFloatHashMap();
        this.probabilities.forEach((name, chance) -> map.put((Object)this.getOutputSlot(name), (float)chance));
        return map;
    }
    
    @Override
    public TObjectIntMap<MachineSlot> getAmountToConsume(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final TObjectIntMap<MachineSlot> map = (TObjectIntMap<MachineSlot>)new TObjectIntHashMap();
        inputItems.keySet().forEach(s -> map.put((Object)s, 1));
        inputFluids.keySet().forEach(s -> map.put((Object)s, 1));
        this.inputs.forEach((k, i) -> {
            final MachineSlot inputSlot = this.getInputSlot(k);
            map.put((Object)inputSlot, i.getAmount());
            return;
        });
        return map;
    }
}
