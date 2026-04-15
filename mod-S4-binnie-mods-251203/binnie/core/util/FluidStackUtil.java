// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import java.util.Collection;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;

public class FluidStackUtil
{
    public static String toString(final FluidStack fluidStack) {
        if (fluidStack == null) {
            return "null";
        }
        final NBTTagCompound tag = fluidStack.tag;
        return fluidStack.getFluid().getName() + ':' + fluidStack.amount + ((tag != null) ? (":" + fluidStack.tag) : "");
    }
    
    public static NonNullList<FluidStack> removeEqualFluids(final Collection<FluidStack> fluidsStacks) {
        final NonNullList<FluidStack> dedupedFluidStacks = (NonNullList<FluidStack>)NonNullList.func_191196_a();
        for (final FluidStack fluidStack : fluidsStacks) {
            if (!containsEqualFluid(dedupedFluidStacks, fluidStack)) {
                dedupedFluidStacks.add((Object)fluidStack);
            }
        }
        return dedupedFluidStacks;
    }
    
    public static boolean containsEqualFluid(final NonNullList<FluidStack> fluidStacks, final FluidStack query) {
        for (final FluidStack fluidStack : fluidStacks) {
            if (fluidStack.isFluidEqual(query)) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    public static ItemStack getContainer(final FluidStack fluidStack) {
        final ItemStack[] array;
        final ItemStack[] containers = array = new ItemStack[] { new ItemStack(Items.field_151069_bo), new ItemStack(Items.field_151133_ar) };
        for (final ItemStack container : array) {
            final IFluidHandlerItem fluidHandler = FluidUtil.getFluidHandler(container);
            if (fluidHandler != null && fluidHandler.fill(fluidStack, true) > 0) {
                return fluidHandler.getContainer();
            }
        }
        return null;
    }
}
