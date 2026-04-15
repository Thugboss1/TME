// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.misc;

import scala.reflect.ClassTag$;
import scala.Array$;
import scala.collection.Seq;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Enumeration;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.collection.mutable.StringBuilder;
import scala.Predef;
import net.bdew.lib.data.DataSlotBoolean;
import scala.Tuple2;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import scala.Predef$;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.data.base.DataSlotVal$;
import net.bdew.lib.data.base.DataSlotVal;
import net.minecraft.util.EnumFacing;
import scala.Function1;
import net.bdew.lib.multiblock.tile.TileOutput;

public abstract class TileForcedOutput$class
{
    public static void coreRemoved(final TileOutput $this) {
        ((TileForcedOutput)$this).net$bdew$lib$multiblock$misc$TileForcedOutput$$super$coreRemoved();
        ((TileForcedOutput)$this).forcedSides().values().foreach((Function1)new TileForcedOutput$$anonfun$coreRemoved.TileForcedOutput$$anonfun$coreRemoved$1($this));
    }
    
    public static boolean switchSideForced(final TileOutput $this, final EnumFacing face) {
        boolean b;
        if (!$this.func_145831_w().field_72995_K && $this.getCore().isDefined()) {
            ((DataSlotVal)((TileForcedOutput)$this).forcedSides().apply((Object)face)).$colon$eq(BoxesRunTime.boxToBoolean(!BoxesRunTime.unboxToBoolean(DataSlotVal$.MODULE$.slot2val((DataSlotVal<Object>)((TileForcedOutput)$this).forcedSides().apply((Object)face)))));
            $this.doRescanFaces();
            b = true;
        }
        else {
            b = false;
        }
        return b;
    }
    
    public static void $init$(final TileOutput $this) {
        ((TileForcedOutput)$this).net$bdew$lib$multiblock$misc$TileForcedOutput$_setter_$forcedSides_$eq(Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).map((Function1)new Serializable() {
            public final Tuple2<EnumFacing, DataSlotBoolean> apply(final EnumFacing f) {
                return (Tuple2<EnumFacing, DataSlotBoolean>)Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)f), (Object)new DataSlotBoolean(new StringBuilder().append((Object)"forced_").append((Object)f.name()).toString(), $this, false).setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.WORLD(), UpdateKind$.MODULE$.SAVE() })));
            }
        }, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms()));
    }
}
