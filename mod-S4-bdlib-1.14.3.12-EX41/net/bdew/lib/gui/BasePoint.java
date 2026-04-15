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
import scala.Tuple2;
import scala.Option;
import scala.math.Numeric;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005eg\u0001B\u0001\u0003\u0001.\u0011\u0011BQ1tKB{\u0017N\u001c;\u000b\u0005\r!\u0011aA4vS*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001)\"\u0001\u0004\u0010\u0014\t\u0001i1C\u0006\t\u0003\u001dEi\u0011a\u0004\u0006\u0002!\u0005)1oY1mC&\u0011!c\u0004\u0002\u0007\u0003:L(+\u001a4\u0011\u00059!\u0012BA\u000b\u0010\u0005\u001d\u0001&o\u001c3vGR\u0004\"AD\f\n\u0005ay!\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u000e\u0001\u0005+\u0007I\u0011A\u000e\u0002\u0003a,\u0012\u0001\b\t\u0003;ya\u0001\u0001B\u0003 \u0001\t\u0007\u0001EA\u0001U#\t\tC\u0005\u0005\u0002\u000fE%\u00111e\u0004\u0002\b\u001d>$\b.\u001b8h!\tqQ%\u0003\u0002'\u001f\t\u0019\u0011I\\=\t\u0011!\u0002!\u0011#Q\u0001\nq\t!\u0001\u001f\u0011\t\u0011)\u0002!Q3A\u0005\u0002m\t\u0011!\u001f\u0005\tY\u0001\u0011\t\u0012)A\u00059\u0005\u0011\u0011\u0010\t\u0005\t]\u0001\u0011\u0019\u0011)A\u0006_\u0005QQM^5eK:\u001cW\rJ\u0019\u0011\u0007ABDD\u0004\u00022m9\u0011!'N\u0007\u0002g)\u0011AGC\u0001\u0007yI|w\u000e\u001e \n\u0003AI!aN\b\u0002\u000fA\f7m[1hK&\u0011\u0011H\u000f\u0002\b\u001dVlWM]5d\u0015\t9t\u0002C\u0003=\u0001\u0011\u0005Q(\u0001\u0004=S:LGO\u0010\u000b\u0004}\t\u001bECA B!\r\u0001\u0005\u0001H\u0007\u0002\u0005!)af\u000fa\u0002_!)!d\u000fa\u00019!)!f\u000fa\u00019!9Q\t\u0001b\u0001\n\u00031\u0015!\u00018\u0016\u0003=Ba\u0001\u0013\u0001!\u0002\u0013y\u0013A\u00018!\u0011\u0015a\u0004\u0001\"\u0001K)\tYe\n\u0006\u0002@\u0019\"9Q*SA\u0001\u0002\by\u0013AC3wS\u0012,gnY3%e!)q*\u0013a\u0001\u007f\u0005\t\u0001\u000fC\u0003R\u0001\u0011\u0005!+A\u0003%a2,8\u000f\u0006\u0002@'\")A\u000b\u0015a\u0001\u007f\u0005!A\u000f[1u\u0011\u0015\t\u0006\u0001\"\u0001W)\ryt+\u0017\u0005\u00061V\u0003\r\u0001H\u0001\u0005q>3g\rC\u0003[+\u0002\u0007A$\u0001\u0003z\u001f\u001a4\u0007\"\u0002/\u0001\t\u0003i\u0016A\u0002\u0013nS:,8\u000f\u0006\u0002@=\")Ak\u0017a\u0001\u007f!)A\f\u0001C\u0001AR\u0019q(\u00192\t\u000ba{\u0006\u0019\u0001\u000f\t\u000bi{\u0006\u0019\u0001\u000f\t\u000b\u0011\u0004A\u0011A3\u0002\u00075\f\u0007/\u0006\u0002gUR\u0011qm\u001c\u000b\u0003Q2\u00042\u0001\u0011\u0001j!\ti\"\u000eB\u0003lG\n\u0007\u0001EA\u0001S\u0011\u001di7-!AA\u00049\f!\"\u001a<jI\u0016t7-\u001a\u00134!\r\u0001\u0004(\u001b\u0005\u0006a\u000e\u0004\r!]\u0001\u0002MB!aB\u001d\u000fj\u0013\t\u0019xBA\u0005Gk:\u001cG/[8oc!9Q\u000fAA\u0001\n\u00031\u0018\u0001B2paf,\"a^>\u0015\u0007atx\u0010\u0006\u0002zyB\u0019\u0001\t\u0001>\u0011\u0005uYH!B\u0010u\u0005\u0004\u0001\u0003\"\u0002\u0018u\u0001\bi\bc\u0001\u00199u\"9!\u0004\u001eI\u0001\u0002\u0004Q\bb\u0002\u0016u!\u0003\u0005\rA\u001f\u0005\n\u0003\u0007\u0001\u0011\u0013!C\u0001\u0003\u000b\tabY8qs\u0012\"WMZ1vYR$\u0013'\u0006\u0003\u0002\b\u0005uQCAA\u0005U\ra\u00121B\u0016\u0003\u0003\u001b\u0001B!a\u0004\u0002\u001a5\u0011\u0011\u0011\u0003\u0006\u0005\u0003'\t)\"A\u0005v]\u000eDWmY6fI*\u0019\u0011qC\b\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0003\u0002\u001c\u0005E!!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\u00121q$!\u0001C\u0002\u0001B\u0011\"!\t\u0001#\u0003%\t!a\t\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%eU!\u0011qAA\u0013\t\u0019y\u0012q\u0004b\u0001A!I\u0011\u0011\u0006\u0001\u0002\u0002\u0013\u0005\u00131F\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0005\u00055\u0002\u0003BA\u0018\u0003si!!!\r\u000b\t\u0005M\u0012QG\u0001\u0005Y\u0006twM\u0003\u0002\u00028\u0005!!.\u0019<b\u0013\u0011\tY$!\r\u0003\rM#(/\u001b8h\u0011%\ty\u0004AA\u0001\n\u0003\t\t%\u0001\u0007qe>$Wo\u0019;Be&$\u00180\u0006\u0002\u0002DA\u0019a\"!\u0012\n\u0007\u0005\u001dsBA\u0002J]RD\u0011\"a\u0013\u0001\u0003\u0003%\t!!\u0014\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0019A%a\u0014\t\u0015\u0005E\u0013\u0011JA\u0001\u0002\u0004\t\u0019%A\u0002yIEB\u0011\"!\u0016\u0001\u0003\u0003%\t%a\u0016\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\"!!\u0017\u0011\u000b\u0005m\u0013\u0011\r\u0013\u000e\u0005\u0005u#bAA0\u001f\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\t\u0005\r\u0014Q\f\u0002\t\u0013R,'/\u0019;pe\"I\u0011q\r\u0001\u0002\u0002\u0013\u0005\u0011\u0011N\u0001\tG\u0006tW)];bYR!\u00111NA9!\rq\u0011QN\u0005\u0004\u0003_z!a\u0002\"p_2,\u0017M\u001c\u0005\n\u0003#\n)'!AA\u0002\u0011B\u0011\"!\u001e\u0001\u0003\u0003%\t%a\u001e\u0002\u0011!\f7\u000f[\"pI\u0016$\"!a\u0011\t\u0013\u0005m\u0004!!A\u0005B\u0005u\u0014\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0005\u00055\u0002\"CAA\u0001\u0005\u0005I\u0011IAB\u0003\u0019)\u0017/^1mgR!\u00111NAC\u0011%\t\t&a \u0002\u0002\u0003\u0007AeB\u0005\u0002\n\n\t\t\u0011#\u0001\u0002\f\u0006I!)Y:f!>Lg\u000e\u001e\t\u0004\u0001\u00065e\u0001C\u0001\u0003\u0003\u0003E\t!a$\u0014\t\u00055UB\u0006\u0005\by\u00055E\u0011AAJ)\t\tY\t\u0003\u0006\u0002|\u00055\u0015\u0011!C#\u0003{B!\"!'\u0002\u000e\u0006\u0005I\u0011QAN\u0003\u0015\t\u0007\u000f\u001d7z+\u0011\ti*!*\u0015\r\u0005}\u00151VAW)\u0011\t\t+a*\u0011\t\u0001\u0003\u00111\u0015\t\u0004;\u0005\u0015FAB\u0010\u0002\u0018\n\u0007\u0001\u0005C\u0004/\u0003/\u0003\u001d!!+\u0011\tAB\u00141\u0015\u0005\b5\u0005]\u0005\u0019AAR\u0011\u001dQ\u0013q\u0013a\u0001\u0003GC!\"!-\u0002\u000e\u0006\u0005I\u0011QAZ\u0003\u001d)h.\u00199qYf,B!!.\u0002FR!\u0011qWAd!\u0015q\u0011\u0011XA_\u0013\r\tYl\u0004\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u000f9\ty,a1\u0002D&\u0019\u0011\u0011Y\b\u0003\rQ+\b\u000f\\33!\ri\u0012Q\u0019\u0003\u0007?\u0005=&\u0019\u0001\u0011\t\u0015\u0005%\u0017qVA\u0001\u0002\u0004\tY-A\u0002yIA\u0002B\u0001\u0011\u0001\u0002D\"Q\u0011qZAG\u0003\u0003%I!!5\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003'\u0004B!a\f\u0002V&!\u0011q[A\u0019\u0005\u0019y%M[3di\u0002")
public class BasePoint<T> implements Product, Serializable
{
    private final T x;
    private final T y;
    private final Numeric<T> evidence$1;
    private final Numeric<T> n;
    
