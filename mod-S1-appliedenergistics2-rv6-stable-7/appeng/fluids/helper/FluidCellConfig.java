// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.helper;

import net.minecraftforge.fluids.FluidStack;
import appeng.core.Api;
import net.minecraftforge.fluids.FluidUtil;
import appeng.fluids.items.FluidDummyItem;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import appeng.items.contents.CellConfig;

public class FluidCellConfig extends CellConfig
{
    public FluidCellConfig(final ItemStack is) {
        super(is);
    }
    
    @Nonnull
    @Override
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b() || stack.func_77973_b() instanceof FluidDummyItem) {
            super.insertItem(slot, stack, simulate);
        }
        final FluidStack fluid = FluidUtil.getFluidContained(stack);
        if (fluid == null || !Api.INSTANCE.definitions().items().dummyFluidItem().maybeStack(1).isPresent()) {
            return stack;
        }
        fluid.amount = 1000;
        final ItemStack is = Api.INSTANCE.definitions().items().dummyFluidItem().maybeStack(1).get();
        final FluidDummyItem item = (FluidDummyItem)is.func_77973_b();
        item.setFluidStack(is, fluid);
        return super.insertItem(slot, is, simulate);
    }
    
    @Override
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        if (stack.func_190926_b() || stack.func_77973_b() instanceof FluidDummyItem) {
            super.setStackInSlot(slot, stack);
        }
        final FluidStack fluid = FluidUtil.getFluidContained(stack);
        if (fluid == null || !Api.INSTANCE.definitions().items().dummyFluidItem().maybeStack(1).isPresent()) {
            return;
        }
        fluid.amount = 1000;
        final ItemStack is = Api.INSTANCE.definitions().items().dummyFluidItem().maybeStack(1).get();
        final FluidDummyItem item = (FluidDummyItem)is.func_77973_b();
        item.setFluidStack(is, fluid);
        super.setStackInSlot(slot, is);
    }
    
    @Override
    public boolean isItemValid(final int slot, final ItemStack stack) {
        if (stack.func_190926_b() || stack.func_77973_b() instanceof FluidDummyItem) {
            super.isItemValid(slot, stack);
        }
        final FluidStack fluid = FluidUtil.getFluidContained(stack);
        if (fluid == null || !Api.INSTANCE.definitions().items().dummyFluidItem().maybeStack(1).isPresent()) {
            return false;
        }
        fluid.amount = 1000;
        final ItemStack is = Api.INSTANCE.definitions().items().dummyFluidItem().maybeStack(1).get();
        final FluidDummyItem item = (FluidDummyItem)is.func_77973_b();
        item.setFluidStack(is, fluid);
        return super.isItemValid(slot, is);
    }
}
