// 
// Decompiled by Procyon v0.6.0
// 

package appeng.hooks;

import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketCompassRequest;
import appeng.core.sync.network.NetworkHandler;
import java.util.Iterator;
import java.util.HashMap;

public class CompassManager
{
    public static final CompassManager INSTANCE;
    private final HashMap<CompassRequest, CompassResult> requests;
    
    public CompassManager() {
        this.requests = new HashMap<CompassRequest, CompassResult>();
    }
    
    public void postResult(final long attunement, final int x, final int y, final int z, final CompassResult result) {
        final CompassRequest r = new CompassRequest(attunement, x, y, z);
        this.requests.put(r, result);
    }
    
    public CompassResult getCompassDirection(final long attunement, final int x, final int y, final int z) {
        final long now = System.currentTimeMillis();
        final Iterator<CompassResult> i = this.requests.values().iterator();
        while (i.hasNext()) {
            final CompassResult res = i.next();
            final long diff = now - res.getTime();
            if (diff > 20000L) {
                i.remove();
            }
        }
        final CompassRequest r = new CompassRequest(attunement, x, y, z);
        CompassResult res2 = this.requests.get(r);
        if (res2 == null) {
            res2 = new CompassResult(false, true, 0.0);
            this.requests.put(r, res2);
            this.requestUpdate(r);
        }
        else if (now - res2.getTime() > 3000L && !res2.isRequested()) {
            res2.setRequested(true);
            this.requestUpdate(r);
        }
        return res2;
    }
    
    private void requestUpdate(final CompassRequest r) {
        NetworkHandler.instance().sendToServer(new PacketCompassRequest(r.attunement, r.cx, r.cz, r.cdy));
    }
    
    static {
        INSTANCE = new CompassManager();
    }
    
    private static class CompassRequest
    {
        private final int hash;
        private final long attunement;
        private final int cx;
        private final int cdy;
        private final int cz;
        
        public CompassRequest(final long attunement, final int x, final int y, final int z) {
            this.attunement = attunement;
            this.cx = x >> 4;
            this.cdy = y >> 5;
            this.cz = z >> 4;
            this.hash = (Integer.valueOf(this.cx).hashCode() ^ Integer.valueOf(this.cdy).hashCode() ^ Integer.valueOf(this.cz).hashCode() ^ Long.valueOf(attunement).hashCode());
        }
        
        @Override
        public int hashCode() {
            return this.hash;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null) {
                return false;
            }
            if (this.getClass() != obj.getClass()) {
                return false;
            }
            final CompassRequest other = (CompassRequest)obj;
            return this.attunement == other.attunement && this.cx == other.cx && this.cdy == other.cdy && this.cz == other.cz;
        }
    }
}
