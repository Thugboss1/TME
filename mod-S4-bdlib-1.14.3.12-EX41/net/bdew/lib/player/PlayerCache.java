// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.player;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import scala.runtime.BoxedUnit;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.bdew.lib.BdLib$;
import scala.collection.mutable.Cloneable;
import scala.collection.mutable.Cloneable$class;
import scala.collection.generic.Subtractable$class;
import scala.collection.GenIterable$class;
import scala.collection.Traversable$class;
import scala.collection.GenTraversable$class;
import scala.collection.GenSeq;
import scala.collection.TraversableView;
import scala.collection.generic.Subtractable;
import scala.collection.GenSet;
import scala.collection.GenMap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import scala.Predef$;
import scala.Predef;
import scala.collection.immutable.Vector;
import scala.collection.immutable.IndexedSeq;
import scala.reflect.ClassTag;
import scala.math.Ordering;
import scala.math.Numeric;
import scala.collection.TraversableOnce$class;
import scala.collection.immutable.List;
import scala.collection.Parallelizable;
import scala.collection.Parallelizable$class;
import scala.collection.Parallel;
import scala.collection.generic.FilterMonadic;
import scala.runtime.Nothing$;
import scala.collection.Traversable;
import scala.collection.TraversableLike$class;
import scala.collection.GenTraversable;
import scala.Tuple3;
import scala.collection.generic.GenericTraversableTemplate;
import scala.collection.generic.GenericTraversableTemplate$class;
import scala.collection.IterableView;
import scala.collection.immutable.Stream;
import scala.collection.generic.CanBuildFrom;
import scala.collection.GenIterable;
import scala.collection.IterableLike;
import scala.collection.IterableLike$class;
import scala.collection.mutable.Iterable$class;
import scala.collection.generic.GenericCompanion;
import scala.collection.GenMapLike;
import scala.collection.GenMapLike$class;
import scala.Function1$class;
import scala.PartialFunction$class;
import scala.PartialFunction;
import scala.collection.mutable.StringBuilder;
import scala.collection.mutable.Buffer;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.Set;
import scala.collection.generic.Growable$class;
import scala.collection.generic.Growable;
import scala.collection.TraversableLike;
import scala.collection.mutable.Builder$class;
import scala.collection.TraversableOnce;
import scala.collection.generic.Shrinkable$class;
import scala.collection.generic.Shrinkable;
import scala.Function2;
import scala.Function0;
import scala.collection.GenTraversableOnce;
import scala.collection.Seq;
import scala.Option;
import scala.collection.parallel.mutable.ParMap;
import scala.collection.parallel.Combiner;
import scala.collection.mutable.MapLike;
import scala.collection.mutable.MapLike$class;
import scala.Tuple2;
import scala.collection.mutable.Builder;
import scala.Function1;
import scala.collection.mutable.Map$class;
import scala.reflect.ScalaSignature;
import net.minecraft.entity.player.EntityPlayer;
import scala.collection.mutable.Map;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ec\u0001B\u0001\u0003\u0001-\u00111\u0002\u00157bs\u0016\u00148)Y2iK*\u00111\u0001B\u0001\u0007a2\f\u00170\u001a:\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001+\taaeE\u0002\u0001\u001bM\u0001\"AD\t\u000e\u0003=Q\u0011\u0001E\u0001\u0006g\u000e\fG.Y\u0005\u0003%=\u0011a!\u00118z%\u00164\u0007\u0003\u0002\u000b\u001a7\u0011j\u0011!\u0006\u0006\u0003-]\tq!\\;uC\ndWM\u0003\u0002\u0019\u001f\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005i)\"aA'baB\u0011ADI\u0007\u0002;)\u00111A\b\u0006\u0003?\u0001\na!\u001a8uSRL(BA\u0011\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0002$;\taQI\u001c;jif\u0004F.Y=feB\u0011QE\n\u0007\u0001\t\u00159\u0003A1\u0001)\u0005\u0005!\u0016CA\u0015-!\tq!&\u0003\u0002,\u001f\t9aj\u001c;iS:<\u0007C\u0001\b.\u0013\tqsBA\u0002B]fDQ\u0001\r\u0001\u0005\u0002E\na\u0001P5oSRtD#\u0001\u001a\u0011\u0007M\u0002A%D\u0001\u0003\u0011\u001d)\u0004\u00011A\u0005\u0002Y\n1!\\1q+\u00059\u0004\u0003\u0002\u001d<7\u0011j\u0011!\u000f\u0006\u0003u]\t\u0011\"[7nkR\f'\r\\3\n\u0005iI\u0004bB\u001f\u0001\u0001\u0004%\tAP\u0001\b[\u0006\u0004x\fJ3r)\ty$\t\u0005\u0002\u000f\u0001&\u0011\u0011i\u0004\u0002\u0005+:LG\u000fC\u0004Dy\u0005\u0005\t\u0019A\u001c\u0002\u0007a$\u0013\u0007\u0003\u0004F\u0001\u0001\u0006KaN\u0001\u0005[\u0006\u0004\b\u0005C\u0003H\u0001\u0011\u0005\u0001*\u0001\bva\u0012\fG/Z%g\u001d\u0016,G-\u001a3\u0015\u0007%ce\n\u0005\u0002\u000f\u0015&\u00111j\u0004\u0002\b\u0005>|G.Z1o\u0011\u0015ie\t1\u0001\u001c\u0003\u0005\u0001\b\"B(G\u0001\u0004!\u0013!\u0001<\t\u000bE\u0003A\u0011\u0001*\u0002\u000bI,7/\u001a;\u0015\u0005}\u001a\u0006\"B'Q\u0001\u0004Y\u0002\"B+\u0001\t\u00032\u0016aA4fiR\u0011qK\u0017\t\u0004\u001da#\u0013BA-\u0010\u0005\u0019y\u0005\u000f^5p]\")Q\n\u0016a\u00017!)A\f\u0001C!;\u0006AA\u0005\u001d7vg\u0012*\u0017\u000f\u0006\u0002_?6\t\u0001\u0001C\u0003a7\u0002\u0007\u0011-\u0001\u0002lmB!aBY\u000e%\u0013\t\u0019wB\u0001\u0004UkBdWM\r\u0005\u0006K\u0002!\tEZ\u0001\nI5Lg.^:%KF$\"AX4\t\u000b!$\u0007\u0019A\u000e\u0002\u0007-,\u0017\u0010C\u0003k\u0001\u0011\u00053.\u0001\u0005ji\u0016\u0014\u0018\r^8s+\u0005a\u0007cA7oC6\tq#\u0003\u0002p/\tA\u0011\n^3sCR|'\u000fC\u0003r\u0001\u0011\u0005!/\u0001\niC:$G.\u001a)mCf,'\u000fT8h_V$HCA t\u0011\u0015!\b\u000f1\u0001v\u0003\t)g\u000fE\u0002w\u0003;q1a^A\f\u001d\rA\u0018\u0011\u0003\b\u0004s\u0006-ab\u0001>\u0002\u00069\u001910!\u0001\u000f\u0005q|X\"A?\u000b\u0005yT\u0011A\u0002\u001fs_>$h(C\u0001\n\u0013\r\t\u0019\u0001C\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\u0011\t9!!\u0003\u0002\u0007\u0019lGNC\u0002\u0002\u0004!IA!!\u0004\u0002\u0010\u000511m\\7n_:TA!a\u0002\u0002\n%!\u00111CA\u000b\u0003%9\u0017-\\3fm\u0016tGO\u0003\u0003\u0002\u000e\u0005=\u0011\u0002BA\r\u00037\t1\u0002\u00157bs\u0016\u0014XI^3oi*!\u00111CA\u000b\u0013\u0011\ty\"!\t\u0003)Ac\u0017-_3s\u0019><w-\u001a3PkR,e/\u001a8u\u0015\u0011\tI\"a\u0007)\u0007A\f)\u0003\u0005\u0003\u0002(\u00055RBAA\u0015\u0015\u0011\tY#!\u0006\u0002\u0019\u00154XM\u001c;iC:$G.\u001a:\n\t\u0005=\u0012\u0011\u0006\u0002\u000f'V\u00147o\u0019:jE\u0016,e/\u001a8u\u0011\u001d\t\u0019\u0004\u0001C\u0001\u0003k\tA\u0004[1oI2,\u0007\u000b\\1zKJ\u001c\u0005.\u00198hK\u0012$\u0015.\\3og&|g\u000eF\u0002@\u0003oAq\u0001^A\u0019\u0001\u0004\tI\u0004E\u0002w\u0003wIA!!\u0010\u0002\"\tY\u0002\u000b\\1zKJ\u001c\u0005.\u00198hK\u0012$\u0015.\\3og&|g.\u0012<f]RDC!!\r\u0002&!9\u00111\t\u0001\u0005\u0002\u0005\u0015\u0013a\u00055b]\u0012dW\r\u00157bs\u0016\u0014(+Z:qC^tGcA \u0002H!9A/!\u0011A\u0002\u0005%\u0003c\u0001<\u0002L%!\u0011QJA\u0011\u0005I\u0001F.Y=feJ+7\u000f]1x]\u00163XM\u001c;)\t\u0005\u0005\u0013Q\u0005")
public class PlayerCache<T> implements Map<EntityPlayer, T>
{
    private scala.collection.immutable.Map<EntityPlayer, T> map;
    
