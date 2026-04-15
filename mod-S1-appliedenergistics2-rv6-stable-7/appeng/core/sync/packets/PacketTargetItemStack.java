// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import appeng.api.storage.data.IAEItemStack;
import appeng.container.AEBaseContainer;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import appeng.core.AELog;
import io.netty.buffer.ByteBuf;
import appeng.util.item.AEItemStack;
import appeng.core.sync.AppEngPacket;

public class PacketTargetItemStack extends AppEngPacket
{
    private AEItemStack stack;
    
    public PacketTargetItemStack(final ByteBuf stream) {
        try {
            if (stream.readableBytes() > 0) {
                this.stack = AEItemStack.fromPacket(stream);
            }
            else {
                this.stack = null;
            }
        }
        catch (final Exception ex) {
            AELog.debug(ex);
            this.stack = null;
        }
    }
    
    public PacketTargetItemStack(final AEItemStack stack) {
        this.stack = stack;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        if (stack != null) {
            try {
                stack.writeToPacket(data);
            }
            catch (final Exception ex) {
                AELog.debug(ex);
            }
        }
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        if (player.field_71070_bA instanceof AEBaseContainer) {
            ((AEBaseContainer)player.field_71070_bA).setTargetStack(this.stack);
        }
    }
}
