// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.network;

import de.teamlapen.lib.VampLib;
import de.teamlapen.lib.lib.network.AbstractPacketDispatcher;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.lib.lib.network.AbstractMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class RequestPlayerUpdatePacket implements IMessage
{
    public void fromBytes(final ByteBuf buf) {
    }
    
    public void toBytes(final ByteBuf buf) {
    }
    
    public static class Handler extends AbstractMessageHandler<RequestPlayerUpdatePacket>
    {
        @Override
        public IMessage handleClientMessage(final EntityPlayer player, final RequestPlayerUpdatePacket message, final MessageContext ctx) {
            return null;
        }
        
        @Override
        public IMessage handleServerMessage(final EntityPlayer player, final RequestPlayerUpdatePacket message, final MessageContext ctx) {
            return (IMessage)UpdateEntityPacket.createJoinWorldPacket((Entity)player).markAsPlayerItself();
        }
        
        @Override
        protected AbstractPacketDispatcher getDispatcher() {
            return VampLib.dispatcher;
        }
        
        @Override
        protected boolean handleOnMainThread() {
            return true;
        }
    }
}
