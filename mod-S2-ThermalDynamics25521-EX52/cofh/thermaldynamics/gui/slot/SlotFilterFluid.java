// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.slot;

import cofh.api.item.ISpecialFilterFluid;
import cofh.core.util.helpers.FluidHelper;
import net.minecraft.item.ItemStack;
import cofh.thermaldynamics.duct.attachments.filter.IFilterConfig;

public class SlotFilterFluid extends SlotFilter
{
    public SlotFilterFluid(final IFilterConfig tile, final int slotIndex, final int x, final int y) {
        super(tile, slotIndex, x, y);
    }
    
    @Override
    public void func_75215_d(final ItemStack stack) {
        if (stack.func_190926_b() || this.func_75214_a(stack)) {
            super.func_75215_d(stack);
        }
    }
    
    @Override
    public boolean func_75214_a(final ItemStack stack) {
        return !stack.func_190926_b() && (FluidHelper.getFluidForFilledItem(stack) != null || stack.func_77973_b() instanceof ISpecialFilterFluid);
    }
}
