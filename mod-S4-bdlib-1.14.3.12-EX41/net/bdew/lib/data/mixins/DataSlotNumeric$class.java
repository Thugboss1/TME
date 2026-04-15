// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.mixins;

import scala.math.Numeric;

public abstract class DataSlotNumeric$class
{
    public static Numeric ordering(final DataSlotNumeric $this) {
        return $this.numeric();
    }
    
    public static void $plus$eq(final DataSlotNumeric $this, final Object that) {
        $this.update($this.numeric().plus($this.value(), that), $this.update$default$2());
    }
    
    public static void $minus$eq(final DataSlotNumeric $this, final Object that) {
        $this.update($this.numeric().minus($this.value(), that), $this.update$default$2());
    }
    
    public static void $times$eq(final DataSlotNumeric $this, final Object that) {
        $this.update($this.numeric().times($this.value(), that), $this.update$default$2());
    }
    
    public static void $plus$eq(final DataSlotNumeric $this, final int that) {
        $this.update($this.numeric().plus($this.value(), $this.numeric().fromInt(that)), $this.update$default$2());
    }
    
    public static void $minus$eq(final DataSlotNumeric $this, final int that) {
        $this.update($this.numeric().minus($this.value(), $this.numeric().fromInt(that)), $this.update$default$2());
    }
    
    public static void $times$eq(final DataSlotNumeric $this, final int that) {
        $this.update($this.numeric().times($this.value(), $this.numeric().fromInt(that)), $this.update$default$2());
    }
    
    public static void $init$(final DataSlotNumeric $this) {
    }
}
