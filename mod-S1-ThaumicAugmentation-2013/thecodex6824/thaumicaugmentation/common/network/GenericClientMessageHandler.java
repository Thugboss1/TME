// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class GenericClientMessageHandler<T extends IMessage> implements IMessageHandler<T, IMessage>
{
    public IMessage onMessage(final T message, final MessageContext ctx) {
        Minecraft.func_71410_x().func_152344_a(() -> ThaumicAugmentation.proxy.handlePacketClient(message, ctx));
        return null;
    }
}
