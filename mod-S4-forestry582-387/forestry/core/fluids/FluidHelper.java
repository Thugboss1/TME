// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.fluids;

import net.minecraftforge.fluids.FluidActionResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public final class FluidHelper
{
    private FluidHelper() {
    }
    
    public static boolean areFluidStacksEqual(@Nullable final FluidStack fluidStack1, @Nullable final FluidStack fluidStack2) {
        if (fluidStack1 == null) {
            return fluidStack2 == null;
        }
        return fluidStack1.isFluidStackIdentical(fluidStack2);
    }
    
    public static boolean canAcceptFluid(final World world, final BlockPos pos, final EnumFacing facing, final FluidStack fluid) {
        final IFluidHandler capability = FluidUtil.getFluidHandler(world, pos, facing);
        if (capability != null) {
            if (capability.getTankProperties() == null) {
                throw new NullPointerException("The fluid handler " + capability.toString() + " returns null in the method getTankProperties, this is not allowed, please report that to the author of the mod from that the handler is.");
            }
            for (final IFluidTankProperties tankProperties : capability.getTankProperties()) {
                if (tankProperties.canFillFluidType(fluid)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static FillStatus fillContainers(final IFluidHandler fluidHandler, final IInventory inv, final int inputSlot, final int outputSlot, final Fluid fluidToFill, final boolean doFill) {
        return fillContainers(fluidHandler, inv, inputSlot, outputSlot, fluidToFill, getEmptyContainer(inv.func_70301_a(inputSlot)), doFill);
    }
    
    public static FillStatus fillContainers(final IFluidHandler fluidHandler, final IInventory inv, final int inputSlot, final int outputSlot, final Fluid fluidToFill, ItemStack emptyStack, final boolean doFill) {
        final ItemStack input = inv.func_70301_a(inputSlot);
        if (input.func_190926_b()) {
            return FillStatus.INVALID_INPUT;
        }
        final ItemStack output = inv.func_70301_a(outputSlot);
        ItemStack filled = input.func_77946_l();
        filled.func_190920_e(1);
        if (emptyStack.func_190926_b()) {
            emptyStack = filled;
        }
        final IFluidHandlerItem fluidFilledHandler = FluidUtil.getFluidHandler(filled);
        final IFluidHandlerItem fluidEmptyHandler = FluidUtil.getFluidHandler(emptyStack);
        if (fluidFilledHandler == null || fluidEmptyHandler == null) {
            return FillStatus.INVALID_INPUT;
        }
        final int containerEmptyCapacity = fluidEmptyHandler.fill(new FluidStack(fluidToFill, Integer.MAX_VALUE), false);
        final int containerCapacity = fluidFilledHandler.fill(new FluidStack(fluidToFill, Integer.MAX_VALUE), false);
        if (containerCapacity <= 0 && containerEmptyCapacity <= 0) {
            return FillStatus.INVALID_INPUT;
        }
        final FluidStack canDrain = fluidHandler.drain(new FluidStack(fluidToFill, containerCapacity), false);
        if (canDrain == null || canDrain.amount == 0) {
            return FillStatus.NO_FLUID;
        }
        if (fluidFilledHandler.fill(canDrain, true) <= 0) {
            return FillStatus.NO_FLUID;
        }
        final FluidStack fluidInContainer = fluidFilledHandler.drain(Integer.MAX_VALUE, false);
        if (fluidInContainer == null) {
            return FillStatus.INVALID_INPUT;
        }
        filled = fluidFilledHandler.getContainer();
        final boolean moveToOutput = fluidInContainer.amount >= containerCapacity;
        if (moveToOutput) {
            if (!output.func_190926_b() && (output.func_190916_E() >= output.func_77976_d() || !ItemStackUtil.areItemStacksEqualIgnoreCount(filled, output))) {
                return FillStatus.NO_SPACE;
            }
        }
        else if (input.func_190916_E() > 1) {
            return FillStatus.NO_SPACE;
        }
        if (doFill) {
            fluidHandler.drain(canDrain, true);
            if (moveToOutput) {
                if (output.func_190926_b()) {
                    inv.func_70299_a(outputSlot, filled);
                }
                else {
                    output.func_190917_f(1);
                }
                inv.func_70298_a(inputSlot, 1);
            }
            else {
                inv.func_70299_a(inputSlot, filled);
            }
        }
        return FillStatus.SUCCESS;
    }
    
    public static boolean drainContainers(final IFluidHandler fluidHandler, final IInventory inv, final int inputSlot) {
        final ItemStack input = inv.func_70301_a(inputSlot);
        if (input.func_190926_b()) {
            return false;
        }
        final FluidActionResult fluidActionSimulated = FluidUtil.tryEmptyContainer(input, fluidHandler, 1000, (EntityPlayer)null, false);
        if (!fluidActionSimulated.isSuccess()) {
            return false;
        }
        final ItemStack drainedItemSimulated = fluidActionSimulated.getResult();
        if (input.func_190916_E() == 1 || drainedItemSimulated.func_190926_b()) {
            final FluidActionResult fluidActionResult = FluidUtil.tryEmptyContainer(input, fluidHandler, 1000, (EntityPlayer)null, true);
            if (fluidActionResult.isSuccess()) {
                final ItemStack drainedItem = fluidActionResult.getResult();
                if (!drainedItem.func_190926_b()) {
                    inv.func_70299_a(inputSlot, drainedItem);
                }
                else {
                    inv.func_70298_a(inputSlot, 1);
                }
                return true;
            }
        }
        return false;
    }
    
    public static FillStatus drainContainers(final IFluidHandler fluidHandler, final IInventory inv, final int inputSlot, final int outputSlot, final boolean doDrain) {
        final ItemStack input = inv.func_70301_a(inputSlot);
        if (input.func_190926_b()) {
            return FillStatus.INVALID_INPUT;
        }
        final ItemStack outputStack = inv.func_70301_a(outputSlot);
        final FluidActionResult drainedResultSimulated = FluidUtil.tryEmptyContainer(input, fluidHandler, 1000, (EntityPlayer)null, false);
        if (!drainedResultSimulated.isSuccess()) {
            return FillStatus.INVALID_INPUT;
        }
        final ItemStack drainedItemSimulated = drainedResultSimulated.getResult();
        if (outputStack.func_190926_b() || drainedItemSimulated.func_190926_b() || (ItemStackUtil.isIdenticalItem(outputStack, drainedItemSimulated) && outputStack.func_190916_E() + drainedItemSimulated.func_190916_E() < outputStack.func_77976_d())) {
            if (doDrain) {
                final FluidActionResult drainedResult = FluidUtil.tryEmptyContainer(input, fluidHandler, 1000, (EntityPlayer)null, true);
                if (drainedResult.isSuccess()) {
                    final ItemStack drainedItem = drainedResult.getResult();
                    if (!drainedItem.func_190926_b()) {
                        final ItemStack newStack = drainedItem.func_77946_l();
                        if (!outputStack.func_190926_b()) {
                            newStack.func_190917_f(outputStack.func_190916_E());
                        }
                        if (!isFillableContainer(newStack) || isFillableContainerAndEmpty(newStack)) {
                            inv.func_70299_a(outputSlot, newStack);
                            inv.func_70298_a(inputSlot, 1);
                        }
                        if (isDrainableContainer(newStack) && !isEmpty(newStack)) {
                            inv.func_70299_a(inputSlot, newStack);
                        }
                    }
                    else {
                        inv.func_70298_a(inputSlot, 1);
                    }
                    return FillStatus.SUCCESS;
                }
            }
            return FillStatus.SUCCESS;
        }
        return FillStatus.NO_SPACE;
    }
    
    public static boolean isFillableContainer(final ItemStack container) {
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(container);
        if (fluidHandler == null) {
            return false;
        }
        final IFluidTankProperties[] tankProperties2;
        final IFluidTankProperties[] tankProperties = tankProperties2 = fluidHandler.getTankProperties();
        for (final IFluidTankProperties properties : tankProperties2) {
            if (properties.canFill()) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isFillableContainerAndEmpty(final ItemStack container) {
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(container);
        if (fluidHandler == null) {
            return false;
        }
        final IFluidTankProperties[] tankProperties2;
        final IFluidTankProperties[] tankProperties = tankProperties2 = fluidHandler.getTankProperties();
        for (final IFluidTankProperties properties : tankProperties2) {
            if (properties.canFill() && properties.getCapacity() > 0) {
                final FluidStack contents = properties.getContents();
                if (contents == null) {
                    return true;
                }
                if (contents.amount > 0) {
                    return false;
                }
            }
        }
        return false;
    }
    
    public static ItemStack getEmptyContainer(final ItemStack container) {
        final ItemStack empty = container.func_77946_l();
        empty.func_190920_e(1);
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(empty);
        if (fluidHandler == null) {
            return ItemStack.field_190927_a;
        }
        if (fluidHandler.drain(Integer.MAX_VALUE, true) != null) {
            return empty;
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean isFillableContainerWithRoom(final ItemStack container) {
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(container);
        if (fluidHandler == null) {
            return false;
        }
        final IFluidTankProperties[] tankProperties2;
        final IFluidTankProperties[] tankProperties = tankProperties2 = fluidHandler.getTankProperties();
        for (final IFluidTankProperties properties : tankProperties2) {
            if (properties.canFill() && properties.getCapacity() > 0) {
                final FluidStack contents = properties.getContents();
                if (contents == null) {
                    return true;
                }
                if (contents.amount < properties.getCapacity()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean isFillableEmptyContainer(final ItemStack empty) {
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(empty);
        if (fluidHandler == null) {
            return false;
        }
        final IFluidTankProperties[] tankProperties2;
        final IFluidTankProperties[] tankProperties = tankProperties2 = fluidHandler.getTankProperties();
        for (final IFluidTankProperties properties : tankProperties2) {
            if (!properties.canFill()) {
                return false;
            }
            final FluidStack contents = properties.getContents();
            if (contents != null && contents.amount > 0) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isDrainableFilledContainer(final ItemStack container) {
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(container);
        if (fluidHandler == null) {
            return false;
        }
        final IFluidTankProperties[] tankProperties2;
        final IFluidTankProperties[] tankProperties = tankProperties2 = fluidHandler.getTankProperties();
        for (final IFluidTankProperties properties : tankProperties2) {
            if (!properties.canDrain()) {
                return false;
            }
            final FluidStack contents = properties.getContents();
            if (contents == null || contents.amount < properties.getCapacity()) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isDrainableContainer(final ItemStack container) {
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(container);
        if (fluidHandler == null) {
            return false;
        }
        final IFluidTankProperties[] tankProperties2;
        final IFluidTankProperties[] tankProperties = tankProperties2 = fluidHandler.getTankProperties();
        for (final IFluidTankProperties properties : tankProperties2) {
            if (properties.canDrain()) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isEmpty(final ItemStack container) {
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(container);
        if (fluidHandler == null) {
            return false;
        }
        final IFluidTankProperties[] tankProperties2;
        final IFluidTankProperties[] tankProperties = tankProperties2 = fluidHandler.getTankProperties();
        for (final IFluidTankProperties properties : tankProperties2) {
            final FluidStack contents = properties.getContents();
            if (contents != null && contents.amount > 0) {
                return false;
            }
        }
        return true;
    }
    
    public enum FillStatus
    {
        SUCCESS, 
        INVALID_INPUT, 
        NO_FLUID, 
        NO_SPACE, 
        NO_SPACE_FLUID;
    }
}
