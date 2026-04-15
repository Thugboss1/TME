// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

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

@ScalaSignature(bytes = "\u0006\u0001\u0005ea\u0001B\u0001\u0003\u00016\u0011A\u0002\u0013#Ta\u0006<h\u000eR3ck\u001eT!a\u0001\u0003\u0002\r1|\u0017\rZ3s\u0015\t)a!\u0001\u0004d_:4\u0017n\u001a\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0006\u00019!\u0002d\u0007\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0002#\u0005)1oY1mC&\u00111\u0003\u0005\u0002\u0007\u0003:L(+\u001a4\u0011\u0005U1R\"\u0001\u0002\n\u0005]\u0011!\u0001\u0005%jm\u0016$UMZ*uCR,W.\u001a8u!\ty\u0011$\u0003\u0002\u001b!\t9\u0001K]8ek\u000e$\bCA\b\u001d\u0013\ti\u0002C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005 \u0001\tU\r\u0011\"\u0001!\u0003\u0015!WMY;h+\u0005\t\u0003CA\b#\u0013\t\u0019\u0003CA\u0004C_>dW-\u00198\t\u0011\u0015\u0002!\u0011#Q\u0001\n\u0005\na\u0001Z3ck\u001e\u0004\u0003\"B\u0014\u0001\t\u0003A\u0013A\u0002\u001fj]&$h\b\u0006\u0002*UA\u0011Q\u0003\u0001\u0005\u0006?\u0019\u0002\r!\t\u0005\bY\u0001\t\t\u0011\"\u0001.\u0003\u0011\u0019w\u000e]=\u0015\u0005%r\u0003bB\u0010,!\u0003\u0005\r!\t\u0005\ba\u0001\t\n\u0011\"\u00012\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012A\r\u0016\u0003CMZ\u0013\u0001\u000e\t\u0003kij\u0011A\u000e\u0006\u0003oa\n\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005e\u0002\u0012AC1o]>$\u0018\r^5p]&\u00111H\u000e\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007bB\u001f\u0001\u0003\u0003%\tEP\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0003}\u0002\"\u0001Q#\u000e\u0003\u0005S!AQ\"\u0002\t1\fgn\u001a\u0006\u0002\t\u0006!!.\u0019<b\u0013\t1\u0015I\u0001\u0004TiJLgn\u001a\u0005\b\u0011\u0002\t\t\u0011\"\u0001J\u00031\u0001(o\u001c3vGR\f%/\u001b;z+\u0005Q\u0005CA\bL\u0013\ta\u0005CA\u0002J]RDqA\u0014\u0001\u0002\u0002\u0013\u0005q*\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u0005A\u001b\u0006CA\bR\u0013\t\u0011\u0006CA\u0002B]fDq\u0001V'\u0002\u0002\u0003\u0007!*A\u0002yIEBqA\u0016\u0001\u0002\u0002\u0013\u0005s+A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u0005A\u0006cA-]!6\t!L\u0003\u0002\\!\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005uS&\u0001C%uKJ\fGo\u001c:\t\u000f}\u0003\u0011\u0011!C\u0001A\u0006A1-\u00198FcV\fG\u000e\u0006\u0002\"C\"9AKXA\u0001\u0002\u0004\u0001\u0006bB2\u0001\u0003\u0003%\t\u0005Z\u0001\tQ\u0006\u001c\bnQ8eKR\t!\nC\u0004g\u0001\u0005\u0005I\u0011I4\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012a\u0010\u0005\bS\u0002\t\t\u0011\"\u0011k\u0003\u0019)\u0017/^1mgR\u0011\u0011e\u001b\u0005\b)\"\f\t\u00111\u0001Q\u000f\u001di'!!A\t\u00029\fA\u0002\u0013#Ta\u0006<h\u000eR3ck\u001e\u0004\"!F8\u0007\u000f\u0005\u0011\u0011\u0011!E\u0001aN\u0019q.]\u000e\u0011\tI,\u0018%K\u0007\u0002g*\u0011A\u000fE\u0001\beVtG/[7f\u0013\t18OA\tBEN$(/Y2u\rVt7\r^5p]FBQaJ8\u0005\u0002a$\u0012A\u001c\u0005\bM>\f\t\u0011\"\u0012h\u0011\u001dYx.!A\u0005\u0002r\fQ!\u00199qYf$\"!K?\t\u000b}Q\b\u0019A\u0011\t\u0011}|\u0017\u0011!CA\u0003\u0003\tq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002\u0004\u0005%\u0001\u0003B\b\u0002\u0006\u0005J1!a\u0002\u0011\u0005\u0019y\u0005\u000f^5p]\"A\u00111\u0002@\u0002\u0002\u0003\u0007\u0011&A\u0002yIAB\u0011\"a\u0004p\u0003\u0003%I!!\u0005\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003'\u00012\u0001QA\u000b\u0013\r\t9\"\u0011\u0002\u0007\u001f\nTWm\u0019;")
public class HDSpawnDebug implements HiveDefStatement, Product, Serializable
{
    private final boolean debug;
    
    public static Option<Object> unapply(final HDSpawnDebug x$0) {
        return HDSpawnDebug$.MODULE$.unapply(x$0);
    }
    
    public static HDSpawnDebug apply(final boolean debug) {
        return HDSpawnDebug$.MODULE$.apply(debug);
    }
    
    public static <A> Function1<Object, A> andThen(final Function1<HDSpawnDebug, A> function1) {
        return (Function1<Object, A>)HDSpawnDebug$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDSpawnDebug> compose(final Function1<A, Object> function1) {
        return (Function1<A, HDSpawnDebug>)HDSpawnDebug$.MODULE$.compose((Function1)function1);
    }
    
    public boolean debug() {
        return this.debug;
    }
    
    public HDSpawnDebug copy(final boolean debug) {
        return new HDSpawnDebug(debug);
    }
    
    public boolean copy$default$1() {
        return this.debug();
    }
    
    public String productPrefix() {
        return "HDSpawnDebug";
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
                return BoxesRunTime.boxToBoolean(this.debug());
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDSpawnDebug;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(-889275714, this.debug() ? 1231 : 1237), 1);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof HDSpawnDebug) {
                final HDSpawnDebug hdSpawnDebug = (HDSpawnDebug)x$1;
                if (this.debug() == hdSpawnDebug.debug() && hdSpawnDebug.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public HDSpawnDebug(final boolean debug) {
        this.debug = debug;
        Product$class.$init$((Product)this);
    }
}
