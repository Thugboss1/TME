// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.config;

import java.util.Iterator;
import java.util.ArrayList;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.client.network.NetHandlerPlayClient;
import java.util.List;
import slimeknights.mantle.network.AbstractPacket;

public abstract class AbstractConfigSyncPacket extends AbstractPacket
{
    private List<AbstractConfigFile> config;
    
    protected abstract AbstractConfig getConfig();
    
    @Override
    public IMessage handleClient(final NetHandlerPlayClient netHandler) {
        this.sync();
        return null;
    }
    
    @Override
    public IMessage handleServer(final NetHandlerPlayServer netHandler) {
        throw new UnsupportedOperationException("Trying to sync client configs to the server. You registered the packet for the wrong side.");
    }
    
    protected boolean sync() {
        return AbstractConfig.syncConfig(this.getConfig(), this.config);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.config = new ArrayList<AbstractConfigFile>();
        for (final AbstractConfigFile configFile : this.getConfig().configFileList) {
            final int length = buf.readInt();
            final byte[] data = new byte[length];
            buf.readBytes(data);
            this.config.add(configFile.loadFromPacket(data));
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        for (final AbstractConfigFile configFile : this.getConfig().configFileList) {
            final byte[] data = configFile.getPacketData();
            buf.writeInt(data.length);
            buf.writeBytes(data);
        }
    }
}
