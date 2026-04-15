// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction2;

public final class GendustryErrorState$ extends AbstractFunction2<String, Object, GendustryErrorState> implements Serializable
{
    public static final GendustryErrorState$ MODULE$;
    
    static {
        new GendustryErrorState$();
    }
    
    public final String toString() {
        return "GendustryErrorState";
    }
    
    public GendustryErrorState apply(final String name, final short id) {
        return new GendustryErrorState(name, id);
    }
    
    public Option<Tuple2<String, Object>> unapply(final GendustryErrorState x$0) {
        return (Option<Tuple2<String, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)BoxesRunTime.boxToShort(x$0.id()))));
    }
    
    private Object readResolve() {
        return GendustryErrorState$.MODULE$;
    }
    
    private GendustryErrorState$() {
        MODULE$ = this;
    }
}
