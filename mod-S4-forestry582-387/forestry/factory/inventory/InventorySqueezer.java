// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.inventory;

import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.TankManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.wrappers.InventoryMapper;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import net.minecraft.util.EnumFacing;
import forestry.factory.recipes.SqueezerRecipeManager;
import forestry.core.fluids.FluidHelper;
import net.minecraft.item.ItemStack;
import forestry.factory.tiles.TileSqueezer;
import forestry.core.inventory.InventoryAdapterTile;

public class InventorySqueezer extends InventoryAdapterTile<TileSqueezer>
{
    public static final short SLOT_RESOURCE_1 = 0;
    public static final short SLOTS_RESOURCE_COUNT = 9;
    public static final short SLOT_REMNANT = 9;
    public static final short SLOT_REMNANT_COUNT = 1;
    public static final short SLOT_CAN_INPUT = 10;
    public static final short SLOT_CAN_OUTPUT = 11;
    
    public InventorySqueezer(final TileSqueezer squeezer) {
        super(squeezer, 12, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 10) {
            return FluidHelper.isFillableEmptyContainer(itemStack);
        }
        return slotIndex >= 0 && slotIndex < 9 && !FluidHelper.isFillableEmptyContainer(itemStack) && SqueezerRecipeManager.canUse(itemStack);
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return slotIndex == 9 || slotIndex == 11;
    }
    
    public boolean hasResources() {
        return !InventoryUtil.isEmpty((IInventory)this, 0, 9);
    }
    
    public NonNullList<ItemStack> getResources() {
        return InventoryUtil.getStacks((IInventory)this, 0, 9);
    }
    
    public boolean removeResources(final NonNullList<ItemStack> stacks) {
        final IInventory inventory = (IInventory)new InventoryMapper((IInventory)this, 0, 9);
        return InventoryUtil.removeSets(inventory, 1, stacks, null, false, true, false, true);
    }
    
    public boolean addRemnant(final ItemStack remnant, final boolean doAdd) {
        return InventoryUtil.tryAddStack((IInventory)this, remnant, 9, 1, true, doAdd);
    }
    
    public void fillContainers(final FluidStack fluidStack, final TankManager tankManager) {
        if (this.func_70301_a(10).func_190926_b()) {
            return;
        }
        FluidHelper.fillContainers((IFluidHandler)tankManager, (IInventory)this, 10, 11, fluidStack.getFluid(), true);
    }
}
