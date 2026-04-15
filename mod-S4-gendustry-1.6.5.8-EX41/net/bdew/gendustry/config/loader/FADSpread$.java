// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.recipes.StackRef;
import scala.runtime.AbstractFunction2;

public final class FADSpread$ extends AbstractFunction2<StackRef, Object, FADSpread> implements Serializable
{
    public static final FADSpread$ MODULE$;
    
    static {
        new FADSpread$();
    }
    
    public final String toString() {
        return "FADSpread";
    }
    
    public FADSpread apply(final StackRef block, final double weight) {
        return new FADSpread(block, weight);
    }
    
    public Option<Tuple2<StackRef, Object>> unapply(final FADSpread x$0) {
        return (Option<Tuple2<StackRef, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.block(), (Object)BoxesRunTime.boxToDouble(x$0.weight()))));
    }
    
    private Object readResolve() {
        return FADSpread$.MODULE$;
    }
    
    private FADSpread$() {
        MODULE$ = this;
    }
}
