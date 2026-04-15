// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import invtweaks.api.container.ContainerSectionCallback;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Multimaps;
import forestry.core.gui.slots.SlotFilteredInventory;
import com.google.common.collect.ArrayListMultimap;
import invtweaks.api.container.ContainerSection;
import java.util.Map;
import java.util.Iterator;
import forestry.core.utils.NetworkUtil;
import net.minecraft.inventory.IContainerListener;
import forestry.core.network.IForestryPacketClient;
import java.util.List;
import forestry.core.utils.SlotUtil;
import forestry.core.gui.slots.SlotForestry;
import forestry.core.gui.slots.SlotLocked;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import invtweaks.api.container.ChestContainer;
import net.minecraft.inventory.Container;

@ChestContainer(showButtons = false)
public abstract class ContainerForestry extends Container
{
    public static final int PLAYER_HOTBAR_OFFSET = 27;
    public static final int PLAYER_INV_SLOTS = 36;
    private int transferCount;
    
    public ContainerForestry() {
        this.transferCount = 0;
    }
    
    protected final void addPlayerInventory(final InventoryPlayer playerInventory, final int xInv, final int yInv) {
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.addSlot(playerInventory, column + row * 9 + 9, xInv + column * 18, yInv + row * 18);
            }
        }
        for (int column2 = 0; column2 < 9; ++column2) {
            this.addHotbarSlot(playerInventory, column2, xInv + column2 * 18, yInv + 58);
        }
    }
    
    protected void addHotbarSlot(final InventoryPlayer playerInventory, final int slot, final int x, final int y) {
        this.func_75146_a(new Slot((IInventory)playerInventory, slot, x, y));
    }
    
    protected void addSlot(final InventoryPlayer playerInventory, final int slot, final int x, final int y) {
        this.func_75146_a(new Slot((IInventory)playerInventory, slot, x, y));
    }
    
    public Slot func_75146_a(final Slot p_75146_1_) {
        return super.func_75146_a(p_75146_1_);
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType_or_button, final ClickType clickTypeIn, final EntityPlayer player) {
        if (!this.canAccess(player)) {
            return ItemStack.field_190927_a;
        }
        if (clickTypeIn == ClickType.SWAP && dragType_or_button >= 0 && dragType_or_button < 9) {
            final int hotbarSlotIndex = 27 + dragType_or_button;
            final Slot hotbarSlot = this.func_75139_a(hotbarSlotIndex);
            if (hotbarSlot instanceof SlotLocked) {
                return ItemStack.field_190927_a;
            }
        }
        final Slot slot = (slotId < 0) ? null : this.func_75139_a(slotId);
        if (slot instanceof SlotForestry) {
            final SlotForestry slotForestry = (SlotForestry)slot;
            if (slotForestry.isPhantom()) {
                return SlotUtil.slotClickPhantom(slotForestry, dragType_or_button, clickTypeIn, player);
            }
        }
        this.transferCount = 0;
        return super.func_184996_a(slotId, dragType_or_button, clickTypeIn, player);
    }
    
    public Slot getForestrySlot(final int slot) {
        return this.func_75139_a(36 + slot);
    }
    
    public final ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        if (!this.canAccess(player)) {
            return ItemStack.field_190927_a;
        }
        if (this.transferCount < 64) {
            ++this.transferCount;
            return SlotUtil.transferStackInSlot(this.field_75151_b, player, slotIndex);
        }
        return ItemStack.field_190927_a;
    }
    
    protected abstract boolean canAccess(final EntityPlayer p0);
    
    protected final void sendPacketToListeners(final IForestryPacketClient packet) {
        for (final IContainerListener listener : this.field_75149_d) {
            if (listener instanceof EntityPlayer) {
                NetworkUtil.sendToPlayer(packet, (EntityPlayer)listener);
            }
        }
    }
    
    @ContainerSectionCallback
    public Map<ContainerSection, List<Slot>> getContainerSections() {
        final ArrayListMultimap<ContainerSection, Slot> map = (ArrayListMultimap<ContainerSection, Slot>)ArrayListMultimap.create();
        for (final Object object : this.field_75151_b) {
            if (!(object instanceof Slot)) {
                continue;
            }
            final Slot slot = (Slot)object;
            if (slot.field_75224_c instanceof InventoryPlayer) {
                map.put((Object)ContainerSection.INVENTORY, (Object)slot);
                if (slot.field_75222_d < 9) {
                    map.put((Object)ContainerSection.INVENTORY_HOTBAR, (Object)slot);
                }
                else if (slot.field_75222_d < 36) {
                    map.put((Object)ContainerSection.INVENTORY_NOT_HOTBAR, (Object)slot);
                }
                else {
                    map.put((Object)ContainerSection.ARMOR, (Object)slot);
                }
            }
            else {
                if (slot instanceof SlotForestry && !(slot instanceof SlotFilteredInventory)) {
                    continue;
                }
                map.put((Object)ContainerSection.CHEST, (Object)slot);
            }
        }
        return Multimaps.asMap((ListMultimap)map);
    }
}
