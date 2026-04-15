// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005%c\u0001B\u0001\u0003\u0001.\u0011Ab\u0015;bG.\u0014VM\u001a7fGRT!a\u0001\u0003\u0002\u000fI,7-\u001b9fg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u0011-A\u0011QBD\u0007\u0002\u0005%\u0011qB\u0001\u0002\t'R\f7m\u001b*fMB\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t9\u0001K]8ek\u000e$\bCA\t\u0018\u0013\tA\"C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001b\u0001\tU\r\u0011\"\u0001\u001c\u0003\r\u0019Gn]\u000b\u00029A\u0011Q\u0004\t\b\u0003#yI!a\b\n\u0002\rA\u0013X\rZ3g\u0013\t\t#E\u0001\u0004TiJLgn\u001a\u0006\u0003?IA\u0001\u0002\n\u0001\u0003\u0012\u0003\u0006I\u0001H\u0001\u0005G2\u001c\b\u0005\u0003\u0005'\u0001\tU\r\u0011\"\u0001\u001c\u0003\u00151\u0017.\u001a7e\u0011!A\u0003A!E!\u0002\u0013a\u0012A\u00024jK2$\u0007\u0005\u0003\u0005+\u0001\tU\r\u0011\"\u0001,\u0003\u0011iW\r^1\u0016\u00031\u0002\"!E\u0017\n\u00059\u0012\"aA%oi\"A\u0001\u0007\u0001B\tB\u0003%A&A\u0003nKR\f\u0007\u0005C\u00033\u0001\u0011\u00051'\u0001\u0004=S:LGO\u0010\u000b\u0005iU2t\u0007\u0005\u0002\u000e\u0001!)!$\ra\u00019!)a%\ra\u00019!)!&\ra\u0001Y!9\u0011\bAA\u0001\n\u0003Q\u0014\u0001B2paf$B\u0001N\u001e={!9!\u0004\u000fI\u0001\u0002\u0004a\u0002b\u0002\u00149!\u0003\u0005\r\u0001\b\u0005\bUa\u0002\n\u00111\u0001-\u0011\u001dy\u0004!%A\u0005\u0002\u0001\u000babY8qs\u0012\"WMZ1vYR$\u0013'F\u0001BU\ta\"iK\u0001D!\t!\u0015*D\u0001F\u0015\t1u)A\u0005v]\u000eDWmY6fI*\u0011\u0001JE\u0001\u000bC:tw\u000e^1uS>t\u0017B\u0001&F\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b\u0019\u0002\t\n\u0011\"\u0001A\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIIBqA\u0014\u0001\u0012\u0002\u0013\u0005q*\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u001a\u0016\u0003AS#\u0001\f\"\t\u000fI\u0003\u0011\u0011!C!'\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012\u0001\u0016\t\u0003+jk\u0011A\u0016\u0006\u0003/b\u000bA\u0001\\1oO*\t\u0011,\u0001\u0003kCZ\f\u0017BA\u0011W\u0011\u001da\u0006!!A\u0005\u0002-\nA\u0002\u001d:pIV\u001cG/\u0011:jifDqA\u0018\u0001\u0002\u0002\u0013\u0005q,\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u0005\u0001\u001c\u0007CA\tb\u0013\t\u0011'CA\u0002B]fDq\u0001Z/\u0002\u0002\u0003\u0007A&A\u0002yIEBqA\u001a\u0001\u0002\u0002\u0013\u0005s-A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u0005A\u0007cA5mA6\t!N\u0003\u0002l%\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u00055T'\u0001C%uKJ\fGo\u001c:\t\u000f=\u0004\u0011\u0011!C\u0001a\u0006A1-\u00198FcV\fG\u000e\u0006\u0002riB\u0011\u0011C]\u0005\u0003gJ\u0011qAQ8pY\u0016\fg\u000eC\u0004e]\u0006\u0005\t\u0019\u00011\t\u000fY\u0004\u0011\u0011!C!o\u0006A\u0001.Y:i\u0007>$W\rF\u0001-\u0011\u001dI\b!!A\u0005Bi\f\u0001\u0002^8TiJLgn\u001a\u000b\u0002)\"9A\u0010AA\u0001\n\u0003j\u0018AB3rk\u0006d7\u000f\u0006\u0002r}\"9Am_A\u0001\u0002\u0004\u0001w!CA\u0001\u0005\u0005\u0005\t\u0012AA\u0002\u00031\u0019F/Y2l%\u00164G.Z2u!\ri\u0011Q\u0001\u0004\t\u0003\t\t\t\u0011#\u0001\u0002\bM)\u0011QAA\u0005-AA\u00111BA\t9qaC'\u0004\u0002\u0002\u000e)\u0019\u0011q\u0002\n\u0002\u000fI,h\u000e^5nK&!\u00111CA\u0007\u0005E\t%m\u001d;sC\u000e$h)\u001e8di&|gn\r\u0005\be\u0005\u0015A\u0011AA\f)\t\t\u0019\u0001\u0003\u0005z\u0003\u000b\t\t\u0011\"\u0012{\u0011)\ti\"!\u0002\u0002\u0002\u0013\u0005\u0015qD\u0001\u0006CB\u0004H.\u001f\u000b\bi\u0005\u0005\u00121EA\u0013\u0011\u0019Q\u00121\u0004a\u00019!1a%a\u0007A\u0002qAaAKA\u000e\u0001\u0004a\u0003BCA\u0015\u0003\u000b\t\t\u0011\"!\u0002,\u00059QO\\1qa2LH\u0003BA\u0017\u0003s\u0001R!EA\u0018\u0003gI1!!\r\u0013\u0005\u0019y\u0005\u000f^5p]B1\u0011#!\u000e\u001d91J1!a\u000e\u0013\u0005\u0019!V\u000f\u001d7fg!I\u00111HA\u0014\u0003\u0003\u0005\r\u0001N\u0001\u0004q\u0012\u0002\u0004BCA \u0003\u000b\t\t\u0011\"\u0003\u0002B\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t\u0019\u0005E\u0002V\u0003\u000bJ1!a\u0012W\u0005\u0019y%M[3di\u0002")
public class StackReflect extends StackRef implements Product, Serializable
{
    private final String cls;
    private final String field;
    private final int meta;
    
