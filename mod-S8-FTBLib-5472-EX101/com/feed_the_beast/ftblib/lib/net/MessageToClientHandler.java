// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.net;

import com.feed_the_beast.ftblib.FTBLib;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

enum MessageToClientHandler implements IMessageHandler<MessageToClient, IMessage>
{
    INSTANCE;
    
    public IMessage onMessage(final MessageToClient message, final MessageContext context) {
        FMLCommonHandler.instance().getWorldThread(context.netHandler).func_152344_a(() -> FTBLib.PROXY.handleClientMessage(message));
        return null;
    }
}
