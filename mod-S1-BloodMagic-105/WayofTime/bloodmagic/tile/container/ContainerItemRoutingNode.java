// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.container;

import javax.annotation.Nullable;
import WayofTime.bloodmagic.item.routing.IRoutingFilterProvider;
import WayofTime.bloodmagic.util.GhostItemHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.item.inventory.ItemInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import WayofTime.bloodmagic.tile.routing.TileFilteredRoutingNode;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;

public class ContainerItemRoutingNode extends Container
{
    private final IInventory tileItemRoutingNode;
    private final TileFilteredRoutingNode inventory;
    public int lastGhostSlotClicked;
    private int slotsOccupied;
    
    public ContainerItemRoutingNode(final InventoryPlayer inventoryPlayer, final IInventory tileItemRoutingNode) {
        this.lastGhostSlotClicked = -1;
        this.tileItemRoutingNode = tileItemRoutingNode;
        this.inventory = (TileFilteredRoutingNode)tileItemRoutingNode;
        this.func_75146_a((Slot)new SlotItemFilter(this, tileItemRoutingNode, 0, 8, 33));
        final ItemInventory itemInventory = this.inventory.itemInventory;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a((Slot)new SlotGhostItem(itemInventory, j + i * 3, 26 + j * 18, 15 + i * 18));
            }
        }
        this.slotsOccupied = 10;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 87 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 145));
        }
    }
    
    public void resetItemInventory(final ItemStack masterStack) {
        this.inventory.itemInventory.initializeInventory(masterStack);
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickTypeIn, final EntityPlayer player) {
        final InventoryPlayer inventoryPlayer = player.field_71071_by;
        if (slotId >= 0) {
            final Slot slot = this.field_75151_b.get(slotId);
            if (slot instanceof SlotGhostItem) {
                this.lastGhostSlotClicked = slot.getSlotIndex();
                if (dragType == 0 || dragType == 1) {
                    final ItemStack slotStack = slot.func_75211_c();
                    final ItemStack heldStack = inventoryPlayer.func_70445_o();
                    if (dragType == 0) {
                        if (!heldStack.func_190926_b() || slotStack.func_190926_b()) {
                            if (!heldStack.func_190926_b() && slotStack.func_190926_b()) {
                                if (!((SlotGhostItem)slot).canBeAccessed()) {
                                    return super.func_184996_a(slotId, dragType, clickTypeIn, player);
                                }
                                final ItemStack copyStack = heldStack.func_77946_l();
                                GhostItemHelper.setItemGhostAmount(copyStack, 0);
                                copyStack.func_190920_e(1);
                                slot.func_75215_d(copyStack);
                                final ItemStack filterStack = this.field_75151_b.get(0).func_75211_c();
                                if (filterStack.func_77973_b() instanceof IRoutingFilterProvider) {
                                    final ItemStack filterCopy = ((IRoutingFilterProvider)filterStack.func_77973_b()).getContainedStackForItem(filterStack, heldStack);
                                    slot.func_75215_d(filterCopy);
                                }
                            }
                        }
                    }
                    else {
                        slot.func_75215_d(ItemStack.field_190927_a);
                    }
                }
            }
        }
        return super.func_184996_a(slotId, dragType, clickTypeIn, player);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index == 0) {
                if (!this.func_75135_a(itemstack2, this.slotsOccupied, this.slotsOccupied + 36, true)) {
                    return null;
                }
                slot.func_75220_a(itemstack2, itemstack);
            }
            else if (index > 0) {
                if (itemstack2.func_77973_b() instanceof IRoutingFilterProvider && !this.func_75135_a(itemstack2, 0, 1, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, this.slotsOccupied, 36 + this.slotsOccupied, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(playerIn, itemstack2);
        }
        return itemstack;
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return this.tileItemRoutingNode.func_70300_a(playerIn);
    }
    
    private class SlotItemFilter extends Slot
    {
        public ContainerItemRoutingNode container;
        public TileFilteredRoutingNode field_75224_c;
        
        public SlotItemFilter(final ContainerItemRoutingNode container, final IInventory inventory, final int slotIndex, final int x, final int y) {
            super(inventory, slotIndex, x, y);
            this.container = container;
            this.field_75224_c = (TileFilteredRoutingNode)inventory;
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            return itemStack.func_77973_b() instanceof IRoutingFilterProvider;
        }
        
        public void func_75218_e() {
            super.func_75218_e();
            this.container.resetItemInventory(this.func_75211_c());
            for (int i = 1; i <= 9; ++i) {
                final Slot slot = this.container.func_75139_a(i);
                slot.func_75218_e();
            }
        }
        
        public ItemStack func_75211_c() {
            return this.field_75224_c.func_70301_a(this.getActiveSlot());
        }
        
        public void func_75215_d(@Nullable final ItemStack stack) {
            this.field_75224_c.func_70299_a(this.getActiveSlot(), stack);
            this.func_75218_e();
        }
        
        public ItemStack func_75209_a(final int amount) {
            return this.field_75224_c.func_70298_a(this.getActiveSlot(), amount);
        }
        
        public int getActiveSlot() {
            return this.field_75224_c.currentActiveSlot;
        }
    }
    
    private class SlotGhostItem extends Slot
    {
        private ItemInventory itemInv;
        
        public SlotGhostItem(final ItemInventory inventory, final int slotIndex, final int x, final int y) {
            super((IInventory)inventory, slotIndex, x, y);
            this.itemInv = inventory;
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            return false;
        }
        
        public boolean func_82869_a(final EntityPlayer playerIn) {
            return false;
        }
        
        public boolean canBeAccessed() {
            return this.itemInv.canInventoryBeManipulated();
        }
    }
}
