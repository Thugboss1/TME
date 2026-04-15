// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.lib.network.playerdata;

import net.minecraft.util.IThreadListener;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketPlayerFlagToServer implements IMessage, IMessageHandler<PacketPlayerFlagToServer, IMessage>
{
    byte flag;
    
    public PacketPlayerFlagToServer() {
    }
    
    public PacketPlayerFlagToServer(final EntityLivingBase player, final int i) {
        this.flag = (byte)i;
    }
    
    public void toBytes(final ByteBuf buffer) {
        buffer.writeByte((int)this.flag);
    }
    
    public void fromBytes(final ByteBuf buffer) {
        this.flag = buffer.readByte();
    }
    
    public IMessage onMessage(final PacketPlayerFlagToServer message, final MessageContext ctx) {
        final IThreadListener mainThread = (IThreadListener)ctx.getServerHandler().field_147369_b.func_71121_q();
        mainThread.func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                if (ctx.getServerHandler().field_147369_b != null) {
                    final EntityPlayer player = (EntityPlayer)ctx.getServerHandler().field_147369_b;
                    switch (message.flag) {
                        case 1: {
                            player.field_70143_R = 0.0f;
                            break;
                        }
                    }
                }
            }
        });
        return null;
    }
}
