// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import scala.Function1$class;
import scala.Option;
import scala.PartialFunction$class;
import scala.runtime.BoxedUnit;
import scala.Tuple2;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Predef$;
import scala.collection.immutable.Map;
import scala.Function1;
import scala.reflect.ScalaSignature;
import net.minecraft.util.EnumFacing;
import scala.PartialFunction;

@ScalaSignature(bytes = "\u0006\u000193A!\u0001\u0002\u0001\u0017\t)2)Y2iK\u0012\u001c\u0016\u000eZ3e\u0007\u0006\u0004\u0018MY5mSRL(BA\u0002\u0005\u00031\u0019\u0017\r]1cS2LG/[3t\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001U\u0011A\u0002I\n\u0004\u00015\u0019\u0002C\u0001\b\u0012\u001b\u0005y!\"\u0001\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005Iy!AB!osJ+g\r\u0005\u0003\u000f)Yq\u0012BA\u000b\u0010\u0005=\u0001\u0016M\u001d;jC24UO\\2uS>t\u0007CA\f\u001d\u001b\u0005A\"BA\r\u001b\u0003\u0011)H/\u001b7\u000b\u0005mA\u0011!C7j]\u0016\u001c'/\u00194u\u0013\ti\u0002D\u0001\u0006F]Vlg)Y2j]\u001e\u0004\"a\b\u0011\r\u0001\u0011)\u0011\u0005\u0001b\u0001E\t\tA+\u0005\u0002$MA\u0011a\u0002J\u0005\u0003K=\u0011qAT8uQ&tw\r\u0005\u0002\u000fO%\u0011\u0001f\u0004\u0002\u0004\u0003:L\b\u0002\u0003\u0016\u0001\u0005\u0003\u0005\u000b\u0011B\u0016\u0002\r\u0019\f7m\u001c:z!\u0011qAF\u0006\u0010\n\u00055z!!\u0003$v]\u000e$\u0018n\u001c82\u0011\u0015y\u0003\u0001\"\u00011\u0003\u0019a\u0014N\\5u}Q\u0011\u0011g\r\t\u0004e\u0001qR\"\u0001\u0002\t\u000b)r\u0003\u0019A\u0016\t\u0011U\u0002\u0001R1A\u0005\u0002Y\n1!\\1q+\u00059\u0004\u0003\u0002\u001d>-yi\u0011!\u000f\u0006\u0003um\n\u0011\"[7nkR\f'\r\\3\u000b\u0005qz\u0011AC2pY2,7\r^5p]&\u0011a(\u000f\u0002\u0004\u001b\u0006\u0004\b\u0002\u0003!\u0001\u0011\u0003\u0005\u000b\u0015B\u001c\u0002\t5\f\u0007\u000f\t\u0005\u0006\u0005\u0002!\teQ\u0001\fSN$UMZ5oK\u0012\fE\u000f\u0006\u0002E\u000fB\u0011a\"R\u0005\u0003\r>\u0011qAQ8pY\u0016\fg\u000eC\u0003I\u0003\u0002\u0007a#A\u0001y\u0011\u0015Q\u0005\u0001\"\u0011L\u0003\u0015\t\u0007\u000f\u001d7z)\tqB\nC\u0003N\u0013\u0002\u0007a#A\u0001w\u0001")
public class CachedSidedCapability<T> implements PartialFunction<EnumFacing, T>
{
    public final Function1<EnumFacing, T> net$bdew$lib$capabilities$CachedSidedCapability$$facory;
    private Map<EnumFacing, T> map;
    private volatile boolean bitmap$0;
    
