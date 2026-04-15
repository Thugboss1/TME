// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.net;

import java.util.function.Supplier;
import net.minecraft.entity.player.EntityPlayer;
import tk.zeitheron.botanicadds.init.ItemsBA;
import com.zeitheron.hammercore.net.PacketContext;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketLC implements IPacket
{
    public IPacket executeOnServer(final PacketContext net) {
        ItemsBA.MANA_STEALER_SWORD.trySpawnBurst((EntityPlayer)net.getSender());
        return null;
    }
    
    static {
        IPacket.handle((Class)PacketLC.class, (Supplier)PacketLC::new);
    }
}