    public static <T> Option<Tuple2<T, T>> unapply(final BasePoint<T> x$0) {
        return BasePoint$.MODULE$.unapply(x$0);
    }
    
    public static <T> BasePoint<T> apply(final T x, final T y, final Numeric<T> evidence$1) {
        return BasePoint$.MODULE$.apply(x, y, evidence$1);
    }
    
    public T x() {
        return this.x;
    }
    
    public T y() {
        return this.y;
    }
    
    public Numeric<T> n() {
        return this.n;
    }
    
    public BasePoint<T> $plus(final BasePoint<T> that) {
        return new BasePoint<T>((T)this.n().mkNumericOps(this.x()).$plus(that.x()), (T)this.n().mkNumericOps(this.y()).$plus(that.y()), this.evidence$1);
    }
    
    public BasePoint<T> $plus(final T xOff, final T yOff) {
        return new BasePoint<T>((T)this.n().mkNumericOps(this.x()).$plus((Object)xOff), (T)this.n().mkNumericOps(this.y()).$plus((Object)yOff), this.evidence$1);
    }
    
    public BasePoint<T> $minus(final BasePoint<T> that) {
        return new BasePoint<T>((T)this.n().mkNumericOps(this.x()).$minus(that.x()), (T)this.n().mkNumericOps(this.y()).$minus(that.y()), this.evidence$1);
    }
    
