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
import scala.Tuple2;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005eb\u0001B\u0001\u0003\u0001.\u0011ABU:DQ\u0006\u0014\u0018i]:jO:T!a\u0001\u0003\u0002\u000fI,7-\u001b9fg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u0011-A\u0011QBD\u0007\u0002\u0005%\u0011qB\u0001\u0002\u0010%\u0016\u001c\u0017\u000e]3Ti\u0006$X-\\3oiB\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t9\u0001K]8ek\u000e$\bCA\t\u0018\u0013\tA\"C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001b\u0001\tU\r\u0011\"\u0001\u001c\u0003\u0011\u0019\u0007.\u0019:\u0016\u0003q\u0001\"!E\u000f\n\u0005y\u0011\"\u0001B\"iCJD\u0001\u0002\t\u0001\u0003\u0012\u0003\u0006I\u0001H\u0001\u0006G\"\f'\u000f\t\u0005\tE\u0001\u0011)\u001a!C\u0001G\u0005!1\u000f]3d+\u0005!\u0003CA\u0007&\u0013\t1#A\u0001\u0005Ti\u0006\u001c7NU3g\u0011!A\u0003A!E!\u0002\u0013!\u0013!B:qK\u000e\u0004\u0003\"\u0002\u0016\u0001\t\u0003Y\u0013A\u0002\u001fj]&$h\bF\u0002-[9\u0002\"!\u0004\u0001\t\u000biI\u0003\u0019\u0001\u000f\t\u000b\tJ\u0003\u0019\u0001\u0013\t\u000fA\u0002\u0011\u0011!C\u0001c\u0005!1m\u001c9z)\ra#g\r\u0005\b5=\u0002\n\u00111\u0001\u001d\u0011\u001d\u0011s\u0006%AA\u0002\u0011Bq!\u000e\u0001\u0012\u0002\u0013\u0005a'\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003]R#\u0001\b\u001d,\u0003e\u0002\"AO \u000e\u0003mR!\u0001P\u001f\u0002\u0013Ut7\r[3dW\u0016$'B\u0001 \u0013\u0003)\tgN\\8uCRLwN\\\u0005\u0003\u0001n\u0012\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001d\u0011\u0005!%A\u0005\u0002\r\u000babY8qs\u0012\"WMZ1vYR$#'F\u0001EU\t!\u0003\bC\u0004G\u0001\u0005\u0005I\u0011I$\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005A\u0005CA%O\u001b\u0005Q%BA&M\u0003\u0011a\u0017M\\4\u000b\u00035\u000bAA[1wC&\u0011qJ\u0013\u0002\u0007'R\u0014\u0018N\\4\t\u000fE\u0003\u0011\u0011!C\u0001%\u0006a\u0001O]8ek\u000e$\u0018I]5usV\t1\u000b\u0005\u0002\u0012)&\u0011QK\u0005\u0002\u0004\u0013:$\bbB,\u0001\u0003\u0003%\t\u0001W\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\tIF\f\u0005\u0002\u00125&\u00111L\u0005\u0002\u0004\u0003:L\bbB/W\u0003\u0003\u0005\raU\u0001\u0004q\u0012\n\u0004bB0\u0001\u0003\u0003%\t\u0005Y\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\t\u0011\rE\u0002cKfk\u0011a\u0019\u0006\u0003IJ\t!bY8mY\u0016\u001cG/[8o\u0013\t17M\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001dA\u0007!!A\u0005\u0002%\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003U6\u0004\"!E6\n\u00051\u0014\"a\u0002\"p_2,\u0017M\u001c\u0005\b;\u001e\f\t\u00111\u0001Z\u0011\u001dy\u0007!!A\u0005BA\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002'\"9!\u000fAA\u0001\n\u0003\u001a\u0018\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003!Cq!\u001e\u0001\u0002\u0002\u0013\u0005c/\u0001\u0004fcV\fGn\u001d\u000b\u0003U^Dq!\u0018;\u0002\u0002\u0003\u0007\u0011lB\u0004z\u0005\u0005\u0005\t\u0012\u0001>\u0002\u0019I\u001b8\t[1s\u0003N\u001c\u0018n\u001a8\u0011\u00055YhaB\u0001\u0003\u0003\u0003E\t\u0001`\n\u0004wv4\u0002C\u0002@\u0002\u0004q!C&D\u0001\u0000\u0015\r\t\tAE\u0001\beVtG/[7f\u0013\r\t)a \u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\u0014\u0004B\u0002\u0016|\t\u0003\tI\u0001F\u0001{\u0011\u001d\u001180!A\u0005FMD\u0011\"a\u0004|\u0003\u0003%\t)!\u0005\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u000b1\n\u0019\"!\u0006\t\ri\ti\u00011\u0001\u001d\u0011\u0019\u0011\u0013Q\u0002a\u0001I!I\u0011\u0011D>\u0002\u0002\u0013\u0005\u00151D\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\ti\"!\u000b\u0011\u000bE\ty\"a\t\n\u0007\u0005\u0005\"C\u0001\u0004PaRLwN\u001c\t\u0006#\u0005\u0015B\u0004J\u0005\u0004\u0003O\u0011\"A\u0002+va2,'\u0007C\u0005\u0002,\u0005]\u0011\u0011!a\u0001Y\u0005\u0019\u0001\u0010\n\u0019\t\u0013\u0005=20!A\u0005\n\u0005E\u0012a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a\r\u0011\u0007%\u000b)$C\u0002\u00028)\u0013aa\u00142kK\u000e$\b")
public class RsCharAssign extends RecipeStatement implements Product, Serializable
{
    private final char char;
    private final StackRef spec;
    
