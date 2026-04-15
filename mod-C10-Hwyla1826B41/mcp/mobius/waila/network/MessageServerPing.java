// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.network;

import mcp.mobius.waila.Waila;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import net.minecraftforge.common.config.ConfigCategory;
import mcp.mobius.waila.api.impl.ConfigHandler;
import javax.annotation.Nullable;
import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageServerPing implements IMessage
{
    public Map<String, Boolean> forcedKeys;
    
    public MessageServerPing() {
        this.forcedKeys = Maps.newHashMap();
    }
    
    public MessageServerPing(@Nullable final Map<String, Boolean> forcedKeys) {
        this.forcedKeys = Maps.newHashMap();
        if (forcedKeys != null) {
            this.forcedKeys = forcedKeys;
            return;
        }
        final ConfigCategory serverForcing = ConfigHandler.instance().config.getCategory("server_forcing");
        for (final String key : serverForcing.keySet()) {
            if (serverForcing.get(key).getBoolean(false)) {
                this.forcedKeys.put(key, ConfigHandler.instance().getConfig(key));
            }
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        for (int amount = buf.readInt(), i = 0; i < amount; ++i) {
            this.forcedKeys.put(ByteBufUtils.readUTF8String(buf), buf.readBoolean());
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.forcedKeys.size());
        for (final Map.Entry<String, Boolean> entry : this.forcedKeys.entrySet()) {
            ByteBufUtils.writeUTF8String(buf, (String)entry.getKey());
            buf.writeBoolean((boolean)entry.getValue());
        }
    }
    
    public static class Handler implements IMessageHandler<MessageServerPing, IMessage>
    {
        public IMessage onMessage(final MessageServerPing message, final MessageContext ctx) {
            Waila.LOGGER.info("Received server authentication msg. Remote sync will be activated");
            Waila.instance.serverPresent = true;
            for (final String key : message.forcedKeys.keySet()) {
                Waila.LOGGER.info("Received forced key config {} : {}", (Object)key, (Object)message.forcedKeys.get(key));
            }
            ConfigHandler.instance().forcedConfigs = message.forcedKeys;
            return null;
        }
    }
}
