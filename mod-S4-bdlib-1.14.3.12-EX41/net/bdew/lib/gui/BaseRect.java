// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.Predef$;
import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple4;
import scala.Option;
import scala.math.Numeric;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\tUb\u0001B\u0001\u0003\u0001.\u0011\u0001BQ1tKJ+7\r\u001e\u0006\u0003\u0007\u0011\t1aZ;j\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001U\u0011ABH\n\u0005\u00015\u0019b\u0003\u0005\u0002\u000f#5\tqBC\u0001\u0011\u0003\u0015\u00198-\u00197b\u0013\t\u0011rB\u0001\u0004B]f\u0014VM\u001a\t\u0003\u001dQI!!F\b\u0003\u000fA\u0013x\u000eZ;diB\u0011abF\u0005\u00031=\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001B\u0007\u0001\u0003\u0016\u0004%\taG\u0001\u0002qV\tA\u0004\u0005\u0002\u001e=1\u0001A!B\u0010\u0001\u0005\u0004\u0001#!\u0001+\u0012\u0005\u0005\"\u0003C\u0001\b#\u0013\t\u0019sBA\u0004O_RD\u0017N\\4\u0011\u00059)\u0013B\u0001\u0014\u0010\u0005\r\te.\u001f\u0005\tQ\u0001\u0011\t\u0012)A\u00059\u0005\u0011\u0001\u0010\t\u0005\tU\u0001\u0011)\u001a!C\u00017\u0005\t\u0011\u0010\u0003\u0005-\u0001\tE\t\u0015!\u0003\u001d\u0003\tI\b\u0005\u0003\u0005/\u0001\tU\r\u0011\"\u0001\u001c\u0003\u00059\b\u0002\u0003\u0019\u0001\u0005#\u0005\u000b\u0011\u0002\u000f\u0002\u0005]\u0004\u0003\u0002\u0003\u001a\u0001\u0005+\u0007I\u0011A\u000e\u0002\u0003!D\u0001\u0002\u000e\u0001\u0003\u0012\u0003\u0006I\u0001H\u0001\u0003Q\u0002B\u0001B\u000e\u0001\u0003\u0004\u0003\u0006YaN\u0001\u000bKZLG-\u001a8dK\u0012\n\u0004c\u0001\u001dA99\u0011\u0011H\u0010\b\u0003uuj\u0011a\u000f\u0006\u0003y)\ta\u0001\u0010:p_Rt\u0014\"\u0001\t\n\u0005}z\u0011a\u00029bG.\fw-Z\u0005\u0003\u0003\n\u0013qAT;nKJL7M\u0003\u0002@\u001f!)A\t\u0001C\u0001\u000b\u00061A(\u001b8jiz\"RA\u0012&L\u00196#\"aR%\u0011\u0007!\u0003A$D\u0001\u0003\u0011\u001514\tq\u00018\u0011\u0015Q2\t1\u0001\u001d\u0011\u0015Q3\t1\u0001\u001d\u0011\u0015q3\t1\u0001\u001d\u0011\u0015\u00114\t1\u0001\u001d\u0011\u001dy\u0005A1A\u0005\u0002A\u000b\u0011A\\\u000b\u0002o!1!\u000b\u0001Q\u0001\n]\n!A\u001c\u0011\t\u000b\u0011\u0003A\u0011\u0001+\u0015\tUCVL\u0018\u000b\u0003\u000fZCqaV*\u0002\u0002\u0003\u000fq'\u0001\u0006fm&$WM\\2fIIBQ!W*A\u0002i\u000b\u0011\u0001\u001d\t\u0004\u0011nc\u0012B\u0001/\u0003\u0005%\u0011\u0015m]3Q_&tG\u000fC\u0003/'\u0002\u0007A\u0004C\u00033'\u0002\u0007A\u0004C\u0003a\u0001\u0011\u0005\u0011-\u0001\u0005d_:$\u0018-\u001b8t)\t\u0011W\r\u0005\u0002\u000fG&\u0011Am\u0004\u0002\b\u0005>|G.Z1o\u0011\u0015Iv\f1\u0001[\u0011\u00159\u0007\u0001\"\u0001i\u0003\u0019y'/[4j]V\t!\fC\u0003k\u0001\u0011\u00051.A\u0002nCB,\"\u0001\u001c9\u0015\u00055,HC\u00018s!\rA\u0005a\u001c\t\u0003;A$Q!]5C\u0002\u0001\u0012\u0011A\u0015\u0005\bg&\f\t\u0011q\u0001u\u0003))g/\u001b3f]\u000e,Ge\r\t\u0004q\u0001{\u0007\"\u0002<j\u0001\u00049\u0018!\u00014\u0011\t9AHd\\\u0005\u0003s>\u0011\u0011BR;oGRLwN\\\u0019\t\u000bm\u0004A\u0011\u0001?\u0002\u0017%tG/\u001a:q_2\fG/\u001a\u000b\n{\u0006\r\u0011qAA\u0006\u0003\u001f\u00012\u0001\u0013\u0001\u007f!\tqq0C\u0002\u0002\u0002=\u0011QA\u00127pCRDa!!\u0002{\u0001\u0004q\u0018a\u0001=gc!1\u0011\u0011\u0002>A\u0002y\f1!\u001f42\u0011\u0019\tiA\u001fa\u0001}\u0006\u0019\u0001P\u001a\u001a\t\r\u0005E!\u00101\u0001\u007f\u0003\rIhM\r\u0005\b\u0003+\u0001A\u0011AA\f\u0003\u0015!\u0003\u000f\\;t)\r9\u0015\u0011\u0004\u0005\u00073\u0006M\u0001\u0019\u0001.\t\u000f\u0005u\u0001\u0001\"\u0001\u0002 \u00051A%\\5okN$2aRA\u0011\u0011\u0019I\u00161\u0004a\u00015\"1\u0011Q\u0005\u0001\u0005\u0002m\t!\u0001_\u0019\t\r\u0005%\u0002\u0001\"\u0001\u001c\u0003\tA(\u0007\u0003\u0004\u0002.\u0001!\taG\u0001\u0003sFBa!!\r\u0001\t\u0003Y\u0012AA=3\u0011%\t)\u0004AA\u0001\n\u0003\t9$\u0001\u0003d_BLX\u0003BA\u001d\u0003\u0003\"\"\"a\u000f\u0002H\u0005%\u00131JA')\u0011\ti$a\u0011\u0011\t!\u0003\u0011q\b\t\u0004;\u0005\u0005CAB\u0010\u00024\t\u0007\u0001\u0005C\u00047\u0003g\u0001\u001d!!\u0012\u0011\ta\u0002\u0015q\b\u0005\n5\u0005M\u0002\u0013!a\u0001\u0003\u007fA\u0011BKA\u001a!\u0003\u0005\r!a\u0010\t\u00139\n\u0019\u0004%AA\u0002\u0005}\u0002\"\u0003\u001a\u00024A\u0005\t\u0019AA \u0011%\t\t\u0006AI\u0001\n\u0003\t\u0019&\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\t\u0005U\u00131N\u000b\u0003\u0003/R3\u0001HA-W\t\tY\u0006\u0005\u0003\u0002^\u0005\u001dTBAA0\u0015\u0011\t\t'a\u0019\u0002\u0013Ut7\r[3dW\u0016$'bAA3\u001f\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\t\u0005%\u0014q\f\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,GAB\u0010\u0002P\t\u0007\u0001\u0005C\u0005\u0002p\u0001\t\n\u0011\"\u0001\u0002r\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012T\u0003BA+\u0003g\"aaHA7\u0005\u0004\u0001\u0003\"CA<\u0001E\u0005I\u0011AA=\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIM*B!!\u0016\u0002|\u00111q$!\u001eC\u0002\u0001B\u0011\"a \u0001#\u0003%\t!!!\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%iU!\u0011QKAB\t\u0019y\u0012Q\u0010b\u0001A!I\u0011q\u0011\u0001\u0002\u0002\u0013\u0005\u0013\u0011R\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0005\u0005-\u0005\u0003BAG\u0003/k!!a$\u000b\t\u0005E\u00151S\u0001\u0005Y\u0006twM\u0003\u0002\u0002\u0016\u0006!!.\u0019<b\u0013\u0011\tI*a$\u0003\rM#(/\u001b8h\u0011%\ti\nAA\u0001\n\u0003\ty*\u0001\u0007qe>$Wo\u0019;Be&$\u00180\u0006\u0002\u0002\"B\u0019a\"a)\n\u0007\u0005\u0015vBA\u0002J]RD\u0011\"!+\u0001\u0003\u0003%\t!a+\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0019A%!,\t\u0015\u0005=\u0016qUA\u0001\u0002\u0004\t\t+A\u0002yIEB\u0011\"a-\u0001\u0003\u0003%\t%!.\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\"!a.\u0011\u000b\u0005e\u0016q\u0018\u0013\u000e\u0005\u0005m&bAA_\u001f\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\t\u0005\u0005\u00171\u0018\u0002\t\u0013R,'/\u0019;pe\"I\u0011Q\u0019\u0001\u0002\u0002\u0013\u0005\u0011qY\u0001\tG\u0006tW)];bYR\u0019!-!3\t\u0013\u0005=\u00161YA\u0001\u0002\u0004!\u0003\"CAg\u0001\u0005\u0005I\u0011IAh\u0003!A\u0017m\u001d5D_\u0012,GCAAQ\u0011%\t\u0019\u000eAA\u0001\n\u0003\n).\u0001\u0005u_N#(/\u001b8h)\t\tY\tC\u0005\u0002Z\u0002\t\t\u0011\"\u0011\u0002\\\u00061Q-];bYN$2AYAo\u0011%\ty+a6\u0002\u0002\u0003\u0007AeB\u0005\u0002b\n\t\t\u0011#\u0001\u0002d\u0006A!)Y:f%\u0016\u001cG\u000fE\u0002I\u0003K4\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011q]\n\u0005\u0003Kla\u0003C\u0004E\u0003K$\t!a;\u0015\u0005\u0005\r\bBCAj\u0003K\f\t\u0011\"\u0012\u0002V\"Q\u0011\u0011_As\u0003\u0003%\t)a=\u0002\u000b\u0005\u0004\b\u000f\\=\u0016\t\u0005U\u0018Q \u000b\u000b\u0003o\u0014\u0019A!\u0002\u0003\b\t%A\u0003BA}\u0003\u007f\u0004B\u0001\u0013\u0001\u0002|B\u0019Q$!@\u0005\r}\tyO1\u0001!\u0011\u001d1\u0014q\u001ea\u0002\u0005\u0003\u0001B\u0001\u000f!\u0002|\"9!$a<A\u0002\u0005m\bb\u0002\u0016\u0002p\u0002\u0007\u00111 \u0005\b]\u0005=\b\u0019AA~\u0011\u001d\u0011\u0014q\u001ea\u0001\u0003wD!B!\u0004\u0002f\u0006\u0005I\u0011\u0011B\b\u0003\u001d)h.\u00199qYf,BA!\u0005\u0003\"Q!!1\u0003B\u0012!\u0015q!Q\u0003B\r\u0013\r\u00119b\u0004\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u00179\u0011YBa\b\u0003 \t}!qD\u0005\u0004\u0005;y!A\u0002+va2,G\u0007E\u0002\u001e\u0005C!aa\bB\u0006\u0005\u0004\u0001\u0003B\u0003B\u0013\u0005\u0017\t\t\u00111\u0001\u0003(\u0005\u0019\u0001\u0010\n\u0019\u0011\t!\u0003!q\u0004\u0005\u000b\u0005W\t)/!A\u0005\n\t5\u0012a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"Aa\f\u0011\t\u00055%\u0011G\u0005\u0005\u0005g\tyI\u0001\u0004PE*,7\r\u001e")
public class BaseRect<T> implements Product, Serializable
{
    private final T x;
    private final T y;
    private final T w;
    private final T h;
    private final Numeric<T> evidence$1;
    private final Numeric<T> n;
    
