// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.client.network.handler;

import javax.annotation.Nullable;
import li.cil.scannable.common.config.Settings;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import li.cil.scannable.common.network.message.MessageConfig;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public final class MessageHandlerConfig implements IMessageHandler<MessageConfig, IMessage>
{
    @Nullable
    public IMessage onMessage(final MessageConfig message, final MessageContext context) {
        Settings.setServerSettings(message.getSettings());
        return null;
    }
}
