// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.rwtema.extrautils2.items.ItemIngredients;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.Lang;
import java.util.List;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.gui.backend.ITransferPriority;
import com.rwtema.extrautils2.transfernodes.IBuffer;
import com.rwtema.extrautils2.api.items.IItemFilter;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.api.fluids.IFluidFilter;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public abstract class SingleStackHandlerFilter extends SingleStackHandler
{
    @Override
    protected abstract int getStackLimit(@Nonnull final ItemStack p0);
    
    public WidgetSlotItemHandler newSlot(final int x, final int y) {
        return new WidgetSlotFilter(this, x, y);
    }
    
    public abstract Item getExpectedItem();
    
    public boolean hasFilter() {
        return StackHelper.isNonNull(this.getStack());
    }
    
    public static class FluidFilter extends SingleStackHandlerFilter
    {
        public boolean matches(final FluidStack stack) {
            final ItemStack filterStack = this.getStack();
            if (StackHelper.isNull(filterStack)) {
                return true;
            }
            final Item item = filterStack.func_77973_b();
            return item instanceof IFluidFilter && ((IFluidFilter)item).matches(filterStack, stack);
        }
        
        @Override
        protected int getStackLimit(@Nonnull final ItemStack stack) {
            final Item item = stack.func_77973_b();
            return (item instanceof IFluidFilter && ((IFluidFilter)item).isFluidFilter(stack)) ? stack.func_77976_d() : 0;
        }
        
        @Override
        public Item getExpectedItem() {
            return XU2Entries.filterFluids.value;
        }
    }
    
    public static class EitherFilter extends SingleStackHandlerFilter
    {
        public boolean matches(final ItemStack stack) {
            final ItemStack filterStack = this.getStack();
            if (StackHelper.isNull(filterStack)) {
                return true;
            }
            final Item item = filterStack.func_77973_b();
            return item instanceof IItemFilter && ((IItemFilter)item).matches(filterStack, stack);
        }
        
        public boolean matches(final FluidStack stack) {
            final ItemStack filterStack = this.getStack();
            if (StackHelper.isNull(filterStack)) {
                return true;
            }
            final Item item = filterStack.func_77973_b();
            return item instanceof IFluidFilter && ((IFluidFilter)item).matches(filterStack, stack);
        }
        
        @Override
        protected int getStackLimit(@Nonnull final ItemStack stack) {
            final Item item = stack.func_77973_b();
            if ((item instanceof IItemFilter && ((IItemFilter)item).isItemFilter(stack)) || (item instanceof IFluidFilter && ((IFluidFilter)item).isFluidFilter(stack))) {
                return stack.func_77976_d();
            }
            return 0;
        }
        
        @Override
        public Item getExpectedItem() {
            if (System.currentTimeMillis() % 2000L < 1000L) {
                return XU2Entries.filterFluids.value;
            }
            return XU2Entries.filterItems.value;
        }
        
        public boolean matches(final IBuffer buffer) {
            switch (buffer.getBufferType()) {
                case FLUID: {
                    return this.matches(buffer.getFluid());
                }
                case ITEM: {
                    return this.matches(buffer.getItem());
                }
                default: {
                    return false;
                }
            }
        }
    }
    
    public static class ItemFilter extends SingleStackHandlerFilter
    {
        public boolean matches(final ItemStack stack) {
            final ItemStack filterStack = this.getStack();
            if (StackHelper.isNull(filterStack)) {
                return true;
            }
            final Item item = filterStack.func_77973_b();
            return item instanceof IItemFilter && ((IItemFilter)item).matches(filterStack, stack);
        }
        
        @Override
        protected int getStackLimit(@Nonnull final ItemStack stack) {
            return this.isItemFilter(stack) ? stack.func_77976_d() : 0;
        }
        
        public boolean isItemFilter(final ItemStack stack) {
            final Item item;
            return StackHelper.isNonNull(stack) && (item = stack.func_77973_b()) instanceof IItemFilter && ((IItemFilter)item).isItemFilter(stack);
        }
        
        @Override
        public Item getExpectedItem() {
            return XU2Entries.filterItems.value;
        }
    }
    
    public static class WidgetSlotFilter extends WidgetSlotItemHandler implements ITransferPriority
    {
        protected SingleStackHandlerFilter filter;
        
        public WidgetSlotFilter(final SingleStackHandlerFilter filter, final int x, final int y) {
            super((IItemHandler)filter, 0, x, y);
            this.filter = filter;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public List<String> getToolTip() {
            if (!this.func_75216_d()) {
                return (List<String>)ImmutableList.of((Object)Lang.getItemName(this.filter.getExpectedItem()));
            }
            return null;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
            super.renderBackground(manager, gui, guiLeft, guiTop);
            if (!this.func_75216_d()) {
                final ItemStack stack = ItemIngredients.Type.FILTER_SKELETON.newStack();
                gui.renderStack(stack, guiLeft + this.getX() + 1, guiTop + this.getY() + 1, "");
            }
        }
        
        @Override
        public int getTransferPriority() {
            return 1;
        }
    }
}
