// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import net.minecraftforge.fluids.Fluid;
import scala.runtime.AbstractFunction1;

public final class FluidResource$ extends AbstractFunction1<Fluid, FluidResource> implements Serializable
{
    public static final FluidResource$ MODULE$;
    
    static {
        new FluidResource$();
    }
    
    public final String toString() {
        return "FluidResource";
    }
    
    public FluidResource apply(final Fluid fluid) {
        return new FluidResource(fluid);
    }
    
    public Option<Fluid> unapply(final FluidResource x$0) {
        return (Option<Fluid>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.fluid()));
    }
    
    private Object readResolve() {
        return FluidResource$.MODULE$;
    }
    
    private FluidResource$() {
        MODULE$ = this;
    }
}
