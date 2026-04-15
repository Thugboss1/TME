// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.mixins;

import scala.Function0;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import scala.Enumeration;
import net.minecraft.nbt.NBTTagCompound;

public abstract class DataSlotNBT$class
{
    public static void save(final DataSlotNBT $this, final NBTTagCompound t, final Enumeration.Value kind) {
        if ($this.value() != null) {
            RichNBTTagCompound$.MODULE$.set$extension(PimpVanilla$.MODULE$.pimpNBT(t), $this.name(), $this.value(), $this.nbtType());
        }
    }
    
    public static Object loadValue(final DataSlotNBT $this, final NBTTagCompound t, final Enumeration.Value kind) {
        return RichNBTTagCompound$.MODULE$.get$extension0(PimpVanilla$.MODULE$.pimpNBT(t), $this.name(), $this.nbtType()).getOrElse((Function0)new DataSlotNBT$$anonfun$loadValue.DataSlotNBT$$anonfun$loadValue$1($this));
    }
    
    public static void $init$(final DataSlotNBT $this) {
    }
}
