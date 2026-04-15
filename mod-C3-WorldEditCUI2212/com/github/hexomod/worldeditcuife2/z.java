// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.fml.common.FMLLog;
import org.apache.logging.log4j.Level;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import java.util.List;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.lang.ref.WeakReference;
import io.netty.util.AttributeKey;
import io.netty.channel.ChannelHandler;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import io.netty.handler.codec.MessageToMessageCodec;

@ChannelHandler.Sharable
public abstract class z<A> extends MessageToMessageCodec<FMLProxyPacket, A>
{
    private Class<? extends A> b;
    public static final AttributeKey<ThreadLocal<WeakReference<FMLProxyPacket>>> a;
    
    public void handlerAdded(final ChannelHandlerContext ctx) throws Exception {
        super.handlerAdded(ctx);
        ctx.attr((AttributeKey)z.a).set((Object)new ThreadLocal());
    }
    
    public z a(final Class<? extends A> clazz) {
        this.b = clazz;
        return this;
    }
    
    public abstract void a(final ChannelHandlerContext p0, final A p1, final ByteBuf p2) throws Exception;
    
    protected void encode(final ChannelHandlerContext ctx, final A msg, final List<Object> out) throws Exception {
        final PacketBuffer buffer = new PacketBuffer(Unpooled.buffer());
        this.a(ctx, msg, (ByteBuf)buffer);
        final FMLProxyPacket proxy = new FMLProxyPacket(buffer, (String)ctx.channel().attr(NetworkRegistry.FML_CHANNEL).get());
        final WeakReference<FMLProxyPacket> ref = ((ThreadLocal)ctx.attr((AttributeKey)z.a).get()).get();
        final FMLProxyPacket old = (ref == null) ? null : ref.get();
        if (old != null) {
            proxy.setDispatcher(old.getDispatcher());
        }
        out.add(proxy);
    }
    
    public abstract void a(final ChannelHandlerContext p0, final ByteBuf p1, final A p2);
    
    protected void a(final ChannelHandlerContext ctx, final FMLProxyPacket msg, final List<Object> out) throws Exception {
        this.a(msg);
        final ByteBuf payload = msg.payload().duplicate();
        if (payload.readableBytes() < 1) {
            FMLLog.log(Level.ERROR, "The BukkitMessageToMessageCodec has received an empty buffer on channel %s, likely a result of a LAN server issue. Pipeline parts : %s", new Object[] { ctx.channel().attr(NetworkRegistry.FML_CHANNEL), ctx.pipeline().toString() });
        }
        final A newMsg = (A)this.b.newInstance();
        ((ThreadLocal)ctx.attr((AttributeKey)z.a).get()).set(new WeakReference(msg));
        this.a(ctx, payload.slice(), newMsg);
        out.add(newMsg);
    }
    
    protected void a(final FMLProxyPacket msg) {
    }
    
    public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable cause) throws Exception {
        FMLLog.log(Level.ERROR, cause, "BukkitMessageToMessageCodec exception caught", new Object[0]);
        super.exceptionCaught(ctx, cause);
    }
    
    static {
        a = AttributeKey.valueOf("wecuife:inboundpacket");
    }
}
