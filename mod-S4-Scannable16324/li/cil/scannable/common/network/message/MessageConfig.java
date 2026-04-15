// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.network.message;

import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import li.cil.scannable.common.config.ServerSettings;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public final class MessageConfig implements IMessage
{
    private ServerSettings settings;
    
    public MessageConfig() {
        this.settings = new ServerSettings();
    }
    
    public ServerSettings getSettings() {
        return this.settings;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.settings = new ServerSettings(new PacketBuffer(buf));
    }
    
    public void toBytes(final ByteBuf buf) {
        this.settings.writeToBuffer(new PacketBuffer(buf));
    }
}
