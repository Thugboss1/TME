// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple6;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.recipes.StackRef;
import scala.runtime.AbstractFunction6;

public final class RsSqueezer$ extends AbstractFunction6<StackRef, FluidSpec, Object, StackRef, Object, RecipeMode, RsSqueezer> implements Serializable
{
    public static final RsSqueezer$ MODULE$;
    
    static {
        new RsSqueezer$();
    }
    
    public final String toString() {
        return "RsSqueezer";
    }
    
    public RsSqueezer apply(final StackRef st, final FluidSpec fluid, final int time, final StackRef remnants, final int chance, final RecipeMode mode) {
        return new RsSqueezer(st, fluid, time, remnants, chance, mode);
    }
    
    public Option<Tuple6<StackRef, FluidSpec, Object, StackRef, Object, RecipeMode>> unapply(final RsSqueezer x$0) {
        return (Option<Tuple6<StackRef, FluidSpec, Object, StackRef, Object, RecipeMode>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple6((Object)x$0.st(), (Object)x$0.fluid(), (Object)BoxesRunTime.boxToInteger(x$0.time()), (Object)x$0.remnants(), (Object)BoxesRunTime.boxToInteger(x$0.chance()), (Object)x$0.mode())));
    }
    
    private Object readResolve() {
        return RsSqueezer$.MODULE$;
    }
    
    private RsSqueezer$() {
        MODULE$ = this;
    }
}
