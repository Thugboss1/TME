// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.connected;

import scala.collection.immutable.Map$;
import scala.MatchError;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.collection.mutable.ArrayOps;
import scala.Function1;
import scala.runtime.BoxesRunTime;
import scala.Enumeration$Value;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import scala.collection.Seq;
import scala.Predef;
import scala.Predef$;
import net.bdew.lib.render.primitive.Quad;
import net.minecraft.util.EnumFacing;
import scala.Tuple2;
import scala.Enumeration;
import scala.collection.immutable.Map;

public final class ConnectedModelHelper$
{
    public static final ConnectedModelHelper$ MODULE$;
    private final float edgeWidth;
    private final float offs;
    private final Map<Enumeration.Value, ConnectedModelHelper.Rect> faceEdges;
    private final Map<Tuple2<Enumeration.Value, EnumFacing>, Quad> faceQuads;
    
    static {
        new ConnectedModelHelper$();
    }
    
    public float edgeWidth() {
        return this.edgeWidth;
    }
    
    public float offs() {
        return this.offs;
    }
    
    public Map<Enumeration.Value, ConnectedModelHelper.Rect> faceEdges() {
        return this.faceEdges;
    }
    
    public Map<Tuple2<Enumeration.Value, EnumFacing>, Quad> faceQuads() {
        return this.faceQuads;
    }
    
    private ConnectedModelHelper$() {
        MODULE$ = this;
        this.edgeWidth = 0.0625f;
        this.offs = 0.001f;
        this.faceEdges = (Map<Enumeration.Value, ConnectedModelHelper.Rect>)Predef$.MODULE$.Map().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Tuple2[] { Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.T()), (Object)new ConnectedModelHelper.Rect(0.0f, 1 - this.edgeWidth(), 1.0f, 1.0f)), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.TR()), (Object)new ConnectedModelHelper.Rect(1 - this.edgeWidth(), 1 - this.edgeWidth(), 1.0f, 1.0f)), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.R()), (Object)new ConnectedModelHelper.Rect(1 - this.edgeWidth(), 0.0f, 1.0f, 1.0f)), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.BR()), (Object)new ConnectedModelHelper.Rect(1 - this.edgeWidth(), 0.0f, 1.0f, this.edgeWidth())), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.B()), (Object)new ConnectedModelHelper.Rect(0.0f, 0.0f, 1.0f, this.edgeWidth())), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.BL()), (Object)new ConnectedModelHelper.Rect(0.0f, 0.0f, this.edgeWidth(), this.edgeWidth())), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.L()), (Object)new ConnectedModelHelper.Rect(0.0f, 0.0f, this.edgeWidth(), 1.0f)), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.TL()), (Object)new ConnectedModelHelper.Rect(0.0f, 1 - this.edgeWidth(), this.edgeWidth(), 1.0f)), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.ALL()), (Object)new ConnectedModelHelper.Rect(0.0f, 0.0f, 1.0f, 1.0f)) }));
        this.faceQuads = (Map<Tuple2<Enumeration.Value, EnumFacing>, Quad>)this.faceEdges().withFilter((Function1)new Serializable() {
            public final boolean apply(final Tuple2<Enumeration$Value, Rect> check$ifrefutable$1) {
                return check$ifrefutable$1 != null;
            }
        }).flatMap((Function1)new Serializable() {
            public final ArrayOps<Tuple2<Tuple2<Enumeration.Value, EnumFacing>, Quad>> apply(final Tuple2<Enumeration.Value, Rect> x$1) {
                if (x$1 != null) {
                    final Enumeration.Value edge = (Enumeration.Value)x$1._1();
                    final Rect rect = (Rect)x$1._2();
                    return (ArrayOps<Tuple2<Tuple2<Enumeration.Value, EnumFacing>, Quad>>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])EnumFacing.field_82609_l).map((Function1)new ConnectedModelHelper$$anonfun$2$$anonfun$apply.ConnectedModelHelper$$anonfun$2$$anonfun$apply$2(this, edge, rect), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class))));
                }
                throw new MatchError((Object)x$1);
            }
        }, Map$.MODULE$.canBuildFrom());
    }
}
