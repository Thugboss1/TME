// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;

public class KeySync
{
    public static int ASCEND;
    public static int DESCEND;
    public Map<EntityPlayer, KeySet> keys;
    
    public KeySync() {
        this.keys = new HashMap<EntityPlayer, KeySet>();
    }
    
    public KeySet getPlayerKeys(final EntityPlayer player) {
        return this.keys.get(player);
    }
    
    public void add(final EntityPlayer player, final int key) {
        if (!this.keys.containsKey(player)) {
            this.keys.put(player, new KeySet(key));
            return;
        }
        this.keys.get(player).keysActive.add(key);
    }
    
    public void remove(final EntityPlayer player, final int key) {
        if (!this.keys.containsKey(player)) {
            return;
        }
        this.keys.get(player).keysActive.remove(key);
    }
    
    public boolean has(final EntityPlayer player, final int key) {
        return this.keys.containsKey(player) && this.keys.get(player).keysActive.contains(key);
    }
    
    public void update(final EntityPlayer player, final int key, final boolean add) {
        if (add) {
            this.add(player, key);
        }
        else {
            this.remove(player, key);
        }
    }
    
    static {
        KeySync.ASCEND = 0;
        KeySync.DESCEND = 1;
    }
    
    public static class KeySet
    {
        public Set<Integer> keysActive;
        
        public KeySet(final int key) {
            (this.keysActive = new HashSet<Integer>()).add(key);
        }
    }
}
