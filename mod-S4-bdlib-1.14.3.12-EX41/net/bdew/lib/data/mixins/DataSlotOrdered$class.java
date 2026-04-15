// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.mixins;

public abstract class DataSlotOrdered$class
{
    public static boolean $colon$greater(final DataSlotOrdered $this, final Object that) {
        return $this.ordering().compare($this.value(), that) > 0;
    }
    
    public static boolean $colon$less(final DataSlotOrdered $this, final Object that) {
        return $this.ordering().compare($this.value(), that) < 0;
    }
    
    public static boolean $colon$greater$eq(final DataSlotOrdered $this, final Object that) {
        return $this.ordering().compare($this.value(), that) >= 0;
    }
    
    public static boolean $colon$less$eq(final DataSlotOrdered $this, final Object that) {
        return $this.ordering().compare($this.value(), that) <= 0;
    }
    
    public static void $init$(final DataSlotOrdered $this) {
    }
}
