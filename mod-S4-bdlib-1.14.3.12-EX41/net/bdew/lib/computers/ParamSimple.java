// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Some;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005Me\u0001B\u0001\u0003\u0001.\u00111\u0002U1sC6\u001c\u0016.\u001c9mK*\u00111\u0001B\u0001\nG>l\u0007/\u001e;feNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001Qc\u0001\u0007\u001a\u0003N)\u0001!D\n#KA\u0011a\"E\u0007\u0002\u001f)\t\u0001#A\u0003tG\u0006d\u0017-\u0003\u0002\u0013\u001f\t1\u0011I\\=SK\u001a\u00042\u0001F\u000b\u0018\u001b\u0005\u0011\u0011B\u0001\f\u0003\u0005%\u0019\u0015\r\u001c7QCJ\fW\u000e\u0005\u0002\u001931\u0001A!\u0002\u000e\u0001\u0005\u0004Y\"!\u0001*\u0012\u0005qy\u0002C\u0001\b\u001e\u0013\tqrBA\u0004O_RD\u0017N\\4\u0011\u00059\u0001\u0013BA\u0011\u0010\u0005\r\te.\u001f\t\u0003\u001d\rJ!\u0001J\b\u0003\u000fA\u0013x\u000eZ;diB\u0011aBJ\u0005\u0003O=\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001\"\u000b\u0001\u0003\u0016\u0004%\tAK\u0001\u0005]\u0006lW-F\u0001,!\tasF\u0004\u0002\u000f[%\u0011afD\u0001\u0007!J,G-\u001a4\n\u0005A\n$AB*ue&twM\u0003\u0002/\u001f!A1\u0007\u0001B\tB\u0003%1&A\u0003oC6,\u0007\u0005\u0003\u00056\u0001\tU\r\u0011\"\u00017\u00031\u0011XO\u001c;j[\u0016\u001cE.Y:t+\u00059\u0004c\u0001\u00179/%\u0011\u0011(\r\u0002\u0006\u00072\f7o\u001d\u0005\tw\u0001\u0011\t\u0012)A\u0005o\u0005i!/\u001e8uS6,7\t\\1tg\u0002BQ!\u0010\u0001\u0005\u0002y\na\u0001P5oSRtDcA D\tB!A\u0003A\fA!\tA\u0012\tB\u0003C\u0001\t\u00071DA\u0001U\u0011\u0015IC\b1\u0001,\u0011\u0015)D\b1\u00018\u0011\u00151\u0005\u0001\"\u0011H\u0003\u001d)h.\u00199qYf$\"\u0001S&\u0011\u00079Iu#\u0003\u0002K\u001f\t1q\n\u001d;j_:DQ\u0001T#A\u00025\u000b\u0011A\u001e\t\u0004\u001d%{\u0002bB(\u0001\u0003\u0003%\t\u0001U\u0001\u0005G>\u0004\u00180F\u0002R)Z#2AU,Y!\u0011!\u0002aU+\u0011\u0005a!F!\u0002\u000eO\u0005\u0004Y\u0002C\u0001\rW\t\u0015\u0011eJ1\u0001\u001c\u0011\u001dIc\n%AA\u0002-Bq!\u000e(\u0011\u0002\u0003\u0007\u0011\fE\u0002-qMCqa\u0017\u0001\u0012\u0002\u0013\u0005A,\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0007uC\u0017.F\u0001_U\tYslK\u0001a!\t\tg-D\u0001c\u0015\t\u0019G-A\u0005v]\u000eDWmY6fI*\u0011QmD\u0001\u000bC:tw\u000e^1uS>t\u0017BA4c\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0003\u00065i\u0013\ra\u0007\u0003\u0006\u0005j\u0013\ra\u0007\u0005\bW\u0002\t\n\u0011\"\u0001m\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uII*2!\\8q+\u0005q'FA\u001c`\t\u0015Q\"N1\u0001\u001c\t\u0015\u0011%N1\u0001\u001c\u0011\u001d\u0011\b!!A\u0005BM\fQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#\u0001;\u0011\u0005UTX\"\u0001<\u000b\u0005]D\u0018\u0001\u00027b]\u001eT\u0011!_\u0001\u0005U\u00064\u0018-\u0003\u00021m\"9A\u0010AA\u0001\n\u0003i\u0018\u0001\u00049s_\u0012,8\r^!sSRLX#\u0001@\u0011\u00059y\u0018bAA\u0001\u001f\t\u0019\u0011J\u001c;\t\u0013\u0005\u0015\u0001!!A\u0005\u0002\u0005\u001d\u0011A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0004?\u0005%\u0001\"CA\u0006\u0003\u0007\t\t\u00111\u0001\u007f\u0003\rAH%\r\u0005\n\u0003\u001f\u0001\u0011\u0011!C!\u0003#\tq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0003\u0003'\u0001R!!\u0006\u0002\u001c}i!!a\u0006\u000b\u0007\u0005eq\"\u0001\u0006d_2dWm\u0019;j_:LA!!\b\u0002\u0018\tA\u0011\n^3sCR|'\u000fC\u0005\u0002\"\u0001\t\t\u0011\"\u0001\u0002$\u0005A1-\u00198FcV\fG\u000e\u0006\u0003\u0002&\u0005-\u0002c\u0001\b\u0002(%\u0019\u0011\u0011F\b\u0003\u000f\t{w\u000e\\3b]\"I\u00111BA\u0010\u0003\u0003\u0005\ra\b\u0005\n\u0003_\u0001\u0011\u0011!C!\u0003c\t\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002}\"I\u0011Q\u0007\u0001\u0002\u0002\u0013\u0005\u0013qG\u0001\ti>\u001cFO]5oOR\tA\u000fC\u0005\u0002<\u0001\t\t\u0011\"\u0011\u0002>\u00051Q-];bYN$B!!\n\u0002@!I\u00111BA\u001d\u0003\u0003\u0005\raH\u0004\n\u0003\u0007\u0012\u0011\u0011!E\u0001\u0003\u000b\n1\u0002U1sC6\u001c\u0016.\u001c9mKB\u0019A#a\u0012\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u0003\u0013\u001aB!a\u0012\u000eK!9Q(a\u0012\u0005\u0002\u00055CCAA#\u0011)\t)$a\u0012\u0002\u0002\u0013\u0015\u0013q\u0007\u0005\u000b\u0003'\n9%!A\u0005\u0002\u0006U\u0013!B1qa2LXCBA,\u0003;\n\t\u0007\u0006\u0004\u0002Z\u0005\r\u0014Q\r\t\u0007)\u0001\tY&a\u0018\u0011\u0007a\ti\u0006\u0002\u0004\u001b\u0003#\u0012\ra\u0007\t\u00041\u0005\u0005DA\u0002\"\u0002R\t\u00071\u0004\u0003\u0004*\u0003#\u0002\ra\u000b\u0005\bk\u0005E\u0003\u0019AA4!\u0011a\u0003(a\u0017\t\u0013\u0019\u000b9%!A\u0005\u0002\u0006-TCBA7\u0003w\n)\t\u0006\u0003\u0002p\u0005u\u0004\u0003\u0002\bJ\u0003c\u0002bADA:W\u0005]\u0014bAA;\u001f\t1A+\u001e9mKJ\u0002B\u0001\f\u001d\u0002zA\u0019\u0001$a\u001f\u0005\ri\tIG1\u0001\u001c\u0011)\ty(!\u001b\u0002\u0002\u0003\u0007\u0011\u0011Q\u0001\u0004q\u0012\u0002\u0004C\u0002\u000b\u0001\u0003s\n\u0019\tE\u0002\u0019\u0003\u000b#aAQA5\u0005\u0004Y\u0002BCAE\u0003\u000f\n\t\u0011\"\u0003\u0002\f\u0006Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\ti\tE\u0002v\u0003\u001fK1!!%w\u0005\u0019y%M[3di\u0002")
public class ParamSimple<R, T> implements CallParam<R>, Product, Serializable
{
    private final String name;
    private final Class<R> runtimeClass;
    
