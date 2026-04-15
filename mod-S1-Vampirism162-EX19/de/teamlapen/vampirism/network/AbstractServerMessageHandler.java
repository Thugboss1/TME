// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.network;

import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.lib.lib.network.AbstractPacketDispatcher;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.lib.lib.network.AbstractMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class AbstractServerMessageHandler<T extends IMessage> extends AbstractMessageHandler<T>
{
    @Override
    public final IMessage handleClientMessage(final EntityPlayer player, final T message, final MessageContext ctx) {
        return null;
    }
    
    @Override
    protected AbstractPacketDispatcher getDispatcher() {
        return VampirismMod.dispatcher;
    }
}
