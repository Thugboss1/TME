// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.config;

import scala.collection.immutable.Set;
import scala.Predef$;
import scala.collection.immutable.Set$;
import scala.collection.TraversableOnce;
import scala.collection.immutable.Map;
import net.bdew.lib.multiblock.block.BlockModule;
import scala.Function1;
import net.bdew.lib.multiblock.MachineCore;
import net.bdew.lib.Misc$;
import net.bdew.lib.machine.Machine;

public abstract class MachineManagerMultiblock$class
{
    public static Machine registerMachine(final MachineManagerMultiblock $this, final Machine machine) {
        $this.net$bdew$lib$config$MachineManagerMultiblock$$super$registerMachine(machine);
        if (machine.enabled()) {
            Misc$.MODULE$.asInstanceOpt(machine, MachineCore.class).foreach((Function1)new MachineManagerMultiblock$$anonfun$registerMachine.MachineManagerMultiblock$$anonfun$registerMachine$1($this));
        }
        return machine;
    }
    
    public static Map getMachinesForBlock(final MachineManagerMultiblock $this, final BlockModule b) {
        return ((TraversableOnce)$this.controllers().flatMap((Function1)new MachineManagerMultiblock$$anonfun$getMachinesForBlock.MachineManagerMultiblock$$anonfun$getMachinesForBlock$1($this, b), Set$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
    }
    
    public static void $init$(final MachineManagerMultiblock $this) {
        $this.controllers_$eq((Set<MachineCore>)Predef$.MODULE$.Set().empty());
    }
}
