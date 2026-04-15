// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction2;

public final class CSFlowerAllele$ extends AbstractFunction2<String, List<FlowerAlleleDefStatement>, CSFlowerAllele> implements Serializable
{
    public static final CSFlowerAllele$ MODULE$;
    
    static {
        new CSFlowerAllele$();
    }
    
    public final String toString() {
        return "CSFlowerAllele";
    }
    
    public CSFlowerAllele apply(final String id, final List<FlowerAlleleDefStatement> definition) {
        return new CSFlowerAllele(id, definition);
    }
    
    public Option<Tuple2<String, List<FlowerAlleleDefStatement>>> unapply(final CSFlowerAllele x$0) {
        return (Option<Tuple2<String, List<FlowerAlleleDefStatement>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.id(), (Object)x$0.definition())));
    }
    
    private Object readResolve() {
        return CSFlowerAllele$.MODULE$;
    }
    
    private CSFlowerAllele$() {
        MODULE$ = this;
    }
}
