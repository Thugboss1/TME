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

@ScalaSignature(bytes = "\u0006\u0001\u0005ma\u0001B\u0001\u0003\u0001.\u0011Ab\u0015;bG.|%/\u001a#jGRT!a\u0001\u0003\u0002\u000fI,7-\u001b9fg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u0011-A\u0011QBD\u0007\u0002\u0005%\u0011qB\u0001\u0002\t'R\f7m\u001b*fMB\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t9\u0001K]8ek\u000e$\bCA\t\u0018\u0013\tA\"C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001b\u0001\tU\r\u0011\"\u0001\u001c\u0003\tIG-F\u0001\u001d!\ti\u0002E\u0004\u0002\u0012=%\u0011qDE\u0001\u0007!J,G-\u001a4\n\u0005\u0005\u0012#AB*ue&twM\u0003\u0002 %!AA\u0005\u0001B\tB\u0003%A$A\u0002jI\u0002BQA\n\u0001\u0005\u0002\u001d\na\u0001P5oSRtDC\u0001\u0015*!\ti\u0001\u0001C\u0003\u001bK\u0001\u0007A\u0004C\u0004,\u0001\u0005\u0005I\u0011\u0001\u0017\u0002\t\r|\u0007/\u001f\u000b\u0003Q5BqA\u0007\u0016\u0011\u0002\u0003\u0007A\u0004C\u00040\u0001E\u0005I\u0011\u0001\u0019\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\t\u0011G\u000b\u0002\u001de-\n1\u0007\u0005\u00025s5\tQG\u0003\u00027o\u0005IQO\\2iK\u000e\\W\r\u001a\u0006\u0003qI\t!\"\u00198o_R\fG/[8o\u0013\tQTGA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016Dq\u0001\u0010\u0001\u0002\u0002\u0013\u0005S(A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002}A\u0011q\bR\u0007\u0002\u0001*\u0011\u0011IQ\u0001\u0005Y\u0006twMC\u0001D\u0003\u0011Q\u0017M^1\n\u0005\u0005\u0002\u0005b\u0002$\u0001\u0003\u0003%\taR\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002\u0011B\u0011\u0011#S\u0005\u0003\u0015J\u00111!\u00138u\u0011\u001da\u0005!!A\u0005\u00025\u000ba\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002O#B\u0011\u0011cT\u0005\u0003!J\u00111!\u00118z\u0011\u001d\u00116*!AA\u0002!\u000b1\u0001\u001f\u00132\u0011\u001d!\u0006!!A\u0005BU\u000bq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0002-B\u0019qK\u0017(\u000e\u0003aS!!\u0017\n\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002\\1\nA\u0011\n^3sCR|'\u000fC\u0004^\u0001\u0005\u0005I\u0011\u00010\u0002\u0011\r\fg.R9vC2$\"a\u00182\u0011\u0005E\u0001\u0017BA1\u0013\u0005\u001d\u0011un\u001c7fC:DqA\u0015/\u0002\u0002\u0003\u0007a\nC\u0004e\u0001\u0005\u0005I\u0011I3\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012\u0001\u0013\u0005\bO\u0002\t\t\u0011\"\u0011i\u0003!!xn\u0015;sS:<G#\u0001 \t\u000f)\u0004\u0011\u0011!C!W\u00061Q-];bYN$\"a\u00187\t\u000fIK\u0017\u0011!a\u0001\u001d\u001e9aNAA\u0001\u0012\u0003y\u0017\u0001D*uC\u000e\\wJ]3ES\u000e$\bCA\u0007q\r\u001d\t!!!A\t\u0002E\u001c2\u0001\u001d:\u0017!\u0011\u0019h\u000f\b\u0015\u000e\u0003QT!!\u001e\n\u0002\u000fI,h\u000e^5nK&\u0011q\u000f\u001e\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\f\u0004\"\u0002\u0014q\t\u0003IH#A8\t\u000f\u001d\u0004\u0018\u0011!C#Q\"9A\u0010]A\u0001\n\u0003k\u0018!B1qa2LHC\u0001\u0015\u007f\u0011\u0015Q2\u00101\u0001\u001d\u0011%\t\t\u0001]A\u0001\n\u0003\u000b\u0019!A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005\u0015\u00111\u0002\t\u0005#\u0005\u001dA$C\u0002\u0002\nI\u0011aa\u00149uS>t\u0007\u0002CA\u0007\u007f\u0006\u0005\t\u0019\u0001\u0015\u0002\u0007a$\u0003\u0007C\u0005\u0002\u0012A\f\t\u0011\"\u0003\u0002\u0014\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t)\u0002E\u0002@\u0003/I1!!\u0007A\u0005\u0019y%M[3di\u0002")
public class StackOreDict extends StackRef implements Product, Serializable
{
    private final String id;
    
    public static Option<String> unapply(final StackOreDict x$0) {
        return StackOreDict$.MODULE$.unapply(x$0);
    }
    
    public static StackOreDict apply(final String id) {
        return StackOreDict$.MODULE$.apply(id);
    }
    
    public static <A> Function1<String, A> andThen(final Function1<StackOreDict, A> function1) {
        return (Function1<String, A>)StackOreDict$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, StackOreDict> compose(final Function1<A, String> function1) {
        return (Function1<A, StackOreDict>)StackOreDict$.MODULE$.compose((Function1)function1);
    }
    
    public String id() {
        return this.id;
    }
    
    public StackOreDict copy(final String id) {
        return new StackOreDict(id);
    }
    
    public String copy$default$1() {
        return this.id();
    }
    
    public String productPrefix() {
        return "StackOreDict";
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
                return this.id();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof StackOreDict;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof StackOreDict) {
                final StackOreDict stackOreDict = (StackOreDict)x$1;
                final String id = this.id();
                final String id2 = stackOreDict.id();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (id == null) {
                            if (id2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!id.equals(id2)) {
                            break Label_0076;
                        }
                        if (stackOreDict.canEqual(this)) {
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
    
    public StackOreDict(final String id) {
        this.id = id;
        Product$class.$init$((Product)this);
    }
}
