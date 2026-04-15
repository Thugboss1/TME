// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Some;
import scala.None$;
import scala.collection.Seq;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import scala.Option;

@ScalaSignature(bytes = "\u0006\u0001\u0005}c\u0001B\u0001\u0003\u0001.\u0011q\u0001U(qi&|gN\u0003\u0002\u0004\t\u0005I1m\\7qkR,'o\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0016\u00051a2#\u0002\u0001\u000e'\u0015B\u0003C\u0001\b\u0012\u001b\u0005y!\"\u0001\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005Iy!AB!osJ+g\rE\u0002\u0015+]i\u0011AA\u0005\u0003-\t\u0011\u0011bQ1mYB\u000b'/Y7\u0011\u00079A\"$\u0003\u0002\u001a\u001f\t1q\n\u001d;j_:\u0004\"a\u0007\u000f\r\u0001\u0011)Q\u0004\u0001b\u0001=\t\tA+\u0005\u0002 EA\u0011a\u0002I\u0005\u0003C=\u0011qAT8uQ&tw\r\u0005\u0002\u000fG%\u0011Ae\u0004\u0002\u0004\u0003:L\bC\u0001\b'\u0013\t9sBA\u0004Qe>$Wo\u0019;\u0011\u00059I\u0013B\u0001\u0016\u0010\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!a\u0003A!f\u0001\n\u0003i\u0013!\u00019\u0016\u00039\u00022\u0001F\u000b\u001b\u0011!\u0001\u0004A!E!\u0002\u0013q\u0013A\u00019!\u0011\u0015\u0011\u0004\u0001\"\u00014\u0003\u0019a\u0014N\\5u}Q\u0011A'\u000e\t\u0004)\u0001Q\u0002\"\u0002\u00172\u0001\u0004q\u0003\"B\u001c\u0001\t\u0003B\u0014\u0001\u00028b[\u0016,\u0012!\u000f\t\u0003uur!AD\u001e\n\u0005qz\u0011A\u0002)sK\u0012,g-\u0003\u0002?\u007f\t11\u000b\u001e:j]\u001eT!\u0001P\b\t\u000b\u0005\u0003A\u0011\t\"\u0002\u000fUt\u0017\r\u001d9msR\u00111\t\u0012\t\u0004\u001da9\u0002\"B#A\u0001\u00041\u0015!\u0001<\u0011\u00079A\"\u0005C\u0004I\u0001\u0005\u0005I\u0011A%\u0002\t\r|\u0007/_\u000b\u0003\u00156#\"a\u0013(\u0011\u0007Q\u0001A\n\u0005\u0002\u001c\u001b\u0012)Qd\u0012b\u0001=!9Af\u0012I\u0001\u0002\u0004y\u0005c\u0001\u000b\u0016\u0019\"9\u0011\u000bAI\u0001\n\u0003\u0011\u0016AD2paf$C-\u001a4bk2$H%M\u000b\u0003'z+\u0012\u0001\u0016\u0016\u0003]U[\u0013A\u0016\t\u0003/rk\u0011\u0001\u0017\u0006\u00033j\u000b\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005m{\u0011AC1o]>$\u0018\r^5p]&\u0011Q\f\u0017\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,G!B\u000fQ\u0005\u0004q\u0002b\u00021\u0001\u0003\u0003%\t%Y\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0003\t\u0004\"a\u00195\u000e\u0003\u0011T!!\u001a4\u0002\t1\fgn\u001a\u0006\u0002O\u0006!!.\u0019<b\u0013\tqD\rC\u0004k\u0001\u0005\u0005I\u0011A6\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u00031\u0004\"AD7\n\u00059|!aA%oi\"9\u0001\u000fAA\u0001\n\u0003\t\u0018A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003EIDqa]8\u0002\u0002\u0003\u0007A.A\u0002yIEBq!\u001e\u0001\u0002\u0002\u0013\u0005c/A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u00059\bc\u0001=|E5\t\u0011P\u0003\u0002{\u001f\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005qL(\u0001C%uKJ\fGo\u001c:\t\u000fy\u0004\u0011\u0011!C\u0001\u007f\u0006A1-\u00198FcV\fG\u000e\u0006\u0003\u0002\u0002\u0005\u001d\u0001c\u0001\b\u0002\u0004%\u0019\u0011QA\b\u0003\u000f\t{w\u000e\\3b]\"91/`A\u0001\u0002\u0004\u0011\u0003\"CA\u0006\u0001\u0005\u0005I\u0011IA\u0007\u0003!A\u0017m\u001d5D_\u0012,G#\u00017\t\u0013\u0005E\u0001!!A\u0005B\u0005M\u0011\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003\tD\u0011\"a\u0006\u0001\u0003\u0003%\t%!\u0007\u0002\r\u0015\fX/\u00197t)\u0011\t\t!a\u0007\t\u0011M\f)\"!AA\u0002\t:\u0011\"a\b\u0003\u0003\u0003E\t!!\t\u0002\u000fA{\u0005\u000f^5p]B\u0019A#a\t\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u0003K\u0019B!a\t\u000eQ!9!'a\t\u0005\u0002\u0005%BCAA\u0011\u0011)\t\t\"a\t\u0002\u0002\u0013\u0015\u00131\u0003\u0005\u000b\u0003_\t\u0019#!A\u0005\u0002\u0006E\u0012!B1qa2LX\u0003BA\u001a\u0003s!B!!\u000e\u0002<A!A\u0003AA\u001c!\rY\u0012\u0011\b\u0003\u0007;\u00055\"\u0019\u0001\u0010\t\u000f1\ni\u00031\u0001\u0002>A!A#FA\u001c\u0011%\t\u00151EA\u0001\n\u0003\u000b\t%\u0006\u0003\u0002D\u0005-C\u0003BA#\u0003\u001b\u0002BA\u0004\r\u0002HA!A#FA%!\rY\u00121\n\u0003\u0007;\u0005}\"\u0019\u0001\u0010\t\u0015\u0005=\u0013qHA\u0001\u0002\u0004\t\t&A\u0002yIA\u0002B\u0001\u0006\u0001\u0002J!Q\u0011QKA\u0012\u0003\u0003%I!a\u0016\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u00033\u00022aYA.\u0013\r\ti\u0006\u001a\u0002\u0007\u001f\nTWm\u0019;")
public class POption<T> implements CallParam<Option<T>>, Product, Serializable
{
    private final CallParam<T> p;
    
