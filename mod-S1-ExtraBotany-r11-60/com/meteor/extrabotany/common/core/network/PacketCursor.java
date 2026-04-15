// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.client.entity.EntityPlayerSP;
import com.meteor.extrabotany.client.core.handler.EventHandlerClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;

public class PacketCursor extends AbstractPacketThreadsafe
{
    public boolean getCursor;
    
    public PacketCursor(final boolean getCursor) {
        this.getCursor = false;
        this.getCursor = getCursor;
    }
    
    @Override
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (this.getCursor) {
            EventHandlerClient.loadCursor();
        }
    }
    
    @Override
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.getCursor = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.getCursor);
    }
}
