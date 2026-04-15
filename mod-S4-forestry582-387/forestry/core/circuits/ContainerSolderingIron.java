// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketGuiLayoutSelect;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketGuiSelectRequest;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.circuits.ICircuitLayout;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.gui.IGuiSelectable;
import forestry.core.inventory.ItemInventorySolderingIron;
import forestry.core.gui.ContainerItemInventory;

public class ContainerSolderingIron extends ContainerItemInventory<ItemInventorySolderingIron> implements IGuiSelectable
{
    public ContainerSolderingIron(final EntityPlayer player, final ItemInventorySolderingIron inventory) {
        super(inventory, player.field_71071_by, 8, 123);
        this.func_75146_a(new SlotFiltered((T)inventory, 0, 152, 12));
        this.func_75146_a(new SlotOutput((IInventory)inventory, 1, 152, 92));
        this.func_75146_a(new SlotFiltered((T)inventory, 2, 12, 32));
        this.func_75146_a(new SlotFiltered((T)inventory, 3, 12, 52));
        this.func_75146_a(new SlotFiltered((T)inventory, 4, 12, 72));
        this.func_75146_a(new SlotFiltered((T)inventory, 5, 12, 92));
    }
    
    public ICircuitLayout getLayout() {
        return ((ItemInventorySolderingIron)this.inventory).getLayout();
    }
    
    @SideOnly(Side.CLIENT)
    public static void advanceSelection(final int index) {
        sendSelectionChange(index, 0);
    }
    
    @SideOnly(Side.CLIENT)
    public static void regressSelection(final int index) {
        sendSelectionChange(index, 1);
    }
    
    @SideOnly(Side.CLIENT)
    private static void sendSelectionChange(final int index, final int advance) {
        final IForestryPacketServer packet = new PacketGuiSelectRequest(index, advance);
        NetworkUtil.sendToServer(packet);
    }
    
    @Override
    public void handleSelectionRequest(final EntityPlayerMP player, final int primary, final int secondary) {
        if (secondary == 0) {
            if (primary == 0) {
                ((ItemInventorySolderingIron)this.inventory).advanceLayout();
            }
        }
        else if (primary == 0) {
            ((ItemInventorySolderingIron)this.inventory).regressLayout();
        }
        final IForestryPacketClient packetResponse = new PacketGuiLayoutSelect(((ItemInventorySolderingIron)this.inventory).getLayout().getUID());
        NetworkUtil.sendToPlayer(packetResponse, (EntityPlayer)player);
    }
    
    public void setLayout(final ICircuitLayout layout) {
        ((ItemInventorySolderingIron)this.inventory).setLayout(layout);
    }
}
