// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Product$class;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;
import scala.Function2;
import scala.runtime.BoxedUnit;
import scala.collection.Seq;
import scala.Predef$;
import scala.package$;
import scala.collection.IndexedSeq;
import scala.Function1;
import scala.Tuple4;
import scala.Option;
import scala.collection.immutable.Vector;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\t\u0015c\u0001B\u0001\u0003\u00016\u0011Q\u0001T5tiRR!a\u0001\u0003\u0002\u0013A\u0014\u0018.\\5uSZ,'BA\u0003\u0007\u0003\u0019\u0011XM\u001c3fe*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001)\"A\u0004\u0011\u0014\t\u0001yQ\u0003\u0007\t\u0003!Mi\u0011!\u0005\u0006\u0002%\u0005)1oY1mC&\u0011A#\u0005\u0002\u0007\u0003:L(+\u001a4\u0011\u0005A1\u0012BA\f\u0012\u0005\u001d\u0001&o\u001c3vGR\u0004\"\u0001E\r\n\u0005i\t\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u000f\u0001\u0005+\u0007I\u0011A\u000f\u0002\u0005Y\fT#\u0001\u0010\u0011\u0005}\u0001C\u0002\u0001\u0003\u0007C\u0001!)\u0019\u0001\u0012\u0003\u0003Q\u000b\"a\t\u0014\u0011\u0005A!\u0013BA\u0013\u0012\u0005\u001dqu\u000e\u001e5j]\u001e\u0004\"\u0001E\u0014\n\u0005!\n\"aA!os\"A!\u0006\u0001B\tB\u0003%a$A\u0002wc\u0001B\u0001\u0002\f\u0001\u0003\u0016\u0004%\t!H\u0001\u0003mJB\u0001B\f\u0001\u0003\u0012\u0003\u0006IAH\u0001\u0004mJ\u0002\u0003\u0002\u0003\u0019\u0001\u0005+\u0007I\u0011A\u000f\u0002\u0005Y\u001c\u0004\u0002\u0003\u001a\u0001\u0005#\u0005\u000b\u0011\u0002\u0010\u0002\u0007Y\u001c\u0004\u0005\u0003\u00055\u0001\tU\r\u0011\"\u0001\u001e\u0003\t1H\u0007\u0003\u00057\u0001\tE\t\u0015!\u0003\u001f\u0003\r1H\u0007\t\u0005\u0006q\u0001!\t!O\u0001\u0007y%t\u0017\u000e\u001e \u0015\u000bibTHP \u0011\u0007m\u0002a$D\u0001\u0003\u0011\u0015ar\u00071\u0001\u001f\u0011\u0015as\u00071\u0001\u001f\u0011\u0015\u0001t\u00071\u0001\u001f\u0011\u0015!t\u00071\u0001\u001f\u0011!\t\u0005\u0001#b\u0001\n\u0003\u0011\u0015A\u0002<fGR|'/F\u0001D!\r!\u0015JH\u0007\u0002\u000b*\u0011aiR\u0001\nS6lW\u000f^1cY\u0016T!\u0001S\t\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002K\u000b\n1a+Z2u_JD\u0001\u0002\u0014\u0001\t\u0002\u0003\u0006KaQ\u0001\bm\u0016\u001cGo\u001c:!\u0011\u0015q\u0005\u0001\"\u0001P\u0003\u001d\u0019w.\u001c2j]\u0016,2\u0001\u0015/U)\t\tf\f\u0006\u0002S-B\u00191\bA*\u0011\u0005}!F!B+N\u0005\u0004\u0011#!\u0001*\t\u000b]k\u0005\u0019\u0001-\u0002\u0003\u0019\u0004R\u0001E-\u001f7NK!AW\t\u0003\u0013\u0019+hn\u0019;j_:\u0014\u0004CA\u0010]\t\u0015iVJ1\u0001#\u0005\u0005\t\u0005\"B0N\u0001\u0004\u0001\u0017\u0001\u0002;iCR\u00042a\u000f\u0001\\\u0011\u0015\u0011\u0007\u0001\"\u0001d\u0003\ri\u0017\r]\u000b\u0003I\u001e$\"!Z5\u0011\u0007m\u0002a\r\u0005\u0002 O\u0012)\u0001.\u0019b\u0001E\t\t\u0001\fC\u0003XC\u0002\u0007!\u000e\u0005\u0003\u0011Wz1\u0017B\u00017\u0012\u0005%1UO\\2uS>t\u0017\u0007C\u0003o\u0001\u0011\u0005q.A\u0004g_J,\u0017m\u00195\u0015\u0005A\u001c\bC\u0001\tr\u0013\t\u0011\u0018C\u0001\u0003V]&$\b\"B,n\u0001\u0004!\b\u0003\u0002\tl=ADQA\u001e\u0001\u0005\u0002]\fA\"\\1q\u0013:$x.\u0011:sCf,\"\u0001_@\u0015\rAL\u0018\u0011AA\u0003\u0011\u0015QX\u000f1\u0001|\u0003\u0011Ig\u000e^8\u0011\u0007Aah0\u0003\u0002~#\t)\u0011I\u001d:bsB\u0011qd \u0003\u0006QV\u0014\rA\t\u0005\u0007/V\u0004\r!a\u0001\u0011\tAYgD \u0005\n\u0003\u000f)\b\u0013!a\u0001\u0003\u0013\taa\u001c4gg\u0016$\bc\u0001\t\u0002\f%\u0019\u0011QB\t\u0003\u0007%sG\u000fC\u0005\u0002\u0012\u0001\t\t\u0011\"\u0001\u0002\u0014\u0005!1m\u001c9z+\u0011\t)\"a\u0007\u0015\u0015\u0005]\u0011QDA\u0010\u0003C\t\u0019\u0003\u0005\u0003<\u0001\u0005e\u0001cA\u0010\u0002\u001c\u00111\u0011%a\u0004C\u0002\tB\u0011\u0002HA\b!\u0003\u0005\r!!\u0007\t\u00131\ny\u0001%AA\u0002\u0005e\u0001\"\u0003\u0019\u0002\u0010A\u0005\t\u0019AA\r\u0011%!\u0014q\u0002I\u0001\u0002\u0004\tI\u0002C\u0005\u0002(\u0001\t\n\u0011\"\u0001\u0002*\u00051R.\u00199J]R|\u0017I\u001d:bs\u0012\"WMZ1vYR$3'\u0006\u0003\u0002,\u0005\u0005SCAA\u0017U\u0011\tI!a\f,\u0005\u0005E\u0002\u0003BA\u001a\u0003{i!!!\u000e\u000b\t\u0005]\u0012\u0011H\u0001\nk:\u001c\u0007.Z2lK\u0012T1!a\u000f\u0012\u0003)\tgN\\8uCRLwN\\\u0005\u0005\u0003\u007f\t)DA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016$a\u0001[A\u0013\u0005\u0004\u0011\u0003\"CA#\u0001E\u0005I\u0011AA$\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*B!!\u0013\u0002NU\u0011\u00111\n\u0016\u0004=\u0005=BAB\u0011\u0002D\t\u0007!\u0005C\u0005\u0002R\u0001\t\n\u0011\"\u0001\u0002T\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012T\u0003BA%\u0003+\"a!IA(\u0005\u0004\u0011\u0003\"CA-\u0001E\u0005I\u0011AA.\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIM*B!!\u0013\u0002^\u00111\u0011%a\u0016C\u0002\tB\u0011\"!\u0019\u0001#\u0003%\t!a\u0019\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%iU!\u0011\u0011JA3\t\u0019\t\u0013q\fb\u0001E!I\u0011\u0011\u000e\u0001\u0002\u0002\u0013\u0005\u00131N\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0005\u00055\u0004\u0003BA8\u0003sj!!!\u001d\u000b\t\u0005M\u0014QO\u0001\u0005Y\u0006twM\u0003\u0002\u0002x\u0005!!.\u0019<b\u0013\u0011\tY(!\u001d\u0003\rM#(/\u001b8h\u0011%\ty\bAA\u0001\n\u0003\t\t)\u0001\u0007qe>$Wo\u0019;Be&$\u00180\u0006\u0002\u0002\n!I\u0011Q\u0011\u0001\u0002\u0002\u0013\u0005\u0011qQ\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\r1\u0013\u0011\u0012\u0005\u000b\u0003\u0017\u000b\u0019)!AA\u0002\u0005%\u0011a\u0001=%c!I\u0011q\u0012\u0001\u0002\u0002\u0013\u0005\u0013\u0011S\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\u0011\u00111\u0013\t\u0006\u0003+\u000b9JJ\u0007\u0002\u000f&\u0019\u0011\u0011T$\u0003\u0011%#XM]1u_JD\u0011\"!(\u0001\u0003\u0003%\t!a(\u0002\u0011\r\fg.R9vC2$B!!)\u0002(B\u0019\u0001#a)\n\u0007\u0005\u0015\u0016CA\u0004C_>dW-\u00198\t\u0013\u0005-\u00151TA\u0001\u0002\u00041\u0003\"CAV\u0001\u0005\u0005I\u0011IAW\u0003!A\u0017m\u001d5D_\u0012,GCAA\u0005\u0011%\t\t\fAA\u0001\n\u0003\n\u0019,\u0001\u0005u_N#(/\u001b8h)\t\ti\u0007C\u0005\u00028\u0002\t\t\u0011\"\u0011\u0002:\u00061Q-];bYN$B!!)\u0002<\"I\u00111RA[\u0003\u0003\u0005\rAJ\u0004\b\u0003\u007f\u0013\u0001\u0012AAa\u0003\u0015a\u0015n\u001d;5!\rY\u00141\u0019\u0004\u0007\u0003\tA\t!!2\u0014\t\u0005\rw\u0002\u0007\u0005\bq\u0005\rG\u0011AAe)\t\t\t\r\u0003\u0005\u0002N\u0006\rG\u0011AAh\u0003\u0015\t\u0007\u000f\u001d7z+\u0011\t\t.a6\u0015\t\u0005M\u0017\u0011\u001c\t\u0005w\u0001\t)\u000eE\u0002 \u0003/$a!IAf\u0005\u0004\u0011\u0003\u0002CAn\u0003\u0017\u0004\r!!8\u0002\u0003a\u0004b!a8\u0002p\u0006Ug\u0002BAq\u0003WtA!a9\u0002j6\u0011\u0011Q\u001d\u0006\u0004\u0003Od\u0011A\u0002\u001fs_>$h(C\u0001\u0013\u0013\r\ti/E\u0001\ba\u0006\u001c7.Y4f\u0013\u0011\t\t0a=\u0003\u0015%sG-\u001a=fIN+\u0017OC\u0002\u0002nFA\u0001\"a>\u0002D\u0012\u0005\u0011\u0011`\u0001\u0005MJ|W.\u0006\u0003\u0002|\n\u0005A\u0003BA\u007f\u0005\u0007\u0001Ba\u000f\u0001\u0002\u0000B\u0019qD!\u0001\u0005\r\u0005\n)P1\u0001#\u0011\u001d9\u0016Q\u001fa\u0001\u0005\u000b\u0001b\u0001E6\u0002\n\u0005}\bBCAg\u0003\u0007\f\t\u0011\"!\u0003\nU!!1\u0002B\t))\u0011iAa\u0005\u0003\u0016\t]!\u0011\u0004\t\u0005w\u0001\u0011y\u0001E\u0002 \u0005#!a!\tB\u0004\u0005\u0004\u0011\u0003b\u0002\u000f\u0003\b\u0001\u0007!q\u0002\u0005\bY\t\u001d\u0001\u0019\u0001B\b\u0011\u001d\u0001$q\u0001a\u0001\u0005\u001fAq\u0001\u000eB\u0004\u0001\u0004\u0011y\u0001\u0003\u0006\u0003\u001e\u0005\r\u0017\u0011!CA\u0005?\tq!\u001e8baBd\u00170\u0006\u0003\u0003\"\tEB\u0003\u0002B\u0012\u0005g\u0001R\u0001\u0005B\u0013\u0005SI1Aa\n\u0012\u0005\u0019y\u0005\u000f^5p]BY\u0001Ca\u000b\u00030\t=\"q\u0006B\u0018\u0013\r\u0011i#\u0005\u0002\u0007)V\u0004H.\u001a\u001b\u0011\u0007}\u0011\t\u0004\u0002\u0004\"\u00057\u0011\rA\t\u0005\u000b\u0005k\u0011Y\"!AA\u0002\t]\u0012a\u0001=%aA!1\b\u0001B\u0018\u0011)\u0011Y$a1\u0002\u0002\u0013%!QH\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0003@A!\u0011q\u000eB!\u0013\u0011\u0011\u0019%!\u001d\u0003\r=\u0013'.Z2u\u0001")
public class List4<T> implements Product, Serializable
{
    private final T v1;
    private final T v2;
    private final T v3;
    private final T v4;
    private Vector<T> vector;
    private volatile boolean bitmap$0;
    
