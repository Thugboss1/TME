// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import net.bdew.lib.gui.Color;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import scala.collection.generic.GenericCompanion;
import scala.collection.GenIterable;
import scala.collection.immutable.Stream;
import scala.collection.IterableView;
import scala.collection.mutable.Builder;
import scala.Tuple3;
import scala.collection.GenTraversable;
import scala.collection.parallel.ParIterable;
import scala.collection.parallel.Combiner;
import scala.collection.TraversableOnce;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterator;
import scala.collection.Traversable;
import scala.runtime.Nothing$;
import scala.collection.generic.CanBuildFrom;
import scala.collection.TraversableView;
import scala.collection.Iterable;
import scala.collection.generic.FilterMonadic;
import scala.collection.Parallel;
import scala.PartialFunction;
import scala.Option;
import scala.Function2;
import scala.Function0;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.Function1;
import scala.reflect.ClassTag;
import scala.collection.immutable.List;
import scala.collection.Seq;
import scala.collection.immutable.IndexedSeq;
import scala.collection.mutable.Buffer;
import scala.collection.immutable.Set;
import scala.collection.immutable.Vector;
import scala.collection.immutable.Map;
import net.bdew.lib.recipes.gencfg.ConfigEntry;
import scala.Tuple2;
import scala.Predef;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0019:Q!\u0001\u0002\t\u0002-\tqBT3uo>\u00148nU3dkJLG/\u001f\u0006\u0003\u0007\u0011\tqA\\3uo>\u00148N\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u00195i\u0011A\u0001\u0004\u0006\u001d\tA\ta\u0004\u0002\u0010\u001d\u0016$xo\u001c:l'\u0016\u001cWO]5usN\u0011Q\u0002\u0005\t\u0003#Yi\u0011A\u0005\u0006\u0003'Q\taaZ3oG\u001a<'BA\u000b\u0005\u0003\u001d\u0011XmY5qKNL!a\u0006\n\u0003\u001b\r{gNZ5h'\u0016\u001cG/[8o\u0011\u0015IR\u0002\"\u0001\u001b\u0003\u0019a\u0014N\\5u}Q\t1\u0002C\u0004\u001d\u001b\u0005\u0005I\u0011B\u000f\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0002=A\u0011q\u0004J\u0007\u0002A)\u0011\u0011EI\u0001\u0005Y\u0006twMC\u0001$\u0003\u0011Q\u0017M^1\n\u0005\u0015\u0002#AB(cU\u0016\u001cG\u000f")
public final class NetworkSecurity
{
    public static StringBuilder addString(final StringBuilder b) {
        return NetworkSecurity$.MODULE$.addString(b);
    }
    
    public static StringBuilder addString(final StringBuilder b, final String sep) {
        return NetworkSecurity$.MODULE$.addString(b, sep);
    }
    
    public static StringBuilder addString(final StringBuilder b, final String start, final String sep, final String end) {
        return NetworkSecurity$.MODULE$.addString(b, start, sep, end);
    }
    
    public static String mkString() {
        return NetworkSecurity$.MODULE$.mkString();
    }
    
    public static String mkString(final String sep) {
        return NetworkSecurity$.MODULE$.mkString(sep);
    }
    
    public static String mkString(final String start, final String sep, final String end) {
        return NetworkSecurity$.MODULE$.mkString(start, sep, end);
    }
    
    public static <T, U> Map<T, U> toMap(final Predef.less<Tuple2<String, ConfigEntry>, Tuple2<T, U>> ev) {
        return NetworkSecurity$.MODULE$.toMap(ev);
    }
    
    public static Vector<Tuple2<String, ConfigEntry>> toVector() {
        return NetworkSecurity$.MODULE$.toVector();
    }
    
    public static <B> Set<B> toSet() {
        return NetworkSecurity$.MODULE$.toSet();
    }
    
    public static <B> Buffer<B> toBuffer() {
        return NetworkSecurity$.MODULE$.toBuffer();
    }
    
    public static IndexedSeq<Tuple2<String, ConfigEntry>> toIndexedSeq() {
        return NetworkSecurity$.MODULE$.toIndexedSeq();
    }
    
