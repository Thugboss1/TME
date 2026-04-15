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
import scala.Tuple4;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005mc\u0001B\u0001\u0003\u0001.\u00111b\u0015;bG.<U\r\u001e;fe*\u00111\u0001B\u0001\be\u0016\u001c\u0017\u000e]3t\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M!\u0001\u0001\u0004\t\u0017!\tia\"D\u0001\u0003\u0013\ty!A\u0001\u0005Ti\u0006\u001c7NU3g!\t\tB#D\u0001\u0013\u0015\u0005\u0019\u0012!B:dC2\f\u0017BA\u000b\u0013\u0005\u001d\u0001&o\u001c3vGR\u0004\"!E\f\n\u0005a\u0011\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u000e\u0001\u0005+\u0007I\u0011A\u000e\u0002\u0007\rd7/F\u0001\u001d!\ti\u0002E\u0004\u0002\u0012=%\u0011qDE\u0001\u0007!J,G-\u001a4\n\u0005\u0005\u0012#AB*ue&twM\u0003\u0002 %!AA\u0005\u0001B\tB\u0003%A$\u0001\u0003dYN\u0004\u0003\u0002\u0003\u0014\u0001\u0005+\u0007I\u0011A\u000e\u0002\r5,G\u000f[8e\u0011!A\u0003A!E!\u0002\u0013a\u0012aB7fi\"|G\r\t\u0005\tU\u0001\u0011)\u001a!C\u00017\u0005!a.Y7f\u0011!a\u0003A!E!\u0002\u0013a\u0012!\u00028b[\u0016\u0004\u0003\u0002\u0003\u0018\u0001\u0005+\u0007I\u0011A\u0018\u0002\t5,G/Y\u000b\u0002aA\u0011\u0011#M\u0005\u0003eI\u00111!\u00138u\u0011!!\u0004A!E!\u0002\u0013\u0001\u0014!B7fi\u0006\u0004\u0003\"\u0002\u001c\u0001\t\u00039\u0014A\u0002\u001fj]&$h\bF\u00039siZD\b\u0005\u0002\u000e\u0001!)!$\u000ea\u00019!)a%\u000ea\u00019!)!&\u000ea\u00019!)a&\u000ea\u0001a!9a\bAA\u0001\n\u0003y\u0014\u0001B2paf$R\u0001\u000f!B\u0005\u000eCqAG\u001f\u0011\u0002\u0003\u0007A\u0004C\u0004'{A\u0005\t\u0019\u0001\u000f\t\u000f)j\u0004\u0013!a\u00019!9a&\u0010I\u0001\u0002\u0004\u0001\u0004bB#\u0001#\u0003%\tAR\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u00059%F\u0001\u000fIW\u0005I\u0005C\u0001&P\u001b\u0005Y%B\u0001'N\u0003%)hn\u00195fG.,GM\u0003\u0002O%\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005A[%!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9!\u000bAI\u0001\n\u00031\u0015AD2paf$C-\u001a4bk2$HE\r\u0005\b)\u0002\t\n\u0011\"\u0001G\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIMBqA\u0016\u0001\u0012\u0002\u0013\u0005q+\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001b\u0016\u0003aS#\u0001\r%\t\u000fi\u0003\u0011\u0011!C!7\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012\u0001\u0018\t\u0003;\nl\u0011A\u0018\u0006\u0003?\u0002\fA\u0001\\1oO*\t\u0011-\u0001\u0003kCZ\f\u0017BA\u0011_\u0011\u001d!\u0007!!A\u0005\u0002=\nA\u0002\u001d:pIV\u001cG/\u0011:jifDqA\u001a\u0001\u0002\u0002\u0013\u0005q-\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u0005!\\\u0007CA\tj\u0013\tQ'CA\u0002B]fDq\u0001\\3\u0002\u0002\u0003\u0007\u0001'A\u0002yIEBqA\u001c\u0001\u0002\u0002\u0013\u0005s.A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u0005\u0001\bcA9uQ6\t!O\u0003\u0002t%\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005U\u0014(\u0001C%uKJ\fGo\u001c:\t\u000f]\u0004\u0011\u0011!C\u0001q\u0006A1-\u00198FcV\fG\u000e\u0006\u0002zyB\u0011\u0011C_\u0005\u0003wJ\u0011qAQ8pY\u0016\fg\u000eC\u0004mm\u0006\u0005\t\u0019\u00015\t\u000fy\u0004\u0011\u0011!C!\u007f\u0006A\u0001.Y:i\u0007>$W\rF\u00011\u0011%\t\u0019\u0001AA\u0001\n\u0003\n)!\u0001\u0005u_N#(/\u001b8h)\u0005a\u0006\"CA\u0005\u0001\u0005\u0005I\u0011IA\u0006\u0003\u0019)\u0017/^1mgR\u0019\u00110!\u0004\t\u00111\f9!!AA\u0002!<\u0011\"!\u0005\u0003\u0003\u0003E\t!a\u0005\u0002\u0017M#\u0018mY6HKR$XM\u001d\t\u0004\u001b\u0005Ua\u0001C\u0001\u0003\u0003\u0003E\t!a\u0006\u0014\u000b\u0005U\u0011\u0011\u0004\f\u0011\u0013\u0005m\u0011\u0011\u0005\u000f\u001d9ABTBAA\u000f\u0015\r\tyBE\u0001\beVtG/[7f\u0013\u0011\t\u0019#!\b\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>tG\u0007C\u00047\u0003+!\t!a\n\u0015\u0005\u0005M\u0001BCA\u0002\u0003+\t\t\u0011\"\u0012\u0002\u0006!Q\u0011QFA\u000b\u0003\u0003%\t)a\f\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0013a\n\t$a\r\u00026\u0005]\u0002B\u0002\u000e\u0002,\u0001\u0007A\u0004\u0003\u0004'\u0003W\u0001\r\u0001\b\u0005\u0007U\u0005-\u0002\u0019\u0001\u000f\t\r9\nY\u00031\u00011\u0011)\tY$!\u0006\u0002\u0002\u0013\u0005\u0015QH\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\ty$a\u0013\u0011\u000bE\t\t%!\u0012\n\u0007\u0005\r#C\u0001\u0004PaRLwN\u001c\t\b#\u0005\u001dC\u0004\b\u000f1\u0013\r\tIE\u0005\u0002\u0007)V\u0004H.\u001a\u001b\t\u0013\u00055\u0013\u0011HA\u0001\u0002\u0004A\u0014a\u0001=%a!Q\u0011\u0011KA\u000b\u0003\u0003%I!a\u0015\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003+\u00022!XA,\u0013\r\tIF\u0018\u0002\u0007\u001f\nTWm\u0019;")
public class StackGetter extends StackRef implements Product, Serializable
{
    private final String cls;
    private final String method;
    private final String name;
    private final int meta;
    
