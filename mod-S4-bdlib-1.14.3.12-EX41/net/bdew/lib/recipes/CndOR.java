// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u001db\u0001B\u0001\u0003\u0001.\u0011Qa\u00118e\u001fJS!a\u0001\u0003\u0002\u000fI,7-\u001b9fg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u0011-A\u0011QBD\u0007\u0002\u0005%\u0011qB\u0001\u0002\n\u0007>tG-\u001b;j_:\u0004\"!\u0005\u000b\u000e\u0003IQ\u0011aE\u0001\u0006g\u000e\fG.Y\u0005\u0003+I\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u0012/%\u0011\u0001D\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t5\u0001\u0011)\u001a!C\u00017\u0005\u00111-M\u000b\u0002\u0019!AQ\u0004\u0001B\tB\u0003%A\"A\u0002dc\u0001B\u0001b\b\u0001\u0003\u0016\u0004%\taG\u0001\u0003GJB\u0001\"\t\u0001\u0003\u0012\u0003\u0006I\u0001D\u0001\u0004GJ\u0002\u0003\"B\u0012\u0001\t\u0003!\u0013A\u0002\u001fj]&$h\bF\u0002&M\u001d\u0002\"!\u0004\u0001\t\u000bi\u0011\u0003\u0019\u0001\u0007\t\u000b}\u0011\u0003\u0019\u0001\u0007\t\u000f%\u0002\u0011\u0011!C\u0001U\u0005!1m\u001c9z)\r)3\u0006\f\u0005\b5!\u0002\n\u00111\u0001\r\u0011\u001dy\u0002\u0006%AA\u00021AqA\f\u0001\u0012\u0002\u0013\u0005q&\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003AR#\u0001D\u0019,\u0003I\u0002\"a\r\u001d\u000e\u0003QR!!\u000e\u001c\u0002\u0013Ut7\r[3dW\u0016$'BA\u001c\u0013\u0003)\tgN\\8uCRLwN\\\u0005\u0003sQ\u0012\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001dY\u0004!%A\u0005\u0002=\nabY8qs\u0012\"WMZ1vYR$#\u0007C\u0004>\u0001\u0005\u0005I\u0011\t \u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005y\u0004C\u0001!F\u001b\u0005\t%B\u0001\"D\u0003\u0011a\u0017M\\4\u000b\u0003\u0011\u000bAA[1wC&\u0011a)\u0011\u0002\u0007'R\u0014\u0018N\\4\t\u000f!\u0003\u0011\u0011!C\u0001\u0013\u0006a\u0001O]8ek\u000e$\u0018I]5usV\t!\n\u0005\u0002\u0012\u0017&\u0011AJ\u0005\u0002\u0004\u0013:$\bb\u0002(\u0001\u0003\u0003%\taT\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\t\u00016\u000b\u0005\u0002\u0012#&\u0011!K\u0005\u0002\u0004\u0003:L\bb\u0002+N\u0003\u0003\u0005\rAS\u0001\u0004q\u0012\n\u0004b\u0002,\u0001\u0003\u0003%\teV\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\t\u0001\fE\u0002Z9Bk\u0011A\u0017\u0006\u00037J\t!bY8mY\u0016\u001cG/[8o\u0013\ti&L\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001dy\u0006!!A\u0005\u0002\u0001\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003C\u0012\u0004\"!\u00052\n\u0005\r\u0014\"a\u0002\"p_2,\u0017M\u001c\u0005\b)z\u000b\t\u00111\u0001Q\u0011\u001d1\u0007!!A\u0005B\u001d\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002\u0015\"9\u0011\u000eAA\u0001\n\u0003R\u0017\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003}Bq\u0001\u001c\u0001\u0002\u0002\u0013\u0005S.\u0001\u0004fcV\fGn\u001d\u000b\u0003C:Dq\u0001V6\u0002\u0002\u0003\u0007\u0001kB\u0004q\u0005\u0005\u0005\t\u0012A9\u0002\u000b\rsGm\u0014*\u0011\u00055\u0011haB\u0001\u0003\u0003\u0003E\ta]\n\u0004eR4\u0002#B;y\u00191)S\"\u0001<\u000b\u0005]\u0014\u0012a\u0002:v]RLW.Z\u0005\u0003sZ\u0014\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c83\u0011\u0015\u0019#\u000f\"\u0001|)\u0005\t\bbB5s\u0003\u0003%)E\u001b\u0005\b}J\f\t\u0011\"!\u0000\u0003\u0015\t\u0007\u000f\u001d7z)\u0015)\u0013\u0011AA\u0002\u0011\u0015QR\u00101\u0001\r\u0011\u0015yR\u00101\u0001\r\u0011%\t9A]A\u0001\n\u0003\u000bI!A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005-\u0011q\u0003\t\u0006#\u00055\u0011\u0011C\u0005\u0004\u0003\u001f\u0011\"AB(qi&|g\u000eE\u0003\u0012\u0003'aA\"C\u0002\u0002\u0016I\u0011a\u0001V;qY\u0016\u0014\u0004\"CA\r\u0003\u000b\t\t\u00111\u0001&\u0003\rAH\u0005\r\u0005\n\u0003;\u0011\u0018\u0011!C\u0005\u0003?\t1B]3bIJ+7o\u001c7wKR\u0011\u0011\u0011\u0005\t\u0004\u0001\u0006\r\u0012bAA\u0013\u0003\n1qJ\u00196fGR\u0004")
public class CndOR extends Condition implements Product, Serializable
{
    private final Condition c1;
    private final Condition c2;
    
    public static Option<Tuple2<Condition, Condition>> unapply(final CndOR x$0) {
        return CndOR$.MODULE$.unapply(x$0);
    }
    
    public static CndOR apply(final Condition c1, final Condition c2) {
        return CndOR$.MODULE$.apply(c1, c2);
    }
    
    public static Function1<Tuple2<Condition, Condition>, CndOR> tupled() {
        return (Function1<Tuple2<Condition, Condition>, CndOR>)CndOR$.MODULE$.tupled();
    }
    
    public static Function1<Condition, Function1<Condition, CndOR>> curried() {
        return (Function1<Condition, Function1<Condition, CndOR>>)CndOR$.MODULE$.curried();
    }
    
    public Condition c1() {
        return this.c1;
    }
    
    public Condition c2() {
        return this.c2;
    }
    
    public CndOR copy(final Condition c1, final Condition c2) {
        return new CndOR(c1, c2);
    }
    
    public Condition copy$default$1() {
        return this.c1();
    }
    
    public Condition copy$default$2() {
        return this.c2();
    }
    
    public String productPrefix() {
        return "CndOR";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.c2();
            case 0 -> this.c1();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CndOR;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CndOR) {
                final CndOR cndOR = (CndOR)x$1;
                final Condition c1 = this.c1();
                final Condition c2 = cndOR.c1();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (c1 == null) {
                            if (c2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!c1.equals(c2)) {
                            break Label_0108;
                        }
                        final Condition c3 = this.c2();
                        final Condition c4 = cndOR.c2();
                        if (c3 == null) {
                            if (c4 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!c3.equals(c4)) {
                            break Label_0108;
                        }
                        if (cndOR.canEqual(this)) {
                            b = true;
                            break Label_0109;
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
    
    public CndOR(final Condition c1, final Condition c2) {
        this.c1 = c1;
        this.c2 = c2;
        Product$class.$init$((Product)this);
    }
}
