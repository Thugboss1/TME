// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.network;

import com.google.common.collect.Maps;
import com.jaquadro.minecraft.storagedrawers.config.ConfigManager;
import com.jaquadro.minecraft.storagedrawers.config.PlayerConfigSetting;
import java.util.Map;
import java.util.UUID;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class BoolConfigUpdateMessage implements IMessage
{
    private String uuid;
    private String key;
    private boolean value;
    
    public BoolConfigUpdateMessage() {
    }
    
    public BoolConfigUpdateMessage(final String uuid, final String key, final boolean value) {
        this.uuid = uuid;
        this.key = key;
        this.value = value;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.uuid = ByteBufUtils.readUTF8String(buf);
        this.key = ByteBufUtils.readUTF8String(buf);
        this.value = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.uuid);
        ByteBufUtils.writeUTF8String(buf, this.key);
        buf.writeBoolean(this.value);
    }
    
    public static class Handler implements IMessageHandler<BoolConfigUpdateMessage, IMessage>
    {
        public IMessage onMessage(final BoolConfigUpdateMessage message, final MessageContext ctx) {
            if (ctx.side == Side.SERVER) {
                UUID playerUniqueId;
                try {
                    playerUniqueId = UUID.fromString(message.uuid);
                }
                catch (final IllegalArgumentException e) {
                    return null;
                }
                Map<String, PlayerConfigSetting<?>> clientMap = ConfigManager.serverPlayerConfigSettings.get(playerUniqueId);
                if (clientMap == null) {
                    clientMap = Maps.newHashMap();
                }
                clientMap.put(message.key, new PlayerConfigSetting<Object>(message.key, message.value, playerUniqueId));
                ConfigManager.serverPlayerConfigSettings.put(playerUniqueId, clientMap);
            }
            return null;
        }
    }
}
