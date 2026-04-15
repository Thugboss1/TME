// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.tile;

import scala.collection.Seq;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Enumeration;
import scala.Predef$;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.multiblock.data.DataSlotPos;
import net.bdew.lib.multiblock.Tools$;
import net.minecraft.util.math.BlockPos;
import net.bdew.lib.tile.TileExtended;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ClassTag$;
import scala.Function1;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import scala.Option;
import scala.reflect.ClassTag;

public abstract class TileModule$class
{
    public static Option getCoreAs(final TileModule $this, final ClassTag evidence$1) {
        return DataSlotVal$.MODULE$.slot2val((DataSlotVal<Option>)$this.connected()).flatMap((Function1)new TileModule$$anonfun$getCoreAs.TileModule$$anonfun$getCoreAs$1($this, evidence$1));
    }
    
    public static Option getCore(final TileModule $this) {
        return $this.getCoreAs((scala.reflect.ClassTag<TileController>)ClassTag$.MODULE$.apply((Class)TileController.class));
    }
    
    public static void connect(final TileModule $this, final TileController target) {
        if (target.moduleConnected($this)) {
            $this.connected().set(((TileEntity)target).func_174877_v());
            ((TileExtended)$this).sendUpdateToClients();
            ((TileEntity)$this).func_145831_w().func_175685_c(((TileEntity)$this).func_174877_v(), ((TileEntity)$this).func_145838_q(), true);
        }
    }
    
    public static void coreRemoved(final TileModule $this) {
        $this.connected().unset();
        ((TileExtended)$this).sendUpdateToClients();
        ((TileEntity)$this).func_145831_w().func_175685_c(((TileEntity)$this).func_174877_v(), ((TileEntity)$this).func_145838_q(), true);
    }
    
    public static void onBreak(final TileModule $this) {
        $this.getCore().foreach((Function1)new TileModule$$anonfun$onBreak.TileModule$$anonfun$onBreak$1($this));
    }
    
    public static boolean canConnectToCore(final TileModule $this, final BlockPos br) {
        return true;
    }
    
    public static void tryConnect(final TileModule $this) {
        if ($this.getCore().isEmpty()) {
            Tools$.MODULE$.findConnections(((TileEntity)$this).func_145831_w(), ((TileEntity)$this).func_174877_v(), $this.kind()).headOption().withFilter((Function1)new TileModule$$anonfun$tryConnect.TileModule$$anonfun$tryConnect$1($this)).foreach((Function1)new TileModule$$anonfun$tryConnect.TileModule$$anonfun$tryConnect$2($this));
        }
    }
    
    public static void $init$(final TileModule $this) {
        $this.net$bdew$lib$multiblock$tile$TileModule$_setter_$connected_$eq((DataSlotPos)new DataSlotPos("connected", $this).setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.WORLD(), UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.RENDER() })));
    }
}
