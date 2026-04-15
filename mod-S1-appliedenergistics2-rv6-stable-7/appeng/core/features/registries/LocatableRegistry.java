// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import appeng.util.Platform;
import appeng.api.events.LocatableEventAnnounce;
import net.minecraftforge.common.MinecraftForge;
import java.util.HashMap;
import appeng.api.features.ILocatable;
import java.util.Map;
import appeng.api.features.ILocatableRegistry;

public final class LocatableRegistry implements ILocatableRegistry
{
    private final Map<Long, ILocatable> set;
    
    public LocatableRegistry() {
        this.set = new HashMap<Long, ILocatable>();
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void updateLocatable(final LocatableEventAnnounce e) {
        if (Platform.isClient()) {
            return;
        }
        if (e.change == LocatableEventAnnounce.LocatableEvent.REGISTER) {
            this.set.put(e.target.getLocatableSerial(), e.target);
        }
        else if (e.change == LocatableEventAnnounce.LocatableEvent.UNREGISTER) {
            this.set.remove(e.target.getLocatableSerial());
        }
    }
    
    @Override
    public ILocatable getLocatableBy(final long serial) {
        return this.set.get(serial);
    }
}
