// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import appeng.api.storage.data.IAEFluidStack;
import appeng.fluids.container.ContainerFluidTerminal;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import appeng.core.AELog;
import io.netty.buffer.ByteBuf;
import appeng.fluids.util.AEFluidStack;
import appeng.core.sync.AppEngPacket;

public class PacketTargetFluidStack extends AppEngPacket
{
    private AEFluidStack stack;
    
    public PacketTargetFluidStack(final ByteBuf stream) {
        try {
            if (stream.readableBytes() > 0) {
                this.stack = (AEFluidStack)AEFluidStack.fromPacket(stream);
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
    
    public PacketTargetFluidStack(final AEFluidStack stack) {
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
        if (player.field_71070_bA instanceof ContainerFluidTerminal) {
            ((ContainerFluidTerminal)player.field_71070_bA).setTargetStack(this.stack);
        }
    }
}
