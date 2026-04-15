// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import java.util.Iterator;
import mekanism.common.base.IModule;
import io.netty.buffer.ByteBuf;
import org.apache.logging.log4j.LogManager;
import mekanism.common.Mekanism;
import mekanism.common.config.MekanismConfig;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketConfigSync implements IMessageHandler<ConfigSyncMessage, IMessage>
{
    private static final Logger LOGGER;
    
    public IMessage onMessage(final ConfigSyncMessage message, final MessageContext context) {
        MekanismConfig.setSyncedConfig(message.config);
        Mekanism.proxy.onConfigSync(true);
        return null;
    }
    
    static {
        LOGGER = LogManager.getLogger("Mekanism-PacketConfigSync");
    }
    
    public static class ConfigSyncMessage implements IMessage
    {
        private MekanismConfig config;
        
        public ConfigSyncMessage() {
            this.config = new MekanismConfig();
            this.config.client = null;
        }
        
        public ConfigSyncMessage(final MekanismConfig config) {
            this.config = config;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            this.config.general.write(dataStream);
            this.config.usage.write(dataStream);
            this.config.storage.write(dataStream);
            try {
                for (final IModule module : Mekanism.modulesLoaded) {
                    module.writeConfig(dataStream, this.config);
                }
            }
            catch (final Exception e) {
                PacketConfigSync.LOGGER.fatal("Something went wrong", (Throwable)e);
            }
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.config.general.read(dataStream);
            this.config.usage.read(dataStream);
            this.config.storage.read(dataStream);
            try {
                for (final IModule module : Mekanism.modulesLoaded) {
                    module.readConfig(dataStream, this.config);
                }
            }
            catch (final Exception e) {
                PacketConfigSync.LOGGER.fatal("Something went wrong", (Throwable)e);
            }
        }
    }
}
