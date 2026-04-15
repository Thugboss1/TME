// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeJerrycan extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(@Nonnull final InventoryCrafting inv, final World world) {
        ItemStack jerrycan = ItemStack.field_190927_a;
        ItemStack container = ItemStack.field_190927_a;
        final int[] slots = this.getRelevantSlots(inv);
        if (slots[0] >= 0) {
            jerrycan = inv.func_70301_a(slots[0]);
        }
        if (slots[1] >= 0) {
            container = inv.func_70301_a(slots[1]);
        }
        if (!jerrycan.func_190926_b() && !container.func_190926_b()) {
            final IFluidHandler handler = (IFluidHandler)FluidUtil.getFluidHandler(container);
            final FluidStack fs = handler.drain(Integer.MAX_VALUE, false);
            return fs == null || (fs.amount < handler.getTankProperties()[0].getCapacity() && fs.isFluidEqual(FluidUtil.getFluidContained(jerrycan)));
        }
        return false;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
        ItemStack jerrycan = ItemStack.field_190927_a;
        ItemStack container = ItemStack.field_190927_a;
        FluidStack fs = null;
        final int[] slots = this.getRelevantSlots(inv);
        if (slots[0] >= 0) {
            jerrycan = inv.func_70301_a(slots[0]);
            fs = FluidUtil.getFluidContained(jerrycan);
        }
        if (slots[1] >= 0) {
            container = inv.func_70301_a(slots[1]);
        }
        if (fs != null && !container.func_190926_b()) {
            ItemStack newContainer = Utils.copyStackWithAmount(container, 1);
            final IFluidHandlerItem handler = FluidUtil.getFluidHandler(newContainer);
            final int accepted = handler.fill(fs, false);
            if (accepted > 0) {
                handler.fill(fs, true);
                newContainer = handler.getContainer();
                ItemNBTHelper.setInt(jerrycan, "jerrycanDrain", accepted);
            }
            return newContainer;
        }
        return ItemStack.field_190927_a;
    }
    
    private int[] getRelevantSlots(final InventoryCrafting inv) {
        final int[] ret = { -1, -1 };
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (ret[0] < 0 && IEContent.itemJerrycan.equals(stackInSlot.func_77973_b()) && FluidUtil.getFluidContained(stackInSlot) != null) {
                    ret[0] = i;
                }
                else {
                    if (ret[1] >= 0 || FluidUtil.getFluidHandler(stackInSlot) == null) {
                        ret[0] = (ret[1] = -1);
                        return ret;
                    }
                    ret[1] = i;
                }
            }
        }
        return ret;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2 && height >= 2;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> remaining = (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
        final int[] inputs = this.getRelevantSlots(inv);
        if (inputs[1] >= 0) {
            remaining.set(inputs[1], (Object)ItemStack.field_190927_a);
        }
        return remaining;
    }
}
