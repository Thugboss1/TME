// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.recipes;

import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import java.util.Map;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import java.util.HashMap;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;

public abstract class SingleInputStackToStackRecipeCached extends SingleInputStackMatchRecipeCached
{
    public final MachineSlotItem slotOutput;
    HashMap<ItemRef, ItemStack> cache;
    
    protected SingleInputStackToStackRecipeCached(final MachineSlotItem inputSlot, final MachineSlotItem slotOutput) {
        super(inputSlot);
        this.cache = new HashMap<ItemRef, ItemStack>();
        this.slotOutput = slotOutput;
    }
    
    @Override
    public boolean matches(final ItemStack stack) {
        return StackHelper.isNonNull(this.getCachedResult(stack));
    }
    
    public ItemStack getCachedResult(final ItemStack stack) {
        if (StackHelper.isNull(stack) || stack.func_77973_b() == StackHelper.nullItem()) {
            return StackHelper.empty();
        }
        final ItemRef wrap = ItemRef.wrapCrafting(stack);
        return this.cache.computeIfAbsent(wrap, key -> this.getResult(key.createItemStack(1)));
    }
    
    public abstract ItemStack getResult(@Nonnull final ItemStack p0);
    
    @Override
    public Map<MachineSlotItem, ItemStack> getItemOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final ItemStack stack = inputItems.get(this.inputSlot);
        final ItemStack itemstack = this.getCachedResult(stack);
        if (StackHelper.isNull(itemstack)) {
            return (Map<MachineSlotItem, ItemStack>)ImmutableMap.of();
        }
        return (Map<MachineSlotItem, ItemStack>)ImmutableMap.of((Object)this.slotOutput, (Object)itemstack.func_77946_l());
    }
    
    @Override
    public Map<MachineSlotFluid, FluidStack> getFluidOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return (Map<MachineSlotFluid, FluidStack>)ImmutableMap.of();
    }
}