    private Map map$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.map = (Map<EnumFacing, T>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])EnumFacing.field_82609_l).map((Function1)new CachedSidedCapability$$anonfun$map.CachedSidedCapability$$anonfun$map$1(this), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms()).$plus(new Tuple2((Object)null, this.net$bdew$lib$capabilities$CachedSidedCapability$$facory.apply((Object)null)));
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.map;
        }
    }
    
    public <A1 extends EnumFacing, B1> PartialFunction<A1, B1> orElse(final PartialFunction<A1, B1> that) {
        return (PartialFunction<A1, B1>)PartialFunction$class.orElse((PartialFunction)this, (PartialFunction)that);
    }
    
    public <C> PartialFunction<EnumFacing, C> andThen(final Function1<T, C> k) {
        return (PartialFunction<EnumFacing, C>)PartialFunction$class.andThen((PartialFunction)this, (Function1)k);
    }
    
    public Function1<EnumFacing, Option<T>> lift() {
        return (Function1<EnumFacing, Option<T>>)PartialFunction$class.lift((PartialFunction)this);
    }
    
    public Object applyOrElse(final Object x, final Function1 default) {
        return PartialFunction$class.applyOrElse((PartialFunction)this, x, default);
    }
    
    public <U> Function1<EnumFacing, Object> runWith(final Function1<T, U> action) {
        return (Function1<EnumFacing, Object>)PartialFunction$class.runWith((PartialFunction)this, (Function1)action);
    }
    
    public boolean apply$mcZD$sp(final double v1) {
        return Function1$class.apply$mcZD$sp((Function1)this, v1);
    }
    
    public double apply$mcDD$sp(final double v1) {
        return Function1$class.apply$mcDD$sp((Function1)this, v1);
    }
    
    public float apply$mcFD$sp(final double v1) {
        return Function1$class.apply$mcFD$sp((Function1)this, v1);
    }
    
    public int apply$mcID$sp(final double v1) {
        return Function1$class.apply$mcID$sp((Function1)this, v1);
    }
    
    public long apply$mcJD$sp(final double v1) {
        return Function1$class.apply$mcJD$sp((Function1)this, v1);
    }
    
    public void apply$mcVD$sp(final double v1) {
        Function1$class.apply$mcVD$sp((Function1)this, v1);
    }
    
    public boolean apply$mcZF$sp(final float v1) {
        return Function1$class.apply$mcZF$sp((Function1)this, v1);
    }
    
    public double apply$mcDF$sp(final float v1) {
        return Function1$class.apply$mcDF$sp((Function1)this, v1);
    }
    
    public float apply$mcFF$sp(final float v1) {
        return Function1$class.apply$mcFF$sp((Function1)this, v1);
    }
    
    public int apply$mcIF$sp(final float v1) {
        return Function1$class.apply$mcIF$sp((Function1)this, v1);
    }
    
    public long apply$mcJF$sp(final float v1) {
        return Function1$class.apply$mcJF$sp((Function1)this, v1);
    }
    
    public void apply$mcVF$sp(final float v1) {
        Function1$class.apply$mcVF$sp((Function1)this, v1);
    }
    
    public boolean apply$mcZI$sp(final int v1) {
        return Function1$class.apply$mcZI$sp((Function1)this, v1);
    }
    
    public double apply$mcDI$sp(final int v1) {
        return Function1$class.apply$mcDI$sp((Function1)this, v1);
    }
    
    public float apply$mcFI$sp(final int v1) {
        return Function1$class.apply$mcFI$sp((Function1)this, v1);
    }
    
    public int apply$mcII$sp(final int v1) {
        return Function1$class.apply$mcII$sp((Function1)this, v1);
    }
    
    public long apply$mcJI$sp(final int v1) {
        return Function1$class.apply$mcJI$sp((Function1)this, v1);
    }
    
    public void apply$mcVI$sp(final int v1) {
        Function1$class.apply$mcVI$sp((Function1)this, v1);
    }
    
    public boolean apply$mcZJ$sp(final long v1) {
        return Function1$class.apply$mcZJ$sp((Function1)this, v1);
    }
    
    public double apply$mcDJ$sp(final long v1) {
        return Function1$class.apply$mcDJ$sp((Function1)this, v1);
    }
    
    public float apply$mcFJ$sp(final long v1) {
        return Function1$class.apply$mcFJ$sp((Function1)this, v1);
    }
    
    public int apply$mcIJ$sp(final long v1) {
        return Function1$class.apply$mcIJ$sp((Function1)this, v1);
    }
    
    public long apply$mcJJ$sp(final long v1) {
        return Function1$class.apply$mcJJ$sp((Function1)this, v1);
    }
    
    public void apply$mcVJ$sp(final long v1) {
        Function1$class.apply$mcVJ$sp((Function1)this, v1);
    }
    
    public <A> Function1<A, T> compose(final Function1<A, EnumFacing> g) {
        return (Function1<A, T>)Function1$class.compose((Function1)this, (Function1)g);
    }
    
    @Override
    public String toString() {
        return Function1$class.toString((Function1)this);
    }
    
    public Map<EnumFacing, T> map() {
        return (Map<EnumFacing, T>)(this.bitmap$0 ? this.map : this.map$lzycompute());
    }
    
    public boolean isDefinedAt(final EnumFacing x) {
        return true;
    }
    
    public T apply(final EnumFacing v) {
        return (T)this.map().apply((Object)v);
    }
    
    public CachedSidedCapability(final Function1<EnumFacing, T> facory) {
        this.net$bdew$lib$capabilities$CachedSidedCapability$$facory = facory;
        Function1$class.$init$((Function1)this);
        PartialFunction$class.$init$((PartialFunction)this);
    }
}
