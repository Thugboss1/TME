// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

public class PairKV<K, V>
{
    private K key;
    private V value;
    
    public PairKV(final K key, final V value) {
        this.key = key;
        this.value = value;
    }
    
    public K getKey() {
        return this.key;
    }
    
    public V getValue() {
        return this.value;
    }
    
    public void setKey(final K key) {
        this.key = key;
    }
    
    public void setValue(final V value) {
        this.value = value;
    }
    
    @Override
    public int hashCode() {
        return this.key.hashCode() * 13 + ((this.value == null) ? 0 : this.value.hashCode());
    }
    
    @Override
    public boolean equals(final Object var1) {
        if (this == var1) {
            return true;
        }
        if (!(var1 instanceof PairKV)) {
            return false;
        }
        final PairKV var2 = (PairKV)var1;
        if (this.key != null) {
            if (!this.key.equals(var2.key)) {
                return false;
            }
        }
        else if (var2.key != null) {
            return false;
        }
        if (this.value != null) {
            if (!this.value.equals(var2.value)) {
                return false;
            }
        }
        else if (var2.value != null) {
            return false;
        }
        return true;
    }
}
