// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.mixins;

import net.bdew.lib.nbt.Type;
import net.bdew.lib.data.base.DataSlot;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import scala.Function1;
import net.bdew.lib.data.base.DataSlotVal;
import scala.Option;
import scala.Enumeration;
import net.minecraft.nbt.NBTTagCompound;

public abstract class DataSlotNBTOption$class
{
    public static void save(final DataSlotNBTOption $this, final NBTTagCompound t, final Enumeration.Value kind) {
        ((DataSlotVal<Option>)$this).value().foreach((Function1)new DataSlotNBTOption$$anonfun$save.DataSlotNBTOption$$anonfun$save$1($this, t));
    }
    
    public static Option loadValue(final DataSlotNBTOption $this, final NBTTagCompound t, final Enumeration.Value kind) {
        return RichNBTTagCompound$.MODULE$.get$extension0(PimpVanilla$.MODULE$.pimpNBT(t), ((DataSlot)$this).name(), (Type<Object>)$this.nbtType());
    }
    
    public static void $init$(final DataSlotNBTOption $this) {
    }
}
