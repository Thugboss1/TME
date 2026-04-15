// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;

public interface IMultiblockRecipe
{
    List<IngredientStack> getItemInputs();
    
    default boolean shouldCheckItemAvailability() {
        return true;
    }
    
    List<FluidStack> getFluidInputs();
    
    NonNullList<ItemStack> getItemOutputs();
    
    default NonNullList<ItemStack> getActualItemOutputs(final TileEntity tile) {
        return this.getItemOutputs();
    }
    
    List<FluidStack> getFluidOutputs();
    
    default ItemStack getDisplayStack(final ItemStack input) {
        for (final IngredientStack ingr : this.getItemInputs()) {
            if (ingr.matchesItemStack(input)) {
                return Utils.copyStackWithAmount(input, ingr.inputSize);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    default List<FluidStack> getActualFluidOutputs(final TileEntity tile) {
        return this.getFluidOutputs();
    }
    
    int getTotalProcessTime();
    
    int getTotalProcessEnergy();
    
    int getMultipleProcessTicks();
    
    NBTTagCompound writeToNBT(final NBTTagCompound p0);
}
