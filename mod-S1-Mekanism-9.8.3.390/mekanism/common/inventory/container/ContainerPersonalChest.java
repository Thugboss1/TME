// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.block.states.BlockStateMachine;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import mekanism.common.inventory.slot.SlotPersonalChest;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import invtweaks.api.container.ChestContainer;
import mekanism.common.tile.TileEntityPersonalChest;

@ChestContainer(isLargeChest = true)
public class ContainerPersonalChest extends ContainerMekanism<TileEntityPersonalChest>
{
    private IInventory itemInventory;
    private boolean isBlock;
    
    public ContainerPersonalChest(final InventoryPlayer inventory, final TileEntityPersonalChest tile) {
        super(tile, inventory);
        this.itemInventory = null;
        this.isBlock = true;
        this.addAndOpen(inventory);
    }
    
    public ContainerPersonalChest(final InventoryPlayer inventory, final IInventory inv) {
        super(null, inventory);
        this.itemInventory = inv;
        this.isBlock = false;
        this.addAndOpen(inventory);
    }
    
    private void addAndOpen(final InventoryPlayer inventory) {
        this.addSlots();
        this.addInventorySlots(inventory);
        this.openInventory(inventory);
    }
    
    @Override
    protected boolean shouldAddSlots() {
        return false;
    }
    
    @Override
    protected void addSlots() {
        for (int slotY = 0; slotY < 6; ++slotY) {
            for (int slotX = 0; slotX < 9; ++slotX) {
                this.func_75146_a((Slot)new SlotPersonalChest(this.getInv(), slotX + slotY * 9, 8 + slotX * 18, 26 + slotY * 18));
            }
        }
    }
    
    @Override
    protected int getInventoryOffset() {
        return 148;
    }
    
    @Override
    protected void closeInventory(final EntityPlayer entityplayer) {
        if (this.isBlock) {
            this.tileEntity.close(entityplayer);
            this.tileEntity.func_174886_c(entityplayer);
        }
        else {
            this.itemInventory.func_174886_c(entityplayer);
        }
    }
    
    @Override
    protected void openInventory(final InventoryPlayer inventory) {
        if (this.isBlock) {
            this.tileEntity.open(inventory.field_70458_d);
            this.tileEntity.func_174889_b(inventory.field_70458_d);
        }
        else {
            this.itemInventory.func_174889_b(inventory.field_70458_d);
        }
    }
    
    public IInventory getInv() {
        if (this.isBlock) {
            return (IInventory)this.tileEntity;
        }
        return this.itemInventory;
    }
    
    @Override
    public boolean func_75145_c(@Nonnull final EntityPlayer entityplayer) {
        return !this.isBlock || this.tileEntity.func_70300_a(entityplayer);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (slotID < 54) {
                if (!this.func_75135_a(slotStack, 54, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 0, 54, false)) {
                return ItemStack.field_190927_a;
            }
            if (slotStack.func_190916_E() == 0) {
                currentSlot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                currentSlot.func_75218_e();
            }
            if (slotStack.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            currentSlot.func_190901_a(player, slotStack);
        }
        return stack;
    }
    
    @Nonnull
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickType, final EntityPlayer player) {
        final int hotbarSlotId = slotId - 81;
        if (!this.isBlock && hotbarSlotId >= 0 && hotbarSlotId < 9 && player.field_71071_by.field_70461_c == hotbarSlotId) {
            final ItemStack itemStack = player.field_71071_by.func_70301_a(hotbarSlotId);
            if (!itemStack.func_190926_b() && BlockStateMachine.MachineType.get(itemStack) == BlockStateMachine.MachineType.PERSONAL_CHEST) {
                return ItemStack.field_190927_a;
            }
        }
        return super.func_184996_a(slotId, dragType, clickType, player);
    }
}
