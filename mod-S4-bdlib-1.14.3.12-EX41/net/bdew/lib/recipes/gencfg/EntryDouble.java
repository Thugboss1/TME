// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005ea\u0001B\u0001\u0003\u00016\u00111\"\u00128uef$u.\u001e2mK*\u00111\u0001B\u0001\u0007O\u0016t7MZ4\u000b\u0005\u00151\u0011a\u0002:fG&\u0004Xm\u001d\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\t\u0001q!\u0003\u0007\t\u0003\u001fAi\u0011AA\u0005\u0003#\t\u00111bQ8oM&<WI\u001c;ssB\u00111CF\u0007\u0002))\tQ#A\u0003tG\u0006d\u0017-\u0003\u0002\u0018)\t9\u0001K]8ek\u000e$\bCA\n\u001a\u0013\tQBC\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001d\u0001\tU\r\u0011\"\u0001\u001e\u0003\u00051X#\u0001\u0010\u0011\u0005My\u0012B\u0001\u0011\u0015\u0005\u0019!u.\u001e2mK\"A!\u0005\u0001B\tB\u0003%a$\u0001\u0002wA!)A\u0005\u0001C\u0001K\u00051A(\u001b8jiz\"\"AJ\u0014\u0011\u0005=\u0001\u0001\"\u0002\u000f$\u0001\u0004q\u0002bB\u0015\u0001\u0003\u0003%\tAK\u0001\u0005G>\u0004\u0018\u0010\u0006\u0002'W!9A\u0004\u000bI\u0001\u0002\u0004q\u0002bB\u0017\u0001#\u0003%\tAL\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005y#F\u0001\u00101W\u0005\t\u0004C\u0001\u001a8\u001b\u0005\u0019$B\u0001\u001b6\u0003%)hn\u00195fG.,GM\u0003\u00027)\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005a\u001a$!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9!\bAA\u0001\n\u0003Z\u0014!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001=!\ti$)D\u0001?\u0015\ty\u0004)\u0001\u0003mC:<'\"A!\u0002\t)\fg/Y\u0005\u0003\u0007z\u0012aa\u0015;sS:<\u0007bB#\u0001\u0003\u0003%\tAR\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002\u000fB\u00111\u0003S\u0005\u0003\u0013R\u00111!\u00138u\u0011\u001dY\u0005!!A\u0005\u00021\u000ba\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002N!B\u00111CT\u0005\u0003\u001fR\u00111!\u00118z\u0011\u001d\t&*!AA\u0002\u001d\u000b1\u0001\u001f\u00132\u0011\u001d\u0019\u0006!!A\u0005BQ\u000bq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0002+B\u0019a+W'\u000e\u0003]S!\u0001\u0017\u000b\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002[/\nA\u0011\n^3sCR|'\u000fC\u0004]\u0001\u0005\u0005I\u0011A/\u0002\u0011\r\fg.R9vC2$\"AX1\u0011\u0005My\u0016B\u00011\u0015\u0005\u001d\u0011un\u001c7fC:Dq!U.\u0002\u0002\u0003\u0007Q\nC\u0004d\u0001\u0005\u0005I\u0011\t3\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012a\u0012\u0005\bM\u0002\t\t\u0011\"\u0011h\u0003!!xn\u0015;sS:<G#\u0001\u001f\t\u000f%\u0004\u0011\u0011!C!U\u00061Q-];bYN$\"AX6\t\u000fEC\u0017\u0011!a\u0001\u001b\u001e9QNAA\u0001\u0012\u0003q\u0017aC#oiJLHi\\;cY\u0016\u0004\"aD8\u0007\u000f\u0005\u0011\u0011\u0011!E\u0001aN\u0019q.\u001d\r\u0011\tI,hDJ\u0007\u0002g*\u0011A\u000fF\u0001\beVtG/[7f\u0013\t18OA\tBEN$(/Y2u\rVt7\r^5p]FBQ\u0001J8\u0005\u0002a$\u0012A\u001c\u0005\bM>\f\t\u0011\"\u0012h\u0011\u001dYx.!A\u0005\u0002r\fQ!\u00199qYf$\"AJ?\t\u000bqQ\b\u0019\u0001\u0010\t\u0011}|\u0017\u0011!CA\u0003\u0003\tq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002\u0004\u0005%\u0001\u0003B\n\u0002\u0006yI1!a\u0002\u0015\u0005\u0019y\u0005\u000f^5p]\"A\u00111\u0002@\u0002\u0002\u0003\u0007a%A\u0002yIAB\u0011\"a\u0004p\u0003\u0003%I!!\u0005\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003'\u00012!PA\u000b\u0013\r\t9B\u0010\u0002\u0007\u001f\nTWm\u0019;")
public class EntryDouble extends ConfigEntry implements Product, Serializable
{
    private final double v;
    
    public static Option<Object> unapply(final EntryDouble x$0) {
        return EntryDouble$.MODULE$.unapply(x$0);
    }
    
    public static EntryDouble apply(final double v) {
        return EntryDouble$.MODULE$.apply(v);
    }
    
    public static <A> Function1<Object, A> andThen(final Function1<EntryDouble, A> function1) {
        return (Function1<Object, A>)EntryDouble$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, EntryDouble> compose(final Function1<A, Object> function1) {
        return (Function1<A, EntryDouble>)EntryDouble$.MODULE$.compose((Function1)function1);
    }
    
    public double v() {
        return this.v;
    }
    
    public EntryDouble copy(final double v) {
        return new EntryDouble(v);
    }
    
    public double copy$default$1() {
        return this.v();
    }
    
    public String productPrefix() {
        return "EntryDouble";
    }
    
    public int productArity() {
        return 1;
    }
    
    public Object productElement(final int x$1) {
        switch (x$1) {
            default: {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            }
            case 0: {
                return BoxesRunTime.boxToDouble(this.v());
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof EntryDouble;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(-889275714, Statics.doubleHash(this.v())), 1);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof EntryDouble) {
                final EntryDouble entryDouble = (EntryDouble)x$1;
                if (this.v() == entryDouble.v() && entryDouble.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public EntryDouble(final double v) {
        this.v = v;
        Product$class.$init$((Product)this);
    }
}
