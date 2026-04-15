// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import scala.collection.Seq;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Enumeration;
import scala.Predef$;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.data.DataSlotDirection$;
import net.bdew.lib.data.DataSlotDirection;

public abstract class RotatableTile$class
{
    public static void $init$(final RotatableTile $this) {
        $this.rotation_$eq((DataSlotDirection)new DataSlotDirection("rotation", $this, DataSlotDirection$.MODULE$.apply$default$3()).setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.WORLD(), UpdateKind$.MODULE$.RENDER() })));
    }
}
