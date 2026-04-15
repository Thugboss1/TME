// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator.network;

import xyz.vsngamer.elevator.init.ModConfig;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class SyncConfigHandler implements IMessageHandler<SyncConfig, IMessage>
{
    public IMessage onMessage(final SyncConfig message, final MessageContext ctx) {
        ModConfig.setClientConfig(message.getSameColor(), message.getRange());
        return null;
    }
}