    public Map<EntityPlayer, T> empty() {
        return (Map<EntityPlayer, T>)Map$class.empty((Map)this);
    }
    
    public Map<EntityPlayer, T> seq() {
        return (Map<EntityPlayer, T>)Map$class.seq((Map)this);
    }
    
    public Map<EntityPlayer, T> withDefault(final Function1<EntityPlayer, T> d) {
        return (Map<EntityPlayer, T>)Map$class.withDefault((Map)this, (Function1)d);
    }
    
    public Map<EntityPlayer, T> withDefaultValue(final T d) {
        return (Map<EntityPlayer, T>)Map$class.withDefaultValue((Map)this, (Object)d);
    }
    
    public Builder<Tuple2<EntityPlayer, T>, Map<EntityPlayer, T>> newBuilder() {
        return (Builder<Tuple2<EntityPlayer, T>, Map<EntityPlayer, T>>)MapLike$class.newBuilder((MapLike)this);
    }
    
    public Combiner<Tuple2<EntityPlayer, T>, ParMap<EntityPlayer, T>> parCombiner() {
        return (Combiner<Tuple2<EntityPlayer, T>, ParMap<EntityPlayer, T>>)MapLike$class.parCombiner((MapLike)this);
    }
    
    public Option put(final Object key, final Object value) {
        return MapLike$class.put((MapLike)this, key, value);
    }
    
    public void update(final Object key, final Object value) {
        MapLike$class.update((MapLike)this, key, value);
    }
    
    public Map updated(final Object key, final Object value) {
        return MapLike$class.updated((MapLike)this, key, value);
    }
    
    public <B1> Map<EntityPlayer, B1> $plus(final Tuple2<EntityPlayer, B1> kv) {
        return (Map<EntityPlayer, B1>)MapLike$class.$plus((MapLike)this, (Tuple2)kv);
    }
    
