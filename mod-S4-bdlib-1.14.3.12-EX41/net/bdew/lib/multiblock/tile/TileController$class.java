// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.tile;

import scala.Function0;
import scala.runtime.BoxedUnit;
import scala.runtime.AbstractFunction0$mcV$sp;
import scala.Serializable;
import scala.collection.Seq;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Enumeration;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.multiblock.data.DataSlotPosSet;
import scala.collection.TraversableLike;
import net.bdew.lib.multiblock.Tools$;
import scala.collection.IterableLike;
import net.bdew.lib.tile.TileExtended;
import net.minecraft.tileentity.TileEntity;
import net.bdew.lib.multiblock.block.BlockModule;
import scala.Predef$;
import scala.collection.immutable.Map;
import scala.collection.mutable.Set$;
import net.bdew.lib.multiblock.data.DataSlotPosSet$;
import scala.collection.TraversableOnce;
import scala.collection.immutable.Set;
import scala.Function1;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;

public abstract class TileController$class
{
    public static int getNumOfModules(final TileController $this, final String kind) {
        return $this.getModuleTiles((scala.reflect.ClassTag<Object>)ClassTag$.MODULE$.apply((Class)TileModule.class)).count((Function1)new TileController$$anonfun$getNumOfModules.TileController$$anonfun$getNumOfModules$1($this, kind));
    }
    
    public static Set getModuleTiles(final TileController $this, final ClassTag evidence$1) {
        return ((TraversableOnce)DataSlotPosSet$.MODULE$.dataSlotPosSet2set($this.modules()).flatMap((Function1)new TileController$$anonfun$getModuleTiles.TileController$$anonfun$getModuleTiles$1($this, evidence$1), Set$.MODULE$.canBuildFrom())).toSet();
    }
    
    public static Map getModuleBlocks(final TileController $this, final ClassTag evidence$2) {
        return ((TraversableOnce)DataSlotPosSet$.MODULE$.dataSlotPosSet2set($this.modules()).flatMap((Function1)new TileController$$anonfun$getModuleBlocks.TileController$$anonfun$getModuleBlocks$1($this, evidence$2), Set$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
    }
    
    public static Set getModulePositions(final TileController $this, final BlockModule block) {
        return ((TraversableOnce)DataSlotPosSet$.MODULE$.dataSlotPosSet2set($this.modules()).filter((Function1)new TileController$$anonfun$getModulePositions.TileController$$anonfun$getModulePositions$1($this, block))).toSet();
    }
    
    public static boolean moduleConnected(final TileController $this, final TileModule module) {
        if ($this.acceptNewModules()) {
            DataSlotPosSet$.MODULE$.dataSlotPosSet2set($this.modules()).add((Object)((TileEntity)module).func_174877_v());
            ((TileExtended)$this).sendUpdateToClients();
            $this.modulesChanged_$eq(true);
            return true;
        }
        return false;
    }
    
    public static void moduleRemoved(final TileController $this, final TileModule module) {
        DataSlotPosSet$.MODULE$.dataSlotPosSet2set($this.modules()).remove((Object)((TileEntity)module).func_174877_v());
        ((TileExtended)$this).sendUpdateToClients();
        $this.revalidateOnNextTick_$eq(true);
        $this.modulesChanged_$eq(true);
    }
    
    public static void onBreak(final TileController $this) {
        $this.acceptNewModules_$eq(false);
        $this.getModuleTiles((scala.reflect.ClassTag<Object>)ClassTag$.MODULE$.apply((Class)TileModule.class)).foreach((Function1)new TileController$$anonfun$onBreak.TileController$$anonfun$onBreak$1($this));
        DataSlotPosSet$.MODULE$.dataSlotPosSet2set($this.modules()).clear();
    }
    
    public static void validateModules(final TileController $this) {
        ((IterableLike)DataSlotPosSet$.MODULE$.dataSlotPosSet2set($this.modules()).filter((Function1)new TileController$$anonfun$validateModules.TileController$$anonfun$validateModules$1($this))).foreach((Function1)new TileController$$anonfun$validateModules.TileController$$anonfun$validateModules$2($this));
        final Set reachable = Tools$.MODULE$.findReachableModules(((TileEntity)$this).func_145831_w(), ((TileEntity)$this).func_174877_v());
        final scala.collection.mutable.Set toRemove = (scala.collection.mutable.Set)((TraversableLike)DataSlotPosSet$.MODULE$.dataSlotPosSet2set($this.modules()).filterNot((Function1)new TileController$$anonfun.TileController$$anonfun$2($this, reachable))).flatMap((Function1)new TileController$$anonfun.TileController$$anonfun$3($this), Set$.MODULE$.canBuildFrom());
        $this.acceptNewModules_$eq(false);
        toRemove.foreach((Function1)new TileController$$anonfun$validateModules.TileController$$anonfun$validateModules$3($this));
        toRemove.foreach((Function1)new TileController$$anonfun$validateModules.TileController$$anonfun$validateModules$4($this));
        $this.acceptNewModules_$eq(true);
        $this.modulesChanged_$eq(true);
        ((IterableLike)((TraversableLike)DataSlotPosSet$.MODULE$.dataSlotPosSet2set($this.modules()).map((Function1)new TileController$$anonfun$validateModules.TileController$$anonfun$validateModules$5($this), Set$.MODULE$.canBuildFrom())).filter((Function1)new TileController$$anonfun$validateModules.TileController$$anonfun$validateModules$6($this))).foreach((Function1)new TileController$$anonfun$validateModules.TileController$$anonfun$validateModules$7($this));
    }
    
    public static void $init$(final TileController $this) {
        $this.net$bdew$lib$multiblock$tile$TileController$_setter_$modules_$eq((DataSlotPosSet)new DataSlotPosSet("modules", $this).setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.WORLD(), UpdateKind$.MODULE$.SAVE() })));
        $this.acceptNewModules_$eq(true);
        $this.revalidateOnNextTick_$eq(true);
        $this.modulesChanged_$eq(true);
        $this.serverTick().listen((Function0<BoxedUnit>)new Serializable() {
            public final void apply() {
                this.apply$mcV$sp();
            }
            
            public void apply$mcV$sp() {
                if ($this.revalidateOnNextTick()) {
                    $this.revalidateOnNextTick_$eq(false);
                    $this.validateModules();
                }
                if ($this.modulesChanged()) {
                    $this.modulesChanged_$eq(false);
                    $this.onModulesChanged();
                    $this.lastChange_$eq(((TileEntity)$this).func_145831_w().func_82737_E());
                    ((TileExtended)$this).sendUpdateToClients();
                }
            }
        });
    }
}
