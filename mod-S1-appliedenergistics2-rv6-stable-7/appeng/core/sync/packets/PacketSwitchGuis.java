// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraft.tileentity.TileEntity;
import appeng.container.ContainerOpenContext;
import net.minecraft.inventory.Container;
import appeng.util.Platform;
import appeng.container.AEBaseContainer;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import appeng.core.sync.GuiBridge;
import appeng.core.sync.AppEngPacket;

public class PacketSwitchGuis extends AppEngPacket
{
    private final GuiBridge newGui;
    
    public PacketSwitchGuis(final ByteBuf stream) {
        this.newGui = GuiBridge.values()[stream.readInt()];
    }
    
    public PacketSwitchGuis(final GuiBridge newGui) {
        this.newGui = newGui;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeInt(newGui.ordinal());
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final Container c = player.field_71070_bA;
        if (c instanceof AEBaseContainer) {
            final AEBaseContainer bc = (AEBaseContainer)c;
            final ContainerOpenContext context = bc.getOpenContext();
            if (context != null) {
                final TileEntity te = context.getTile();
                Platform.openGUI(player, te, context.getSide(), this.newGui);
            }
        }
    }
}