    public <B1> Map<EntityPlayer, B1> $plus(final Tuple2<EntityPlayer, B1> elem1, final Tuple2<EntityPlayer, B1> elem2, final Seq<Tuple2<EntityPlayer, B1>> elems) {
        return (Map<EntityPlayer, B1>)MapLike$class.$plus((MapLike)this, (Tuple2)elem1, (Tuple2)elem2, (Seq)elems);
    }
    
    public <B1> Map<EntityPlayer, B1> $plus$plus(final GenTraversableOnce<Tuple2<EntityPlayer, B1>> xs) {
        return (Map<EntityPlayer, B1>)MapLike$class.$plus$plus((MapLike)this, (GenTraversableOnce)xs);
    }
    
    public Option remove(final Object key) {
        return MapLike$class.remove((MapLike)this, key);
    }
    
    public Map $minus(final Object key) {
        return MapLike$class.$minus((MapLike)this, key);
    }
    
    public void clear() {
        MapLike$class.clear((MapLike)this);
    }
    
    public Object getOrElseUpdate(final Object key, final Function0 op) {
        return MapLike$class.getOrElseUpdate((MapLike)this, key, op);
    }
    
    public MapLike<EntityPlayer, T, Map<EntityPlayer, T>> transform(final Function2<EntityPlayer, T, T> f) {
        return (MapLike<EntityPlayer, T, Map<EntityPlayer, T>>)MapLike$class.transform((MapLike)this, (Function2)f);
    }
    
    public MapLike<EntityPlayer, T, Map<EntityPlayer, T>> retain(final Function2<EntityPlayer, T, Object> p) {
        return (MapLike<EntityPlayer, T, Map<EntityPlayer, T>>)MapLike$class.retain((MapLike)this, (Function2)p);
    }
    
    public Map<EntityPlayer, T> clone() {
        return (Map<EntityPlayer, T>)MapLike$class.clone((MapLike)this);
    }
    
    public Map<EntityPlayer, T> result() {
        return (Map<EntityPlayer, T>)MapLike$class.result((MapLike)this);
    }
    
    public Map $minus(final Object elem1, final Object elem2, final Seq elems) {
        return MapLike$class.$minus((MapLike)this, elem1, elem2, elems);
    }
    
    public Map<EntityPlayer, T> $minus$minus(final GenTraversableOnce<EntityPlayer> xs) {
        return (Map<EntityPlayer, T>)MapLike$class.$minus$minus((MapLike)this, (GenTraversableOnce)xs);
    }
    
    public Shrinkable $minus$eq(final Object elem1, final Object elem2, final Seq elems) {
        return Shrinkable$class.$minus$eq((Shrinkable)this, elem1, elem2, elems);
    }
    
    public Shrinkable<EntityPlayer> $minus$minus$eq(final TraversableOnce<EntityPlayer> xs) {
        return (Shrinkable<EntityPlayer>)Shrinkable$class.$minus$minus$eq((Shrinkable)this, (TraversableOnce)xs);
    }
    
    public void sizeHint(final int size) {
        Builder$class.sizeHint((Builder)this, size);
    }
    
    public void sizeHint(final TraversableLike<?, ?> coll) {
        Builder$class.sizeHint((Builder)this, (TraversableLike)coll);
    }
    
    public void sizeHint(final TraversableLike<?, ?> coll, final int delta) {
        Builder$class.sizeHint((Builder)this, (TraversableLike)coll, delta);
    }
    
    public void sizeHintBounded(final int size, final TraversableLike<?, ?> boundingColl) {
        Builder$class.sizeHintBounded((Builder)this, size, (TraversableLike)boundingColl);
    }
    
    public <NewTo> Builder<Tuple2<EntityPlayer, T>, NewTo> mapResult(final Function1<Map<EntityPlayer, T>, NewTo> f) {
        return (Builder<Tuple2<EntityPlayer, T>, NewTo>)Builder$class.mapResult((Builder)this, (Function1)f);
    }
    
    public Growable $plus$eq(final Object elem1, final Object elem2, final Seq elems) {
        return Growable$class.$plus$eq((Growable)this, elem1, elem2, elems);
    }
    
    public Growable<Tuple2<EntityPlayer, T>> $plus$plus$eq(final TraversableOnce<Tuple2<EntityPlayer, T>> xs) {
        return (Growable<Tuple2<EntityPlayer, T>>)Growable$class.$plus$plus$eq((Growable)this, (TraversableOnce)xs);
    }
    
    public boolean isEmpty() {
        return scala.collection.MapLike$class.isEmpty((scala.collection.MapLike)this);
    }
    
    public Object getOrElse(final Object key, final Function0 default) {
        return scala.collection.MapLike$class.getOrElse((scala.collection.MapLike)this, key, default);
    }
    
    public Object apply(final Object key) {
        return scala.collection.MapLike$class.apply((scala.collection.MapLike)this, key);
    }
    
    public boolean contains(final Object key) {
        return scala.collection.MapLike$class.contains((scala.collection.MapLike)this, key);
    }
    
    public boolean isDefinedAt(final Object key) {
        return scala.collection.MapLike$class.isDefinedAt((scala.collection.MapLike)this, key);
    }
    
    public Set<EntityPlayer> keySet() {
        return (Set<EntityPlayer>)scala.collection.MapLike$class.keySet((scala.collection.MapLike)this);
    }
    
    public Iterator<EntityPlayer> keysIterator() {
        return (Iterator<EntityPlayer>)scala.collection.MapLike$class.keysIterator((scala.collection.MapLike)this);
    }
    
    public Iterable<EntityPlayer> keys() {
        return (Iterable<EntityPlayer>)scala.collection.MapLike$class.keys((scala.collection.MapLike)this);
    }
    
    public Iterable<T> values() {
        return (Iterable<T>)scala.collection.MapLike$class.values((scala.collection.MapLike)this);
    }
    
