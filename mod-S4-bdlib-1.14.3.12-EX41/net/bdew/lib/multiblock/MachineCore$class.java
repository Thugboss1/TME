// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock;

import scala.Predef$;
import scala.collection.Iterable;
import scala.collection.generic.CanBuildFrom;
import net.bdew.lib.recipes.gencfg.ConfigEntry;
import scala.Tuple2;
import scala.Function1;
import scala.collection.Iterable$;
import scala.collection.TraversableOnce;
import scala.collection.immutable.Map;
import net.bdew.lib.multiblock.block.BlockController;
import net.bdew.lib.machine.Machine;

public abstract class MachineCore$class
{
    public static BlockController getController(final Machine $this) {
        return $this.block();
    }
    
    public static Map cfgSectionToMap(final Machine $this, final String name) {
        return $this.tuning().getSection(name).map((scala.Function1<Tuple2<String, ConfigEntry>, Object>)new MachineCore$$anonfun$cfgSectionToMap.MachineCore$$anonfun$cfgSectionToMap$1($this, name), (scala.collection.generic.CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Object, TraversableOnce>)Iterable$.MODULE$.canBuildFrom()).toMap(Predef$.MODULE$.$conforms());
    }
    
    public static Map modules(final Machine $this) {
        return ((MachineCore)$this).cfgSectionToMap("Modules");
    }
    
    public static Map required(final Machine $this) {
        return ((MachineCore)$this).cfgSectionToMap("Required");
    }
    
    public static void $init$(final Machine $this) {
    }
}
