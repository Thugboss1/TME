// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class SetStepHeightPacket extends AbstractPacketThreadsafe
{
    private float stepHeight;
    
    public SetStepHeightPacket() {
    }
    
    public SetStepHeightPacket(final float stepHeight) {
        this.stepHeight = stepHeight;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        Minecraft.func_71410_x().field_71439_g.field_70138_W = this.stepHeight;
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        throw new UnsupportedOperationException("Client side only!");
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.stepHeight = buf.readFloat();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeFloat(this.stepHeight);
    }
}
