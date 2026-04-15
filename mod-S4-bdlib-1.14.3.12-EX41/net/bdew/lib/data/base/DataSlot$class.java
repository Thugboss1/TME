// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import scala.Predef$;
import scala.Predef;
import scala.Enumeration;
import scala.collection.immutable.Set;
import scala.collection.Seq;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Function0;

public abstract class DataSlot$class
{
    public static Object execWithChangeNotify(final DataSlot $this, final Function0 f) {
        final Object v = f.apply();
        $this.parent().dataSlotChanged($this);
        return v;
    }
    
    public static Object execWithChangeNotifyConditional(final DataSlot $this, final Function0 f, final Function1 condition) {
        final Object v = f.apply();
        if (BoxesRunTime.unboxToBoolean(condition.apply(v))) {
            $this.parent().dataSlotChanged($this);
        }
        return v;
    }
    
    public static DataSlot setUpdate(final DataSlot $this, final Seq vals) {
        $this.updateKind_$eq((Set<Enumeration.Value>)vals.toSet());
        return $this;
    }
    
    public static void $init$(final DataSlot $this) {
        $this.parent().dataSlots().$plus$eq(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)$this.name()), (Object)$this));
        $this.updateKind_$eq((Set<Enumeration.Value>)Predef$.MODULE$.Set().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.GUI() })));
    }
}
