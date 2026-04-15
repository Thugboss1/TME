// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.network.packets;

import net.minecraft.inventory.Container;
import forestry.apiculture.gui.ContainerImprinter;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketImprintSelectionResponse extends ForestryPacket implements IForestryPacketClient
{
    private final int primary;
    private final int secondary;
    
    public PacketImprintSelectionResponse(final int primaryIndex, final int secondaryIndex) {
        this.primary = primaryIndex;
        this.secondary = secondaryIndex;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.IMPRINT_SELECTION_RESPONSE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_150787_b(this.primary);
        data.func_150787_b(this.secondary);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final Container container = player.field_71070_bA;
            if (container instanceof ContainerImprinter) {
                final int primaryIndex = data.func_150792_a();
                final int secondaryIndex = data.func_150792_a();
                ((ContainerImprinter)container).setSelection(primaryIndex, secondaryIndex);
            }
        }
    }
}