    public static Option<Tuple3<String, String, Object>> unapply(final StackReflect x$0) {
        return StackReflect$.MODULE$.unapply(x$0);
    }
    
    public static StackReflect apply(final String cls, final String field, final int meta) {
        return StackReflect$.MODULE$.apply(cls, field, meta);
    }
    
    public static Function1<Tuple3<String, String, Object>, StackReflect> tupled() {
        return (Function1<Tuple3<String, String, Object>, StackReflect>)StackReflect$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<String, Function1<Object, StackReflect>>> curried() {
        return (Function1<String, Function1<String, Function1<Object, StackReflect>>>)StackReflect$.MODULE$.curried();
    }
    
    public String cls() {
        return this.cls;
    }
    
    public String field() {
        return this.field;
    }
    
    public int meta() {
        return this.meta;
    }
    
    public StackReflect copy(final String cls, final String field, final int meta) {
        return new StackReflect(cls, field, meta);
    }
    
    public String copy$default$1() {
        return this.cls();
    }
    
    public String copy$default$2() {
        return this.field();
    }
    
    public int copy$default$3() {
        return this.meta();
    }
    
    public String productPrefix() {
        return "StackReflect";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToInteger(this.meta());
            case 1 -> this.field();
            case 0 -> this.cls();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof StackReflect;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.cls())), Statics.anyHash((Object)this.field())), this.meta()), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof StackReflect) {
                final StackReflect stackReflect = (StackReflect)x$1;
                final String cls = this.cls();
                final String cls2 = stackReflect.cls();
                boolean b = false;
                Label_0121: {
                    Label_0120: {
                        if (cls == null) {
                            if (cls2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!cls.equals(cls2)) {
                            break Label_0120;
                        }
                        final String field = this.field();
                        final String field2 = stackReflect.field();
                        if (field == null) {
                            if (field2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!field.equals(field2)) {
                            break Label_0120;
                        }
                        if (this.meta() == stackReflect.meta() && stackReflect.canEqual(this)) {
                            b = true;
                            break Label_0121;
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
    
    public StackReflect(final String cls, final String field, final int meta) {
        this.cls = cls;
        this.field = field;
        this.meta = meta;
        Product$class.$init$((Product)this);
    }
}
