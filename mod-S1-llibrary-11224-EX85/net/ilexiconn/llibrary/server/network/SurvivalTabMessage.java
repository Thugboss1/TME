// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.network;

import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.ilexiconn.llibrary.server.event.SurvivalTabClickEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;

public class SurvivalTabMessage extends AbstractMessage<SurvivalTabMessage>
{
    private String label;
    
    public SurvivalTabMessage() {
    }
    
    public SurvivalTabMessage(final String label) {
        this.label = label;
    }
    
    @Override
    public void onClientReceived(final Minecraft client, final SurvivalTabMessage message, final EntityPlayer player, final MessageContext messageContext) {
    }
    
    @Override
    public void onServerReceived(final MinecraftServer server, final SurvivalTabMessage message, final EntityPlayer player, final MessageContext messageContext) {
        MinecraftForge.EVENT_BUS.post((Event)new SurvivalTabClickEvent(message.label, player));
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.label = ByteBufUtils.readUTF8String(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.label);
    }
}
