// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import net.minecraft.entity.player.EntityPlayerMP;
import mezz.jei.util.Log;
import mezz.jei.network.packets.PacketJei;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import mezz.jei.network.PacketHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.network.FMLEventChannel;

public class ProxyCommon
{
    @Nullable
    protected FMLEventChannel channel;
    
    public void preInit(final FMLPreInitializationEvent event) {
        final PacketHandler packetHandler = new PacketHandler();
        (this.channel = NetworkRegistry.INSTANCE.newEventDrivenChannel("jei")).register((Object)packetHandler);
    }
    
    public void init(final FMLInitializationEvent event) {
    }
    
    public void loadComplete(final FMLLoadCompleteEvent event) {
    }
    
    public void sendPacketToServer(final PacketJei packet) {
        Log.get().error("Tried to send packet to the server from the server: {}", (Object)packet);
    }
    
    public void sendPacketToClient(final PacketJei packet, final EntityPlayerMP player) {
        if (this.channel != null) {
            this.channel.sendTo(packet.getPacket(), player);
        }
    }
}
