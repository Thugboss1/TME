// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class y extends z<IMessage>
{
    @Override
    public void a(final ChannelHandlerContext ctx, final IMessage msg, final ByteBuf target) throws Exception {
        msg.toBytes(target);
    }
    
    @Override
    public void a(final ChannelHandlerContext ctx, final ByteBuf source, final IMessage msg) {
        msg.fromBytes(source);
    }
}
