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

@ScalaSignature(bytes = "\u0006\u0001\u0005\u001db\u0001B\u0001\u0003\u0001.\u0011aa\u00118e\u0003:#%BA\u0002\u0005\u0003\u001d\u0011XmY5qKNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\r!Y\u0001\"!\u0004\b\u000e\u0003\tI!a\u0004\u0002\u0003\u0013\r{g\u000eZ5uS>t\u0007CA\t\u0015\u001b\u0005\u0011\"\"A\n\u0002\u000bM\u001c\u0017\r\\1\n\u0005U\u0011\"a\u0002)s_\u0012,8\r\u001e\t\u0003#]I!\u0001\u0007\n\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011i\u0001!Q3A\u0005\u0002m\t!aY\u0019\u0016\u00031A\u0001\"\b\u0001\u0003\u0012\u0003\u0006I\u0001D\u0001\u0004GF\u0002\u0003\u0002C\u0010\u0001\u0005+\u0007I\u0011A\u000e\u0002\u0005\r\u0014\u0004\u0002C\u0011\u0001\u0005#\u0005\u000b\u0011\u0002\u0007\u0002\u0007\r\u0014\u0004\u0005C\u0003$\u0001\u0011\u0005A%\u0001\u0004=S:LGO\u0010\u000b\u0004K\u0019:\u0003CA\u0007\u0001\u0011\u0015Q\"\u00051\u0001\r\u0011\u0015y\"\u00051\u0001\r\u0011\u001dI\u0003!!A\u0005\u0002)\nAaY8qsR\u0019Qe\u000b\u0017\t\u000fiA\u0003\u0013!a\u0001\u0019!9q\u0004\u000bI\u0001\u0002\u0004a\u0001b\u0002\u0018\u0001#\u0003%\taL\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005\u0001$F\u0001\u00072W\u0005\u0011\u0004CA\u001a9\u001b\u0005!$BA\u001b7\u0003%)hn\u00195fG.,GM\u0003\u00028%\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005e\"$!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"91\bAI\u0001\n\u0003y\u0013AD2paf$C-\u001a4bk2$HE\r\u0005\b{\u0001\t\t\u0011\"\u0011?\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\tq\b\u0005\u0002A\u000b6\t\u0011I\u0003\u0002C\u0007\u0006!A.\u00198h\u0015\u0005!\u0015\u0001\u00026bm\u0006L!AR!\u0003\rM#(/\u001b8h\u0011\u001dA\u0005!!A\u0005\u0002%\u000bA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012A\u0013\t\u0003#-K!\u0001\u0014\n\u0003\u0007%sG\u000fC\u0004O\u0001\u0005\u0005I\u0011A(\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0011\u0001k\u0015\t\u0003#EK!A\u0015\n\u0003\u0007\u0005s\u0017\u0010C\u0004U\u001b\u0006\u0005\t\u0019\u0001&\u0002\u0007a$\u0013\u0007C\u0004W\u0001\u0005\u0005I\u0011I,\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\u0012\u0001\u0017\t\u00043r\u0003V\"\u0001.\u000b\u0005m\u0013\u0012AC2pY2,7\r^5p]&\u0011QL\u0017\u0002\t\u0013R,'/\u0019;pe\"9q\fAA\u0001\n\u0003\u0001\u0017\u0001C2b]\u0016\u000bX/\u00197\u0015\u0005\u0005$\u0007CA\tc\u0013\t\u0019'CA\u0004C_>dW-\u00198\t\u000fQs\u0016\u0011!a\u0001!\"9a\rAA\u0001\n\u0003:\u0017\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003)Cq!\u001b\u0001\u0002\u0002\u0013\u0005#.\u0001\u0005u_N#(/\u001b8h)\u0005y\u0004b\u00027\u0001\u0003\u0003%\t%\\\u0001\u0007KF,\u0018\r\\:\u0015\u0005\u0005t\u0007b\u0002+l\u0003\u0003\u0005\r\u0001U\u0004\ba\n\t\t\u0011#\u0001r\u0003\u0019\u0019e\u000eZ!O\tB\u0011QB\u001d\u0004\b\u0003\t\t\t\u0011#\u0001t'\r\u0011HO\u0006\t\u0006kbdA\"J\u0007\u0002m*\u0011qOE\u0001\beVtG/[7f\u0013\tIhOA\tBEN$(/Y2u\rVt7\r^5p]JBQa\t:\u0005\u0002m$\u0012!\u001d\u0005\bSJ\f\t\u0011\"\u0012k\u0011\u001dq(/!A\u0005\u0002~\fQ!\u00199qYf$R!JA\u0001\u0003\u0007AQAG?A\u00021AQaH?A\u00021A\u0011\"a\u0002s\u0003\u0003%\t)!\u0003\u0002\u000fUt\u0017\r\u001d9msR!\u00111BA\f!\u0015\t\u0012QBA\t\u0013\r\tyA\u0005\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u000bE\t\u0019\u0002\u0004\u0007\n\u0007\u0005U!C\u0001\u0004UkBdWM\r\u0005\n\u00033\t)!!AA\u0002\u0015\n1\u0001\u001f\u00131\u0011%\tiB]A\u0001\n\u0013\ty\"A\u0006sK\u0006$'+Z:pYZ,GCAA\u0011!\r\u0001\u00151E\u0005\u0004\u0003K\t%AB(cU\u0016\u001cG\u000f")
public class CndAND extends Condition implements Product, Serializable
{
    private final Condition c1;
    private final Condition c2;
    
    public static Option<Tuple2<Condition, Condition>> unapply(final CndAND x$0) {
        return CndAND$.MODULE$.unapply(x$0);
    }
    
    public static CndAND apply(final Condition c1, final Condition c2) {
        return CndAND$.MODULE$.apply(c1, c2);
    }
    
    public static Function1<Tuple2<Condition, Condition>, CndAND> tupled() {
        return (Function1<Tuple2<Condition, Condition>, CndAND>)CndAND$.MODULE$.tupled();
    }
    
    public static Function1<Condition, Function1<Condition, CndAND>> curried() {
        return (Function1<Condition, Function1<Condition, CndAND>>)CndAND$.MODULE$.curried();
    }
    
    public Condition c1() {
        return this.c1;
    }
    
    public Condition c2() {
        return this.c2;
    }
    
    public CndAND copy(final Condition c1, final Condition c2) {
        return new CndAND(c1, c2);
    }
    
    public Condition copy$default$1() {
        return this.c1();
    }
    
    public Condition copy$default$2() {
        return this.c2();
    }
    
    public String productPrefix() {
        return "CndAND";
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
        return x$1 instanceof CndAND;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CndAND) {
                final CndAND cndAND = (CndAND)x$1;
                final Condition c1 = this.c1();
                final Condition c2 = cndAND.c1();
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
                        final Condition c4 = cndAND.c2();
                        if (c3 == null) {
                            if (c4 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!c3.equals(c4)) {
                            break Label_0108;
                        }
                        if (cndAND.canEqual(this)) {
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
    
    public CndAND(final Condition c1, final Condition c2) {
        this.c1 = c1;
        this.c2 = c2;
        Product$class.$init$((Product)this);
    }
}