    public Iterator<T> valuesIterator() {
        return (Iterator<T>)scala.collection.MapLike$class.valuesIterator((scala.collection.MapLike)this);
    }
    
    public Object default(final Object key) {
        return scala.collection.MapLike$class.default((scala.collection.MapLike)this, key);
    }
    
    public scala.collection.Map<EntityPlayer, T> filterKeys(final Function1<EntityPlayer, Object> p) {
        return (scala.collection.Map<EntityPlayer, T>)scala.collection.MapLike$class.filterKeys((scala.collection.MapLike)this, (Function1)p);
    }
    
    public <C> scala.collection.Map<EntityPlayer, C> mapValues(final Function1<T, C> f) {
        return (scala.collection.Map<EntityPlayer, C>)scala.collection.MapLike$class.mapValues((scala.collection.MapLike)this, (Function1)f);
    }
    
    public scala.collection.Map filterNot(final Function1 p) {
        return scala.collection.MapLike$class.filterNot((scala.collection.MapLike)this, p);
    }
    
    public Seq<Tuple2<EntityPlayer, T>> toSeq() {
        return (Seq<Tuple2<EntityPlayer, T>>)scala.collection.MapLike$class.toSeq((scala.collection.MapLike)this);
    }
    
    public <C> Buffer<C> toBuffer() {
        return (Buffer<C>)scala.collection.MapLike$class.toBuffer((scala.collection.MapLike)this);
    }
    
    public StringBuilder addString(final StringBuilder b, final String start, final String sep, final String end) {
        return scala.collection.MapLike$class.addString((scala.collection.MapLike)this, b, start, sep, end);
    }
    
    public String stringPrefix() {
        return scala.collection.MapLike$class.stringPrefix((scala.collection.MapLike)this);
    }
    
    @Override
    public String toString() {
        return scala.collection.MapLike$class.toString((scala.collection.MapLike)this);
    }
    
    public <A1 extends EntityPlayer, B1> PartialFunction<A1, B1> orElse(final PartialFunction<A1, B1> that) {
        return (PartialFunction<A1, B1>)PartialFunction$class.orElse((PartialFunction)this, (PartialFunction)that);
    }
    
    public <C> PartialFunction<EntityPlayer, C> andThen(final Function1<T, C> k) {
        return (PartialFunction<EntityPlayer, C>)PartialFunction$class.andThen((PartialFunction)this, (Function1)k);
    }
    
    public Function1<EntityPlayer, Option<T>> lift() {
        return (Function1<EntityPlayer, Option<T>>)PartialFunction$class.lift((PartialFunction)this);
    }
    
    public Object applyOrElse(final Object x, final Function1 default) {
        return PartialFunction$class.applyOrElse((PartialFunction)this, x, default);
    }
    
