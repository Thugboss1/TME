// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.network;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.IThreadListener;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.google.common.base.Preconditions;
import binnie.core.AbstractMod;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import binnie.core.network.packet.MessageBinnie;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public abstract class BinniePacketHandler implements IMessageHandler<MessageBinnie, IMessage>
{
    @SidedProxy(modId = "binniecore")
    private static MessageProxy messageProxy;
    @Nullable
    private IPacketProvider provider;
    
    public BinniePacketHandler(final AbstractMod mod) {
        this.setProvider(mod);
    }
    
    private IPacketProvider getProvider() {
        Preconditions.checkState(this.provider != null, (Object)"provider has not been set.");
        return this.provider;
    }
    
    public void setProvider(final IPacketProvider provider) {
        this.provider = provider;
    }
    
    @Nullable
    public IMessage onMessage(final MessageBinnie message, final MessageContext ctx) {
        final int packetId = message.getId();
        for (final IPacketID id : this.getProvider().getPacketIDs()) {
            if (id.ordinal() == packetId) {
                BinniePacketHandler.messageProxy.onMessage(id, message, ctx);
                return null;
            }
        }
        return null;
    }
    
    private abstract static class MessageProxy
    {
        protected static void checkThreadAndEnqueue(final IPacketID id, final MessageBinnie message, final MessageContext ctx, final IThreadListener threadListener) {
            if (!threadListener.func_152345_ab()) {
                threadListener.func_152344_a(() -> id.onMessage(message, ctx));
            }
        }
        
        public abstract void onMessage(final IPacketID p0, final MessageBinnie p1, final MessageContext p2);
    }
    
    @SideOnly(Side.CLIENT)
    public static class ClientProxy extends MessageProxy
    {
        @Override
        public void onMessage(final IPacketID id, final MessageBinnie message, final MessageContext ctx) {
            MessageProxy.checkThreadAndEnqueue(id, message, ctx, (IThreadListener)Minecraft.func_71410_x());
        }
    }
    
    public static class ServerProxy extends MessageProxy
    {
        @Override
        public void onMessage(final IPacketID id, final MessageBinnie message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            MessageProxy.checkThreadAndEnqueue(id, message, ctx, (IThreadListener)player.func_71121_q());
        }
    }
}
