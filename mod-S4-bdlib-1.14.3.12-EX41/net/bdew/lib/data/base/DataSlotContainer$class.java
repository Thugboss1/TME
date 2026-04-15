// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import scala.collection.mutable.HashMap$;
import scala.Function1;
import net.minecraft.nbt.NBTTagCompound;
import scala.Enumeration;

public abstract class DataSlotContainer$class
{
    public static void doSave(final DataSlotContainer $this, final Enumeration.Value kind, final NBTTagCompound t) {
        final Enumeration.Value gui = UpdateKind$.MODULE$.GUI();
        Label_0042: {
            if (kind == null) {
                if (gui != null) {
                    break Label_0042;
                }
            }
            else if (!kind.equals(gui)) {
                break Label_0042;
            }
            t.func_74772_a("BDLib_TS", $this.getWorldObject().func_82737_E());
        }
        $this.dataSlots().withFilter((Function1)new DataSlotContainer$$anonfun$doSave.DataSlotContainer$$anonfun$doSave$1($this)).withFilter((Function1)new DataSlotContainer$$anonfun$doSave.DataSlotContainer$$anonfun$doSave$2($this, kind)).foreach((Function1)new DataSlotContainer$$anonfun$doSave.DataSlotContainer$$anonfun$doSave$3($this, kind, t));
    }
    
    public static void doLoad(final DataSlotContainer $this, final Enumeration.Value kind, final NBTTagCompound t) {
        final Enumeration.Value gui = UpdateKind$.MODULE$.GUI();
        Label_0059: {
            if (kind == null) {
                if (gui != null) {
                    break Label_0059;
                }
            }
            else if (!kind.equals(gui)) {
                break Label_0059;
            }
            final long ts = t.func_74763_f("BDLib_TS");
            if (ts <= $this.lastGuiPacket()) {
                return;
            }
            $this.lastGuiPacket_$eq(ts);
        }
        $this.dataSlots().withFilter((Function1)new DataSlotContainer$$anonfun$doLoad.DataSlotContainer$$anonfun$doLoad$1($this)).withFilter((Function1)new DataSlotContainer$$anonfun$doLoad.DataSlotContainer$$anonfun$doLoad$2($this, kind)).foreach((Function1)new DataSlotContainer$$anonfun$doLoad.DataSlotContainer$$anonfun$doLoad$3($this, kind, t));
    }
    
    public static void $init$(final DataSlotContainer $this) {
        $this.net$bdew$lib$data$base$DataSlotContainer$_setter_$dataSlots_$eq(HashMap$.MODULE$.empty());
        $this.lastChange_$eq(0L);
        $this.lastGuiPacket_$eq(0L);
    }
}
