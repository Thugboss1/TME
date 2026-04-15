// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.api.item.IItemStack;
import noppes.npcs.EventHooks;
import noppes.npcs.api.event.CustomContainerEvent;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import noppes.npcs.api.NpcAPI;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.api.IContainer;
import net.minecraft.inventory.InventoryBasic;

public class ContainerCustomChest extends ContainerNpcInterface
{
    private InventoryBasic craftingMatrix;
    private IContainer container;
    public final int rows;
    
    public ContainerCustomChest(final EntityPlayer player, final int rows) {
        super(player);
        this.rows = rows;
        if (!player.field_70170_p.field_72995_K) {
            this.container = NpcAPI.Instance().getIContainer(this);
        }
        this.craftingMatrix = new InventoryBasic("crafting", false, rows * 9);
        for (int j1 = 0; j1 < 9; ++j1) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, j1, j1 * 18 + 8, 89 + rows * 18));
        }
        for (int i1 = 0; i1 < 3; ++i1) {
            for (int l1 = 0; l1 < 9; ++l1) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, l1 + i1 * 9 + 9, l1 * 18 + 8, 31 + rows * 18 + i1 * 18));
            }
        }
        for (int k = 0; k < rows; ++k) {
            for (int m = 0; m < 9; ++m) {
                this.func_75146_a(new Slot((IInventory)this.craftingMatrix, m + k * 9, 8 + m * 18, 18 + k * 18));
            }
        }
    }
    
    @Override
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return true;
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickType, final EntityPlayer player) {
        if (clickType == ClickType.QUICK_MOVE) {
            return ItemStack.field_190927_a;
        }
        if (slotId < 36) {
            return super.func_184996_a(slotId, dragType, clickType, player);
        }
        if (clickType != ClickType.PICKUP || dragType != 0 || !(player instanceof EntityPlayerMP) || this.container == null) {
            return ItemStack.field_190927_a;
        }
        final Slot slot = this.field_75151_b.get(slotId);
        if (slot == null) {
            return ItemStack.field_190927_a;
        }
        final PlayerData data = PlayerData.get(player);
        final IItemStack item = NpcAPI.Instance().getIItemStack(slot.func_75211_c());
        final IItemStack heldItem = NpcAPI.Instance().getIItemStack(player.field_71071_by.func_70445_o());
        final CustomContainerEvent.SlotClickedEvent event = new CustomContainerEvent.SlotClickedEvent(data.scriptData.getPlayer(), this.container, slotId, item, heldItem);
        EventHooks.onCustomChestClicked(event);
        player.field_71071_by.func_70437_b((event.heldItem == null) ? ItemStack.field_190927_a : event.heldItem.getMCItemStack());
        ((EntityPlayerMP)player).func_71113_k();
        this.func_75141_a(slotId, (event.slotItem == null) ? ItemStack.field_190927_a : event.slotItem.getMCItemStack());
        this.func_75142_b();
        return ItemStack.field_190927_a;
    }
    
    public boolean func_94530_a(final ItemStack stack, final Slot slotId) {
        return slotId.field_75224_c == this.player.field_71071_by;
    }
    
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        if (!player.field_70170_p.field_72995_K) {
            final PlayerData data = PlayerData.get(player);
            final CustomContainerEvent.CloseEvent event = new CustomContainerEvent.CloseEvent(data.scriptData.getPlayer(), this.container);
            EventHooks.onCustomChestClosed(event);
        }
    }
}
