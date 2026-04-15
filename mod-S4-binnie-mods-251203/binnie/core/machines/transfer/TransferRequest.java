// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.transfer;

import binnie.core.machines.inventory.InventorySlot;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import binnie.core.machines.inventory.IInventorySlots;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import binnie.core.machines.power.ITankMachine;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public class TransferRequest
{
    private ItemStack returnItem;
    @Nullable
    private IInventory origin;
    @Nullable
    private IInventory destination;
    private int[] targetSlots;
    private int[] targetTanks;
    private boolean transferLiquids;
    private boolean ignoreReadOnly;
    private final List<TransferSlot> insertedSlots;
    
    public TransferRequest(final ItemStack toTransfer, final IInventory destination) {
        this.returnItem = ItemStack.field_190927_a;
        this.targetSlots = new int[0];
        this.targetTanks = new int[0];
        this.transferLiquids = true;
        this.ignoreReadOnly = false;
        this.insertedSlots = new ArrayList<TransferSlot>();
        final int[] target = new int[destination.func_70302_i_()];
        for (int i = 0; i < target.length; ++i) {
            target[i] = i;
        }
        int[] targetTanks = new int[0];
        if (destination instanceof ITankMachine) {
            targetTanks = new int[((ITankMachine)destination).getTanks().length];
            for (int j = 0; j < targetTanks.length; ++j) {
                targetTanks[j] = j;
            }
        }
        if (!toTransfer.func_190926_b()) {
            this.setReturnItem(toTransfer.func_77946_l());
        }
        this.setOrigin(null);
        this.setDestination(destination);
        this.setTargetSlots(target);
        this.setTargetTanks(targetTanks);
    }
    
    private static boolean areItemsEqual(final ItemStack merged, final ItemStack itemstack) {
        return ItemStack.func_77970_a(itemstack, merged) && itemstack.func_77969_a(merged);
    }
    
    public static NonNullList<ItemStack> mergeStacks(ItemStack itemstack, final ItemStack merged) {
        if (areItemsEqual(itemstack, merged)) {
            final int space = merged.func_77976_d() - merged.func_190916_E();
            if (space > 0) {
                if (itemstack.func_190916_E() > space) {
                    itemstack.func_190918_g(space);
                    merged.func_190917_f(space);
                }
                else if (itemstack.func_190916_E() <= space) {
                    merged.func_190917_f(itemstack.func_190916_E());
                    itemstack = ItemStack.field_190927_a;
                }
            }
        }
        final NonNullList<ItemStack> result = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        result.add((Object)itemstack);
        result.add((Object)merged);
        return result;
    }
    
    public TransferRequest ignoreValidation() {
        this.ignoreReadOnly = true;
        return this;
    }
    
    private void setReturnItem(final ItemStack returnItem) {
        this.returnItem = returnItem;
    }
    
    public TransferResult transfer(@Nullable final EntityPlayer player, final boolean doAdd) {
        ItemStack item = this.returnItem;
        if (item.func_190926_b() || this.destination == null) {
            return TransferResult.FAILURE;
        }
        if (this.transferLiquids && this.destination instanceof ITankMachine && item.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            final ITankMachine tankMachine = (ITankMachine)this.destination;
            final IFluidHandler fluidHandler = tankMachine.getHandler(this.targetTanks);
            if (fluidHandler != null) {
                final ItemStack singleCopy = ItemHandlerHelper.copyStackWithSize(item, 1);
                FluidActionResult fluidActionResult;
                if (this.origin != null && doAdd) {
                    final IItemHandler itemHandler = (IItemHandler)new InvWrapper(this.origin);
                    fluidActionResult = FluidUtil.tryEmptyContainerAndStow(singleCopy, fluidHandler, itemHandler, 1000, player, doAdd);
                    if (!fluidActionResult.isSuccess()) {
                        fluidActionResult = FluidUtil.tryFillContainerAndStow(singleCopy, fluidHandler, itemHandler, 1000, player, doAdd);
                    }
                }
                else {
                    fluidActionResult = FluidUtil.tryEmptyContainer(singleCopy, fluidHandler, 1000, player, doAdd);
                    if (!fluidActionResult.isSuccess()) {
                        fluidActionResult = FluidUtil.tryFillContainer(singleCopy, fluidHandler, 1000, player, doAdd);
                    }
                }
                if (!fluidActionResult.isSuccess()) {
                    return TransferResult.FAILURE;
                }
                if (item.func_190916_E() == 1) {
                    return new TransferResult(new ItemStack[] { fluidActionResult.result });
                }
                final ItemStack itemCopy = item.func_77946_l();
                itemCopy.func_190918_g(1);
                return new TransferResult(new ItemStack[] { fluidActionResult.result, itemCopy });
            }
        }
        if (!item.func_190926_b()) {
            for (final int slot : this.targetSlots) {
                Label_0512: {
                    if (this.destination.func_94041_b(slot, item) || this.ignoreReadOnly) {
                        if (this.destination instanceof IInventorySlots) {
                            final InventorySlot inventorySlot = ((IInventorySlots)this.destination).getSlot(slot);
                            if (inventorySlot != null && inventorySlot.isRecipe()) {
                                break Label_0512;
                            }
                        }
                        final ItemStack stackInSlot = this.destination.func_70301_a(slot);
                        if (!stackInSlot.func_190926_b() && item.func_77985_e()) {
                            final ItemStack merged = stackInSlot.func_77946_l();
                            final NonNullList<ItemStack> newStacks = mergeStacks(item.func_77946_l(), merged.func_77946_l());
                            item = (ItemStack)newStacks.get(0);
                            if (!areItemsEqual(merged, (ItemStack)newStacks.get(1))) {
                                this.insertedSlots.add(new TransferSlot(slot, this.destination));
                            }
                            if (doAdd) {
                                this.destination.func_70299_a(slot, (ItemStack)newStacks.get(1));
                            }
                            if (item.func_190926_b()) {
                                return new TransferResult(new ItemStack[] { ItemStack.field_190927_a });
                            }
                        }
                    }
                }
            }
        }
        if (!item.func_190926_b()) {
            for (final int slot : this.targetSlots) {
                Label_0694: {
                    if (this.destination.func_94041_b(slot, item) || this.ignoreReadOnly) {
                        if (this.destination instanceof IInventorySlots) {
                            final InventorySlot inventorySlot = ((IInventorySlots)this.destination).getSlot(slot);
                            if (inventorySlot != null && inventorySlot.isRecipe()) {
                                break Label_0694;
                            }
                        }
                        if (this.destination.func_70301_a(slot).func_190926_b()) {
                            this.insertedSlots.add(new TransferSlot(slot, this.destination));
                            if (doAdd) {
                                this.destination.func_70299_a(slot, item.func_77946_l());
                            }
                            return new TransferResult(new ItemStack[] { ItemStack.field_190927_a });
                        }
                    }
                }
            }
        }
        this.setReturnItem(item);
        return new TransferResult(new ItemStack[] { item });
    }
    
    public List<TransferSlot> getInsertedSlots() {
        return this.insertedSlots;
    }
    
    @Nullable
    public IInventory getOrigin() {
        return this.origin;
    }
    
    public TransferRequest setOrigin(@Nullable final IInventory origin) {
        this.origin = origin;
        return this;
    }
    
    @Nullable
    public IInventory getDestination() {
        return this.destination;
    }
    
    private void setDestination(final IInventory destination) {
        this.destination = destination;
    }
    
    public TransferRequest setTargetSlots(final int[] targetSlots) {
        this.targetSlots = targetSlots;
        return this;
    }
    
    public TransferRequest setTargetTanks(final int... targetTanks) {
        this.targetTanks = targetTanks;
        return this;
    }
    
    public static class TransferSlot
    {
        private final int id;
        private final IInventory inventory;
        
        public TransferSlot(final int id, final IInventory inventory) {
            this.id = id;
            this.inventory = inventory;
        }
        
        public int getId() {
            return this.id;
        }
        
        public IInventory getInventory() {
            return this.inventory;
        }
    }
}
