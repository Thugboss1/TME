// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui.rscontrol;

import scala.collection.Seq;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Enumeration;
import scala.Predef$;
import net.bdew.lib.data.base.DataSlotContainer;
import net.minecraft.tileentity.TileEntity;

public abstract class TileRSControllable$class
{
    public static boolean canWork(final TileRSControllable $this) {
        final boolean powered = ((TileEntity)$this).func_145831_w().func_175687_A(((TileEntity)$this).func_174877_v()) > 0;
        return $this.rsmode().$colon$eq$eq(RSMode$.MODULE$.ALWAYS()) || ($this.rsmode().$colon$eq$eq(RSMode$.MODULE$.RS_ON()) && powered) || ($this.rsmode().$colon$eq$eq(RSMode$.MODULE$.RS_OFF()) && !powered);
    }
    
    public static void $init$(final TileRSControllable $this) {
        $this.net$bdew$gendustry$gui$rscontrol$TileRSControllable$_setter_$rsmode_$eq((DataSlotRSMode)new DataSlotRSMode("rsmode", (DataSlotContainer)$this).setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.GUI(), UpdateKind$.MODULE$.WORLD() })));
    }
}
