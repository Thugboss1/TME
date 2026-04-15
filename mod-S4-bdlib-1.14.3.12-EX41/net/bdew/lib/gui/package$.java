// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.Function1;
import scala.Tuple2;
import scala.math.Numeric;
import scala.runtime.BoxesRunTime;
import java.awt.Point;

public final class package$
{
    public static final package$ MODULE$;
    
    static {
        new package$();
    }
    
    public BasePoint<Object> awt2point(final Point p) {
        return new BasePoint<Object>(BoxesRunTime.boxToInteger(p.x), BoxesRunTime.boxToInteger(p.y), (scala.math.Numeric<Object>)Numeric.Numeric$IntIsIntegral$.MODULE$);
    }
    
    public Point point2awt(final BasePoint<Object> p) {
        return new Point(BoxesRunTime.unboxToInt(p.x()), BoxesRunTime.unboxToInt(p.y()));
    }
    
    public <T> BasePoint<T> tuple2point(final Tuple2<T, T> p, final Numeric<T> evidence$1) {
        return new BasePoint<T>((T)p._1(), (T)p._2(), evidence$1);
    }
    
    public <T, R> BasePoint<T> pointConvert(final BasePoint<R> a, final Function1<R, T> f, final Numeric<T> n) {
        return new BasePoint<T>((T)f.apply((Object)a.x()), (T)f.apply((Object)a.y()), n);
    }
    
    public <T, R> BaseRect<T> rectConvert(final BaseRect<R> a, final Function1<R, T> f, final Numeric<T> n) {
        return new BaseRect<T>((T)f.apply((Object)a.x()), (T)f.apply((Object)a.y()), (T)f.apply((Object)a.w()), (T)f.apply((Object)a.h()), n);
    }
    
    public BaseRect<Object> Rect(final float x, final float y, final float w, final float h) {
        return new BaseRect<Object>(BoxesRunTime.boxToFloat(x), BoxesRunTime.boxToFloat(y), BoxesRunTime.boxToFloat(w), BoxesRunTime.boxToFloat(h), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
    }
    
    public BasePoint<Object> Point(final float x, final float y) {
        return new BasePoint<Object>(BoxesRunTime.boxToFloat(x), BoxesRunTime.boxToFloat(y), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
    }
    
    private package$() {
        MODULE$ = this;
    }
}
