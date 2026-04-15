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

@ScalaSignature(bytes = "\u0006\u0001\u0005]c\u0001B\u0001\u0003\u0001.\u0011ABU:SK\u001e|%/\u001a3jGRT!a\u0001\u0003\u0002\u000fI,7-\u001b9fg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u0011-A\u0011QBD\u0007\u0002\u0005%\u0011qB\u0001\u0002\u0010%\u0016\u001c\u0017\u000e]3Ti\u0006$X-\\3oiB\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t9\u0001K]8ek\u000e$\bCA\t\u0018\u0013\tA\"C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001b\u0001\tU\r\u0011\"\u0001\u001c\u0003\tIG-F\u0001\u001d!\ti\u0002E\u0004\u0002\u0012=%\u0011qDE\u0001\u0007!J,G-\u001a4\n\u0005\u0005\u0012#AB*ue&twM\u0003\u0002 %!AA\u0005\u0001B\tB\u0003%A$A\u0002jI\u0002B\u0001B\n\u0001\u0003\u0016\u0004%\taJ\u0001\u0005gB,7-F\u0001)!\ti\u0011&\u0003\u0002+\u0005\tA1\u000b^1dWJ+g\r\u0003\u0005-\u0001\tE\t\u0015!\u0003)\u0003\u0015\u0019\b/Z2!\u0011!q\u0003A!f\u0001\n\u0003y\u0013\u0001C<jY\u0012\u001c\u0017M\u001d3\u0016\u0003A\u0002\"!E\u0019\n\u0005I\u0012\"a\u0002\"p_2,\u0017M\u001c\u0005\ti\u0001\u0011\t\u0012)A\u0005a\u0005Iq/\u001b7eG\u0006\u0014H\r\t\u0005\u0006m\u0001!\taN\u0001\u0007y%t\u0017\u000e\u001e \u0015\taJ$h\u000f\t\u0003\u001b\u0001AQAG\u001bA\u0002qAQAJ\u001bA\u0002!BQAL\u001bA\u0002ABq!\u0010\u0001\u0002\u0002\u0013\u0005a(\u0001\u0003d_BLH\u0003\u0002\u001d@\u0001\u0006CqA\u0007\u001f\u0011\u0002\u0003\u0007A\u0004C\u0004'yA\u0005\t\u0019\u0001\u0015\t\u000f9b\u0004\u0013!a\u0001a!91\tAI\u0001\n\u0003!\u0015AD2paf$C-\u001a4bk2$H%M\u000b\u0002\u000b*\u0012ADR\u0016\u0002\u000fB\u0011\u0001*T\u0007\u0002\u0013*\u0011!jS\u0001\nk:\u001c\u0007.Z2lK\u0012T!\u0001\u0014\n\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002O\u0013\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000fA\u0003\u0011\u0013!C\u0001#\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012T#\u0001*+\u0005!2\u0005b\u0002+\u0001#\u0003%\t!V\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00134+\u00051&F\u0001\u0019G\u0011\u001dA\u0006!!A\u0005Be\u000bQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#\u0001.\u0011\u0005m\u0003W\"\u0001/\u000b\u0005us\u0016\u0001\u00027b]\u001eT\u0011aX\u0001\u0005U\u00064\u0018-\u0003\u0002\"9\"9!\rAA\u0001\n\u0003\u0019\u0017\u0001\u00049s_\u0012,8\r^!sSRLX#\u00013\u0011\u0005E)\u0017B\u00014\u0013\u0005\rIe\u000e\u001e\u0005\bQ\u0002\t\t\u0011\"\u0001j\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"A[7\u0011\u0005EY\u0017B\u00017\u0013\u0005\r\te.\u001f\u0005\b]\u001e\f\t\u00111\u0001e\u0003\rAH%\r\u0005\ba\u0002\t\t\u0011\"\u0011r\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#\u0001:\u0011\u0007M4(.D\u0001u\u0015\t)(#\u0001\u0006d_2dWm\u0019;j_:L!a\u001e;\u0003\u0011%#XM]1u_JDq!\u001f\u0001\u0002\u0002\u0013\u0005!0\u0001\u0005dC:,\u0015/^1m)\t\u00014\u0010C\u0004oq\u0006\u0005\t\u0019\u00016\t\u000fu\u0004\u0011\u0011!C!}\u0006A\u0001.Y:i\u0007>$W\rF\u0001e\u0011%\t\t\u0001AA\u0001\n\u0003\n\u0019!\u0001\u0005u_N#(/\u001b8h)\u0005Q\u0006\"CA\u0004\u0001\u0005\u0005I\u0011IA\u0005\u0003\u0019)\u0017/^1mgR\u0019\u0001'a\u0003\t\u00119\f)!!AA\u0002)<\u0011\"a\u0004\u0003\u0003\u0003E\t!!\u0005\u0002\u0019I\u001b(+Z4Pe\u0016$\u0017n\u0019;\u0011\u00075\t\u0019B\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA\u000b'\u0015\t\u0019\"a\u0006\u0017!!\tI\"a\b\u001dQABTBAA\u000e\u0015\r\tiBE\u0001\beVtG/[7f\u0013\u0011\t\t#a\u0007\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t7\u0007C\u00047\u0003'!\t!!\n\u0015\u0005\u0005E\u0001BCA\u0001\u0003'\t\t\u0011\"\u0012\u0002\u0004!Q\u00111FA\n\u0003\u0003%\t)!\f\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u000fa\ny#!\r\u00024!1!$!\u000bA\u0002qAaAJA\u0015\u0001\u0004A\u0003B\u0002\u0018\u0002*\u0001\u0007\u0001\u0007\u0003\u0006\u00028\u0005M\u0011\u0011!CA\u0003s\tq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002<\u0005\u001d\u0003#B\t\u0002>\u0005\u0005\u0013bAA %\t1q\n\u001d;j_:\u0004b!EA\"9!\u0002\u0014bAA#%\t1A+\u001e9mKNB\u0011\"!\u0013\u00026\u0005\u0005\t\u0019\u0001\u001d\u0002\u0007a$\u0003\u0007\u0003\u0006\u0002N\u0005M\u0011\u0011!C\u0005\u0003\u001f\n1B]3bIJ+7o\u001c7wKR\u0011\u0011\u0011\u000b\t\u00047\u0006M\u0013bAA+9\n1qJ\u00196fGR\u0004")
public class RsRegOredict extends RecipeStatement implements Product, Serializable
{
    private final String id;
    private final StackRef spec;
    private final boolean wildcard;
    