    public static Seq<Tuple2<String, ConfigEntry>> toSeq() {
        return NetworkSecurity$.MODULE$.toSeq();
    }
    
    public static List<Tuple2<String, ConfigEntry>> toList() {
        return NetworkSecurity$.MODULE$.toList();
    }
    
    public static Object toArray(final ClassTag evidence$1) {
        return NetworkSecurity$.MODULE$.toArray((scala.reflect.ClassTag<Object>)evidence$1);
    }
    
    public static <B> void copyToArray(final Object xs) {
        NetworkSecurity$.MODULE$.copyToArray(xs);
    }
    
    public static <B> void copyToArray(final Object xs, final int start) {
        NetworkSecurity$.MODULE$.copyToArray(xs, start);
    }
    
    public static <B> void copyToBuffer(final Buffer<B> dest) {
        NetworkSecurity$.MODULE$.copyToBuffer((scala.collection.mutable.Buffer<Object>)dest);
    }
    
    public static Object minBy(final Function1 f, final Ordering cmp) {
        return NetworkSecurity$.MODULE$.minBy(f, cmp);
    }
    
    public static Object maxBy(final Function1 f, final Ordering cmp) {
        return NetworkSecurity$.MODULE$.maxBy(f, cmp);
    }
    
    public static Object max(final Ordering cmp) {
        return NetworkSecurity$.MODULE$.max(cmp);
    }
    
    public static Object min(final Ordering cmp) {
        return NetworkSecurity$.MODULE$.min(cmp);
    }
    
    public static <B> B product(final Numeric<B> num) {
        return NetworkSecurity$.MODULE$.product(num);
    }
    
    public static <B> B sum(final Numeric<B> num) {
        return NetworkSecurity$.MODULE$.sum(num);
    }
    
    public static <B> B aggregate(final Function0<B> z, final Function2<B, Tuple2<String, ConfigEntry>, B> seqop, final Function2<B, B, B> combop) {
        return NetworkSecurity$.MODULE$.aggregate(z, seqop, combop);
    }
    
    public static <A1> A1 fold(final A1 z, final Function2<A1, A1, A1> op) {
        return NetworkSecurity$.MODULE$.fold(z, op);
    }
    
    public static <A1> Option<A1> reduceOption(final Function2<A1, A1, A1> op) {
        return NetworkSecurity$.MODULE$.reduceOption(op);
    }
    
    public static <A1> A1 reduce(final Function2<A1, A1, A1> op) {
        return NetworkSecurity$.MODULE$.reduce(op);
    }
    
    public static <B> Option<B> reduceRightOption(final Function2<Tuple2<String, ConfigEntry>, B, B> op) {
        return NetworkSecurity$.MODULE$.reduceRightOption(op);
    }
    
    public static <B> Option<B> reduceLeftOption(final Function2<B, Tuple2<String, ConfigEntry>, B> op) {
        return NetworkSecurity$.MODULE$.reduceLeftOption(op);
    }
    
    public static <B> B reduceLeft(final Function2<B, Tuple2<String, ConfigEntry>, B> op) {
        return NetworkSecurity$.MODULE$.reduceLeft(op);
    }
    
    public static <B> B foldLeft(final B z, final Function2<B, Tuple2<String, ConfigEntry>, B> op) {
        return NetworkSecurity$.MODULE$.foldLeft(z, op);
    }
    
    public static <B> B $colon$bslash(final B z, final Function2<Tuple2<String, ConfigEntry>, B, B> op) {
        return NetworkSecurity$.MODULE$.$colon$bslash(z, op);
    }
    
    public static <B> B $div$colon(final B z, final Function2<B, Tuple2<String, ConfigEntry>, B> op) {
        return NetworkSecurity$.MODULE$.$div$colon(z, op);
    }
    
    public static <B> Option<B> collectFirst(final PartialFunction<Tuple2<String, ConfigEntry>, B> pf) {
        return NetworkSecurity$.MODULE$.collectFirst(pf);
    }
    
    public static int count(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return NetworkSecurity$.MODULE$.count(p);
    }
    
