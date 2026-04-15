// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class GenericServerMessageHandler<T extends IMessage> implements IMessageHandler<T, IMessage>
{
    public IMessage onMessage(final T message, final MessageContext ctx) {
        ctx.getServerHandler().field_147369_b.field_71133_b.func_152344_a(() -> ThaumicAugmentation.proxy.handlePacketServer(message, ctx));
        return null;
    }
}