    public <U> Function1<EntityPlayer, Object> runWith(final Function1<T, U> action) {
        return (Function1<EntityPlayer, Object>)PartialFunction$class.runWith((PartialFunction)this, (Function1)action);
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
    
    public <A> Function1<A, T> compose(final Function1<A, EntityPlayer> g) {
        return (Function1<A, T>)Function1$class.compose((Function1)this, (Function1)g);
    }
    
    @Override
    public int hashCode() {
        return GenMapLike$class.hashCode((GenMapLike)this);
    }
    
    @Override
    public boolean equals(final Object that) {
        return GenMapLike$class.equals((GenMapLike)this, that);
    }
    
    public GenericCompanion<scala.collection.mutable.Iterable> companion() {
        return (GenericCompanion<scala.collection.mutable.Iterable>)Iterable$class.companion((scala.collection.mutable.Iterable)this);
    }
    
    public Iterable<Tuple2<EntityPlayer, T>> thisCollection() {
        return (Iterable<Tuple2<EntityPlayer, T>>)IterableLike$class.thisCollection((IterableLike)this);
    }
    
    public Iterable toCollection(final Object repr) {
        return IterableLike$class.toCollection((IterableLike)this, repr);
    }
    
    public <U> void foreach(final Function1<Tuple2<EntityPlayer, T>, U> f) {
        IterableLike$class.foreach((IterableLike)this, (Function1)f);
    }
    
    public boolean forall(final Function1<Tuple2<EntityPlayer, T>, Object> p) {
        return IterableLike$class.forall((IterableLike)this, (Function1)p);
    }
    
    public boolean exists(final Function1<Tuple2<EntityPlayer, T>, Object> p) {
        return IterableLike$class.exists((IterableLike)this, (Function1)p);
    }
    
    public Option<Tuple2<EntityPlayer, T>> find(final Function1<Tuple2<EntityPlayer, T>, Object> p) {
        return (Option<Tuple2<EntityPlayer, T>>)IterableLike$class.find((IterableLike)this, (Function1)p);
    }
    
    public <B> B foldRight(final B z, final Function2<Tuple2<EntityPlayer, T>, B, B> op) {
        return (B)IterableLike$class.foldRight((IterableLike)this, (Object)z, (Function2)op);
    }
    
    public <B> B reduceRight(final Function2<Tuple2<EntityPlayer, T>, B, B> op) {
        return (B)IterableLike$class.reduceRight((IterableLike)this, (Function2)op);
    }
    
    public Iterable<Tuple2<EntityPlayer, T>> toIterable() {
        return (Iterable<Tuple2<EntityPlayer, T>>)IterableLike$class.toIterable((IterableLike)this);
    }
    
    public Iterator<Tuple2<EntityPlayer, T>> toIterator() {
        return (Iterator<Tuple2<EntityPlayer, T>>)IterableLike$class.toIterator((IterableLike)this);
    }
    
    public Object head() {
        return IterableLike$class.head((IterableLike)this);
    }
    
    public Object slice(final int from, final int until) {
        return IterableLike$class.slice((IterableLike)this, from, until);
    }
    
    public Object take(final int n) {
        return IterableLike$class.take((IterableLike)this, n);
    }
    
    public Object drop(final int n) {
        return IterableLike$class.drop((IterableLike)this, n);
    }
    
    public Object takeWhile(final Function1 p) {
        return IterableLike$class.takeWhile((IterableLike)this, p);
    }
    
    public Iterator<Map<EntityPlayer, T>> grouped(final int size) {
        return (Iterator<Map<EntityPlayer, T>>)IterableLike$class.grouped((IterableLike)this, size);
    }
    
    public Iterator<Map<EntityPlayer, T>> sliding(final int size) {
        return (Iterator<Map<EntityPlayer, T>>)IterableLike$class.sliding((IterableLike)this, size);
    }
    
    public Iterator<Map<EntityPlayer, T>> sliding(final int size, final int step) {
        return (Iterator<Map<EntityPlayer, T>>)IterableLike$class.sliding((IterableLike)this, size, step);
    }
    
    public Object takeRight(final int n) {
        return IterableLike$class.takeRight((IterableLike)this, n);
    }
    
    public Object dropRight(final int n) {
        return IterableLike$class.dropRight((IterableLike)this, n);
    }
    
    public <B> void copyToArray(final Object xs, final int start, final int len) {
        IterableLike$class.copyToArray((IterableLike)this, xs, start, len);
    }
    
    public <A1, B, That> That zip(final GenIterable<B> that, final CanBuildFrom<Map<EntityPlayer, T>, Tuple2<A1, B>, That> bf) {
        return (That)IterableLike$class.zip((IterableLike)this, (GenIterable)that, (CanBuildFrom)bf);
    }
    
    public <B, A1, That> That zipAll(final GenIterable<B> that, final A1 thisElem, final B thatElem, final CanBuildFrom<Map<EntityPlayer, T>, Tuple2<A1, B>, That> bf) {
        return (That)IterableLike$class.zipAll((IterableLike)this, (GenIterable)that, (Object)thisElem, (Object)thatElem, (CanBuildFrom)bf);
    }
    
    public <A1, That> That zipWithIndex(final CanBuildFrom<Map<EntityPlayer, T>, Tuple2<A1, Object>, That> bf) {
        return (That)IterableLike$class.zipWithIndex((IterableLike)this, (CanBuildFrom)bf);
    }
    
    public <B> boolean sameElements(final GenIterable<B> that) {
        return IterableLike$class.sameElements((IterableLike)this, (GenIterable)that);
    }
    
    public Stream<Tuple2<EntityPlayer, T>> toStream() {
        return (Stream<Tuple2<EntityPlayer, T>>)IterableLike$class.toStream((IterableLike)this);
    }
    
    public boolean canEqual(final Object that) {
        return IterableLike$class.canEqual((IterableLike)this, that);
    }
    
    public Object view() {
        return IterableLike$class.view((IterableLike)this);
    }
    
    public IterableView<Tuple2<EntityPlayer, T>, Map<EntityPlayer, T>> view(final int from, final int until) {
        return (IterableView<Tuple2<EntityPlayer, T>, Map<EntityPlayer, T>>)IterableLike$class.view((IterableLike)this, from, until);
    }
    
    public <B> Builder<B, scala.collection.mutable.Iterable<B>> genericBuilder() {
        return (Builder<B, scala.collection.mutable.Iterable<B>>)GenericTraversableTemplate$class.genericBuilder((GenericTraversableTemplate)this);
    }
    
    public <A1, A2> Tuple2<scala.collection.mutable.Iterable<A1>, scala.collection.mutable.Iterable<A2>> unzip(final Function1<Tuple2<EntityPlayer, T>, Tuple2<A1, A2>> asPair) {
        return (Tuple2<scala.collection.mutable.Iterable<A1>, scala.collection.mutable.Iterable<A2>>)GenericTraversableTemplate$class.unzip((GenericTraversableTemplate)this, (Function1)asPair);
    }
    
    public <A1, A2, A3> Tuple3<scala.collection.mutable.Iterable<A1>, scala.collection.mutable.Iterable<A2>, scala.collection.mutable.Iterable<A3>> unzip3(final Function1<Tuple2<EntityPlayer, T>, Tuple3<A1, A2, A3>> asTriple) {
        return (Tuple3<scala.collection.mutable.Iterable<A1>, scala.collection.mutable.Iterable<A2>, scala.collection.mutable.Iterable<A3>>)GenericTraversableTemplate$class.unzip3((GenericTraversableTemplate)this, (Function1)asTriple);
    }
    
    public GenTraversable flatten(final Function1 asTraversable) {
        return GenericTraversableTemplate$class.flatten((GenericTraversableTemplate)this, asTraversable);
    }
    
    public GenTraversable transpose(final Function1 asTraversable) {
        return GenericTraversableTemplate$class.transpose((GenericTraversableTemplate)this, asTraversable);
    }
    
    public Object repr() {
        return TraversableLike$class.repr((TraversableLike)this);
    }
    
    public final boolean isTraversableAgain() {
        return TraversableLike$class.isTraversableAgain((TraversableLike)this);
    }
    
    public boolean hasDefiniteSize() {
        return TraversableLike$class.hasDefiniteSize((TraversableLike)this);
    }
    
    public <B, That> That $plus$plus(final GenTraversableOnce<B> that, final CanBuildFrom<Map<EntityPlayer, T>, B, That> bf) {
        return (That)TraversableLike$class.$plus$plus((TraversableLike)this, (GenTraversableOnce)that, (CanBuildFrom)bf);
    }
    
    public <B, That> That $plus$plus$colon(final TraversableOnce<B> that, final CanBuildFrom<Map<EntityPlayer, T>, B, That> bf) {
        return (That)TraversableLike$class.$plus$plus$colon((TraversableLike)this, (TraversableOnce)that, (CanBuildFrom)bf);
    }
    
    public <B, That> That $plus$plus$colon(final Traversable<B> that, final CanBuildFrom<Map<EntityPlayer, T>, B, That> bf) {
        return (That)TraversableLike$class.$plus$plus$colon((TraversableLike)this, (Traversable)that, (CanBuildFrom)bf);
    }
    
    public <B, That> That map(final Function1<Tuple2<EntityPlayer, T>, B> f, final CanBuildFrom<Map<EntityPlayer, T>, B, That> bf) {
        return (That)TraversableLike$class.map((TraversableLike)this, (Function1)f, (CanBuildFrom)bf);
    }
    
    public <B, That> That flatMap(final Function1<Tuple2<EntityPlayer, T>, GenTraversableOnce<B>> f, final CanBuildFrom<Map<EntityPlayer, T>, B, That> bf) {
        return (That)TraversableLike$class.flatMap((TraversableLike)this, (Function1)f, (CanBuildFrom)bf);
    }
    
    public Object filter(final Function1 p) {
        return TraversableLike$class.filter((TraversableLike)this, p);
    }
    
    public <B, That> That collect(final PartialFunction<Tuple2<EntityPlayer, T>, B> pf, final CanBuildFrom<Map<EntityPlayer, T>, B, That> bf) {
        return (That)TraversableLike$class.collect((TraversableLike)this, (PartialFunction)pf, (CanBuildFrom)bf);
    }
    
    public Tuple2<Map<EntityPlayer, T>, Map<EntityPlayer, T>> partition(final Function1<Tuple2<EntityPlayer, T>, Object> p) {
        return (Tuple2<Map<EntityPlayer, T>, Map<EntityPlayer, T>>)TraversableLike$class.partition((TraversableLike)this, (Function1)p);
    }
    
    public <K> scala.collection.immutable.Map<K, Map<EntityPlayer, T>> groupBy(final Function1<Tuple2<EntityPlayer, T>, K> f) {
        return (scala.collection.immutable.Map<K, Map<EntityPlayer, T>>)TraversableLike$class.groupBy((TraversableLike)this, (Function1)f);
    }
    
    public <B, That> That scan(final B z, final Function2<B, B, B> op, final CanBuildFrom<Map<EntityPlayer, T>, B, That> cbf) {
        return (That)TraversableLike$class.scan((TraversableLike)this, (Object)z, (Function2)op, (CanBuildFrom)cbf);
    }
    
    public <B, That> That scanLeft(final B z, final Function2<B, Tuple2<EntityPlayer, T>, B> op, final CanBuildFrom<Map<EntityPlayer, T>, B, That> bf) {
        return (That)TraversableLike$class.scanLeft((TraversableLike)this, (Object)z, (Function2)op, (CanBuildFrom)bf);
    }
    
    public <B, That> That scanRight(final B z, final Function2<Tuple2<EntityPlayer, T>, B, B> op, final CanBuildFrom<Map<EntityPlayer, T>, B, That> bf) {
        return (That)TraversableLike$class.scanRight((TraversableLike)this, (Object)z, (Function2)op, (CanBuildFrom)bf);
    }
    
    public Option<Tuple2<EntityPlayer, T>> headOption() {
        return (Option<Tuple2<EntityPlayer, T>>)TraversableLike$class.headOption((TraversableLike)this);
    }
    
    public Object tail() {
        return TraversableLike$class.tail((TraversableLike)this);
    }
    
    public Object last() {
        return TraversableLike$class.last((TraversableLike)this);
    }
    
    public Option<Tuple2<EntityPlayer, T>> lastOption() {
        return (Option<Tuple2<EntityPlayer, T>>)TraversableLike$class.lastOption((TraversableLike)this);
    }
    
    public Object init() {
        return TraversableLike$class.init((TraversableLike)this);
    }
    
    public Object sliceWithKnownDelta(final int from, final int until, final int delta) {
        return TraversableLike$class.sliceWithKnownDelta((TraversableLike)this, from, until, delta);
    }
    
    public Object sliceWithKnownBound(final int from, final int until) {
        return TraversableLike$class.sliceWithKnownBound((TraversableLike)this, from, until);
    }
    
    public Object dropWhile(final Function1 p) {
        return TraversableLike$class.dropWhile((TraversableLike)this, p);
    }
    
    public Tuple2<Map<EntityPlayer, T>, Map<EntityPlayer, T>> span(final Function1<Tuple2<EntityPlayer, T>, Object> p) {
        return (Tuple2<Map<EntityPlayer, T>, Map<EntityPlayer, T>>)TraversableLike$class.span((TraversableLike)this, (Function1)p);
    }
    
    public Tuple2<Map<EntityPlayer, T>, Map<EntityPlayer, T>> splitAt(final int n) {
        return (Tuple2<Map<EntityPlayer, T>, Map<EntityPlayer, T>>)TraversableLike$class.splitAt((TraversableLike)this, n);
    }
    
    public Iterator<Map<EntityPlayer, T>> tails() {
        return (Iterator<Map<EntityPlayer, T>>)TraversableLike$class.tails((TraversableLike)this);
    }
    
    public Iterator<Map<EntityPlayer, T>> inits() {
        return (Iterator<Map<EntityPlayer, T>>)TraversableLike$class.inits((TraversableLike)this);
    }
    
    public Traversable<Tuple2<EntityPlayer, T>> toTraversable() {
        return (Traversable<Tuple2<EntityPlayer, T>>)TraversableLike$class.toTraversable((TraversableLike)this);
    }
    
    public <Col> Col to(final CanBuildFrom<Nothing$, Tuple2<EntityPlayer, T>, Col> cbf) {
        return (Col)TraversableLike$class.to((TraversableLike)this, (CanBuildFrom)cbf);
    }
    
    public FilterMonadic<Tuple2<EntityPlayer, T>, Map<EntityPlayer, T>> withFilter(final Function1<Tuple2<EntityPlayer, T>, Object> p) {
        return (FilterMonadic<Tuple2<EntityPlayer, T>, Map<EntityPlayer, T>>)TraversableLike$class.withFilter((TraversableLike)this, (Function1)p);
    }
    
    public Parallel par() {
        return Parallelizable$class.par((Parallelizable)this);
    }
    
    public List<Tuple2<EntityPlayer, T>> reversed() {
        return (List<Tuple2<EntityPlayer, T>>)TraversableOnce$class.reversed((TraversableOnce)this);
    }
    
    public int size() {
        return TraversableOnce$class.size((TraversableOnce)this);
    }
    
    public boolean nonEmpty() {
        return TraversableOnce$class.nonEmpty((TraversableOnce)this);
    }
    
    public int count(final Function1<Tuple2<EntityPlayer, T>, Object> p) {
        return TraversableOnce$class.count((TraversableOnce)this, (Function1)p);
    }
    
    public <B> Option<B> collectFirst(final PartialFunction<Tuple2<EntityPlayer, T>, B> pf) {
        return (Option<B>)TraversableOnce$class.collectFirst((TraversableOnce)this, (PartialFunction)pf);
    }
    
    public <B> B $div$colon(final B z, final Function2<B, Tuple2<EntityPlayer, T>, B> op) {
        return (B)TraversableOnce$class.$div$colon((TraversableOnce)this, (Object)z, (Function2)op);
    }
    
    public <B> B $colon$bslash(final B z, final Function2<Tuple2<EntityPlayer, T>, B, B> op) {
        return (B)TraversableOnce$class.$colon$bslash((TraversableOnce)this, (Object)z, (Function2)op);
    }
    
    public <B> B foldLeft(final B z, final Function2<B, Tuple2<EntityPlayer, T>, B> op) {
        return (B)TraversableOnce$class.foldLeft((TraversableOnce)this, (Object)z, (Function2)op);
    }
    
    public <B> B reduceLeft(final Function2<B, Tuple2<EntityPlayer, T>, B> op) {
        return (B)TraversableOnce$class.reduceLeft((TraversableOnce)this, (Function2)op);
    }
    
    public <B> Option<B> reduceLeftOption(final Function2<B, Tuple2<EntityPlayer, T>, B> op) {
        return (Option<B>)TraversableOnce$class.reduceLeftOption((TraversableOnce)this, (Function2)op);
    }
    
    public <B> Option<B> reduceRightOption(final Function2<Tuple2<EntityPlayer, T>, B, B> op) {
        return (Option<B>)TraversableOnce$class.reduceRightOption((TraversableOnce)this, (Function2)op);
    }
    
    public <A1> A1 reduce(final Function2<A1, A1, A1> op) {
        return (A1)TraversableOnce$class.reduce((TraversableOnce)this, (Function2)op);
    }
    
    public <A1> Option<A1> reduceOption(final Function2<A1, A1, A1> op) {
        return (Option<A1>)TraversableOnce$class.reduceOption((TraversableOnce)this, (Function2)op);
    }
    
    public <A1> A1 fold(final A1 z, final Function2<A1, A1, A1> op) {
        return (A1)TraversableOnce$class.fold((TraversableOnce)this, (Object)z, (Function2)op);
    }
    
    public <B> B aggregate(final Function0<B> z, final Function2<B, Tuple2<EntityPlayer, T>, B> seqop, final Function2<B, B, B> combop) {
        return (B)TraversableOnce$class.aggregate((TraversableOnce)this, (Function0)z, (Function2)seqop, (Function2)combop);
    }
    
    public <B> B sum(final Numeric<B> num) {
        return (B)TraversableOnce$class.sum((TraversableOnce)this, (Numeric)num);
    }
    
    public <B> B product(final Numeric<B> num) {
        return (B)TraversableOnce$class.product((TraversableOnce)this, (Numeric)num);
    }
    
    public Object min(final Ordering cmp) {
        return TraversableOnce$class.min((TraversableOnce)this, cmp);
    }
    
    public Object max(final Ordering cmp) {
        return TraversableOnce$class.max((TraversableOnce)this, cmp);
    }
    
    public Object maxBy(final Function1 f, final Ordering cmp) {
        return TraversableOnce$class.maxBy((TraversableOnce)this, f, cmp);
    }
    
    public Object minBy(final Function1 f, final Ordering cmp) {
        return TraversableOnce$class.minBy((TraversableOnce)this, f, cmp);
    }
    
    public <B> void copyToBuffer(final Buffer<B> dest) {
        TraversableOnce$class.copyToBuffer((TraversableOnce)this, (Buffer)dest);
    }
    
    public <B> void copyToArray(final Object xs, final int start) {
        TraversableOnce$class.copyToArray((TraversableOnce)this, xs, start);
    }
    
    public <B> void copyToArray(final Object xs) {
        TraversableOnce$class.copyToArray((TraversableOnce)this, xs);
    }
    
    public <B> Object toArray(final ClassTag<B> evidence$1) {
        return TraversableOnce$class.toArray((TraversableOnce)this, (ClassTag)evidence$1);
    }
    
    public List<Tuple2<EntityPlayer, T>> toList() {
        return (List<Tuple2<EntityPlayer, T>>)TraversableOnce$class.toList((TraversableOnce)this);
    }
    
    public IndexedSeq<Tuple2<EntityPlayer, T>> toIndexedSeq() {
        return (IndexedSeq<Tuple2<EntityPlayer, T>>)TraversableOnce$class.toIndexedSeq((TraversableOnce)this);
    }
    
    public <B> scala.collection.immutable.Set<B> toSet() {
        return (scala.collection.immutable.Set<B>)TraversableOnce$class.toSet((TraversableOnce)this);
    }
    
    public Vector<Tuple2<EntityPlayer, T>> toVector() {
        return (Vector<Tuple2<EntityPlayer, T>>)TraversableOnce$class.toVector((TraversableOnce)this);
    }
    
    public <T, U> scala.collection.immutable.Map<T, U> toMap(final Predef.less<Tuple2<EntityPlayer, T>, Tuple2<T, U>> ev) {
        return (scala.collection.immutable.Map<T, U>)TraversableOnce$class.toMap((TraversableOnce)this, (Predef.less)ev);
    }
    
    public String mkString(final String start, final String sep, final String end) {
        return TraversableOnce$class.mkString((TraversableOnce)this, start, sep, end);
    }
    
    public String mkString(final String sep) {
        return TraversableOnce$class.mkString((TraversableOnce)this, sep);
    }
    
    public String mkString() {
        return TraversableOnce$class.mkString((TraversableOnce)this);
    }
    
    public StringBuilder addString(final StringBuilder b, final String sep) {
        return TraversableOnce$class.addString((TraversableOnce)this, b, sep);
    }
    
    public StringBuilder addString(final StringBuilder b) {
        return TraversableOnce$class.addString((TraversableOnce)this, b);
    }
    
    public scala.collection.immutable.Map<EntityPlayer, T> map() {
        return this.map;
    }
    
    public void map_$eq(final scala.collection.immutable.Map<EntityPlayer, T> x$1) {
        this.map = x$1;
    }
    
    public boolean updateIfNeeded(final EntityPlayer p, final T v) {
        boolean b;
        if (this.map().get((Object)p).contains((Object)v)) {
            b = false;
        }
        else {
            this.map_$eq((scala.collection.immutable.Map<EntityPlayer, T>)this.map().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)p), (Object)v)));
            b = true;
        }
        return b;
    }
    
    public void reset(final EntityPlayer p) {
        if (this.map().contains((Object)p)) {
            this.map_$eq((scala.collection.immutable.Map<EntityPlayer, T>)this.map().$minus((Object)p));
        }
    }
    
    public Option<T> get(final EntityPlayer p) {
        return (Option<T>)this.map().get((Object)p);
    }
    
    public PlayerCache<T> $plus$eq(final Tuple2<EntityPlayer, T> kv) {
        this.map_$eq((scala.collection.immutable.Map<EntityPlayer, T>)this.map().$plus((Tuple2)kv));
        return this;
    }
    
    public PlayerCache<T> $minus$eq(final EntityPlayer key) {
        this.map_$eq((scala.collection.immutable.Map<EntityPlayer, T>)this.map().$minus((Object)key));
        return this;
    }
    
    public Iterator<Tuple2<EntityPlayer, T>> iterator() {
        return (Iterator<Tuple2<EntityPlayer, T>>)this.map().iterator();
    }
    
    @SubscribeEvent
    public void handlePlayerLogout(final PlayerEvent.PlayerLoggedOutEvent ev) {
        this.reset(ev.player);
    }
    
    @SubscribeEvent
    public void handlePlayerChangedDimension(final PlayerEvent.PlayerChangedDimensionEvent ev) {
        this.reset(ev.player);
    }
    
    @SubscribeEvent
    public void handlePlayerRespawn(final PlayerEvent.PlayerRespawnEvent ev) {
        this.reset(ev.player);
    }
    
    public PlayerCache() {
        TraversableOnce$class.$init$((TraversableOnce)this);
        Parallelizable$class.$init$((Parallelizable)this);
        TraversableLike$class.$init$((TraversableLike)this);
        GenericTraversableTemplate$class.$init$((GenericTraversableTemplate)this);
        GenTraversable$class.$init$((GenTraversable)this);
        Traversable$class.$init$((Traversable)this);
        scala.collection.mutable.Traversable$class.$init$((scala.collection.mutable.Traversable)this);
        GenIterable$class.$init$((GenIterable)this);
        IterableLike$class.$init$((IterableLike)this);
        scala.collection.Iterable$class.$init$((Iterable)this);
        Iterable$class.$init$((scala.collection.mutable.Iterable)this);
        GenMapLike$class.$init$((GenMapLike)this);
        Function1$class.$init$((Function1)this);
        PartialFunction$class.$init$((PartialFunction)this);
        Subtractable$class.$init$((Subtractable)this);
        scala.collection.MapLike$class.$init$((scala.collection.MapLike)this);
        scala.collection.Map$class.$init$((scala.collection.Map)this);
        Growable$class.$init$((Growable)this);
        Builder$class.$init$((Builder)this);
        Shrinkable$class.$init$((Shrinkable)this);
        Cloneable$class.$init$((Cloneable)this);
        MapLike$class.$init$((MapLike)this);
        Map$class.$init$((Map)this);
        this.map = (scala.collection.immutable.Map<EntityPlayer, T>)Predef$.MODULE$.Map().empty();
        BdLib$.MODULE$.onServerStarting().listen((scala.Function1<FMLServerStartingEvent, BoxedUnit>)new PlayerCache$$anonfun.PlayerCache$$anonfun$1(this));
        BdLib$.MODULE$.onServerStopping().listen((scala.Function1<FMLServerStoppingEvent, BoxedUnit>)new PlayerCache$$anonfun.PlayerCache$$anonfun$2(this));
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
}
