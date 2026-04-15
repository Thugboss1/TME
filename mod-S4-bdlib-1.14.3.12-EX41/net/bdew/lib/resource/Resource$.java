// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import scala.Serializable;

public final class Resource$ implements Serializable
{
    public static final Resource$ MODULE$;
    
    static {
        new Resource$();
    }
    
    public Resource from(final FluidStack fs) {
        return new Resource(new FluidResource(fs.getFluid()), fs.amount);
    }
    
    public Resource from(final ItemStack is) {
        return new Resource(new ItemResource(is.func_77973_b(), is.func_77952_i()), is.func_190916_E());
    }
    
    public Resource apply(final ResourceKind kind, final double amount) {
        return new Resource(kind, amount);
    }
    
    public Option<Tuple2<ResourceKind, Object>> unapply(final Resource x$0) {
        return (Option<Tuple2<ResourceKind, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.kind(), (Object)BoxesRunTime.boxToDouble(x$0.amount()))));
    }
    
    private Object readResolve() {
        return Resource$.MODULE$;
    }
    
    private Resource$() {
        MODULE$ = this;
    }
}