    public static Option<Tuple3<String, StackRef, Object>> unapply(final RsRegOredict x$0) {
        return RsRegOredict$.MODULE$.unapply(x$0);
    }
    
    public static RsRegOredict apply(final String id, final StackRef spec, final boolean wildcard) {
        return RsRegOredict$.MODULE$.apply(id, spec, wildcard);
    }
    
    public static Function1<Tuple3<String, StackRef, Object>, RsRegOredict> tupled() {
        return (Function1<Tuple3<String, StackRef, Object>, RsRegOredict>)RsRegOredict$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<StackRef, Function1<Object, RsRegOredict>>> curried() {
        return (Function1<String, Function1<StackRef, Function1<Object, RsRegOredict>>>)RsRegOredict$.MODULE$.curried();
    }
    
    public String id() {
        return this.id;
    }
    
    public StackRef spec() {
        return this.spec;
    }
    
    public boolean wildcard() {
        return this.wildcard;
    }
    
    public RsRegOredict copy(final String id, final StackRef spec, final boolean wildcard) {
        return new RsRegOredict(id, spec, wildcard);
    }
    
    public String copy$default$1() {
        return this.id();
    }
    
    public StackRef copy$default$2() {
        return this.spec();
    }
    
    public boolean copy$default$3() {
        return this.wildcard();
    }
    
    public String productPrefix() {
        return "RsRegOredict";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToBoolean(this.wildcard());
            case 1 -> this.spec();
            case 0 -> this.id();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsRegOredict;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.id())), Statics.anyHash((Object)this.spec())), this.wildcard() ? 1231 : 1237), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsRegOredict) {
                final RsRegOredict rsRegOredict = (RsRegOredict)x$1;
                final String id = this.id();
                final String id2 = rsRegOredict.id();
                boolean b = false;
                Label_0121: {
                    Label_0120: {
                        if (id == null) {
                            if (id2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!id.equals(id2)) {
                            break Label_0120;
                        }
                        final StackRef spec = this.spec();
                        final StackRef spec2 = rsRegOredict.spec();
                        if (spec == null) {
                            if (spec2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!spec.equals(spec2)) {
                            break Label_0120;
                        }
                        if (this.wildcard() == rsRegOredict.wildcard() && rsRegOredict.canEqual(this)) {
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
    
    public RsRegOredict(final String id, final StackRef spec, final boolean wildcard) {
        this.id = id;
        this.spec = spec;
        this.wildcard = wildcard;
        Product$class.$init$((Product)this);
    }
}
