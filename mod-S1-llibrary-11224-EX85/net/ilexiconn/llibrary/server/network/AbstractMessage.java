// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.network;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class AbstractMessage<T extends AbstractMessage<T>> implements IMessage, IMessageHandler<T, IMessage>
{
    public IMessage onMessage(final T message, final MessageContext messageContext) {
        LLibrary.PROXY.handleMessage(message, messageContext);
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public abstract void onClientReceived(final Minecraft p0, final T p1, final EntityPlayer p2, final MessageContext p3);
    
    public abstract void onServerReceived(final MinecraftServer p0, final T p1, final EntityPlayer p2, final MessageContext p3);
    
    public boolean registerOnSide(final Side side) {
        return true;
    }
}