    public static <T> Option<Tuple4<T, T, T, T>> unapply(final BaseRect<T> x$0) {
        return BaseRect$.MODULE$.unapply(x$0);
    }
    
    public static <T> BaseRect<T> apply(final T x, final T y, final T w, final T h, final Numeric<T> evidence$1) {
        return BaseRect$.MODULE$.apply(x, y, w, h, evidence$1);
    }
    
    public T x() {
        return this.x;
    }
    
    public T y() {
        return this.y;
    }
    
    public T w() {
        return this.w;
    }
    
    public T h() {
        return this.h;
    }
    
    public Numeric<T> n() {
        return this.n;
    }
    
    public boolean contains(final BasePoint<T> p) {
        return this.n().gteq((Object)p.x(), this.x()) && this.n().gteq((Object)p.y(), this.y()) && this.n().lt((Object)p.x(), this.x2()) && this.n().lt((Object)p.y(), this.y2());
    }
    
    public BasePoint<T> origin() {
        return new BasePoint<T>(this.x(), this.y(), this.evidence$1);
    }
    
    public <R> BaseRect<R> map(final Function1<T, R> f, final Numeric<R> evidence$3) {
        return new BaseRect<R>((R)f.apply(this.x()), (R)f.apply(this.y()), (R)f.apply(this.w()), (R)f.apply(this.h()), evidence$3);
    }
    
