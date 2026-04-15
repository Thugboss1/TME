// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines;

import scala.runtime.BoxedUnit;
import scala.Function1;
import net.minecraft.util.EnumFacing;
import scala.Predef$;
import scala.runtime.AbstractFunction0$mcV$sp;
import scala.Serializable;

public abstract class FluidPusher$class
{
    public static void $init$(final FluidPusher $this) {
        $this.serverTick().listen((Object)new Serializable() {
            public final void apply() {
                this.apply$mcV$sp();
            }
            
            public void apply$mcV$sp() {
                if ($this.tank().getFluidAmount() > 0) {
                    Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).foreach((Function1)new FluidPusher$$anonfun$1$$anonfun$apply$mcV$sp.FluidPusher$$anonfun$1$$anonfun$apply$mcV$sp$1(this));
                }
            }
        });
    }
}
