// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.network.packet;

import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import thelm.packagedauto.tile.TilePackagerExtension;
import thelm.packagedauto.container.ContainerPackagerExtension;
import thelm.packagedauto.tile.TilePackager;
import thelm.packagedauto.container.ContainerPackager;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.ISelfHandleMessage;

public class PacketChangePackaging implements ISelfHandleMessage<IMessage>
{
    public void toBytes(final ByteBuf buf) {
    }
    
    public void fromBytes(final ByteBuf buf) {
    }
    
    @Override
    public IMessage onMessage(final MessageContext ctx) {
        final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
        final WorldServer world = player.func_71121_q();
        world.func_152344_a(() -> {
            if (player.field_71070_bA instanceof ContainerPackager) {
                final ContainerPackager container = (ContainerPackager)player.field_71070_bA;
                ((TilePackager)container.tile).changePackagingMode();
            }
            if (player.field_71070_bA instanceof ContainerPackagerExtension) {
                final ContainerPackagerExtension container2 = (ContainerPackagerExtension)player.field_71070_bA;
                ((TilePackagerExtension)container2.tile).changePackagingMode();
            }
            return;
        });
        return null;
    }
}
