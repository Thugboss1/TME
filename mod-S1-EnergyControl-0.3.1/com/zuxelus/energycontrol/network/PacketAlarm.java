// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.network;

import java.util.Arrays;
import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.EnergyControlConfig;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketAlarm implements IMessage, IMessageHandler<PacketAlarm, IMessage>
{
    private int maxAlarmRange;
    private String[] allowedAlarms;
    
    public PacketAlarm() {
    }
    
    public PacketAlarm(final int range, final String[] alarms) {
        this.maxAlarmRange = range;
        this.allowedAlarms = alarms;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.maxAlarmRange = buf.readInt();
        this.allowedAlarms = ByteBufUtils.readUTF8String(buf).split(",");
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.maxAlarmRange);
        ByteBufUtils.writeUTF8String(buf, String.join(",", (CharSequence[])this.allowedAlarms));
    }
    
    public IMessage onMessage(final PacketAlarm message, final MessageContext ctx) {
        EnergyControlConfig.maxAlarmRange = message.maxAlarmRange;
        EnergyControl.instance.serverAllowedAlarms = Arrays.asList(message.allowedAlarms);
        return null;
    }
}