    public static <T> POption<T> apply(final CallParam<T> p) {
        return POption$.MODULE$.apply(p);
    }
    
    @Override
    public POption<Option<T>> $qmark() {
        return CallParam$class.$qmark(this);
    }
    
    public CallParam<T> p() {
        return this.p;
    }
    
    @Override
    public String name() {
        return new StringOps(Predef$.MODULE$.augmentString("[%s]")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.p().name() }));
    }
    
    @Override
    public Option<Option<T>> unapply(final Option<Object> v) {
        Object module$;
        if (None$.MODULE$.equals(v)) {
            module$ = new Some((Object)None$.MODULE$);
        }
        else {
            final scala.Option<T> unapply = this.p().unapply(v);
            if (unapply.isEmpty()) {
                module$ = None$.MODULE$;
            }
            else {
                final Object vv = unapply.get();
                module$ = new Some((Object)new Some(vv));
            }
        }
        return (Option<Option<T>>)module$;
    }
    
    public <T> POption<T> copy(final CallParam<T> p) {
        return new POption<T>(p);
    }
    
    public <T> CallParam<T> copy$default$1() {
        return this.p();
    }
    
    public String productPrefix() {
        return "POption";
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
                return this.p();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof POption;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof POption) {
                final POption pOption = (POption)x$1;
                final CallParam<T> p = this.p();
                final CallParam p2 = pOption.p();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (p == null) {
                            if (p2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!p.equals(p2)) {
                            break Label_0076;
                        }
                        if (pOption.canEqual(this)) {
                            b = true;
                            break Label_0077;
                        }
                    }
                    b = false;
                }
                if (b) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public POption(final CallParam<T> p) {
        this.p = p;
        CallParam$class.$init$(this);
        Product$class.$init$((Product)this);
    }
}
