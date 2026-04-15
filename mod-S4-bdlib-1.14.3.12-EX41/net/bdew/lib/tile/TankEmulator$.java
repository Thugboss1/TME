// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.math.Numeric;
import net.bdew.lib.data.mixins.DataSlotNumeric;
import net.minecraftforge.fluids.Fluid;
import scala.Serializable;

public final class TankEmulator$ implements Serializable
{
    public static final TankEmulator$ MODULE$;
    
    static {
        new TankEmulator$();
    }
    
    @Override
    public final String toString() {
        return "TankEmulator";
    }
    
    public <T> TankEmulator<T> apply(final Fluid fluid, final DataSlotNumeric<T> ds, final int capacity, final Numeric<T> evidence$1) {
        return new TankEmulator<T>(fluid, ds, capacity, evidence$1);
    }
    
    public <T> Option<Tuple3<Fluid, DataSlotNumeric<T>, Object>> unapply(final TankEmulator<T> x$0) {
        return (Option<Tuple3<Fluid, DataSlotNumeric<T>, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.fluid(), (Object)x$0.ds(), (Object)BoxesRunTime.boxToInteger(x$0.capacity()))));
    }
    
    private Object readResolve() {
        return TankEmulator$.MODULE$;
    }
    
    private TankEmulator$() {
        MODULE$ = this;
    }
}