    public static boolean nonEmpty() {
        return NetworkSecurity$.MODULE$.nonEmpty();
    }
    
    public static int size() {
        return NetworkSecurity$.MODULE$.size();
    }
    
    public static List<Tuple2<String, ConfigEntry>> reversed() {
        return NetworkSecurity$.MODULE$.reversed();
    }
    
    public static Parallel par() {
        return NetworkSecurity$.MODULE$.par();
    }
    
    public static FilterMonadic<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> withFilter(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return NetworkSecurity$.MODULE$.withFilter(p);
    }
    
    public static TraversableView<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> view(final int from, final int until) {
        return (TraversableView<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>>)NetworkSecurity$.MODULE$.view(from, until);
    }
    
    public static Object view() {
        return NetworkSecurity$.MODULE$.view();
    }
    
    public static String stringPrefix() {
        return NetworkSecurity$.MODULE$.stringPrefix();
    }
    
    public static String toString() {
        return NetworkSecurity$.MODULE$.toString();
    }
    
    public static <Col> Col to(final CanBuildFrom<Nothing$, Tuple2<String, ConfigEntry>, Col> cbf) {
        return NetworkSecurity$.MODULE$.to(cbf);
    }
    
    public static Traversable<Tuple2<String, ConfigEntry>> toTraversable() {
        return NetworkSecurity$.MODULE$.toTraversable();
    }
    
    public static Iterator<Iterable<Tuple2<String, ConfigEntry>>> inits() {
        return NetworkSecurity$.MODULE$.inits();
    }
    
    public static Iterator<Iterable<Tuple2<String, ConfigEntry>>> tails() {
        return NetworkSecurity$.MODULE$.tails();
    }
    
    public static Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>> splitAt(final int n) {
        return NetworkSecurity$.MODULE$.splitAt(n);
    }
    
    public static Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>> span(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return NetworkSecurity$.MODULE$.span(p);
    }
    
    public static Object dropWhile(final Function1 p) {
        return NetworkSecurity$.MODULE$.dropWhile(p);
    }
    
    public static Object init() {
        return NetworkSecurity$.MODULE$.init();
    }
    
    public static Option<Tuple2<String, ConfigEntry>> lastOption() {
        return NetworkSecurity$.MODULE$.lastOption();
    }
    
    public static Object last() {
        return NetworkSecurity$.MODULE$.last();
    }
    
    public static Object tail() {
        return NetworkSecurity$.MODULE$.tail();
    }
    
    public static Option<Tuple2<String, ConfigEntry>> headOption() {
        return NetworkSecurity$.MODULE$.headOption();
    }
    
    public static <B, That> That scanRight(final B z, final Function2<Tuple2<String, ConfigEntry>, B, B> op, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return NetworkSecurity$.MODULE$.scanRight(z, op, bf);
    }
    
    public static <B, That> That scanLeft(final B z, final Function2<B, Tuple2<String, ConfigEntry>, B> op, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return NetworkSecurity$.MODULE$.scanLeft(z, op, bf);
    }
    
    public static <B, That> That scan(final B z, final Function2<B, B, B> op, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> cbf) {
        return NetworkSecurity$.MODULE$.scan(z, op, cbf);
    }
    
    public static <K> Map<K, Iterable<Tuple2<String, ConfigEntry>>> groupBy(final Function1<Tuple2<String, ConfigEntry>, K> f) {
        return NetworkSecurity$.MODULE$.groupBy(f);
    }
    
    public static Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>> partition(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return NetworkSecurity$.MODULE$.partition(p);
    }
    
    public static <B, That> That collect(final PartialFunction<Tuple2<String, ConfigEntry>, B> pf, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return NetworkSecurity$.MODULE$.collect((scala.PartialFunction<Tuple2<String, ConfigEntry>, Object>)pf, (scala.collection.generic.CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Object, That>)bf);
    }
    
    public static Object filterNot(final Function1 p) {
        return NetworkSecurity$.MODULE$.filterNot(p);
    }
    
    public static Object filter(final Function1 p) {
        return NetworkSecurity$.MODULE$.filter(p);
    }
    