    public static <R, T> ParamSimple<R, T> apply(final String name, final Class<R> runtimeClass) {
        return ParamSimple$.MODULE$.apply(name, runtimeClass);
    }
    
    @Override
    public POption<R> $qmark() {
        return CallParam$class.$qmark(this);
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    public Class<R> runtimeClass() {
        return this.runtimeClass;
    }
    
    @Override
    public Option<R> unapply(final Option<Object> v) {
        if (v instanceof Some) {
            final Object vv = ((Some)v).x();
            if (this.runtimeClass().isInstance(vv)) {
                final Object module$ = new Some(vv);
                return (Option<R>)module$;
            }
        }
        final Object module$ = None$.MODULE$;
        return (Option<R>)module$;
    }
    
    public <R, T> ParamSimple<R, T> copy(final String name, final Class<R> runtimeClass) {
        return new ParamSimple<R, T>(name, runtimeClass);
    }
    
    public <R, T> String copy$default$1() {
        return this.name();
    }
    
    public <R, T> Class<R> copy$default$2() {
        return this.runtimeClass();
    }
    
    public String productPrefix() {
        return "ParamSimple";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.runtimeClass();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof ParamSimple;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof ParamSimple) {
                final ParamSimple paramSimple = (ParamSimple)x$1;
                final String name = this.name();
                final String name2 = paramSimple.name();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0108;
                        }
                        final Class<R> runtimeClass = this.runtimeClass();
                        final Class runtimeClass2 = paramSimple.runtimeClass();
                        if (runtimeClass == null) {
                            if (runtimeClass2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!runtimeClass.equals(runtimeClass2)) {
                            break Label_0108;
                        }
                        if (paramSimple.canEqual(this)) {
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
    
    public ParamSimple(final String name, final Class<R> runtimeClass) {
        this.name = name;
        this.runtimeClass = runtimeClass;
        CallParam$class.$init$(this);
        Product$class.$init$((Product)this);
    }
}
