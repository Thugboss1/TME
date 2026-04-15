// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.client.network.handler;

import javax.annotation.Nullable;
import li.cil.scannable.client.scanning.ScanResultProviderStructure;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import li.cil.scannable.common.network.message.MessageStructureResponse;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public final class MessageHandlerStructureResponse implements IMessageHandler<MessageStructureResponse, IMessage>
{
    @Nullable
    public IMessage onMessage(final MessageStructureResponse message, final MessageContext context) {
        ScanResultProviderStructure.INSTANCE.setStructures(message.getStructures());
        return null;
    }
}
