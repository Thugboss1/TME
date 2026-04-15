// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import net.minecraft.util.EnumFacing;
import scala.runtime.AbstractFunction2;

public final class Quad$ extends AbstractFunction2<List4<Vertex>, EnumFacing, Quad> implements Serializable
{
    public static final Quad$ MODULE$;
    
    static {
        new Quad$();
    }
    
    public final String toString() {
        return "Quad";
    }
    
    public Quad apply(final List4<Vertex> vertexes, final EnumFacing face) {
        return new Quad(vertexes, face);
    }
    
    public Option<Tuple2<List4<Vertex>, EnumFacing>> unapply(final Quad x$0) {
        return (Option<Tuple2<List4<Vertex>, EnumFacing>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.vertexes(), (Object)x$0.face())));
    }
    
    private Object readResolve() {
        return Quad$.MODULE$;
    }
    
    private Quad$() {
        MODULE$ = this;
    }
}
