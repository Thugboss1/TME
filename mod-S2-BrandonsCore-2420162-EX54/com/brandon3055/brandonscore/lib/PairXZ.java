// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

public class PairXZ<K, V>
{
    public K x;
    public V z;
    
    public PairXZ(final K x, final V z) {
        this.x = x;
        this.z = z;
    }
    
    @Override
    public int hashCode() {
        return this.x.hashCode() * 13 + ((this.z == null) ? 0 : this.z.hashCode());
    }
    
    @Override
    public boolean equals(final Object var1) {
        if (this == var1) {
            return true;
        }
        if (!(var1 instanceof PairXZ)) {
            return false;
        }
        final PairXZ var2 = (PairXZ)var1;
        if (this.x != null) {
            if (!this.x.equals(var2.x)) {
                return false;
            }
        }
        else if (var2.x != null) {
            return false;
        }
        if (this.z != null) {
            if (!this.z.equals(var2.z)) {
                return false;
            }
        }
        else if (var2.z != null) {
            return false;
        }
        return true;
    }
}
