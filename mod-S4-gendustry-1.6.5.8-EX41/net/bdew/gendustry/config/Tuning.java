// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config;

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

@ScalaSignature(bytes = "\u0006\u0001!:Q!\u0001\u0002\t\u0002-\ta\u0001V;oS:<'BA\u0002\u0005\u0003\u0019\u0019wN\u001c4jO*\u0011QAB\u0001\nO\u0016tG-^:uefT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001A\u0011A\"D\u0007\u0002\u0005\u0019)aB\u0001E\u0001\u001f\t1A+\u001e8j]\u001e\u001c\"!\u0004\t\u0011\u0005EAR\"\u0001\n\u000b\u0005M!\u0012AB4f]\u000e4wM\u0003\u0002\u0016-\u00059!/Z2ja\u0016\u001c(BA\f\u0007\u0003\ra\u0017NY\u0005\u00033I\u0011QbQ8oM&<7+Z2uS>t\u0007\"B\u000e\u000e\t\u0003a\u0012A\u0002\u001fj]&$h\bF\u0001\f\u0011\u001dqR\"!A\u0005\n}\t1B]3bIJ+7o\u001c7wKR\t\u0001\u0005\u0005\u0002\"M5\t!E\u0003\u0002$I\u0005!A.\u00198h\u0015\u0005)\u0013\u0001\u00026bm\u0006L!a\n\u0012\u0003\r=\u0013'.Z2u\u0001")
public final class Tuning
{
    public static StringBuilder addString(final StringBuilder stringBuilder) {
        return Tuning$.MODULE$.addString(stringBuilder);
    }
    
    public static StringBuilder addString(final StringBuilder stringBuilder, final String s) {
        return Tuning$.MODULE$.addString(stringBuilder, s);
    }
    
    public static StringBuilder addString(final StringBuilder stringBuilder, final String s, final String s2, final String s3) {
        return Tuning$.MODULE$.addString(stringBuilder, s, s2, s3);
    }
    
    public static String mkString() {
        return Tuning$.MODULE$.mkString();
    }
    
    public static String mkString(final String s) {
        return Tuning$.MODULE$.mkString(s);
    }
    
    public static String mkString(final String s, final String s2, final String s3) {
        return Tuning$.MODULE$.mkString(s, s2, s3);
    }
    
    public static <T, U> Map<T, U> toMap(final Predef.less<Tuple2<String, ConfigEntry>, Tuple2<T, U>> less) {
        return (Map<T, U>)Tuning$.MODULE$.toMap((Predef.less)less);
    }
    
