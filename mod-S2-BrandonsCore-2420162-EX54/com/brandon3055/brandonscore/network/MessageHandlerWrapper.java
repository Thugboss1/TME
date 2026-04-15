// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class MessageHandlerWrapper<REQ extends IMessage, REPLY extends IMessage> implements IMessageHandler<REQ, REPLY>
{
    public REPLY onMessage(final REQ message, final MessageContext ctx) {
        final PacketSyncObject<REQ, REPLY> syncObject = new PacketSyncObject<REQ, REPLY>(message, ctx) {
            @Override
            public void run() {
                this.reply = MessageHandlerWrapper.this.handleMessage(this.message, this.ctx);
            }
        };
        if (ctx.side == Side.CLIENT) {
            syncObject.addPacketClient();
        }
        else {
            syncObject.addPacketServer();
        }
        return syncObject.reply;
    }
    
    public abstract REPLY handleMessage(final REQ p0, final MessageContext p1);
}
