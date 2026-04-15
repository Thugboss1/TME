// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network.packets;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.entity.player.EntityPlayer;
import thaumicenergistics.container.ContainerBase;
import net.minecraft.util.IThreadListener;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import java.io.OutputStream;
import io.netty.buffer.ByteBufOutputStream;
import thaumicenergistics.util.ThELog;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketJEIRecipe implements IMessage
{
    private NBTTagCompound tag;
    
    public PacketJEIRecipe() {
    }
    
    public PacketJEIRecipe(final NBTTagCompound tag) {
        this.tag = tag;
    }
    
    public void fromBytes(final ByteBuf buf) {
        try {
            this.tag = CompressedStreamTools.func_74796_a((InputStream)new ByteBufInputStream(buf));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        if (this.tag == null || this.tag.func_82582_d()) {
            ThELog.error("[FROM] TAG HAS NO INFO", new Object[0]);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        if (this.tag == null || this.tag.func_82582_d()) {
            ThELog.error("[TO] TAG HAS NO INFO", new Object[0]);
            return;
        }
        try {
            CompressedStreamTools.func_74799_a(this.tag, (OutputStream)new ByteBufOutputStream(buf));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        if (buf.writerIndex() >= 32676) {
            ThELog.warn("PacketJEIRecipe is too large! {}", buf.writerIndex());
            ThELog.warn("{}", this.tag.toString());
        }
    }
    
    public static class Handler implements IMessageHandler<PacketJEIRecipe, IMessage>
    {
        public IMessage onMessage(final PacketJEIRecipe message, final MessageContext ctx) {
            final NetHandlerPlayServer handler = ctx.getServerHandler();
            final EntityPlayerMP player = handler.field_147369_b;
            final IThreadListener thread = (IThreadListener)player.field_70170_p;
            thread.func_152344_a(() -> {
                if (player.field_71070_bA instanceof ContainerBase) {
                    ((ContainerBase)player.field_71070_bA).handleJEITransfer((EntityPlayer)player, message.tag);
                }
                return;
            });
            return null;
        }
    }
}
