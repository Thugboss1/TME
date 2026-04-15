// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import forestry.api.circuits.ICircuitLayout;
import net.minecraft.inventory.Container;
import forestry.api.circuits.ChipsetManager;
import forestry.core.circuits.ContainerSolderingIron;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketGuiLayoutSelect extends ForestryPacket implements IForestryPacketClient
{
    private final String layoutUid;
    
    public PacketGuiLayoutSelect(final String layoutUid) {
        this.layoutUid = layoutUid;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.GUI_LAYOUT_SELECT;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_180714_a(this.layoutUid);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final String layoutUid = data.readString();
            final Container container = player.field_71070_bA;
            if (!(container instanceof ContainerSolderingIron)) {
                return;
            }
            final ICircuitLayout layout = ChipsetManager.circuitRegistry.getLayout(layoutUid);
            if (layout != null) {
                ((ContainerSolderingIron)container).setLayout(layout);
            }
        }
    }
}
