// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import javax.annotation.Nonnull;

public class PacketContext
{
    @Nonnull
    public final IContextSender sender;
    @Nonnull
    public final PacketHolder holder;
    @Nullable
    public final MinecraftServer server;
    @Nonnull
    public final Side side;
    private IPacket reply;
    
    public PacketContext(final IContextSender sender, final PacketHolder holder, final MinecraftServer server) {
        this.sender = sender;
        this.holder = holder;
        this.server = server;
        this.side = FMLCommonHandler.instance().getEffectiveSide();
    }
    
    public PacketContext withReply(final IPacket reply) {
        this.reply = reply;
        return this;
    }
    
    public IPacket getReply() {
        return this.reply;
    }
    
    @Nullable
    public EntityPlayerMP getSender() {
        if (this.sender instanceof ContextSenderPlayerMP) {
            return ((ContextSenderPlayerMP)this.sender).asPlayer();
        }
        if (this.server != null && this.holder != null && this.holder.containsPlayer()) {
            return this.holder.getPlayer(this.server);
        }
        return null;
    }
    
    public interface IContextSender
    {
        Side from();
        
        EntityPlayerMP asPlayer();
        
        default EntityPlayer asBoundPlayer() {
            return (EntityPlayer)this.asPlayer();
        }
    }
    
    public static class ContextSenderServer implements IContextSender
    {
        final EntityPlayer player;
        
        public ContextSenderServer(final EntityPlayer player) {
            this.player = player;
        }
        
        @Override
        public Side from() {
            return Side.SERVER;
        }
        
        @Override
        public EntityPlayerMP asPlayer() {
            return null;
        }
        
        @Override
        public EntityPlayer asBoundPlayer() {
            return this.player;
        }
    }
    
    public static class ContextSenderPlayerMP implements IContextSender
    {
        public EntityPlayerMP player;
        
        public ContextSenderPlayerMP(final EntityPlayerMP player) {
            this.player = player;
        }
        
        @Override
        public Side from() {
            return Side.CLIENT;
        }
        
        @Override
        public EntityPlayerMP asPlayer() {
            return this.player;
        }
    }
}
