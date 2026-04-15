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
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction6;

public final class RsMutation$ extends AbstractFunction6<String, String, String, Object, Object, List<MutationRequirement>, RsMutation> implements Serializable
{
    public static final RsMutation$ MODULE$;
    
    static {
        new RsMutation$();
    }
    
    public final String toString() {
        return "RsMutation";
    }
    
    public RsMutation apply(final String parent1, final String parent2, final String result, final float chance, final boolean secret, final List<MutationRequirement> requirements) {
        return new RsMutation(parent1, parent2, result, chance, secret, requirements);
    }
    
    public Option<Tuple6<String, String, String, Object, Object, List<MutationRequirement>>> unapply(final RsMutation x$0) {
        return (Option<Tuple6<String, String, String, Object, Object, List<MutationRequirement>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple6((Object)x$0.parent1(), (Object)x$0.parent2(), (Object)x$0.result(), (Object)BoxesRunTime.boxToFloat(x$0.chance()), (Object)BoxesRunTime.boxToBoolean(x$0.secret()), (Object)x$0.requirements())));
    }
    
    private Object readResolve() {
        return RsMutation$.MODULE$;
    }
    
    private RsMutation$() {
        MODULE$ = this;
    }
}
