// 
// Decompiled by Procyon v0.6.0
// 

package nikedemos.markovnames;

import java.util.HashMap;
import java.util.Map;

public class HashMap2D<T1, T2, T3>
{
    public final Map<T1, Map<T2, T3>> mMap;
    
    public HashMap2D() {
        this.mMap = new HashMap<T1, Map<T2, T3>>();
    }
    
    public T3 put(final T1 key1, final T2 key2, final T3 value) {
        Map<T2, T3> map;
        if (this.mMap.containsKey(key1)) {
            map = this.mMap.get(key1);
        }
        else {
            map = new HashMap<T2, T3>();
            this.mMap.put(key1, map);
        }
        return map.put(key2, value);
    }
    
    public T3 get(final T1 key1, final T2 key2) {
        if (this.mMap.containsKey(key1)) {
            return (T3)this.mMap.get(key1).get(key2);
        }
        return null;
    }
    
    public boolean containsKeys(final T1 key1, final T2 key2) {
        return this.mMap.containsKey(key1) && this.mMap.get(key1).containsKey(key2);
    }
    
    public void clear() {
        this.mMap.clear();
    }
}
