// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.net;

import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.FTBLibConfig;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

enum MessageToServerHandler implements IMessageHandler<MessageToServer, IMessage>
{
    INSTANCE;
    
    public IMessage onMessage(final MessageToServer message, final MessageContext context) {
        FMLCommonHandler.instance().getWorldThread(context.netHandler).func_152344_a(() -> {
            if (FTBLibConfig.debugging.log_network) {
                FTBLib.LOGGER.info("Net TX: " + message.getClass().getName());
            }
            message.onMessage(context.getServerHandler().field_147369_b);
            return;
        });
        return null;
    }
}
