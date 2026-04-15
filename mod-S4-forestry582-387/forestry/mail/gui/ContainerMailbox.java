// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import forestry.mail.POBoxInfo;
import forestry.core.network.IForestryPacketClient;
import forestry.core.utils.NetworkUtil;
import forestry.mail.network.packets.PacketPOBoxInfoResponse;
import forestry.core.utils.SlotUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.entity.player.InventoryPlayer;
import javax.annotation.Nullable;
import forestry.mail.POBox;
import forestry.mail.tiles.TileMailbox;
import forestry.core.gui.ContainerTile;

public class ContainerMailbox extends ContainerTile<TileMailbox>
{
    public static final short SLOT_LETTERS = 0;
    public static final short SLOT_LETTERS_COUNT = 84;
    @Nullable
    private final POBox mailInventory;
    
    public ContainerMailbox(final InventoryPlayer playerInventory, final TileMailbox tile) {
        super(tile, playerInventory, 35, 145);
        final IInventory inventory = tile.getOrCreateMailInventory(playerInventory.field_70458_d.field_70170_p, playerInventory.field_70458_d.func_146103_bH());
        if (inventory instanceof POBox) {
            this.mailInventory = (POBox)inventory;
        }
        else {
            this.mailInventory = null;
        }
        for (int i = 0; i < 7; ++i) {
            for (int j = 0; j < 12; ++j) {
                this.func_75146_a(new SlotOutput(inventory, j + i * 9, 8 + j * 18, 8 + i * 18));
            }
        }
    }
    
    @Override
    public ItemStack func_184996_a(final int slotId, final int dragType_or_button, final ClickType clickTypeIn, final EntityPlayer player) {
        final ItemStack stack = super.func_184996_a(slotId, dragType_or_button, clickTypeIn, player);
        if (SlotUtil.isSlotInRange(slotId, 0, 84) && !player.field_70170_p.field_72995_K && this.mailInventory != null) {
            final POBoxInfo info = this.mailInventory.getPOBoxInfo();
            NetworkUtil.sendToPlayer(new PacketPOBoxInfoResponse(info), player);
        }
        return stack;
    }
}