    public static <B, That> That flatMap(final Function1<Tuple2<String, ConfigEntry>, GenTraversableOnce<B>> f, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return NetworkSecurity$.MODULE$.flatMap((scala.Function1<Tuple2<String, ConfigEntry>, scala.collection.GenTraversableOnce<Object>>)f, (scala.collection.generic.CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Object, That>)bf);
    }
    
    public static <B, That> That map(final Function1<Tuple2<String, ConfigEntry>, B> f, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return NetworkSecurity$.MODULE$.map((scala.Function1<Tuple2<String, ConfigEntry>, Object>)f, (scala.collection.generic.CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Object, That>)bf);
    }
    
    public static <B, That> That $plus$plus$colon(final Traversable<B> that, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return NetworkSecurity$.MODULE$.$plus$plus$colon((scala.collection.Traversable<Object>)that, (scala.collection.generic.CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Object, That>)bf);
    }
    
    public static <B, That> That $plus$plus$colon(final TraversableOnce<B> that, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return NetworkSecurity$.MODULE$.$plus$plus$colon((scala.collection.TraversableOnce<Object>)that, (scala.collection.generic.CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Object, That>)bf);
    }
    
    public static <B, That> That $plus$plus(final GenTraversableOnce<B> that, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return NetworkSecurity$.MODULE$.$plus$plus((scala.collection.GenTraversableOnce<Object>)that, (scala.collection.generic.CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Object, That>)bf);
    }
    
    public static boolean hasDefiniteSize() {
        return NetworkSecurity$.MODULE$.hasDefiniteSize();
    }
    
    public static Combiner<Tuple2<String, ConfigEntry>, ParIterable<Tuple2<String, ConfigEntry>>> parCombiner() {
        return NetworkSecurity$.MODULE$.parCombiner();
    }
    
    public static Traversable toCollection(final Object repr) {
        return NetworkSecurity$.MODULE$.toCollection(repr);
    }
    
    public static Traversable<Tuple2<String, ConfigEntry>> thisCollection() {
        return (Traversable<Tuple2<String, ConfigEntry>>)NetworkSecurity$.MODULE$.thisCollection();
    }
    
    public static boolean isTraversableAgain() {
        return NetworkSecurity$.MODULE$.isTraversableAgain();
    }
    
    public static Object repr() {
        return NetworkSecurity$.MODULE$.repr();
    }
    
    public static GenTraversable transpose(final Function1 asTraversable) {
        return NetworkSecurity$.MODULE$.transpose(asTraversable);
    }
    
    public static GenTraversable flatten(final Function1 asTraversable) {
        return NetworkSecurity$.MODULE$.flatten(asTraversable);
    }
    
    public static <A1, A2, A3> Tuple3<Iterable<A1>, Iterable<A2>, Iterable<A3>> unzip3(final Function1<Tuple2<String, ConfigEntry>, Tuple3<A1, A2, A3>> asTriple) {
        return NetworkSecurity$.MODULE$.unzip3(asTriple);
    }
    
    public static <A1, A2> Tuple2<Iterable<A1>, Iterable<A2>> unzip(final Function1<Tuple2<String, ConfigEntry>, Tuple2<A1, A2>> asPair) {
        return NetworkSecurity$.MODULE$.unzip(asPair);
    }
    
    public static <B> Builder<B, Iterable<B>> genericBuilder() {
        return NetworkSecurity$.MODULE$.genericBuilder();
    }
    
    public static Builder<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> newBuilder() {
        return NetworkSecurity$.MODULE$.newBuilder();
    }
    
    public static Traversable<Tuple2<String, ConfigEntry>> seq() {
        return (Traversable<Tuple2<String, ConfigEntry>>)NetworkSecurity$.MODULE$.seq();
    }
    
    public static IterableView<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> view(final int from, final int until) {
        return NetworkSecurity$.MODULE$.view(from, until);
    }
    
    public static Object view() {
        return NetworkSecurity$.MODULE$.view();
    }
    
    public static boolean canEqual(final Object that) {
        return NetworkSecurity$.MODULE$.canEqual(that);
    }
    
    public static Stream<Tuple2<String, ConfigEntry>> toStream() {
        return NetworkSecurity$.MODULE$.toStream();
    }
    
