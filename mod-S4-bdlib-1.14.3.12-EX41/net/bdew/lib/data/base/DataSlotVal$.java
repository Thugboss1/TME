// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

public final class DataSlotVal$
{
    public static final DataSlotVal$ MODULE$;
    
    static {
        new DataSlotVal$();
    }
    
    public <T> T slot2val(final DataSlotVal<T> slot) {
        return slot.value();
    }
    
    private DataSlotVal$() {
        MODULE$ = this;
    }
}
