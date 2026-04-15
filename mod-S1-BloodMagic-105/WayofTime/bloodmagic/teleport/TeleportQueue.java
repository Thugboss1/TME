// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.teleport;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.ArrayList;
import java.util.List;

public class TeleportQueue
{
    private static TeleportQueue INSTANCE;
    private static List<ITeleport> queue;
    
    private TeleportQueue() {
        TeleportQueue.queue = new ArrayList<ITeleport>();
    }
    
    public void addITeleport(final ITeleport iTeleport) {
        TeleportQueue.queue.add(iTeleport);
    }
    
    @SubscribeEvent
    public void serverTick(final TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        for (final ITeleport iTeleport : TeleportQueue.queue) {
            iTeleport.teleport();
        }
        TeleportQueue.queue.clear();
    }
    
    public static TeleportQueue getInstance() {
        return TeleportQueue.INSTANCE;
    }
    
    static {
        TeleportQueue.INSTANCE = new TeleportQueue();
    }
}