    public static Option<Tuple4<String, String, String, Object>> unapply(final StackGetter x$0) {
        return StackGetter$.MODULE$.unapply(x$0);
    }
    
    public static StackGetter apply(final String cls, final String method, final String name, final int meta) {
        return StackGetter$.MODULE$.apply(cls, method, name, meta);
    }
    
    public static Function1<Tuple4<String, String, String, Object>, StackGetter> tupled() {
        return (Function1<Tuple4<String, String, String, Object>, StackGetter>)StackGetter$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<String, Function1<String, Function1<Object, StackGetter>>>> curried() {
        return (Function1<String, Function1<String, Function1<String, Function1<Object, StackGetter>>>>)StackGetter$.MODULE$.curried();
    }
    
    public String cls() {
        return this.cls;
    }
    
    public String method() {
        return this.method;
    }
    
    public String name() {
        return this.name;
    }
    
    public int meta() {
        return this.meta;
    }
    
    public StackGetter copy(final String cls, final String method, final String name, final int meta) {
        return new StackGetter(cls, method, name, meta);
    }
    
    public String copy$default$1() {
        return this.cls();
    }
    
    public String copy$default$2() {
        return this.method();
    }
    
    public String copy$default$3() {
        return this.name();
    }
    
    public int copy$default$4() {
        return this.meta();
    }
    
    public String productPrefix() {
        return "StackGetter";
    }
    
    public int productArity() {
        return 4;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 3 -> BoxesRunTime.boxToInteger(this.meta());
            case 2 -> this.name();
            case 1 -> this.method();
            case 0 -> this.cls();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof StackGetter;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.cls())), Statics.anyHash((Object)this.method())), Statics.anyHash((Object)this.name())), this.meta()), 4);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof StackGetter) {
                final StackGetter stackGetter = (StackGetter)x$1;
                final String cls = this.cls();
                final String cls2 = stackGetter.cls();
                boolean b = false;
                Label_0153: {
                    Label_0152: {
                        if (cls == null) {
                            if (cls2 != null) {
                                break Label_0152;
                            }
                        }
                        else if (!cls.equals(cls2)) {
                            break Label_0152;
                        }
                        final String method = this.method();
                        final String method2 = stackGetter.method();
                        if (method == null) {
                            if (method2 != null) {
                                break Label_0152;
                            }
                        }
                        else if (!method.equals(method2)) {
                            break Label_0152;
                        }
                        final String name = this.name();
                        final String name2 = stackGetter.name();
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0152;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0152;
                        }
                        if (this.meta() == stackGetter.meta() && stackGetter.canEqual(this)) {
                            b = true;
                            break Label_0153;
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
    
    public StackGetter(final String cls, final String method, final String name, final int meta) {
        this.cls = cls;
        this.method = method;
        this.name = name;
        this.meta = meta;
        Product$class.$init$((Product)this);
    }
}