    public BaseRect<Object> interpolate(final float xf1, final float yf1, final float xf2, final float yf2) {
        return new BaseRect<Object>(BoxesRunTime.boxToFloat(xf1 * this.n().mkNumericOps(this.w()).toFloat() + this.n().mkNumericOps(this.x()).toFloat()), BoxesRunTime.boxToFloat(yf1 * this.n().mkNumericOps(this.h()).toFloat() + this.n().mkNumericOps(this.y()).toFloat()), BoxesRunTime.boxToFloat((xf2 - xf1) * this.n().mkNumericOps(this.w()).toFloat()), BoxesRunTime.boxToFloat((yf2 - yf1) * this.n().mkNumericOps(this.h()).toFloat()), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
    }
    
    public BaseRect<T> $plus(final BasePoint<T> p) {
        return new BaseRect<T>(this.origin().$plus(p), this.w(), this.h(), this.evidence$1);
    }
    
    public BaseRect<T> $minus(final BasePoint<T> p) {
        return new BaseRect<T>(this.origin().$minus(p), this.w(), this.h(), this.evidence$1);
    }
    
    public T x1() {
        return this.x();
    }
    
    public T x2() {
        return (T)this.n().mkNumericOps(this.x()).$plus(this.w());
    }
    
    public T y1() {
        return this.y();
    }
    
    public T y2() {
        return (T)this.n().mkNumericOps(this.y()).$plus(this.h());
    }
    
    public <T> BaseRect<T> copy(final T x, final T y, final T w, final T h, final Numeric<T> evidence$1) {
        return new BaseRect<T>(x, y, w, h, evidence$1);
    }
    
    public <T> T copy$default$1() {
        return this.x();
    }
    
    public <T> T copy$default$2() {
        return this.y();
    }
    
    public <T> T copy$default$3() {
        return this.w();
    }
    
    public <T> T copy$default$4() {
        return this.h();
    }
    
    public String productPrefix() {
        return "BaseRect";
    }
    
    public int productArity() {
        return 4;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 3 -> this.h();
            case 2 -> this.w();
            case 1 -> this.y();
            case 0 -> this.x();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof BaseRect;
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
            if (x$1 instanceof BaseRect) {
                final BaseRect baseRect = (BaseRect)x$1;
                if (BoxesRunTime.equals(this.x(), baseRect.x()) && BoxesRunTime.equals(this.y(), baseRect.y()) && BoxesRunTime.equals(this.w(), baseRect.w()) && BoxesRunTime.equals(this.h(), baseRect.h()) && baseRect.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public BaseRect(final T x, final T y, final T w, final T h, final Numeric<T> evidence$1) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.evidence$1 = evidence$1;
        Product$class.$init$((Product)this);
        this.n = (Numeric<T>)Predef$.MODULE$.implicitly((Object)evidence$1);
    }
    
    public BaseRect(final BasePoint<T> p, final T w, final T h, final Numeric<T> evidence$2) {
        this(p.x(), p.y(), w, h, (scala.math.Numeric<Object>)evidence$2);
    }
}
