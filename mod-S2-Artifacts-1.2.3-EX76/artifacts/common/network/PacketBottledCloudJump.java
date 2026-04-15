// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.network;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.SoundEvents;
import artifacts.common.init.ModSoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketBottledCloudJump implements IMessage
{
    boolean isFart;
    
    public PacketBottledCloudJump() {
    }
    
    public PacketBottledCloudJump(final boolean isFart) {
        this.isFart = isFart;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.isFart = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.isFart);
    }
    
    public static class PacketHandler implements IMessageHandler<PacketBottledCloudJump, IMessage>
    {
        public IMessage onMessage(final PacketBottledCloudJump message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> {
                player.field_70143_R = 0.0f;
                player.func_70664_aZ();
                if (message.isFart) {
                    player.func_184185_a(ModSoundEvents.FART, 1.0f, 0.9f + player.func_70681_au().nextFloat() * 0.2f);
                }
                else {
                    player.func_184185_a(SoundEvents.field_187548_af, 1.0f, 0.9f + player.func_70681_au().nextFloat() * 0.2f);
                }
                return;
            });
            return null;
        }
    }
}
