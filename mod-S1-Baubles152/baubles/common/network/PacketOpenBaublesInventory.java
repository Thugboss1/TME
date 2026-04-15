// 
// Decompiled by Procyon v0.6.0
// 

package baubles.common.network;

import net.minecraft.util.IThreadListener;
import baubles.common.Baubles;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketOpenBaublesInventory implements IMessage, IMessageHandler<PacketOpenBaublesInventory, IMessage>
{
    public void toBytes(final ByteBuf buffer) {
    }
    
    public void fromBytes(final ByteBuf buffer) {
    }
    
    public IMessage onMessage(final PacketOpenBaublesInventory message, final MessageContext ctx) {
        final IThreadListener mainThread = (IThreadListener)ctx.getServerHandler().field_147369_b.field_70170_p;
        mainThread.func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                ctx.getServerHandler().field_147369_b.field_71070_bA.func_75134_a((EntityPlayer)ctx.getServerHandler().field_147369_b);
                ctx.getServerHandler().field_147369_b.openGui((Object)Baubles.instance, 0, ctx.getServerHandler().field_147369_b.field_70170_p, 0, 0, 0);
            }
        });
        return null;
    }
}
