// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network.packets;

import com.rwtema.extrautils2.keyhandler.KeyAlt;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.XUPacketClientToServer;

@NetworkHandler.XUPacket
public class PacketUseItemAlt extends XUPacketClientToServer
{
    private boolean sprint;
    private EntityPlayer player;
    
    public PacketUseItemAlt() {
    }
    
    public PacketUseItemAlt(final boolean sprint) {
        this.sprint = sprint;
    }
    
    @Override
    public void writeData() throws Exception {
        this.writeBoolean(this.sprint);
    }
    
    @Override
    public void readData(final EntityPlayer player) {
        this.sprint = this.readBoolean();
        this.player = player;
    }
    
    @Override
    public Runnable doStuffServer() {
        return new Runnable() {
            @Override
            public void run() {
                KeyAlt.setValue(PacketUseItemAlt.this.player, PacketUseItemAlt.this.sprint);
            }
        };
    }
}
