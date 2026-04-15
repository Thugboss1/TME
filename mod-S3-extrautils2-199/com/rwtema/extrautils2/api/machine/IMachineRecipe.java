// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

import javax.annotation.Nullable;
import gnu.trove.map.TObjectFloatMap;
import java.util.HashMap;
import gnu.trove.map.TObjectIntMap;
import net.minecraftforge.fluids.FluidStack;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.common.ForgeHooks;
import com.google.common.collect.ImmutableMap;
import net.minecraft.item.ItemStack;
import java.util.Map;

public interface IMachineRecipe
{
    default Map<MachineSlotItem, ItemStack> getVanillaContainerItems(final Map<MachineSlotItem, ItemStack> inputItems) {
        final ImmutableMap.Builder<MachineSlotItem, ItemStack> builder = (ImmutableMap.Builder<MachineSlotItem, ItemStack>)ImmutableMap.builder();
        for (final Map.Entry<MachineSlotItem, ItemStack> entry : inputItems.entrySet()) {
            final ItemStack container = ForgeHooks.getContainerItem((ItemStack)entry.getValue());
            if (StackHelper.isNonNull(container)) {
                builder.put((Object)entry.getKey(), (Object)container);
            }
        }
        return (Map<MachineSlotItem, ItemStack>)builder.build();
    }
    
    List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> getJEIInputItemExamples();
    
    boolean allowInputItem(final MachineSlotItem p0, final ItemStack p1, final Map<MachineSlotItem, ItemStack> p2, final Map<MachineSlotFluid, FluidStack> p3);
    
    boolean allowInputFluid(final MachineSlotFluid p0, final FluidStack p1, final Map<MachineSlotItem, ItemStack> p2, final Map<MachineSlotFluid, FluidStack> p3);
    
    boolean matches(final Map<MachineSlotItem, ItemStack> p0, final Map<MachineSlotFluid, FluidStack> p1);
    
    Map<MachineSlotItem, ItemStack> getItemOutputs(final Map<MachineSlotItem, ItemStack> p0, final Map<MachineSlotFluid, FluidStack> p1);
    
    Map<MachineSlotFluid, FluidStack> getFluidOutputs(final Map<MachineSlotItem, ItemStack> p0, final Map<MachineSlotFluid, FluidStack> p1);
    
    int getEnergyOutput(final Map<MachineSlotItem, ItemStack> p0, final Map<MachineSlotFluid, FluidStack> p1);
    
    int getProcessingTime(final Map<MachineSlotItem, ItemStack> p0, final Map<MachineSlotFluid, FluidStack> p1);
    
    default float getEnergyRate(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.getEnergyOutput(inputItems, inputFluids) / (float)this.getProcessingTime(inputItems, inputFluids);
    }
    
    TObjectIntMap<MachineSlot> getAmountToConsume(final Map<MachineSlotItem, ItemStack> p0, final Map<MachineSlotFluid, FluidStack> p1);
    
    default Map<MachineSlotItem, ItemStack> getContainerItems(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final Map<MachineSlotItem, ItemStack> map = new HashMap<MachineSlotItem, ItemStack>();
        for (final Map.Entry<MachineSlotItem, ItemStack> entry : inputItems.entrySet()) {
            map.put(entry.getKey(), ForgeHooks.getContainerItem((ItemStack)entry.getValue()));
        }
        return map;
    }
    
    @Nullable
    default TObjectFloatMap<MachineSlot> getProbabilityModifier(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return null;
    }
    
    default Map<MachineSlotItem, ItemStack> getItemOutputsJEI(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.getItemOutputs(inputItems, inputFluids);
    }
    
    default Map<MachineSlotFluid, FluidStack> getFluidOutputsJEI(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return this.getFluidOutputs(inputItems, inputFluids);
    }
}
