// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.recipes;

import javax.annotation.Nonnull;
import java.util.Collections;
import java.util.Collection;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import net.minecraft.item.ItemStack;
import java.util.Map;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;

public abstract class SingleItemStackToFluidStackRecipeCached extends SingleInputStackMatchRecipeCached
{
    public SingleItemStackToFluidStackRecipeCached(final MachineSlotItem inputSlot) {
        super(inputSlot);
    }
    
    @Override
    public Map<MachineSlotItem, ItemStack> getItemOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return (Map<MachineSlotItem, ItemStack>)ImmutableMap.of();
    }
    
    @Override
    public Map<MachineSlotFluid, FluidStack> getFluidOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return null;
    }
    
    @Nonnull
    @Override
    public Collection<ItemStack> getInputValues() {
        return (Collection<ItemStack>)Collections.emptyList();
    }
    
    @Override
    public boolean matches(final ItemStack stack) {
        return false;
    }
}
