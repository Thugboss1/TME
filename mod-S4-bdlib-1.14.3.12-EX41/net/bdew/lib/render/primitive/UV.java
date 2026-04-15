// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005Eb\u0001B\u0001\u0003\u00016\u0011!!\u0016,\u000b\u0005\r!\u0011!\u00039sS6LG/\u001b<f\u0015\t)a!\u0001\u0004sK:$WM\u001d\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\t\u0001qAc\u0006\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0002#\u0005)1oY1mC&\u00111\u0003\u0005\u0002\u0007\u0003:L(+\u001a4\u0011\u0005=)\u0012B\u0001\f\u0011\u0005\u001d\u0001&o\u001c3vGR\u0004\"a\u0004\r\n\u0005e\u0001\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002C\u000e\u0001\u0005+\u0007I\u0011\u0001\u000f\u0002\u0003U,\u0012!\b\t\u0003\u001fyI!a\b\t\u0003\u000b\u0019cw.\u0019;\t\u0011\u0005\u0002!\u0011#Q\u0001\nu\t!!\u001e\u0011\t\u0011\r\u0002!Q3A\u0005\u0002q\t\u0011A\u001e\u0005\tK\u0001\u0011\t\u0012)A\u0005;\u0005\u0011a\u000f\t\u0005\u0006O\u0001!\t\u0001K\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0007%ZC\u0006\u0005\u0002+\u00015\t!\u0001C\u0003\u001cM\u0001\u0007Q\u0004C\u0003$M\u0001\u0007Q\u0004C\u0004/\u0001\u0005\u0005I\u0011A\u0018\u0002\t\r|\u0007/\u001f\u000b\u0004SA\n\u0004bB\u000e.!\u0003\u0005\r!\b\u0005\bG5\u0002\n\u00111\u0001\u001e\u0011\u001d\u0019\u0004!%A\u0005\u0002Q\nabY8qs\u0012\"WMZ1vYR$\u0013'F\u00016U\tibgK\u00018!\tAT(D\u0001:\u0015\tQ4(A\u0005v]\u000eDWmY6fI*\u0011A\bE\u0001\u000bC:tw\u000e^1uS>t\u0017B\u0001 :\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b\u0001\u0002\t\n\u0011\"\u00015\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIIBqA\u0011\u0001\u0002\u0002\u0013\u00053)A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002\tB\u0011QIS\u0007\u0002\r*\u0011q\tS\u0001\u0005Y\u0006twMC\u0001J\u0003\u0011Q\u0017M^1\n\u0005-3%AB*ue&tw\rC\u0004N\u0001\u0005\u0005I\u0011\u0001(\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003=\u0003\"a\u0004)\n\u0005E\u0003\"aA%oi\"91\u000bAA\u0001\n\u0003!\u0016A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003+b\u0003\"a\u0004,\n\u0005]\u0003\"aA!os\"9\u0011LUA\u0001\u0002\u0004y\u0015a\u0001=%c!91\fAA\u0001\n\u0003b\u0016a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003u\u00032AX1V\u001b\u0005y&B\u00011\u0011\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003E~\u0013\u0001\"\u0013;fe\u0006$xN\u001d\u0005\bI\u0002\t\t\u0011\"\u0001f\u0003!\u0019\u0017M\\#rk\u0006dGC\u00014j!\tyq-\u0003\u0002i!\t9!i\\8mK\u0006t\u0007bB-d\u0003\u0003\u0005\r!\u0016\u0005\bW\u0002\t\t\u0011\"\u0011m\u0003!A\u0017m\u001d5D_\u0012,G#A(\t\u000f9\u0004\u0011\u0011!C!_\u0006AAo\\*ue&tw\rF\u0001E\u0011\u001d\t\b!!A\u0005BI\fa!Z9vC2\u001cHC\u00014t\u0011\u001dI\u0006/!AA\u0002U;q!\u001e\u0002\u0002\u0002#\u0005a/\u0001\u0002V-B\u0011!f\u001e\u0004\b\u0003\t\t\t\u0011#\u0001y'\r9\u0018p\u0006\t\u0006uvlR$K\u0007\u0002w*\u0011A\u0010E\u0001\beVtG/[7f\u0013\tq8PA\tBEN$(/Y2u\rVt7\r^5p]JBaaJ<\u0005\u0002\u0005\u0005A#\u0001<\t\u000f9<\u0018\u0011!C#_\"I\u0011qA<\u0002\u0002\u0013\u0005\u0015\u0011B\u0001\u0006CB\u0004H.\u001f\u000b\u0006S\u0005-\u0011Q\u0002\u0005\u00077\u0005\u0015\u0001\u0019A\u000f\t\r\r\n)\u00011\u0001\u001e\u0011%\t\tb^A\u0001\n\u0003\u000b\u0019\"A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005U\u0011\u0011\u0005\t\u0006\u001f\u0005]\u00111D\u0005\u0004\u00033\u0001\"AB(qi&|g\u000eE\u0003\u0010\u0003;iR$C\u0002\u0002 A\u0011a\u0001V;qY\u0016\u0014\u0004\"CA\u0012\u0003\u001f\t\t\u00111\u0001*\u0003\rAH\u0005\r\u0005\n\u0003O9\u0018\u0011!C\u0005\u0003S\t1B]3bIJ+7o\u001c7wKR\u0011\u00111\u0006\t\u0004\u000b\u00065\u0012bAA\u0018\r\n1qJ\u00196fGR\u0004")
public class UV implements Product, Serializable
{
    private final float u;
    private final float v;
    
    public static Option<Tuple2<Object, Object>> unapply(final UV x$0) {
        return UV$.MODULE$.unapply(x$0);
    }
    
    public static UV apply(final float u, final float v) {
        return UV$.MODULE$.apply(u, v);
    }
    
    public static Function1<Tuple2<Object, Object>, UV> tupled() {
        return (Function1<Tuple2<Object, Object>, UV>)UV$.MODULE$.tupled();
    }
    
    public static Function1<Object, Function1<Object, UV>> curried() {
        return (Function1<Object, Function1<Object, UV>>)UV$.MODULE$.curried();
    }
    
    public float u() {
        return this.u;
    }
    
    public float v() {
        return this.v;
    }
    
    public UV copy(final float u, final float v) {
        return new UV(u, v);
    }
    
    public float copy$default$1() {
        return this.u();
    }
    
    public float copy$default$2() {
        return this.v();
    }
    
    public String productPrefix() {
        return "UV";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> BoxesRunTime.boxToFloat(this.v());
            case 0 -> BoxesRunTime.boxToFloat(this.u());
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof UV;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, Statics.floatHash(this.u())), Statics.floatHash(this.v())), 2);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof UV) {
                final UV uv = (UV)x$1;
                if (this.u() == uv.u() && this.v() == uv.v() && uv.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public UV(final float u, final float v) {
        this.u = u;
        this.v = v;
        Product$class.$init$((Product)this);
    }
}
