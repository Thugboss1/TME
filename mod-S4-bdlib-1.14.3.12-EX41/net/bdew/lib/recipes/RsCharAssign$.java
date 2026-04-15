// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction2;

public final class RsCharAssign$ extends AbstractFunction2<Object, StackRef, RsCharAssign> implements Serializable
{
    public static final RsCharAssign$ MODULE$;
    
    static {
        new RsCharAssign$();
    }
    
    public final String toString() {
        return "RsCharAssign";
    }
    
    public RsCharAssign apply(final char char, final StackRef spec) {
        return new RsCharAssign(char, spec);
    }
    
    public Option<Tuple2<Object, StackRef>> unapply(final RsCharAssign x$0) {
        return (Option<Tuple2<Object, StackRef>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)BoxesRunTime.boxToCharacter(x$0.char()), (Object)x$0.spec())));
    }
    
    private Object readResolve() {
        return RsCharAssign$.MODULE$;
    }
    
    private RsCharAssign$() {
        MODULE$ = this;
    }
}