    public static Option<Tuple2<Object, StackRef>> unapply(final RsCharAssign x$0) {
        return RsCharAssign$.MODULE$.unapply(x$0);
    }
    
    public static RsCharAssign apply(final char char1, final StackRef spec) {
        return RsCharAssign$.MODULE$.apply(char1, spec);
    }
    
    public static Function1<Tuple2<Object, StackRef>, RsCharAssign> tupled() {
        return (Function1<Tuple2<Object, StackRef>, RsCharAssign>)RsCharAssign$.MODULE$.tupled();
    }
    
    public static Function1<Object, Function1<StackRef, RsCharAssign>> curried() {
        return (Function1<Object, Function1<StackRef, RsCharAssign>>)RsCharAssign$.MODULE$.curried();
    }
    
    public char char() {
        return this.char;
    }
    
    public StackRef spec() {
        return this.spec;
    }
    
    public RsCharAssign copy(final char char, final StackRef spec) {
        return new RsCharAssign(char, spec);
    }
    
    public char copy$default$1() {
        return this.char();
    }
    
    public StackRef copy$default$2() {
        return this.spec();
    }
    
    public String productPrefix() {
        return "RsCharAssign";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.spec();
            case 0 -> BoxesRunTime.boxToCharacter(this.char());
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsCharAssign;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, (int)this.char()), Statics.anyHash((Object)this.spec())), 2);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsCharAssign) {
                final RsCharAssign rsCharAssign = (RsCharAssign)x$1;
                boolean b = false;
                Label_0089: {
                    Label_0088: {
                        if (this.char() == rsCharAssign.char()) {
                            final StackRef spec = this.spec();
                            final StackRef spec2 = rsCharAssign.spec();
                            if (spec == null) {
                                if (spec2 != null) {
                                    break Label_0088;
                                }
                            }
                            else if (!spec.equals(spec2)) {
                                break Label_0088;
                            }
                            if (rsCharAssign.canEqual(this)) {
                                b = true;
                                break Label_0089;
                            }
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
    
    public RsCharAssign(final char char, final StackRef spec) {
        this.char = char;
        this.spec = spec;
        Product$class.$init$((Product)this);
    }
}
