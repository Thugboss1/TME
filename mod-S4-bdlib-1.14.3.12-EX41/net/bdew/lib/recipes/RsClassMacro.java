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

@ScalaSignature(bytes = "\u0006\u0001\u0005Mb\u0001B\u0001\u0003\u0001.\u0011ABU:DY\u0006\u001c8/T1de>T!a\u0001\u0003\u0002\u000fI,7-\u001b9fg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u0011-A\u0011QBD\u0007\u0002\u0005%\u0011qB\u0001\u0002\u0010%\u0016\u001c\u0017\u000e]3Ti\u0006$X-\\3oiB\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t9\u0001K]8ek\u000e$\bCA\t\u0018\u0013\tA\"C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001b\u0001\tU\r\u0011\"\u0001\u001c\u0003\tIG-F\u0001\u001d!\ti\u0002E\u0004\u0002\u0012=%\u0011qDE\u0001\u0007!J,G-\u001a4\n\u0005\u0005\u0012#AB*ue&twM\u0003\u0002 %!AA\u0005\u0001B\tB\u0003%A$A\u0002jI\u0002B\u0001B\n\u0001\u0003\u0016\u0004%\taG\u0001\u0004G2\u001c\b\u0002\u0003\u0015\u0001\u0005#\u0005\u000b\u0011\u0002\u000f\u0002\t\rd7\u000f\t\u0005\u0006U\u0001!\taK\u0001\u0007y%t\u0017\u000e\u001e \u0015\u00071jc\u0006\u0005\u0002\u000e\u0001!)!$\u000ba\u00019!)a%\u000ba\u00019!9\u0001\u0007AA\u0001\n\u0003\t\u0014\u0001B2paf$2\u0001\f\u001a4\u0011\u001dQr\u0006%AA\u0002qAqAJ\u0018\u0011\u0002\u0003\u0007A\u0004C\u00046\u0001E\u0005I\u0011\u0001\u001c\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\tqG\u000b\u0002\u001dq-\n\u0011\b\u0005\u0002;\u007f5\t1H\u0003\u0002={\u0005IQO\\2iK\u000e\\W\r\u001a\u0006\u0003}I\t!\"\u00198o_R\fG/[8o\u0013\t\u00015HA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016DqA\u0011\u0001\u0012\u0002\u0013\u0005a'\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001a\t\u000f\u0011\u0003\u0011\u0011!C!\u000b\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012A\u0012\t\u0003\u000f2k\u0011\u0001\u0013\u0006\u0003\u0013*\u000bA\u0001\\1oO*\t1*\u0001\u0003kCZ\f\u0017BA\u0011I\u0011\u001dq\u0005!!A\u0005\u0002=\u000bA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012\u0001\u0015\t\u0003#EK!A\u0015\n\u0003\u0007%sG\u000fC\u0004U\u0001\u0005\u0005I\u0011A+\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0011a+\u0017\t\u0003#]K!\u0001\u0017\n\u0003\u0007\u0005s\u0017\u0010C\u0004['\u0006\u0005\t\u0019\u0001)\u0002\u0007a$\u0013\u0007C\u0004]\u0001\u0005\u0005I\u0011I/\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\u0012A\u0018\t\u0004?\n4V\"\u00011\u000b\u0005\u0005\u0014\u0012AC2pY2,7\r^5p]&\u00111\r\u0019\u0002\t\u0013R,'/\u0019;pe\"9Q\rAA\u0001\n\u00031\u0017\u0001C2b]\u0016\u000bX/\u00197\u0015\u0005\u001dT\u0007CA\ti\u0013\tI'CA\u0004C_>dW-\u00198\t\u000fi#\u0017\u0011!a\u0001-\"9A\u000eAA\u0001\n\u0003j\u0017\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003ACqa\u001c\u0001\u0002\u0002\u0013\u0005\u0003/\u0001\u0005u_N#(/\u001b8h)\u00051\u0005b\u0002:\u0001\u0003\u0003%\te]\u0001\u0007KF,\u0018\r\\:\u0015\u0005\u001d$\bb\u0002.r\u0003\u0003\u0005\rAV\u0004\bm\n\t\t\u0011#\u0001x\u00031\u00116o\u00117bgNl\u0015m\u0019:p!\ti\u0001PB\u0004\u0002\u0005\u0005\u0005\t\u0012A=\u0014\u0007aTh\u0003E\u0003|}raB&D\u0001}\u0015\ti(#A\u0004sk:$\u0018.\\3\n\u0005}d(!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8oe!1!\u0006\u001fC\u0001\u0003\u0007!\u0012a\u001e\u0005\b_b\f\t\u0011\"\u0012q\u0011%\tI\u0001_A\u0001\n\u0003\u000bY!A\u0003baBd\u0017\u0010F\u0003-\u0003\u001b\ty\u0001\u0003\u0004\u001b\u0003\u000f\u0001\r\u0001\b\u0005\u0007M\u0005\u001d\u0001\u0019\u0001\u000f\t\u0013\u0005M\u00010!A\u0005\u0002\u0006U\u0011aB;oCB\u0004H.\u001f\u000b\u0005\u0003/\t\u0019\u0003E\u0003\u0012\u00033\ti\"C\u0002\u0002\u001cI\u0011aa\u00149uS>t\u0007#B\t\u0002 qa\u0012bAA\u0011%\t1A+\u001e9mKJB\u0011\"!\n\u0002\u0012\u0005\u0005\t\u0019\u0001\u0017\u0002\u0007a$\u0003\u0007C\u0005\u0002*a\f\t\u0011\"\u0003\u0002,\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\ti\u0003E\u0002H\u0003_I1!!\rI\u0005\u0019y%M[3di\u0002")
public class RsClassMacro extends RecipeStatement implements Product, Serializable
{
    private final String id;
    private final String cls;
    
    public static Option<Tuple2<String, String>> unapply(final RsClassMacro x$0) {
        return RsClassMacro$.MODULE$.unapply(x$0);
    }
    
    public static RsClassMacro apply(final String id, final String cls) {
        return RsClassMacro$.MODULE$.apply(id, cls);
    }
    
    public static Function1<Tuple2<String, String>, RsClassMacro> tupled() {
        return (Function1<Tuple2<String, String>, RsClassMacro>)RsClassMacro$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<String, RsClassMacro>> curried() {
        return (Function1<String, Function1<String, RsClassMacro>>)RsClassMacro$.MODULE$.curried();
    }
    
    public String id() {
        return this.id;
    }
    
    public String cls() {
        return this.cls;
    }
    
    public RsClassMacro copy(final String id, final String cls) {
        return new RsClassMacro(id, cls);
    }
    
    public String copy$default$1() {
        return this.id();
    }
    
    public String copy$default$2() {
        return this.cls();
    }
    
    public String productPrefix() {
        return "RsClassMacro";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.cls();
            case 0 -> this.id();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsClassMacro;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsClassMacro) {
                final RsClassMacro rsClassMacro = (RsClassMacro)x$1;
                final String id = this.id();
                final String id2 = rsClassMacro.id();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (id == null) {
                            if (id2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!id.equals(id2)) {
                            break Label_0108;
                        }
                        final String cls = this.cls();
                        final String cls2 = rsClassMacro.cls();
                        if (cls == null) {
                            if (cls2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!cls.equals(cls2)) {
                            break Label_0108;
                        }
                        if (rsClassMacro.canEqual(this)) {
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
    
    public RsClassMacro(final String id, final String cls) {
        this.id = id;
        this.cls = cls;
        Product$class.$init$((Product)this);
    }
}
