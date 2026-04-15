// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network;

import io.netty.channel.ChannelHandlerContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;

public abstract class XUPacketBase extends XUPacketBuffer
{
    EntityPlayer callback;
    
    public XUPacketBase() {
        super(null);
    }
    
    public abstract void writeData() throws Exception;
    
    public abstract void readData(final EntityPlayer p0);
    
    public abstract Runnable doStuffServer();
    
    @SideOnly(Side.CLIENT)
    public abstract Runnable doStuffClient();
    
    public abstract boolean isValidSenderSide(final Side p0);
    
    public void loadAdditonalData(final Side server, final ChannelHandlerContext ctx) {
    }
}
