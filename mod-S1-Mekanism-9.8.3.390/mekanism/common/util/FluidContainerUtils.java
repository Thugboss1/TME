// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.FluidUtil;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import net.minecraftforge.fluids.FluidTank;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.item.ItemStack;

public final class FluidContainerUtils
{
    public static boolean isFluidContainer(final ItemStack stack) {
        return !stack.func_190926_b() && stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
    }
    
    public static boolean canDrain(@Nullable final FluidStack tankFluid, @Nullable final FluidStack drainFluid) {
        return tankFluid != null && (drainFluid == null || tankFluid.isFluidEqual(drainFluid));
    }
    
    public static boolean canFill(@Nullable final FluidStack tankFluid, @Nonnull final FluidStack fillFluid) {
        return tankFluid == null || tankFluid.isFluidEqual(fillFluid);
    }
    
    public static FluidStack extractFluid(final FluidTank tileTank, final TileEntityContainerBlock tile, final int slotID) {
        return extractFluid(tileTank, tile, slotID, FluidChecker.check(tileTank.getFluid()));
    }
    
    public static FluidStack extractFluid(final FluidTank tileTank, final TileEntityContainerBlock tile, final int slotID, final FluidChecker checker) {
        final IFluidHandlerItem handler = FluidUtil.getFluidHandler((ItemStack)tile.inventory.get(slotID));
        FluidStack ret = null;
        if (handler != null) {
            ret = extractFluid(tileTank.getCapacity() - tileTank.getFluidAmount(), handler, checker);
            tile.inventory.set(slotID, (Object)handler.getContainer());
        }
        return ret;
    }
    
    public static FluidStack extractFluid(final int needed, final IFluidHandlerItem handler, final FluidChecker checker) {
        if (handler == null) {
            return null;
        }
        final FluidStack fluidStack = handler.drain(Integer.MAX_VALUE, false);
        if (fluidStack == null) {
            return null;
        }
        if (checker != null && !checker.isValid(fluidStack.getFluid())) {
            return null;
        }
        return handler.drain(needed, true);
    }
    
    public static int insertFluid(final FluidTank tileTank, final ItemStack container) {
        return insertFluid(tileTank.getFluid(), (IFluidHandler)FluidUtil.getFluidHandler(container));
    }
    
    public static int insertFluid(final FluidStack fluid, final IFluidHandler handler) {
        if (fluid == null || handler == null) {
            return 0;
        }
        return handler.fill(fluid, true);
    }
    
    public static void handleContainerItemFill(final TileEntityContainerBlock tileEntity, final FluidTank tank, final int inSlot, final int outSlot) {
        tank.setFluid(handleContainerItemFill(tileEntity, tileEntity.inventory, tank.getFluid(), inSlot, outSlot));
    }
    
    public static FluidStack handleContainerItemFill(final TileEntity tileEntity, final NonNullList<ItemStack> inventory, final FluidStack stack, final int inSlot, final int outSlot) {
        if (stack != null) {
            ItemStack inputCopy = StackUtils.size(((ItemStack)inventory.get(inSlot)).func_77946_l(), 1);
            final IFluidHandlerItem handler = FluidUtil.getFluidHandler(inputCopy);
            int drained = 0;
            if (handler != null) {
                drained = insertFluid(stack, (IFluidHandler)handler);
                inputCopy = handler.getContainer();
            }
            if (!((ItemStack)inventory.get(outSlot)).func_190926_b() && (!ItemHandlerHelper.canItemStacksStack((ItemStack)inventory.get(outSlot), inputCopy) || ((ItemStack)inventory.get(outSlot)).func_190916_E() == ((ItemStack)inventory.get(outSlot)).func_77976_d())) {
                return stack;
            }
            stack.amount -= drained;
            if (((ItemStack)inventory.get(outSlot)).func_190926_b()) {
                inventory.set(outSlot, (Object)inputCopy);
            }
            else if (ItemHandlerHelper.canItemStacksStack((ItemStack)inventory.get(outSlot), inputCopy)) {
                ((ItemStack)inventory.get(outSlot)).func_190917_f(1);
            }
            ((ItemStack)inventory.get(inSlot)).func_190918_g(1);
            tileEntity.func_70296_d();
        }
        return stack;
    }
    
    public static void handleContainerItemEmpty(final TileEntityContainerBlock tileEntity, final FluidTank tank, final int inSlot, final int outSlot) {
        handleContainerItemEmpty(tileEntity, tank, inSlot, outSlot, null);
    }
    
    public static void handleContainerItemEmpty(final TileEntityContainerBlock tileEntity, final FluidTank tank, final int inSlot, final int outSlot, final FluidChecker checker) {
        tank.setFluid(handleContainerItemEmpty(tileEntity, tileEntity.inventory, tank.getFluid(), tank.getCapacity() - tank.getFluidAmount(), inSlot, outSlot, checker));
    }
    
