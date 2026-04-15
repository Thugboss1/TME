// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.handler;

import java.util.Iterator;
import java.util.LinkedList;

public class KeyManager
{
    public static LinkedList<IKeyStateTracker> trackers;
    
    public static void tickKeyStates() {
        for (final IKeyStateTracker tracker : KeyManager.trackers) {
            tracker.tickKeyStates();
        }
    }
    
    static {
        KeyManager.trackers = new LinkedList<IKeyStateTracker>();
    }
    
    public interface IKeyStateTracker
    {
        void tickKeyStates();
    }
}