    public BasePoint<T> $minus(final T xOff, final T yOff) {
        return new BasePoint<T>((T)this.n().mkNumericOps(this.x()).$minus((Object)xOff), (T)this.n().mkNumericOps(this.y()).$minus((Object)yOff), this.evidence$1);
    }
    
    public <R> BasePoint<R> map(final Function1<T, R> f, final Numeric<R> evidence$3) {
        return new BasePoint<R>((R)f.apply(this.x()), (R)f.apply(this.y()), evidence$3);
    }
    
    public <T> BasePoint<T> copy(final T x, final T y, final Numeric<T> evidence$1) {
        return new BasePoint<T>(x, y, evidence$1);
    }
    
    public <T> T copy$default$1() {
        return this.x();
    }
    
    public <T> T copy$default$2() {
        return this.y();
    }
    
    public String productPrefix() {
        return "BasePoint";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.y();
            case 0 -> this.x();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof BasePoint;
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
            if (x$1 instanceof BasePoint) {
                final BasePoint basePoint = (BasePoint)x$1;
                if (BoxesRunTime.equals(this.x(), basePoint.x()) && BoxesRunTime.equals(this.y(), basePoint.y()) && basePoint.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public BasePoint(final T x, final T y, final Numeric<T> evidence$1) {
        this.x = x;
        this.y = y;
        this.evidence$1 = evidence$1;
        Product$class.$init$((Product)this);
        this.n = (Numeric<T>)Predef$.MODULE$.implicitly((Object)evidence$1);
    }
    
    public BasePoint(final BasePoint<T> p, final Numeric<T> evidence$2) {
        this(p.x(), p.y(), (scala.math.Numeric<Object>)evidence$2);
    }
}