    public static Vector<Tuple2<String, ConfigEntry>> toVector() {
        return (Vector<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.toVector();
    }
    
    public static <B> Set<B> toSet() {
        return (Set<B>)Tuning$.MODULE$.toSet();
    }
    
    public static <B> Buffer<B> toBuffer() {
        return (Buffer<B>)Tuning$.MODULE$.toBuffer();
    }
    
    public static IndexedSeq<Tuple2<String, ConfigEntry>> toIndexedSeq() {
        return (IndexedSeq<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.toIndexedSeq();
    }
    
    public static Seq<Tuple2<String, ConfigEntry>> toSeq() {
        return (Seq<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.toSeq();
    }
    
    public static List<Tuple2<String, ConfigEntry>> toList() {
        return (List<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.toList();
    }
    
    public static Object toArray(final ClassTag classTag) {
        return Tuning$.MODULE$.toArray(classTag);
    }
    
    public static <B> void copyToArray(final Object o) {
        Tuning$.MODULE$.copyToArray(o);
    }
    
    public static <B> void copyToArray(final Object o, final int n) {
        Tuning$.MODULE$.copyToArray(o, n);
    }
    
    public static <B> void copyToBuffer(final Buffer<B> buffer) {
        Tuning$.MODULE$.copyToBuffer((Buffer)buffer);
    }
    
    public static Object minBy(final Function1 function1, final Ordering ordering) {
        return Tuning$.MODULE$.minBy(function1, ordering);
    }
    
    public static Object maxBy(final Function1 function1, final Ordering ordering) {
        return Tuning$.MODULE$.maxBy(function1, ordering);
    }
    
    public static Object max(final Ordering ordering) {
        return Tuning$.MODULE$.max(ordering);
    }
    
    public static Object min(final Ordering ordering) {
        return Tuning$.MODULE$.min(ordering);
    }
    
    public static <B> B product(final Numeric<B> numeric) {
        return (B)Tuning$.MODULE$.product((Numeric)numeric);
    }
    
    public static <B> B sum(final Numeric<B> numeric) {
        return (B)Tuning$.MODULE$.sum((Numeric)numeric);
    }
    
    public static <B> B aggregate(final Function0<B> function0, final Function2<B, Tuple2<String, ConfigEntry>, B> function2, final Function2<B, B, B> function3) {
        return (B)Tuning$.MODULE$.aggregate((Function0)function0, (Function2)function2, (Function2)function3);
    }
    
    public static <A1> A1 fold(final A1 a1, final Function2<A1, A1, A1> function2) {
        return (A1)Tuning$.MODULE$.fold((Object)a1, (Function2)function2);
    }
    
    public static <A1> Option<A1> reduceOption(final Function2<A1, A1, A1> function2) {
        return (Option<A1>)Tuning$.MODULE$.reduceOption((Function2)function2);
    }
    
    public static <A1> A1 reduce(final Function2<A1, A1, A1> function2) {
        return (A1)Tuning$.MODULE$.reduce((Function2)function2);
    }
    
    public static <B> Option<B> reduceRightOption(final Function2<Tuple2<String, ConfigEntry>, B, B> function2) {
        return (Option<B>)Tuning$.MODULE$.reduceRightOption((Function2)function2);
    }
    
    public static <B> Option<B> reduceLeftOption(final Function2<B, Tuple2<String, ConfigEntry>, B> function2) {
        return (Option<B>)Tuning$.MODULE$.reduceLeftOption((Function2)function2);
    }
    
    public static <B> B reduceLeft(final Function2<B, Tuple2<String, ConfigEntry>, B> function2) {
        return (B)Tuning$.MODULE$.reduceLeft((Function2)function2);
    }
    
    public static <B> B foldLeft(final B b, final Function2<B, Tuple2<String, ConfigEntry>, B> function2) {
        return (B)Tuning$.MODULE$.foldLeft((Object)b, (Function2)function2);
    }
    
    public static <B> B $colon$bslash(final B b, final Function2<Tuple2<String, ConfigEntry>, B, B> function2) {
        return (B)Tuning$.MODULE$.$colon$bslash((Object)b, (Function2)function2);
    }
    
    public static <B> B $div$colon(final B b, final Function2<B, Tuple2<String, ConfigEntry>, B> function2) {
        return (B)Tuning$.MODULE$.$div$colon((Object)b, (Function2)function2);
    }
    
    public static <B> Option<B> collectFirst(final PartialFunction<Tuple2<String, ConfigEntry>, B> partialFunction) {
        return (Option<B>)Tuning$.MODULE$.collectFirst((PartialFunction)partialFunction);
    }
    
    public static int count(final Function1<Tuple2<String, ConfigEntry>, Object> function1) {
        return Tuning$.MODULE$.count((Function1)function1);
    }
    
    public static boolean nonEmpty() {
        return Tuning$.MODULE$.nonEmpty();
    }
    
    public static int size() {
        return Tuning$.MODULE$.size();
    }
    
    public static List<Tuple2<String, ConfigEntry>> reversed() {
        return (List<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.reversed();
    }
    
    public static Parallel par() {
        return Tuning$.MODULE$.par();
    }
    
    public static FilterMonadic<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> withFilter(final Function1<Tuple2<String, ConfigEntry>, Object> function1) {
        return (FilterMonadic<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.withFilter((Function1)function1);
    }
    
    public static TraversableView<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> view(final int n, final int n2) {
        return (TraversableView<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.view(n, n2);
    }
    
    public static Object view() {
        return Tuning$.MODULE$.view();
    }
    
    public static String stringPrefix() {
        return Tuning$.MODULE$.stringPrefix();
    }
    
    public static String toString() {
        return Tuning$.MODULE$.toString();
    }
    
    public static <Col> Col to(final CanBuildFrom<Nothing$, Tuple2<String, ConfigEntry>, Col> canBuildFrom) {
        return (Col)Tuning$.MODULE$.to((CanBuildFrom)canBuildFrom);
    }
    
    public static Traversable<Tuple2<String, ConfigEntry>> toTraversable() {
        return (Traversable<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.toTraversable();
    }
    
    public static Iterator<Iterable<Tuple2<String, ConfigEntry>>> inits() {
        return (Iterator<Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.inits();
    }
    
    public static Iterator<Iterable<Tuple2<String, ConfigEntry>>> tails() {
        return (Iterator<Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.tails();
    }
    
    public static Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>> splitAt(final int n) {
        return (Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.splitAt(n);
    }
    
    public static Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>> span(final Function1<Tuple2<String, ConfigEntry>, Object> function1) {
        return (Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.span((Function1)function1);
    }
    
    public static Object dropWhile(final Function1 function1) {
        return Tuning$.MODULE$.dropWhile(function1);
    }
    
    public static Object init() {
        return Tuning$.MODULE$.init();
    }
    
    public static Option<Tuple2<String, ConfigEntry>> lastOption() {
        return (Option<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.lastOption();
    }
    
    public static Object last() {
        return Tuning$.MODULE$.last();
    }
    
    public static Object tail() {
        return Tuning$.MODULE$.tail();
    }
    
    public static Option<Tuple2<String, ConfigEntry>> headOption() {
        return (Option<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.headOption();
    }
    
    public static <B, That> That scanRight(final B b, final Function2<Tuple2<String, ConfigEntry>, B, B> function2, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.scanRight((Object)b, (Function2)function2, (CanBuildFrom)canBuildFrom);
    }
    
    public static <B, That> That scanLeft(final B b, final Function2<B, Tuple2<String, ConfigEntry>, B> function2, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.scanLeft((Object)b, (Function2)function2, (CanBuildFrom)canBuildFrom);
    }
    
    public static <B, That> That scan(final B b, final Function2<B, B, B> function2, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.scan((Object)b, (Function2)function2, (CanBuildFrom)canBuildFrom);
    }
    
    public static <K> Map<K, Iterable<Tuple2<String, ConfigEntry>>> groupBy(final Function1<Tuple2<String, ConfigEntry>, K> function1) {
        return (Map<K, Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.groupBy((Function1)function1);
    }
    
    public static Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>> partition(final Function1<Tuple2<String, ConfigEntry>, Object> function1) {
        return (Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.partition((Function1)function1);
    }
    
    public static <B, That> That collect(final PartialFunction<Tuple2<String, ConfigEntry>, B> partialFunction, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.collect((PartialFunction)partialFunction, (CanBuildFrom)canBuildFrom);
    }
    
    public static Object filterNot(final Function1 function1) {
        return Tuning$.MODULE$.filterNot(function1);
    }
    
    public static Object filter(final Function1 function1) {
        return Tuning$.MODULE$.filter(function1);
    }
    
    public static <B, That> That flatMap(final Function1<Tuple2<String, ConfigEntry>, GenTraversableOnce<B>> function1, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.flatMap((Function1)function1, (CanBuildFrom)canBuildFrom);
    }
    
    public static <B, That> That map(final Function1<Tuple2<String, ConfigEntry>, B> function1, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.map((Function1)function1, (CanBuildFrom)canBuildFrom);
    }
    
    public static <B, That> That $plus$plus$colon(final Traversable<B> traversable, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.$plus$plus$colon((Traversable)traversable, (CanBuildFrom)canBuildFrom);
    }
    
    public static <B, That> That $plus$plus$colon(final TraversableOnce<B> traversableOnce, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.$plus$plus$colon((TraversableOnce)traversableOnce, (CanBuildFrom)canBuildFrom);
    }
    
    public static <B, That> That $plus$plus(final GenTraversableOnce<B> genTraversableOnce, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.$plus$plus((GenTraversableOnce)genTraversableOnce, (CanBuildFrom)canBuildFrom);
    }
    
    public static boolean hasDefiniteSize() {
        return Tuning$.MODULE$.hasDefiniteSize();
    }
    
    public static Combiner<Tuple2<String, ConfigEntry>, ParIterable<Tuple2<String, ConfigEntry>>> parCombiner() {
        return (Combiner<Tuple2<String, ConfigEntry>, ParIterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.parCombiner();
    }
    
    public static Traversable toCollection(final Object o) {
        return Tuning$.MODULE$.toCollection(o);
    }
    
    public static Traversable<Tuple2<String, ConfigEntry>> thisCollection() {
        return (Traversable<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.thisCollection();
    }
    
    public static boolean isTraversableAgain() {
        return Tuning$.MODULE$.isTraversableAgain();
    }
    
    public static Object repr() {
        return Tuning$.MODULE$.repr();
    }
    
    public static GenTraversable transpose(final Function1 function1) {
        return Tuning$.MODULE$.transpose(function1);
    }
    
    public static GenTraversable flatten(final Function1 function1) {
        return Tuning$.MODULE$.flatten(function1);
    }
    
    public static <A1, A2, A3> Tuple3<Iterable<A1>, Iterable<A2>, Iterable<A3>> unzip3(final Function1<Tuple2<String, ConfigEntry>, Tuple3<A1, A2, A3>> function1) {
        return (Tuple3<Iterable<A1>, Iterable<A2>, Iterable<A3>>)Tuning$.MODULE$.unzip3((Function1)function1);
    }
    
    public static <A1, A2> Tuple2<Iterable<A1>, Iterable<A2>> unzip(final Function1<Tuple2<String, ConfigEntry>, Tuple2<A1, A2>> function1) {
        return (Tuple2<Iterable<A1>, Iterable<A2>>)Tuning$.MODULE$.unzip((Function1)function1);
    }
    
    public static <B> Builder<B, Iterable<B>> genericBuilder() {
        return (Builder<B, Iterable<B>>)Tuning$.MODULE$.genericBuilder();
    }
    
    public static Builder<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> newBuilder() {
        return (Builder<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.newBuilder();
    }
    
    public static Traversable<Tuple2<String, ConfigEntry>> seq() {
        return (Traversable<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.seq();
    }
    
    public static IterableView<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> view(final int n, final int n2) {
        return (IterableView<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.view(n, n2);
    }
    
    public static Object view() {
        return Tuning$.MODULE$.view();
    }
    
    public static boolean canEqual(final Object o) {
        return Tuning$.MODULE$.canEqual(o);
    }
    
    public static Stream<Tuple2<String, ConfigEntry>> toStream() {
        return (Stream<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.toStream();
    }
    
    public static <B> boolean sameElements(final GenIterable<B> genIterable) {
        return Tuning$.MODULE$.sameElements((GenIterable)genIterable);
    }
    
    public static <A1, That> That zipWithIndex(final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Tuple2<A1, Object>, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.zipWithIndex((CanBuildFrom)canBuildFrom);
    }
    
    public static <B, A1, That> That zipAll(final GenIterable<B> genIterable, final A1 a1, final B b, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Tuple2<A1, B>, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.zipAll((GenIterable)genIterable, (Object)a1, (Object)b, (CanBuildFrom)canBuildFrom);
    }
    
    public static <A1, B, That> That zip(final GenIterable<B> genIterable, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Tuple2<A1, B>, That> canBuildFrom) {
        return (That)Tuning$.MODULE$.zip((GenIterable)genIterable, (CanBuildFrom)canBuildFrom);
    }
    
    public static <B> void copyToArray(final Object o, final int n, final int n2) {
        Tuning$.MODULE$.copyToArray(o, n, n2);
    }
    
    public static Object dropRight(final int n) {
        return Tuning$.MODULE$.dropRight(n);
    }
    
    public static Object takeRight(final int n) {
        return Tuning$.MODULE$.takeRight(n);
    }
    
    public static Iterator<Iterable<Tuple2<String, ConfigEntry>>> sliding(final int n, final int n2) {
        return (Iterator<Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.sliding(n, n2);
    }
    
    public static Iterator<Iterable<Tuple2<String, ConfigEntry>>> sliding(final int n) {
        return (Iterator<Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.sliding(n);
    }
    
    public static Iterator<Iterable<Tuple2<String, ConfigEntry>>> grouped(final int n) {
        return (Iterator<Iterable<Tuple2<String, ConfigEntry>>>)Tuning$.MODULE$.grouped(n);
    }
    
    public static Object takeWhile(final Function1 function1) {
        return Tuning$.MODULE$.takeWhile(function1);
    }
    
    public static Object drop(final int n) {
        return Tuning$.MODULE$.drop(n);
    }
    
    public static Object take(final int n) {
        return Tuning$.MODULE$.take(n);
    }
    
    public static Object slice(final int n, final int n2) {
        return Tuning$.MODULE$.slice(n, n2);
    }
    
    public static Object head() {
        return Tuning$.MODULE$.head();
    }
    
    public static Iterator<Tuple2<String, ConfigEntry>> toIterator() {
        return (Iterator<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.toIterator();
    }
    
    public static Iterable<Tuple2<String, ConfigEntry>> toIterable() {
        return (Iterable<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.toIterable();
    }
    
    public static <B> B reduceRight(final Function2<Tuple2<String, ConfigEntry>, B, B> function2) {
        return (B)Tuning$.MODULE$.reduceRight((Function2)function2);
    }
    
    public static <B> B foldRight(final B b, final Function2<Tuple2<String, ConfigEntry>, B, B> function2) {
        return (B)Tuning$.MODULE$.foldRight((Object)b, (Function2)function2);
    }
    
    public static boolean isEmpty() {
        return Tuning$.MODULE$.isEmpty();
    }
    
    public static Option<Tuple2<String, ConfigEntry>> find(final Function1<Tuple2<String, ConfigEntry>, Object> function1) {
        return (Option<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.find((Function1)function1);
    }
    
    public static boolean exists(final Function1<Tuple2<String, ConfigEntry>, Object> function1) {
        return Tuning$.MODULE$.exists((Function1)function1);
    }
    
    public static boolean forall(final Function1<Tuple2<String, ConfigEntry>, Object> function1) {
        return Tuning$.MODULE$.forall((Function1)function1);
    }
    
    public static <U> void foreach(final Function1<Tuple2<String, ConfigEntry>, U> function1) {
        Tuning$.MODULE$.foreach((Function1)function1);
    }
    
    public static Iterable toCollection(final Object o) {
        return Tuning$.MODULE$.toCollection(o);
    }
    
    public static Iterable<Tuple2<String, ConfigEntry>> thisCollection() {
        return (Iterable<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.thisCollection();
    }
    
    public static Iterable<Tuple2<String, ConfigEntry>> seq() {
        return (Iterable<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.seq();
    }
    
    public static GenericCompanion<Iterable> companion() {
        return (GenericCompanion<Iterable>)Tuning$.MODULE$.companion();
    }
    
    public static boolean equals(final Object o) {
        return Tuning$.MODULE$.equals(o);
    }
    
    public static int hashCode() {
        return Tuning$.MODULE$.hashCode();
    }
    
    public static Iterator<Object> productIterator() {
        return (Iterator<Object>)Tuning$.MODULE$.productIterator();
    }
    
    public static Object productElement(final int n) {
        return Tuning$.MODULE$.productElement(n);
    }
    
    public static int productArity() {
        return Tuning$.MODULE$.productArity();
    }
    
    public static String productPrefix() {
        return Tuning$.MODULE$.productPrefix();
    }
    
    public static String copy$default$1() {
        return Tuning$.MODULE$.copy$default$1();
    }
    
    public static ConfigSection copy(final String s) {
        return Tuning$.MODULE$.copy(s);
    }
    
    public static Color getColor(final String s) {
        return Tuning$.MODULE$.getColor(s);
    }
    
    public static List<Object> getFloatList(final String s) {
        return (List<Object>)Tuning$.MODULE$.getFloatList(s);
    }
    
    public static List<Object> getIntList(final String s) {
        return (List<Object>)Tuning$.MODULE$.getIntList(s);
    }
    
    public static float getFloat(final String s) {
        return Tuning$.MODULE$.getFloat(s);
    }
    
    public static int getInt(final String s) {
        return Tuning$.MODULE$.getInt(s);
    }
    
    public static ConfigSection getOrAddSection(final String s) {
        return Tuning$.MODULE$.getOrAddSection(s);
    }
    
    public static boolean hasValue(final String s) {
        return Tuning$.MODULE$.hasValue(s);
    }
    
    public static boolean getBoolean(final String s) {
        return Tuning$.MODULE$.getBoolean(s);
    }
    
    public static Set<String> trueVals() {
        return (Set<String>)Tuning$.MODULE$.trueVals();
    }
    
    public static ConfigSection getSection(final String s) {
        return Tuning$.MODULE$.getSection(s);
    }
    
    public static List<Object> getDoubleList(final String s) {
        return (List<Object>)Tuning$.MODULE$.getDoubleList(s);
    }
    
    public static String getString(final String s) {
        return Tuning$.MODULE$.getString(s);
    }
    
    public static double getDouble(final String s) {
        return Tuning$.MODULE$.getDouble(s);
    }
    
    public static void set(final String s, final ConfigEntry configEntry) {
        Tuning$.MODULE$.set(s, configEntry);
    }
    
    public static <T> T getRaw(final String s, final Class<T> clazz) {
        return (T)Tuning$.MODULE$.getRaw(s, (Class)clazz);
    }
    
    public static Iterable<String> keys() {
        return (Iterable<String>)Tuning$.MODULE$.keys();
    }
    
    public static <T extends ConfigEntry> Iterable<Tuple2<String, T>> filterType(final Class<T> clazz) {
        return (Iterable<Tuple2<String, T>>)Tuning$.MODULE$.filterType((Class)clazz);
    }
    
    public static Iterator<Tuple2<String, ConfigEntry>> iterator() {
        return (Iterator<Tuple2<String, ConfigEntry>>)Tuning$.MODULE$.iterator();
    }
    
    public static void raw_$eq(final Map<String, ConfigEntry> map) {
        Tuning$.MODULE$.raw_$eq((Map)map);
    }
    
    public static Map<String, ConfigEntry> raw() {
        return (Map<String, ConfigEntry>)Tuning$.MODULE$.raw();
    }
    
    public static String pfx() {
        return Tuning$.MODULE$.pfx();
    }
}
