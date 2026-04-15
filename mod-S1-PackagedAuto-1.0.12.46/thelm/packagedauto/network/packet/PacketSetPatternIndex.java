// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.network.packet;

import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import thelm.packagedauto.tile.TileEncoder;
import thelm.packagedauto.container.ContainerEncoder;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.ISelfHandleMessage;

public class PacketSetPatternIndex implements ISelfHandleMessage<IMessage>
{
    private int index;
    
    public PacketSetPatternIndex() {
    }
    
    public PacketSetPatternIndex(final int index) {
        this.index = index;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeByte(this.index);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.index = buf.readByte();
    }
    
    @Override
    public IMessage onMessage(final MessageContext ctx) {
        final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
        final WorldServer world = player.func_71121_q();
        world.func_152344_a(() -> {
            if (player.field_71070_bA instanceof ContainerEncoder) {
                final ContainerEncoder container = (ContainerEncoder)player.field_71070_bA;
                ((TileEncoder)container.tile).setPatternIndex(this.index);
                container.setupSlots();
            }
            return;
        });
        return null;
    }
}