    public static <B> boolean sameElements(final GenIterable<B> that) {
        return NetworkSecurity$.MODULE$.sameElements((scala.collection.GenIterable<Object>)that);
    }
    
    public static <A1, That> That zipWithIndex(final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Tuple2<A1, Object>, That> bf) {
        return NetworkSecurity$.MODULE$.zipWithIndex((scala.collection.generic.CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, scala.Tuple2<Object, Object>, That>)bf);
    }
    
    public static <B, A1, That> That zipAll(final GenIterable<B> that, final A1 thisElem, final B thatElem, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Tuple2<A1, B>, That> bf) {
        return NetworkSecurity$.MODULE$.zipAll(that, thisElem, thatElem, bf);
    }
    
    public static <A1, B, That> That zip(final GenIterable<B> that, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Tuple2<A1, B>, That> bf) {
        return NetworkSecurity$.MODULE$.zip((scala.collection.GenIterable<Object>)that, (scala.collection.generic.CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, scala.Tuple2<Object, Object>, That>)bf);
    }
    
    public static <B> void copyToArray(final Object xs, final int start, final int len) {
        NetworkSecurity$.MODULE$.copyToArray(xs, start, len);
    }
    
    public static Object dropRight(final int n) {
        return NetworkSecurity$.MODULE$.dropRight(n);
    }
    
    public static Object takeRight(final int n) {
        return NetworkSecurity$.MODULE$.takeRight(n);
    }
    
    public static Iterator<Iterable<Tuple2<String, ConfigEntry>>> sliding(final int size, final int step) {
        return NetworkSecurity$.MODULE$.sliding(size, step);
    }
    
    public static Iterator<Iterable<Tuple2<String, ConfigEntry>>> sliding(final int size) {
        return NetworkSecurity$.MODULE$.sliding(size);
    }
    
    public static Iterator<Iterable<Tuple2<String, ConfigEntry>>> grouped(final int size) {
        return NetworkSecurity$.MODULE$.grouped(size);
    }
    
    public static Object takeWhile(final Function1 p) {
        return NetworkSecurity$.MODULE$.takeWhile(p);
    }
    
    public static Object drop(final int n) {
        return NetworkSecurity$.MODULE$.drop(n);
    }
    
    public static Object take(final int n) {
        return NetworkSecurity$.MODULE$.take(n);
    }
    
    public static Object slice(final int from, final int until) {
        return NetworkSecurity$.MODULE$.slice(from, until);
    }
    
    public static Object head() {
        return NetworkSecurity$.MODULE$.head();
    }
    
    public static Iterator<Tuple2<String, ConfigEntry>> toIterator() {
        return NetworkSecurity$.MODULE$.toIterator();
    }
    
    public static Iterable<Tuple2<String, ConfigEntry>> toIterable() {
        return NetworkSecurity$.MODULE$.toIterable();
    }
    
    public static <B> B reduceRight(final Function2<Tuple2<String, ConfigEntry>, B, B> op) {
        return NetworkSecurity$.MODULE$.reduceRight(op);
    }
    
    public static <B> B foldRight(final B z, final Function2<Tuple2<String, ConfigEntry>, B, B> op) {
        return NetworkSecurity$.MODULE$.foldRight(z, op);
    }
    
    public static boolean isEmpty() {
        return NetworkSecurity$.MODULE$.isEmpty();
    }
    
    public static Option<Tuple2<String, ConfigEntry>> find(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return NetworkSecurity$.MODULE$.find(p);
    }
    
    public static boolean exists(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return NetworkSecurity$.MODULE$.exists(p);
    }
    
    public static boolean forall(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return NetworkSecurity$.MODULE$.forall(p);
    }
    
    public static <U> void foreach(final Function1<Tuple2<String, ConfigEntry>, U> f) {
        NetworkSecurity$.MODULE$.foreach((scala.Function1<Tuple2<String, ConfigEntry>, Object>)f);
    }
    
    public static Iterable toCollection(final Object repr) {
        return NetworkSecurity$.MODULE$.toCollection(repr);
    }
    
