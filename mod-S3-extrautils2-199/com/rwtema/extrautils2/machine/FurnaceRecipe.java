// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.init.Items;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import java.util.Map;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.crafting.BurnList;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import com.rwtema.extrautils2.api.machine.XUMachineGenerators;

public abstract class FurnaceRecipe extends EnergyBaseRecipe
{
    public FurnaceRecipe() {
        super(XUMachineGenerators.INPUT_ITEM);
    }
    
    @Nonnull
    @Override
    public Collection<ItemStack> getInputValues() {
        return BurnList.getStacks(false);
    }
    
    @Override
    public List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> getJEIInputItemExamples() {
        final List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> list = new ArrayList<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>>();
        list.add((Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>)Pair.of((Object)ImmutableMap.of((Object)this.inputSlot, (Object)BurnList.getStacks(false)), (Object)ImmutableMap.of()));
        return list;
    }
    
    @Override
    public int getEnergyOutput(@Nonnull final ItemStack itemStack) {
        if (itemStack.func_77973_b() == Items.field_151129_at) {
            return 0;
        }
        return TileEntityFurnace.func_145952_a(itemStack) * 10;
    }
}
