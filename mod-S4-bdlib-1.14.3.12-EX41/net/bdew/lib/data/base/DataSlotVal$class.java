// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import scala.Enumeration;
import net.minecraft.nbt.NBTTagCompound;
import scala.runtime.BoxesRunTime;

public abstract class DataSlotVal$class
{
    public static Object value(final DataSlotVal $this) {
        return $this.net$bdew$lib$data$base$DataSlotVal$$realValue();
    }
    
    public static boolean isSame(final DataSlotVal $this, final Object v) {
        return BoxesRunTime.equals(v, $this.value());
    }
    
    public static void $colon$eq(final DataSlotVal $this, final Object that) {
        $this.update(that, $this.update$default$2());
    }
    
    public static boolean $colon$bang$eq(final DataSlotVal $this, final Object that) {
        return !BoxesRunTime.equals($this.value(), that);
    }
    
    public static boolean $colon$eq$eq(final DataSlotVal $this, final Object that) {
        return BoxesRunTime.equals($this.value(), that);
    }
    
    public static final void load(final DataSlotVal $this, final NBTTagCompound t, final Enumeration.Value kind) {
        $this.net$bdew$lib$data$base$DataSlotVal$$realValue_$eq($this.loadValue(t, kind));
    }
    
    public static void update(final DataSlotVal $this, final Object v, final boolean notify) {
        if (!$this.isSame(v)) {
            $this.net$bdew$lib$data$base$DataSlotVal$$realValue_$eq(v);
            if (notify) {
                $this.changed();
            }
        }
    }
    
    public static boolean update$default$2(final DataSlotVal $this) {
        return true;
    }
    
    public static void changed(final DataSlotVal $this) {
        $this.parent().dataSlotChanged($this);
    }
    
    public static void $init$(final DataSlotVal $this) {
        $this.net$bdew$lib$data$base$DataSlotVal$$realValue_$eq($this.default());
    }
}
