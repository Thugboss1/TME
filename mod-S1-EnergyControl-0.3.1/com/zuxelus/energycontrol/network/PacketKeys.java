// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.network;

import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketKeys implements IMessage, IMessageHandler<PacketKeys, IMessage>
{
    private boolean altPressed;
    
    public PacketKeys() {
    }
    
    public PacketKeys(final boolean altPressed) {
        this.altPressed = altPressed;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.altPressed = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.altPressed);
    }
    
    public IMessage onMessage(final PacketKeys message, final MessageContext ctx) {
        EnergyControl.altPressed.put((EntityPlayer)ctx.getServerHandler().field_147369_b, message.altPressed);
        return null;
    }
}