    public static <T> Option<Tuple4<T, T, T, T>> unapply(final List4<T> x$0) {
        return List4$.MODULE$.unapply(x$0);
    }
    
    public static <T> List4<T> apply(final T v1, final T v2, final T v3, final T v4) {
        return List4$.MODULE$.apply(v1, v2, v3, v4);
    }
    
    public static <T> List4<T> from(final Function1<Object, T> f) {
        return List4$.MODULE$.from(f);
    }
    
    public static <T> List4<T> apply(final IndexedSeq<T> x) {
        return List4$.MODULE$.apply(x);
    }
    
    private Vector vector$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.vector = (Vector<T>)package$.MODULE$.Vector().apply((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.v1(), this.v2(), this.v3(), this.v4() }));
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.vector;
        }
    }
    
    public T v1() {
        return this.v1;
    }
    
    public T v2() {
        return this.v2;
    }
    
    public T v3() {
        return this.v3;
    }
    
    public T v4() {
        return this.v4;
    }
    
    public Vector<T> vector() {
        return (Vector<T>)(this.bitmap$0 ? this.vector : this.vector$lzycompute());
    }
    
    public <A, R> List4<R> combine(final List4<A> that, final Function2<T, A, R> f) {
        return new List4<R>((R)f.apply(this.v1(), (Object)that.v1()), (R)f.apply(this.v2(), (Object)that.v2()), (R)f.apply(this.v3(), (Object)that.v3()), (R)f.apply(this.v4(), (Object)that.v4()));
    }
    
    public <X> List4<X> map(final Function1<T, X> f) {
        return new List4<X>((X)f.apply(this.v1()), (X)f.apply(this.v2()), (X)f.apply(this.v3()), (X)f.apply(this.v4()));
    }
    
    public void foreach(final Function1<T, BoxedUnit> f) {
        f.apply(this.v1());
        f.apply(this.v2());
        f.apply(this.v3());
        f.apply(this.v4());
    }
    
    public <X> void mapIntoArray(final Object into, final Function1<T, X> f, final int offset) {
        ScalaRunTime$.MODULE$.array_update(into, 0 + offset, f.apply(this.v1()));
        ScalaRunTime$.MODULE$.array_update(into, 1 + offset, f.apply(this.v2()));
        ScalaRunTime$.MODULE$.array_update(into, 2 + offset, f.apply(this.v3()));
        ScalaRunTime$.MODULE$.array_update(into, 3 + offset, f.apply(this.v4()));
    }
    
    public <X> int mapIntoArray$default$3() {
        return 0;
    }
    
    public <T> List4<T> copy(final T v1, final T v2, final T v3, final T v4) {
        return new List4<T>(v1, v2, v3, v4);
    }
    
    public <T> T copy$default$1() {
        return this.v1();
    }
    
    public <T> T copy$default$2() {
        return this.v2();
    }
    
    public <T> T copy$default$3() {
        return this.v3();
    }
    
    public <T> T copy$default$4() {
        return this.v4();
    }
    
    public String productPrefix() {
        return "List4";
    }
    
    public int productArity() {
        return 4;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 3 -> this.v4();
            case 2 -> this.v3();
            case 1 -> this.v2();
            case 0 -> this.v1();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof List4;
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
            if (x$1 instanceof List4) {
                final List4 list4 = (List4)x$1;
                if (BoxesRunTime.equals(this.v1(), list4.v1()) && BoxesRunTime.equals(this.v2(), list4.v2()) && BoxesRunTime.equals(this.v3(), list4.v3()) && BoxesRunTime.equals(this.v4(), list4.v4()) && list4.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public List4(final T v1, final T v2, final T v3, final T v4) {
        this.v1 = v1;
        this.v2 = v2;
        this.v3 = v3;
        this.v4 = v4;
        Product$class.$init$((Product)this);
    }
}
