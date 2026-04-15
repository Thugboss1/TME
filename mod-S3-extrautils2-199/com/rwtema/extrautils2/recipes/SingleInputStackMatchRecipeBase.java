// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.recipes;

import javax.annotation.Nullable;
import net.minecraftforge.common.ForgeHooks;
import java.util.HashMap;
import gnu.trove.map.TObjectIntMap;
import javax.annotation.Nonnull;
import java.util.Collection;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableList;
import java.util.function.Predicate;
import com.rwtema.extrautils2.compatibility.StackHelper;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import net.minecraft.item.ItemStack;
import java.util.Map;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import com.rwtema.extrautils2.api.machine.MachineSlot;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;

public abstract class SingleInputStackMatchRecipeBase implements IMachineRecipe
{
    public final MachineSlotItem inputSlot;
    final TObjectIntHashMap<MachineSlot> amount;
    
    public SingleInputStackMatchRecipeBase(final MachineSlotItem inputSlot) {
        this.inputSlot = inputSlot;
        (this.amount = (TObjectIntHashMap<MachineSlot>)new TObjectIntHashMap()).put((Object)this.inputSlot, 1);
    }
    
    @Override
    public List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> getJEIInputItemExamples() {
        final List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> list = new ArrayList<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>>();
        final Collection<ItemStack> values = this.getInputValues();
        values.stream().filter(StackHelper::isNonNull).forEach(stack -> list.add(Pair.of((Object)ImmutableMap.of((Object)this.inputSlot, (Object)ImmutableList.of((Object)stack)), (Object)ImmutableMap.of())));
        return list;
    }
    
    @Nonnull
    public abstract Collection<ItemStack> getInputValues();
    
    public abstract boolean matches(final ItemStack p0);
    
    @Override
    public boolean allowInputFluid(final MachineSlotFluid slot, final FluidStack stack, final Map<MachineSlotItem, ItemStack> existingItems, final Map<MachineSlotFluid, FluidStack> existingFluids) {
        return false;
    }
    
    @Override
    public TObjectIntMap<MachineSlot> getAmountToConsume(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return (TObjectIntMap<MachineSlot>)this.amount;
    }
    
    @Override
    public Map<MachineSlotItem, ItemStack> getContainerItems(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final Map<MachineSlotItem, ItemStack> map = new HashMap<MachineSlotItem, ItemStack>();
        map.put(this.inputSlot, this.getContainer(inputItems.get(this.inputSlot)));
        return map;
    }
    
    @Nullable
    public ItemStack getContainer(final ItemStack stack) {
        return ForgeHooks.getContainerItem(stack);
    }
    
    @Override
    public boolean allowInputItem(final MachineSlotItem slot, final ItemStack stack, final Map<MachineSlotItem, ItemStack> existingItems, final Map<MachineSlotFluid, FluidStack> existingFluids) {
        return this.matches(stack);
    }
    
    @Override
    public boolean matches(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final ItemStack stack = inputItems.get(this.inputSlot);
        return this.matches(stack);
    }
}
