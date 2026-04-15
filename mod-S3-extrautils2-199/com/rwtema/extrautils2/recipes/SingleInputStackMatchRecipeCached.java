// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.recipes;

import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import java.util.Map;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import java.util.HashMap;

public abstract class SingleInputStackMatchRecipeCached extends SingleInputStackMatchRecipeBase
{
    HashMap<ItemRef, Boolean> matchingCache;
    
    public SingleInputStackMatchRecipeCached(final MachineSlotItem inputSlot) {
        super(inputSlot);
        this.matchingCache = new HashMap<ItemRef, Boolean>();
    }
    
    @Override
    public boolean allowInputItem(final MachineSlotItem slot, final ItemStack stack, final Map<MachineSlotItem, ItemStack> existingItems, final Map<MachineSlotFluid, FluidStack> existingFluids) {
        return this.matchingCache.computeIfAbsent(ItemRef.wrapCrafting(stack), key -> this.matches(key.createItemStack(1)));
    }
    
    @Override
    public boolean matches(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final ItemStack stack = inputItems.get(this.inputSlot);
        return this.matchingCache.computeIfAbsent(ItemRef.wrap(stack), key -> this.matches(key.createItemStack(1)));
    }
}
