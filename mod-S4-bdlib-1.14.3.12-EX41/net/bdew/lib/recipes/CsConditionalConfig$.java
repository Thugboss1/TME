// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction3;

public final class CsConditionalConfig$ extends AbstractFunction3<Condition, List<ConfigStatement>, List<ConfigStatement>, CsConditionalConfig> implements Serializable
{
    public static final CsConditionalConfig$ MODULE$;
    
    static {
        new CsConditionalConfig$();
    }
    
    public final String toString() {
        return "CsConditionalConfig";
    }
    
    public CsConditionalConfig apply(final Condition cond, final List<ConfigStatement> thn, final List<ConfigStatement> els) {
        return new CsConditionalConfig(cond, thn, els);
    }
    
    public Option<Tuple3<Condition, List<ConfigStatement>, List<ConfigStatement>>> unapply(final CsConditionalConfig x$0) {
        return (Option<Tuple3<Condition, List<ConfigStatement>, List<ConfigStatement>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.cond(), (Object)x$0.thn(), (Object)x$0.els())));
    }
    
    private Object readResolve() {
        return CsConditionalConfig$.MODULE$;
    }
    
    private CsConditionalConfig$() {
        MODULE$ = this;
    }
}