    public static FluidStack handleContainerItemEmpty(final TileEntity tileEntity, final NonNullList<ItemStack> inventory, FluidStack stored, int needed, final int inSlot, final int outSlot, final FluidChecker checker) {
        final Fluid storedFinal = (stored != null) ? stored.getFluid() : null;
        final ItemStack input = StackUtils.size(((ItemStack)inventory.get(inSlot)).func_77946_l(), 1);
        final IFluidHandlerItem handler = FluidUtil.getFluidHandler(input);
        if (handler == null) {
            return stored;
        }
        final FluidStack ret = extractFluid(needed, handler, new FluidChecker() {
            @Override
            public boolean isValid(final Fluid f) {
                return (checker == null || checker.isValid(f)) && (storedFinal == null || storedFinal == f);
            }
        });
        final ItemStack inputCopy = handler.getContainer();
        if (FluidUtil.getFluidContained(inputCopy) == null && !inputCopy.func_190926_b() && !((ItemStack)inventory.get(outSlot)).func_190926_b() && (!ItemHandlerHelper.canItemStacksStack((ItemStack)inventory.get(outSlot), inputCopy) || ((ItemStack)inventory.get(outSlot)).func_190916_E() == ((ItemStack)inventory.get(outSlot)).func_77976_d())) {
            return stored;
        }
        if (ret != null) {
            if (stored == null) {
                stored = ret;
            }
            else {
                final FluidStack fluidStack = stored;
                fluidStack.amount += ret.amount;
            }
            needed -= ret.amount;
            tileEntity.func_70296_d();
        }
        if (FluidUtil.getFluidContained(inputCopy) == null || needed == 0) {
            if (!inputCopy.func_190926_b()) {
                if (((ItemStack)inventory.get(outSlot)).func_190926_b()) {
                    inventory.set(outSlot, (Object)inputCopy);
                }
                else if (ItemHandlerHelper.canItemStacksStack((ItemStack)inventory.get(outSlot), inputCopy)) {
                    ((ItemStack)inventory.get(outSlot)).func_190917_f(1);
                }
            }
            ((ItemStack)inventory.get(inSlot)).func_190918_g(1);
            tileEntity.func_70296_d();
        }
        else {
            inventory.set(inSlot, (Object)inputCopy);
        }
        return stored;
    }
    
    public static void handleContainerItem(final TileEntityContainerBlock tileEntity, final ContainerEditMode editMode, final FluidTank tank, final int inSlot, final int outSlot) {
        handleContainerItem(tileEntity, editMode, tank, inSlot, outSlot, null);
    }
    
    public static void handleContainerItem(final TileEntityContainerBlock tileEntity, final ContainerEditMode editMode, final FluidTank tank, final int inSlot, final int outSlot, final FluidChecker checker) {
        tank.setFluid(handleContainerItem(tileEntity, tileEntity.inventory, editMode, tank.getFluid(), tank.getCapacity() - tank.getFluidAmount(), inSlot, outSlot, checker));
    }
    
    public static FluidStack handleContainerItem(final TileEntity tileEntity, final NonNullList<ItemStack> inventory, final ContainerEditMode editMode, final FluidStack stack, final int needed, final int inSlot, final int outSlot, final FluidChecker checker) {
        final FluidStack fluidStack = FluidUtil.getFluidContained((ItemStack)inventory.get(inSlot));
        if (editMode == ContainerEditMode.FILL || (editMode == ContainerEditMode.BOTH && fluidStack == null)) {
            return handleContainerItemFill(tileEntity, inventory, stack, inSlot, outSlot);
        }
        if (editMode == ContainerEditMode.EMPTY || editMode == ContainerEditMode.BOTH) {
            return handleContainerItemEmpty(tileEntity, inventory, stack, needed, inSlot, outSlot, checker);
        }
        return stack;
    }
    
    public enum ContainerEditMode
    {
        BOTH("fluidedit.both"), 
        FILL("fluidedit.fill"), 
        EMPTY("fluidedit.empty");
        
        private String display;
        
        private ContainerEditMode(final String s) {
            this.display = s;
        }
        
        public String getDisplay() {
            return LangUtils.localize(this.display);
        }
    }
    
    public static class FluidChecker
    {
        public static FluidChecker check(final FluidStack fluid) {
            final Fluid type = (fluid != null) ? fluid.getFluid() : null;
            return new FluidChecker() {
                @Override
                public boolean isValid(final Fluid f) {
                    return type == null || type == f;
                }
            };
        }
        
        public static FluidChecker check(final Fluid type) {
            return new FluidChecker() {
                @Override
                public boolean isValid(final Fluid f) {
                    return type == null || type == f;
                }
            };
        }
        
        public boolean isValid(final Fluid f) {
            return true;
        }
    }
}
