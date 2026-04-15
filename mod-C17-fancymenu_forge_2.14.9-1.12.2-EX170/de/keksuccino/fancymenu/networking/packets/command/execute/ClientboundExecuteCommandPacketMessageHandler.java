// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.networking.packets.command.execute;

import org.apache.logging.log4j.LogManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class ClientboundExecuteCommandPacketMessageHandler implements IMessageHandler<ExecuteCommandPacketMessage, IMessage>
{
    private static final Logger LOGGER;
    
    public IMessage onMessage(final ExecuteCommandPacketMessage msg, final MessageContext ctx) {
        Minecraft.func_71410_x().func_152344_a(() -> ExecuteCommandPacketUtil.sendChatMessage(msg.command));
        return null;
    }
    
    static {
        LOGGER = LogManager.getLogger("fancymenu/ClientboundExecuteCommandPacketHandler");
    }
}