    public static Iterable<Tuple2<String, ConfigEntry>> thisCollection() {
        return NetworkSecurity$.MODULE$.thisCollection();
    }
    
    public static Iterable<Tuple2<String, ConfigEntry>> seq() {
        return NetworkSecurity$.MODULE$.seq();
    }
    
    public static GenericCompanion<Iterable> companion() {
        return NetworkSecurity$.MODULE$.companion();
    }
    
    public static boolean equals(final Object x$1) {
        return NetworkSecurity$.MODULE$.equals(x$1);
    }
    
    public static int hashCode() {
        return NetworkSecurity$.MODULE$.hashCode();
    }
    
    public static Iterator<Object> productIterator() {
        return NetworkSecurity$.MODULE$.productIterator();
    }
    
    public static Object productElement(final int x$1) {
        return NetworkSecurity$.MODULE$.productElement(x$1);
    }
    
    public static int productArity() {
        return NetworkSecurity$.MODULE$.productArity();
    }
    
    public static String productPrefix() {
        return NetworkSecurity$.MODULE$.productPrefix();
    }
    
    public static String copy$default$1() {
        return NetworkSecurity$.MODULE$.copy$default$1();
    }
    
    public static ConfigSection copy(final String pfx) {
        return NetworkSecurity$.MODULE$.copy(pfx);
    }
    
    public static Color getColor(final String id) {
        return NetworkSecurity$.MODULE$.getColor(id);
    }
    
    public static List<Object> getFloatList(final String id) {
        return NetworkSecurity$.MODULE$.getFloatList(id);
    }
    
    public static List<Object> getIntList(final String id) {
        return NetworkSecurity$.MODULE$.getIntList(id);
    }
    
    public static float getFloat(final String id) {
        return NetworkSecurity$.MODULE$.getFloat(id);
    }
    
    public static int getInt(final String id) {
        return NetworkSecurity$.MODULE$.getInt(id);
    }
    
    public static ConfigSection getOrAddSection(final String id) {
        return NetworkSecurity$.MODULE$.getOrAddSection(id);
    }
    
    public static boolean hasValue(final String id) {
        return NetworkSecurity$.MODULE$.hasValue(id);
    }
    
    public static boolean getBoolean(final String id) {
        return NetworkSecurity$.MODULE$.getBoolean(id);
    }
    
    public static Set<String> trueVals() {
        return NetworkSecurity$.MODULE$.trueVals();
    }
    
    public static List<String> getStringList(final String id) {
        return NetworkSecurity$.MODULE$.getStringList(id);
    }
    
    public static ConfigSection getSection(final String id) {
        return NetworkSecurity$.MODULE$.getSection(id);
    }
    
    public static List<Object> getDoubleList(final String id) {
        return NetworkSecurity$.MODULE$.getDoubleList(id);
    }
    
    public static String getString(final String id) {
        return NetworkSecurity$.MODULE$.getString(id);
    }
    
    public static double getDouble(final String id) {
        return NetworkSecurity$.MODULE$.getDouble(id);
    }
    
    public static void set(final String id, final ConfigEntry v) {
        NetworkSecurity$.MODULE$.set(id, v);
    }
    
    public static <T> T getRaw(final String id, final Class<T> t) {
        return NetworkSecurity$.MODULE$.getRaw(id, t);
    }
    
    public static Iterable<String> keys() {
        return NetworkSecurity$.MODULE$.keys();
    }
    
    public static <T extends ConfigEntry> Iterable<Tuple2<String, T>> filterType(final Class<T> cls) {
        return NetworkSecurity$.MODULE$.filterType(cls);
    }
    
    public static Iterator<Tuple2<String, ConfigEntry>> iterator() {
        return NetworkSecurity$.MODULE$.iterator();
    }
    
    public static void raw_$eq(final Map<String, ConfigEntry> x$1) {
        NetworkSecurity$.MODULE$.raw_$eq(x$1);
    }
    
    public static Map<String, ConfigEntry> raw() {
        return NetworkSecurity$.MODULE$.raw();
    }
    
    public static String pfx() {
        return NetworkSecurity$.MODULE$.pfx();
    }
}
