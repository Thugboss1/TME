// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import forestry.core.gui.ContainerTile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketGuiEnergy extends ForestryPacket implements IForestryPacketClient
{
    private final int windowId;
    private final int value;
    
    public PacketGuiEnergy(final int windowId, final int value) {
        this.windowId = windowId;
        this.value = value;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.GUI_ENERGY;
    }
    
    public void writeData(final PacketBufferForestry data) {
        data.func_150787_b(this.windowId);
        data.func_150787_b(this.value);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final int windowId = data.func_150792_a();
            final int value = data.func_150792_a();
            if (player.field_71070_bA instanceof ContainerTile && player.field_71070_bA.field_75152_c == windowId) {
                ((ContainerTile)player.field_71070_bA).onGuiEnergy(value);
            }
        }
    }
}
