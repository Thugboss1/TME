// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketClient;
import forestry.core.utils.NetworkUtil;
import forestry.apiculture.network.packets.PacketImprintSelectionResponse;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.gui.IGuiSelectable;
import forestry.apiculture.inventory.ItemInventoryImprinter;
import forestry.core.gui.ContainerItemInventory;

public class ContainerImprinter extends ContainerItemInventory<ItemInventoryImprinter> implements IGuiSelectable
{
    public ContainerImprinter(final InventoryPlayer inventoryplayer, final ItemInventoryImprinter inventory) {
        super(inventory, inventoryplayer, 8, 103);
        this.func_75146_a(new SlotFiltered((T)inventory, 0, 152, 12));
        this.func_75146_a(new SlotOutput((IInventory)inventory, 1, 152, 72));
    }
    
    @Override
    public void handleSelectionRequest(final EntityPlayerMP player, final int primary, final int secondary) {
        if (primary == 0) {
            if (secondary == 0) {
                ((ItemInventoryImprinter)this.inventory).advancePrimary();
            }
            else {
                ((ItemInventoryImprinter)this.inventory).regressPrimary();
            }
        }
        else if (secondary == 0) {
            ((ItemInventoryImprinter)this.inventory).advanceSecondary();
        }
        else {
            ((ItemInventoryImprinter)this.inventory).regressSecondary();
        }
        final PacketImprintSelectionResponse packetResponse = new PacketImprintSelectionResponse(((ItemInventoryImprinter)this.inventory).getPrimaryIndex(), ((ItemInventoryImprinter)this.inventory).getSecondaryIndex());
        NetworkUtil.sendToPlayer(packetResponse, (EntityPlayer)player);
    }
    
    public void setSelection(final int primary, final int secondary) {
        ((ItemInventoryImprinter)this.inventory).setPrimaryIndex(primary);
        ((ItemInventoryImprinter)this.inventory).setSecondaryIndex(secondary);
    }
}
