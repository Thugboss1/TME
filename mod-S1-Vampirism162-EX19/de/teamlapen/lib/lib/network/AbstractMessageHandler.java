// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.network;

import de.teamlapen.lib.VampLib;
import net.minecraft.util.IThreadListener;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.WorldServer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class AbstractMessageHandler<T extends IMessage> implements IMessageHandler<T, IMessage>
{
    @SideOnly(Side.CLIENT)
    public abstract IMessage handleClientMessage(final EntityPlayer p0, final T p1, final MessageContext p2);
    
    public abstract IMessage handleServerMessage(final EntityPlayer p0, final T p1, final MessageContext p2);
    
    public IMessage onMessage(final T message, final MessageContext ctx) {
        if (ctx.side.isClient()) {
            if (this.handleOnMainThread()) {
                final AbstractPacketDispatcher dispatcher = this.getDispatcher();
                final IThreadListener mainThread = (IThreadListener)Minecraft.func_71410_x();
                mainThread.func_152344_a(() -> {
                    final EntityPlayer player = this.getPlayerEntityByProxy(ctx);
                    final IMessage response = this.handleClientMessage(player, message, ctx);
                    if (response != null) {
                        dispatcher.sendToServer(response);
                    }
                    return;
                });
                return null;
            }
            return this.handleClientMessage(this.getPlayerEntityByProxy(ctx), message, ctx);
        }
        else {
            if (this.handleOnMainThread()) {
                final AbstractPacketDispatcher dispatcher = this.getDispatcher();
                final IThreadListener mainThread = (IThreadListener)ctx.getServerHandler().field_147369_b.func_130014_f_();
                mainThread.func_152344_a(() -> {
                    final EntityPlayer player2 = this.getPlayerEntityByProxy(ctx);
                    final IMessage response2 = this.handleServerMessage(player2, message, ctx);
                    if (response2 != null) {
                        dispatcher.sendTo(response2, (EntityPlayerMP)player2);
                    }
                    return;
                });
                return null;
            }
            return this.handleServerMessage(this.getPlayerEntityByProxy(ctx), message, ctx);
        }
    }
    
    protected abstract AbstractPacketDispatcher getDispatcher();
    
    protected EntityPlayer getPlayerEntityByProxy(final MessageContext ctx) {
        return VampLib.proxy.getPlayerEntity(ctx);
    }
    
    protected abstract boolean handleOnMainThread();
}
