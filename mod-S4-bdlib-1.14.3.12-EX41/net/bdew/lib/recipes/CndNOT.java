// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005=a\u0001B\u0001\u0003\u0001.\u0011aa\u00118e\u001d>#&BA\u0002\u0005\u0003\u001d\u0011XmY5qKNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\r!Y\u0001\"!\u0004\b\u000e\u0003\tI!a\u0004\u0002\u0003\u0013\r{g\u000eZ5uS>t\u0007CA\t\u0015\u001b\u0005\u0011\"\"A\n\u0002\u000bM\u001c\u0017\r\\1\n\u0005U\u0011\"a\u0002)s_\u0012,8\r\u001e\t\u0003#]I!\u0001\u0007\n\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011i\u0001!Q3A\u0005\u0002m\t1a\u00198e+\u0005a\u0001\u0002C\u000f\u0001\u0005#\u0005\u000b\u0011\u0002\u0007\u0002\t\rtG\r\t\u0005\u0006?\u0001!\t\u0001I\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0005\u0005\u0012\u0003CA\u0007\u0001\u0011\u0015Qb\u00041\u0001\r\u0011\u001d!\u0003!!A\u0005\u0002\u0015\nAaY8qsR\u0011\u0011E\n\u0005\b5\r\u0002\n\u00111\u0001\r\u0011\u001dA\u0003!%A\u0005\u0002%\nabY8qs\u0012\"WMZ1vYR$\u0013'F\u0001+U\ta1fK\u0001-!\ti#'D\u0001/\u0015\ty\u0003'A\u0005v]\u000eDWmY6fI*\u0011\u0011GE\u0001\u000bC:tw\u000e^1uS>t\u0017BA\u001a/\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\bk\u0001\t\t\u0011\"\u00117\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\tq\u0007\u0005\u00029{5\t\u0011H\u0003\u0002;w\u0005!A.\u00198h\u0015\u0005a\u0014\u0001\u00026bm\u0006L!AP\u001d\u0003\rM#(/\u001b8h\u0011\u001d\u0001\u0005!!A\u0005\u0002\u0005\u000bA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012A\u0011\t\u0003#\rK!\u0001\u0012\n\u0003\u0007%sG\u000fC\u0004G\u0001\u0005\u0005I\u0011A$\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0011\u0001j\u0013\t\u0003#%K!A\u0013\n\u0003\u0007\u0005s\u0017\u0010C\u0004M\u000b\u0006\u0005\t\u0019\u0001\"\u0002\u0007a$\u0013\u0007C\u0004O\u0001\u0005\u0005I\u0011I(\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\u0012\u0001\u0015\t\u0004#RCU\"\u0001*\u000b\u0005M\u0013\u0012AC2pY2,7\r^5p]&\u0011QK\u0015\u0002\t\u0013R,'/\u0019;pe\"9q\u000bAA\u0001\n\u0003A\u0016\u0001C2b]\u0016\u000bX/\u00197\u0015\u0005ec\u0006CA\t[\u0013\tY&CA\u0004C_>dW-\u00198\t\u000f13\u0016\u0011!a\u0001\u0011\"9a\fAA\u0001\n\u0003z\u0016\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003\tCq!\u0019\u0001\u0002\u0002\u0013\u0005#-\u0001\u0005u_N#(/\u001b8h)\u00059\u0004b\u00023\u0001\u0003\u0003%\t%Z\u0001\u0007KF,\u0018\r\\:\u0015\u0005e3\u0007b\u0002'd\u0003\u0003\u0005\r\u0001S\u0004\bQ\n\t\t\u0011#\u0001j\u0003\u0019\u0019e\u000e\u001a(P)B\u0011QB\u001b\u0004\b\u0003\t\t\t\u0011#\u0001l'\rQGN\u0006\t\u0005[Bd\u0011%D\u0001o\u0015\ty'#A\u0004sk:$\u0018.\\3\n\u0005Et'!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8oc!)qD\u001bC\u0001gR\t\u0011\u000eC\u0004bU\u0006\u0005IQ\t2\t\u000fYT\u0017\u0011!CAo\u0006)\u0011\r\u001d9msR\u0011\u0011\u0005\u001f\u0005\u00065U\u0004\r\u0001\u0004\u0005\bu*\f\t\u0011\"!|\u0003\u001d)h.\u00199qYf$\"\u0001`@\u0011\u0007EiH\"\u0003\u0002\u007f%\t1q\n\u001d;j_:D\u0001\"!\u0001z\u0003\u0003\u0005\r!I\u0001\u0004q\u0012\u0002\u0004\"CA\u0003U\u0006\u0005I\u0011BA\u0004\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005%\u0001c\u0001\u001d\u0002\f%\u0019\u0011QB\u001d\u0003\r=\u0013'.Z2u\u0001")
public class CndNOT extends Condition implements Product, Serializable
{
    private final Condition cnd;
    
    public static Option<Condition> unapply(final CndNOT x$0) {
        return CndNOT$.MODULE$.unapply(x$0);
    }
    
    public static CndNOT apply(final Condition cnd) {
        return CndNOT$.MODULE$.apply(cnd);
    }
    
    public static <A> Function1<Condition, A> andThen(final Function1<CndNOT, A> function1) {
        return (Function1<Condition, A>)CndNOT$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, CndNOT> compose(final Function1<A, Condition> function1) {
        return (Function1<A, CndNOT>)CndNOT$.MODULE$.compose((Function1)function1);
    }
    
    public Condition cnd() {
        return this.cnd;
    }
    
    public CndNOT copy(final Condition cnd) {
        return new CndNOT(cnd);
    }
    
    public Condition copy$default$1() {
        return this.cnd();
    }
    
    public String productPrefix() {
        return "CndNOT";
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
                return this.cnd();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CndNOT;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CndNOT) {
                final CndNOT cndNOT = (CndNOT)x$1;
                final Condition cnd = this.cnd();
                final Condition cnd2 = cndNOT.cnd();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (cnd == null) {
                            if (cnd2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!cnd.equals(cnd2)) {
                            break Label_0076;
                        }
                        if (cndNOT.canEqual(this)) {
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
    
    public CndNOT(final Condition cnd) {
        this.cnd = cnd;
        Product$class.$init$((Product)this);
    }
}
