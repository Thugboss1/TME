// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.p2p;

import java.util.UUID;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.HCNet;

public class P2PManager
{
    @SideOnly(Side.CLIENT)
    public void sendTo(final ITask packet, final String... usernames) {
        HCNet.INSTANCE.sendToServer(new PacketSendTaskNamed(packet, usernames));
    }
    
    @SideOnly(Side.CLIENT)
    public void sendTo(final ITask packet, final UUID... playerUids) {
        HCNet.INSTANCE.sendToServer(new PacketSendTaskUUID(packet, playerUids));
    }
    
    @SideOnly(Side.CLIENT)
    public void sendToDimension(final ITask packet, final int... dims) {
        HCNet.INSTANCE.sendToServer(new PacketSendTaskDim(packet, dims));
    }
}
