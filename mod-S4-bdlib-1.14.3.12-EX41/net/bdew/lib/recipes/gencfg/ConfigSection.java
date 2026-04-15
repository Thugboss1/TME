// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import scala.runtime.AbstractFunction1;
import scala.Product$class;
import scala.collection.GenIterable$class;
import scala.collection.Traversable$class;
import scala.collection.GenTraversable$class;
import scala.collection.TraversableView;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenMap;
import scala.runtime.ScalaRunTime$;
import net.bdew.lib.gui.Color$;
import scala.collection.immutable.Nil$;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.$colon$colon;
import net.bdew.lib.gui.Color;
import scala.collection.immutable.List$;
import scala.runtime.RichDouble$;
import java.util.Locale;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.sys.package$;
import scala.collection.immutable.Map$;
import scala.collection.mutable.StringBuilder;
import scala.Predef;
import scala.collection.immutable.Vector;
import scala.collection.immutable.IndexedSeq;
import scala.collection.Seq;
import scala.reflect.ClassTag;
import scala.collection.mutable.Buffer;
import scala.math.Ordering;
import scala.math.Numeric;
import scala.Function0;
import scala.collection.TraversableOnce$class;
import scala.collection.immutable.List;
import scala.collection.Parallelizable;
import scala.collection.Parallelizable$class;
import scala.collection.Parallel;
import scala.collection.generic.FilterMonadic;
import scala.runtime.Nothing$;
import scala.PartialFunction;
import scala.collection.Traversable;
import scala.collection.TraversableOnce;
import scala.collection.GenTraversableOnce;
import scala.collection.parallel.ParIterable;
import scala.collection.parallel.Combiner;
import scala.collection.TraversableLike;
import scala.collection.TraversableLike$class;
import scala.collection.GenTraversable;
import scala.Tuple3;
import scala.collection.generic.GenericTraversableTemplate;
import scala.collection.generic.GenericTraversableTemplate$class;
import scala.collection.mutable.Builder;
import scala.collection.IterableView;
import scala.collection.immutable.Stream;
import scala.collection.generic.CanBuildFrom;
import scala.collection.GenIterable;
import scala.collection.Iterator;
import scala.Function2;
import scala.collection.IterableLike;
import scala.collection.IterableLike$class;
import scala.collection.Iterable$class;
import scala.collection.generic.GenericCompanion;
import scala.Function1;
import scala.Option;
import scala.collection.immutable.Set;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import scala.Tuple2;
import scala.collection.Iterable;

@ScalaSignature(bytes = "\u0006\u0001\tmc\u0001B\u0001\u0003\u00016\u0011QbQ8oM&<7+Z2uS>t'BA\u0002\u0005\u0003\u00199WM\\2gO*\u0011QAB\u0001\be\u0016\u001c\u0017\u000e]3t\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M)\u0001A\u0004\n,]A\u0011q\u0002E\u0007\u0002\u0005%\u0011\u0011C\u0001\u0002\f\u0007>tg-[4F]R\u0014\u0018\u0010E\u0002\u0014;\u0001r!\u0001\u0006\u000e\u000f\u0005UAR\"\u0001\f\u000b\u0005]a\u0011A\u0002\u001fs_>$h(C\u0001\u001a\u0003\u0015\u00198-\u00197b\u0013\tYB$A\u0004qC\u000e\\\u0017mZ3\u000b\u0003eI!AH\u0010\u0003\u0011%#XM]1cY\u0016T!a\u0007\u000f\u0011\t\u0005\u0012CED\u0007\u00029%\u00111\u0005\b\u0002\u0007)V\u0004H.\u001a\u001a\u0011\u0005\u0015BcBA\u0011'\u0013\t9C$\u0001\u0004Qe\u0016$WMZ\u0005\u0003S)\u0012aa\u0015;sS:<'BA\u0014\u001d!\t\tC&\u0003\u0002.9\t9\u0001K]8ek\u000e$\bCA\u00110\u0013\t\u0001DD\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u00053\u0001\tU\r\u0011\"\u00014\u0003\r\u0001h\r_\u000b\u0002I!AQ\u0007\u0001B\tB\u0003%A%\u0001\u0003qMb\u0004\u0003\"B\u001c\u0001\t\u0003A\u0014A\u0002\u001fj]&$h\b\u0006\u0002:uA\u0011q\u0002\u0001\u0005\beY\u0002\n\u00111\u0001%\u0011\u001da\u0004\u00011A\u0005\u0002u\n1A]1x+\u0005q\u0004\u0003B EI9i\u0011\u0001\u0011\u0006\u0003\u0003\n\u000b\u0011\"[7nkR\f'\r\\3\u000b\u0005\rc\u0012AC2pY2,7\r^5p]&\u0011Q\t\u0011\u0002\u0004\u001b\u0006\u0004\bbB$\u0001\u0001\u0004%\t\u0001S\u0001\be\u0006<x\fJ3r)\tIE\n\u0005\u0002\"\u0015&\u00111\n\b\u0002\u0005+:LG\u000fC\u0004N\r\u0006\u0005\t\u0019\u0001 \u0002\u0007a$\u0013\u0007\u0003\u0004P\u0001\u0001\u0006KAP\u0001\u0005e\u0006<\b\u0005C\u0003R\u0001\u0011\u0005!+\u0001\u0005ji\u0016\u0014\u0018\r^8s+\u0005\u0019\u0006cA\nUA%\u0011Qk\b\u0002\t\u0013R,'/\u0019;pe\")q\u000b\u0001C\u00011\u0006Qa-\u001b7uKJ$\u0016\u0010]3\u0016\u0005esFC\u0001.e!\r\u0019Rd\u0017\t\u0005C\t\"C\f\u0005\u0002^=2\u0001A!B0W\u0005\u0004\u0001'!\u0001+\u0012\u0005\u0005t\u0001CA\u0011c\u0013\t\u0019GDA\u0004O_RD\u0017N\\4\t\u000b\u00154\u0006\u0019\u00014\u0002\u0007\rd7\u000fE\u0002&OrK!\u0001\u001b\u0016\u0003\u000b\rc\u0017m]:\t\u000b)\u0004A\u0011A6\u0002\t-,\u0017p]\u000b\u0002YB\u0019QN\u001c\u0013\u000e\u0003\tK!A\b\"\t\u000bA\u0004A\u0011A9\u0002\r\u001d,GOU1x+\t\u0011H\u000fF\u0002tsn\u0004\"!\u0018;\u0005\u000b}{'\u0019A;\u0012\u0005\u00054\bCA\u0011x\u0013\tAHDA\u0002B]fDQA_8A\u0002\u0011\n!!\u001b3\t\u000bq|\u0007\u0019A?\u0002\u0003Q\u00042!J4t\u0011\u0019y\b\u0001\"\u0001\u0002\u0002\u0005\u00191/\u001a;\u0015\u000b%\u000b\u0019!!\u0002\t\u000bit\b\u0019\u0001\u0013\t\r\u0005\u001da\u00101\u0001\u000f\u0003\u00051\bbBA\u0006\u0001\u0011\u0005\u0011QB\u0001\nO\u0016$Hi\\;cY\u0016$B!a\u0004\u0002\u0016A\u0019\u0011%!\u0005\n\u0007\u0005MAD\u0001\u0004E_V\u0014G.\u001a\u0005\u0007u\u0006%\u0001\u0019\u0001\u0013\t\u000f\u0005e\u0001\u0001\"\u0001\u0002\u001c\u0005Iq-\u001a;TiJLgn\u001a\u000b\u0004I\u0005u\u0001B\u0002>\u0002\u0018\u0001\u0007A\u0005C\u0004\u0002\"\u0001!\t!a\t\u0002\u001b\u001d,G\u000fR8vE2,G*[:u)\u0011\t)#a\u000b\u0011\u000bM\t9#a\u0004\n\u0007\u0005%rD\u0001\u0003MSN$\bB\u0002>\u0002 \u0001\u0007A\u0005C\u0004\u00020\u0001!\t!!\r\u0002\u0015\u001d,GoU3di&|g\u000eF\u0002:\u0003gAaA_A\u0017\u0001\u0004!\u0003bBA\u001c\u0001\u0011\u0005\u0011\u0011H\u0001\u000eO\u0016$8\u000b\u001e:j]\u001ed\u0015n\u001d;\u0015\t\u0005m\u0012Q\b\t\u0005'\u0005\u001dB\u0005\u0003\u0004{\u0003k\u0001\r\u0001\n\u0005\n\u0003\u0003\u0002!\u0019!C\u0003\u0003\u0007\n\u0001\u0002\u001e:vKZ\u000bGn]\u000b\u0003\u0003\u000b\u0002RaPA$\u0003\u0017J1!!\u0013A\u0005\r\u0019V\r\u001e\t\u0005\u0003\u001b\n9&\u0004\u0002\u0002P)!\u0011\u0011KA*\u0003\u0011a\u0017M\\4\u000b\u0005\u0005U\u0013\u0001\u00026bm\u0006L1!KA(\u0011!\tY\u0006\u0001Q\u0001\u000e\u0005\u0015\u0013!\u0003;sk\u00164\u0016\r\\:!\u0011\u001d\ty\u0006\u0001C\u0001\u0003C\n!bZ3u\u0005>|G.Z1o)\u0011\t\u0019'!\u001b\u0011\u0007\u0005\n)'C\u0002\u0002hq\u0011qAQ8pY\u0016\fg\u000e\u0003\u0004{\u0003;\u0002\r\u0001\n\u0005\b\u0003[\u0002A\u0011AA8\u0003!A\u0017m\u001d,bYV,G\u0003BA2\u0003cBaA_A6\u0001\u0004!\u0003bBA;\u0001\u0011\u0005\u0011qO\u0001\u0010O\u0016$xJ]!eIN+7\r^5p]R\u0019\u0011(!\u001f\t\ri\f\u0019\b1\u0001%\u0011\u001d\ti\b\u0001C\u0001\u0003\u007f\naaZ3u\u0013:$H\u0003BAA\u0003\u000f\u00032!IAB\u0013\r\t)\t\b\u0002\u0004\u0013:$\bB\u0002>\u0002|\u0001\u0007A\u0005C\u0004\u0002\f\u0002!\t!!$\u0002\u0011\u001d,GO\u00127pCR$B!a$\u0002\u0016B\u0019\u0011%!%\n\u0007\u0005MEDA\u0003GY>\fG\u000f\u0003\u0004{\u0003\u0013\u0003\r\u0001\n\u0005\b\u00033\u0003A\u0011AAN\u0003)9W\r^%oi2K7\u000f\u001e\u000b\u0005\u0003;\u000b\t\u000bE\u0003@\u0003?\u000b\t)C\u0002\u0002*\u0001CaA_AL\u0001\u0004!\u0003bBAS\u0001\u0011\u0005\u0011qU\u0001\rO\u0016$h\t\\8bi2K7\u000f\u001e\u000b\u0005\u0003S\u000bY\u000bE\u0003@\u0003?\u000by\t\u0003\u0004{\u0003G\u0003\r\u0001\n\u0005\b\u0003_\u0003A\u0011AAY\u0003!9W\r^\"pY>\u0014H\u0003BAZ\u0003\u007f\u0003B!!.\u0002<6\u0011\u0011q\u0017\u0006\u0004\u0003s3\u0011aA4vS&!\u0011QXA\\\u0005\u0015\u0019u\u000e\\8s\u0011\u0019Q\u0018Q\u0016a\u0001I!I\u00111\u0019\u0001\u0002\u0002\u0013\u0005\u0011QY\u0001\u0005G>\u0004\u0018\u0010F\u0002:\u0003\u000fD\u0001BMAa!\u0003\u0005\r\u0001\n\u0005\n\u0003\u0017\u0004\u0011\u0013!C\u0001\u0003\u001b\fabY8qs\u0012\"WMZ1vYR$\u0013'\u0006\u0002\u0002P*\u001aA%!5,\u0005\u0005M\u0007\u0003BAk\u0003?l!!a6\u000b\t\u0005e\u00171\\\u0001\nk:\u001c\u0007.Z2lK\u0012T1!!8\u001d\u0003)\tgN\\8uCRLwN\\\u0005\u0005\u0003C\f9NA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016D\u0011\"!:\u0001\u0003\u0003%\t%a:\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\t\tY\u0005C\u0005\u0002l\u0002\t\t\u0011\"\u0001\u0002n\u0006a\u0001O]8ek\u000e$\u0018I]5usV\u0011\u0011\u0011\u0011\u0005\n\u0003c\u0004\u0011\u0011!C\u0001\u0003g\fa\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000fF\u0002w\u0003kD\u0011\"TAx\u0003\u0003\u0005\r!!!\t\u0013\u0005e\b!!A\u0005B\u0005m\u0018a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\u0005u\b\u0003B7\u0002\u0000ZL!!\u0016\"\t\u0013\t\r\u0001!!A\u0005B\t\u0015\u0011\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0005\u0005\u0005\u0005\"\u0003B\u0005\u0001\u0005\u0005I\u0011\tB\u0006\u0003\u0019)\u0017/^1mgR!\u00111\rB\u0007\u0011!i%qAA\u0001\u0002\u00041x!\u0003B\t\u0005\u0005\u0005\t\u0012\u0001B\n\u00035\u0019uN\u001c4jON+7\r^5p]B\u0019qB!\u0006\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u0005/\u0019RA!\u0006\u0003\u001a9\u0002bAa\u0007\u0003\"\u0011JTB\u0001B\u000f\u0015\r\u0011y\u0002H\u0001\beVtG/[7f\u0013\u0011\u0011\u0019C!\b\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t\u0017\u0007C\u00048\u0005+!\tAa\n\u0015\u0005\tM\u0001B\u0003B\u0016\u0005+\t\t\u0011\"\u0012\u0003.\u0005AAo\\*ue&tw\r\u0006\u0002\u0002L!Q!\u0011\u0007B\u000b\u0003\u0003%\tIa\r\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0007e\u0012)\u0004\u0003\u00053\u0005_\u0001\n\u00111\u0001%\u0011)\u0011ID!\u0006\u0002\u0002\u0013\u0005%1H\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\u0011iDa\u0011\u0011\t\u0005\u0012y\u0004J\u0005\u0004\u0005\u0003b\"AB(qi&|g\u000eC\u0005\u0003F\t]\u0012\u0011!a\u0001s\u0005\u0019\u0001\u0010\n\u0019\t\u0015\t%#QCI\u0001\n\u0003\ti-A\u000e%Y\u0016\u001c8/\u001b8ji\u0012:'/Z1uKJ$C-\u001a4bk2$H%\r\u0005\u000b\u0005\u001b\u0012)\"%A\u0005\u0002\u00055\u0017aD1qa2LH\u0005Z3gCVdG\u000fJ\u0019\t\u0015\tE#QCA\u0001\n\u0013\u0011\u0019&A\u0006sK\u0006$'+Z:pYZ,GC\u0001B+!\u0011\tiEa\u0016\n\t\te\u0013q\n\u0002\u0007\u001f\nTWm\u0019;")
public class ConfigSection extends ConfigEntry implements Iterable<Tuple2<String, ConfigEntry>>, Product, Serializable
{
    private final String pfx;
    private Map<String, ConfigEntry> raw;
    private final Set<String> trueVals;
    
    public static String apply$default$1() {
        return ConfigSection$.MODULE$.apply$default$1();
    }
    
    public static String $lessinit$greater$default$1() {
        return ConfigSection$.MODULE$.$lessinit$greater$default$1();
    }
    
    public static Option<String> unapply(final ConfigSection x$0) {
        return ConfigSection$.MODULE$.unapply(x$0);
    }
    
    public static ConfigSection apply(final String pfx) {
        return ConfigSection$.MODULE$.apply(pfx);
    }
    
    public static <A> Function1<String, A> andThen(final Function1<ConfigSection, A> function1) {
        return (Function1<String, A>)ConfigSection$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, ConfigSection> compose(final Function1<A, String> function1) {
        return (Function1<A, ConfigSection>)ConfigSection$.MODULE$.compose((Function1)function1);
    }
    
    public GenericCompanion<Iterable> companion() {
        return (GenericCompanion<Iterable>)Iterable$class.companion((Iterable)this);
    }
    
    public Iterable<Tuple2<String, ConfigEntry>> seq() {
        return (Iterable<Tuple2<String, ConfigEntry>>)Iterable$class.seq((Iterable)this);
    }
    
    public Iterable<Tuple2<String, ConfigEntry>> thisCollection() {
        return (Iterable<Tuple2<String, ConfigEntry>>)IterableLike$class.thisCollection((IterableLike)this);
    }
    
    public Iterable toCollection(final Object repr) {
        return IterableLike$class.toCollection((IterableLike)this, repr);
    }
    
    public <U> void foreach(final Function1<Tuple2<String, ConfigEntry>, U> f) {
        IterableLike$class.foreach((IterableLike)this, (Function1)f);
    }
    
    public boolean forall(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return IterableLike$class.forall((IterableLike)this, (Function1)p);
    }
    
    public boolean exists(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return IterableLike$class.exists((IterableLike)this, (Function1)p);
    }
    
    public Option<Tuple2<String, ConfigEntry>> find(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return (Option<Tuple2<String, ConfigEntry>>)IterableLike$class.find((IterableLike)this, (Function1)p);
    }
    
    public boolean isEmpty() {
        return IterableLike$class.isEmpty((IterableLike)this);
    }
    
    public <B> B foldRight(final B z, final Function2<Tuple2<String, ConfigEntry>, B, B> op) {
        return (B)IterableLike$class.foldRight((IterableLike)this, (Object)z, (Function2)op);
    }
    
    public <B> B reduceRight(final Function2<Tuple2<String, ConfigEntry>, B, B> op) {
        return (B)IterableLike$class.reduceRight((IterableLike)this, (Function2)op);
    }
    
    public Iterable<Tuple2<String, ConfigEntry>> toIterable() {
        return (Iterable<Tuple2<String, ConfigEntry>>)IterableLike$class.toIterable((IterableLike)this);
    }
    
    public Iterator<Tuple2<String, ConfigEntry>> toIterator() {
        return (Iterator<Tuple2<String, ConfigEntry>>)IterableLike$class.toIterator((IterableLike)this);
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
    
    public Iterator<Iterable<Tuple2<String, ConfigEntry>>> grouped(final int size) {
        return (Iterator<Iterable<Tuple2<String, ConfigEntry>>>)IterableLike$class.grouped((IterableLike)this, size);
    }
    
    public Iterator<Iterable<Tuple2<String, ConfigEntry>>> sliding(final int size) {
        return (Iterator<Iterable<Tuple2<String, ConfigEntry>>>)IterableLike$class.sliding((IterableLike)this, size);
    }
    
    public Iterator<Iterable<Tuple2<String, ConfigEntry>>> sliding(final int size, final int step) {
        return (Iterator<Iterable<Tuple2<String, ConfigEntry>>>)IterableLike$class.sliding((IterableLike)this, size, step);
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
    
    public <A1, B, That> That zip(final GenIterable<B> that, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Tuple2<A1, B>, That> bf) {
        return (That)IterableLike$class.zip((IterableLike)this, (GenIterable)that, (CanBuildFrom)bf);
    }
    
    public <B, A1, That> That zipAll(final GenIterable<B> that, final A1 thisElem, final B thatElem, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Tuple2<A1, B>, That> bf) {
        return (That)IterableLike$class.zipAll((IterableLike)this, (GenIterable)that, (Object)thisElem, (Object)thatElem, (CanBuildFrom)bf);
    }
    
    public <A1, That> That zipWithIndex(final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, Tuple2<A1, Object>, That> bf) {
        return (That)IterableLike$class.zipWithIndex((IterableLike)this, (CanBuildFrom)bf);
    }
    
    public <B> boolean sameElements(final GenIterable<B> that) {
        return IterableLike$class.sameElements((IterableLike)this, (GenIterable)that);
    }
    
    public Stream<Tuple2<String, ConfigEntry>> toStream() {
        return (Stream<Tuple2<String, ConfigEntry>>)IterableLike$class.toStream((IterableLike)this);
    }
    
    public boolean canEqual(final Object that) {
        return IterableLike$class.canEqual((IterableLike)this, that);
    }
    
    public Object view() {
        return IterableLike$class.view((IterableLike)this);
    }
    
    public IterableView<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> view(final int from, final int until) {
        return (IterableView<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>>)IterableLike$class.view((IterableLike)this, from, until);
    }
    
    public Builder<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> newBuilder() {
        return (Builder<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>>)GenericTraversableTemplate$class.newBuilder((GenericTraversableTemplate)this);
    }
    
    public <B> Builder<B, Iterable<B>> genericBuilder() {
        return (Builder<B, Iterable<B>>)GenericTraversableTemplate$class.genericBuilder((GenericTraversableTemplate)this);
    }
    
    public <A1, A2> Tuple2<Iterable<A1>, Iterable<A2>> unzip(final Function1<Tuple2<String, ConfigEntry>, Tuple2<A1, A2>> asPair) {
        return (Tuple2<Iterable<A1>, Iterable<A2>>)GenericTraversableTemplate$class.unzip((GenericTraversableTemplate)this, (Function1)asPair);
    }
    
    public <A1, A2, A3> Tuple3<Iterable<A1>, Iterable<A2>, Iterable<A3>> unzip3(final Function1<Tuple2<String, ConfigEntry>, Tuple3<A1, A2, A3>> asTriple) {
        return (Tuple3<Iterable<A1>, Iterable<A2>, Iterable<A3>>)GenericTraversableTemplate$class.unzip3((GenericTraversableTemplate)this, (Function1)asTriple);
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
    
    public Combiner<Tuple2<String, ConfigEntry>, ParIterable<Tuple2<String, ConfigEntry>>> parCombiner() {
        return (Combiner<Tuple2<String, ConfigEntry>, ParIterable<Tuple2<String, ConfigEntry>>>)TraversableLike$class.parCombiner((TraversableLike)this);
    }
    
    public boolean hasDefiniteSize() {
        return TraversableLike$class.hasDefiniteSize((TraversableLike)this);
    }
    
    public <B, That> That $plus$plus(final GenTraversableOnce<B> that, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return (That)TraversableLike$class.$plus$plus((TraversableLike)this, (GenTraversableOnce)that, (CanBuildFrom)bf);
    }
    
    public <B, That> That $plus$plus$colon(final TraversableOnce<B> that, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return (That)TraversableLike$class.$plus$plus$colon((TraversableLike)this, (TraversableOnce)that, (CanBuildFrom)bf);
    }
    
    public <B, That> That $plus$plus$colon(final Traversable<B> that, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return (That)TraversableLike$class.$plus$plus$colon((TraversableLike)this, (Traversable)that, (CanBuildFrom)bf);
    }
    
    public <B, That> That map(final Function1<Tuple2<String, ConfigEntry>, B> f, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return (That)TraversableLike$class.map((TraversableLike)this, (Function1)f, (CanBuildFrom)bf);
    }
    
    public <B, That> That flatMap(final Function1<Tuple2<String, ConfigEntry>, GenTraversableOnce<B>> f, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return (That)TraversableLike$class.flatMap((TraversableLike)this, (Function1)f, (CanBuildFrom)bf);
    }
    
    public Object filter(final Function1 p) {
        return TraversableLike$class.filter((TraversableLike)this, p);
    }
    
    public Object filterNot(final Function1 p) {
        return TraversableLike$class.filterNot((TraversableLike)this, p);
    }
    
    public <B, That> That collect(final PartialFunction<Tuple2<String, ConfigEntry>, B> pf, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return (That)TraversableLike$class.collect((TraversableLike)this, (PartialFunction)pf, (CanBuildFrom)bf);
    }
    
    public Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>> partition(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return (Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>>)TraversableLike$class.partition((TraversableLike)this, (Function1)p);
    }
    
    public <K> Map<K, Iterable<Tuple2<String, ConfigEntry>>> groupBy(final Function1<Tuple2<String, ConfigEntry>, K> f) {
        return (Map<K, Iterable<Tuple2<String, ConfigEntry>>>)TraversableLike$class.groupBy((TraversableLike)this, (Function1)f);
    }
    
    public <B, That> That scan(final B z, final Function2<B, B, B> op, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> cbf) {
        return (That)TraversableLike$class.scan((TraversableLike)this, (Object)z, (Function2)op, (CanBuildFrom)cbf);
    }
    
    public <B, That> That scanLeft(final B z, final Function2<B, Tuple2<String, ConfigEntry>, B> op, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return (That)TraversableLike$class.scanLeft((TraversableLike)this, (Object)z, (Function2)op, (CanBuildFrom)bf);
    }
    
    public <B, That> That scanRight(final B z, final Function2<Tuple2<String, ConfigEntry>, B, B> op, final CanBuildFrom<Iterable<Tuple2<String, ConfigEntry>>, B, That> bf) {
        return (That)TraversableLike$class.scanRight((TraversableLike)this, (Object)z, (Function2)op, (CanBuildFrom)bf);
    }
    
    public Option<Tuple2<String, ConfigEntry>> headOption() {
        return (Option<Tuple2<String, ConfigEntry>>)TraversableLike$class.headOption((TraversableLike)this);
    }
    
    public Object tail() {
        return TraversableLike$class.tail((TraversableLike)this);
    }
    
    public Object last() {
        return TraversableLike$class.last((TraversableLike)this);
    }
    
    public Option<Tuple2<String, ConfigEntry>> lastOption() {
        return (Option<Tuple2<String, ConfigEntry>>)TraversableLike$class.lastOption((TraversableLike)this);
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
    
    public Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>> span(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return (Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>>)TraversableLike$class.span((TraversableLike)this, (Function1)p);
    }
    
    public Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>> splitAt(final int n) {
        return (Tuple2<Iterable<Tuple2<String, ConfigEntry>>, Iterable<Tuple2<String, ConfigEntry>>>)TraversableLike$class.splitAt((TraversableLike)this, n);
    }
    
    public Iterator<Iterable<Tuple2<String, ConfigEntry>>> tails() {
        return (Iterator<Iterable<Tuple2<String, ConfigEntry>>>)TraversableLike$class.tails((TraversableLike)this);
    }
    
    public Iterator<Iterable<Tuple2<String, ConfigEntry>>> inits() {
        return (Iterator<Iterable<Tuple2<String, ConfigEntry>>>)TraversableLike$class.inits((TraversableLike)this);
    }
    
    public Traversable<Tuple2<String, ConfigEntry>> toTraversable() {
        return (Traversable<Tuple2<String, ConfigEntry>>)TraversableLike$class.toTraversable((TraversableLike)this);
    }
    
    public <Col> Col to(final CanBuildFrom<Nothing$, Tuple2<String, ConfigEntry>, Col> cbf) {
        return (Col)TraversableLike$class.to((TraversableLike)this, (CanBuildFrom)cbf);
    }
    
    public String toString() {
        return TraversableLike$class.toString((TraversableLike)this);
    }
    
    public String stringPrefix() {
        return TraversableLike$class.stringPrefix((TraversableLike)this);
    }
    
    public FilterMonadic<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>> withFilter(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return (FilterMonadic<Tuple2<String, ConfigEntry>, Iterable<Tuple2<String, ConfigEntry>>>)TraversableLike$class.withFilter((TraversableLike)this, (Function1)p);
    }
    
    public Parallel par() {
        return Parallelizable$class.par((Parallelizable)this);
    }
    
    public List<Tuple2<String, ConfigEntry>> reversed() {
        return (List<Tuple2<String, ConfigEntry>>)TraversableOnce$class.reversed((TraversableOnce)this);
    }
    
    public int size() {
        return TraversableOnce$class.size((TraversableOnce)this);
    }
    
    public boolean nonEmpty() {
        return TraversableOnce$class.nonEmpty((TraversableOnce)this);
    }
    
    public int count(final Function1<Tuple2<String, ConfigEntry>, Object> p) {
        return TraversableOnce$class.count((TraversableOnce)this, (Function1)p);
    }
    
    public <B> Option<B> collectFirst(final PartialFunction<Tuple2<String, ConfigEntry>, B> pf) {
        return (Option<B>)TraversableOnce$class.collectFirst((TraversableOnce)this, (PartialFunction)pf);
    }
    
    public <B> B $div$colon(final B z, final Function2<B, Tuple2<String, ConfigEntry>, B> op) {
        return (B)TraversableOnce$class.$div$colon((TraversableOnce)this, (Object)z, (Function2)op);
    }
    
    public <B> B $colon$bslash(final B z, final Function2<Tuple2<String, ConfigEntry>, B, B> op) {
        return (B)TraversableOnce$class.$colon$bslash((TraversableOnce)this, (Object)z, (Function2)op);
    }
    
    public <B> B foldLeft(final B z, final Function2<B, Tuple2<String, ConfigEntry>, B> op) {
        return (B)TraversableOnce$class.foldLeft((TraversableOnce)this, (Object)z, (Function2)op);
    }
    
    public <B> B reduceLeft(final Function2<B, Tuple2<String, ConfigEntry>, B> op) {
        return (B)TraversableOnce$class.reduceLeft((TraversableOnce)this, (Function2)op);
    }
    
    public <B> Option<B> reduceLeftOption(final Function2<B, Tuple2<String, ConfigEntry>, B> op) {
        return (Option<B>)TraversableOnce$class.reduceLeftOption((TraversableOnce)this, (Function2)op);
    }
    
    public <B> Option<B> reduceRightOption(final Function2<Tuple2<String, ConfigEntry>, B, B> op) {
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
    
    public <B> B aggregate(final Function0<B> z, final Function2<B, Tuple2<String, ConfigEntry>, B> seqop, final Function2<B, B, B> combop) {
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
    
    public List<Tuple2<String, ConfigEntry>> toList() {
        return (List<Tuple2<String, ConfigEntry>>)TraversableOnce$class.toList((TraversableOnce)this);
    }
    
    public Seq<Tuple2<String, ConfigEntry>> toSeq() {
        return (Seq<Tuple2<String, ConfigEntry>>)TraversableOnce$class.toSeq((TraversableOnce)this);
    }
    
    public IndexedSeq<Tuple2<String, ConfigEntry>> toIndexedSeq() {
        return (IndexedSeq<Tuple2<String, ConfigEntry>>)TraversableOnce$class.toIndexedSeq((TraversableOnce)this);
    }
    
    public <B> Buffer<B> toBuffer() {
        return (Buffer<B>)TraversableOnce$class.toBuffer((TraversableOnce)this);
    }
    
    public <B> Set<B> toSet() {
        return (Set<B>)TraversableOnce$class.toSet((TraversableOnce)this);
    }
    
    public Vector<Tuple2<String, ConfigEntry>> toVector() {
        return (Vector<Tuple2<String, ConfigEntry>>)TraversableOnce$class.toVector((TraversableOnce)this);
    }
    
    public <T, U> Map<T, U> toMap(final Predef.less<Tuple2<String, ConfigEntry>, Tuple2<T, U>> ev) {
        return (Map<T, U>)TraversableOnce$class.toMap((TraversableOnce)this, (Predef.less)ev);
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
    
    public StringBuilder addString(final StringBuilder b, final String start, final String sep, final String end) {
        return TraversableOnce$class.addString((TraversableOnce)this, b, start, sep, end);
    }
    
    public StringBuilder addString(final StringBuilder b, final String sep) {
        return TraversableOnce$class.addString((TraversableOnce)this, b, sep);
    }
    
    public StringBuilder addString(final StringBuilder b) {
        return TraversableOnce$class.addString((TraversableOnce)this, b);
    }
    
    public String pfx() {
        return this.pfx;
    }
    
    public Map<String, ConfigEntry> raw() {
        return this.raw;
    }
    
    public void raw_$eq(final Map<String, ConfigEntry> x$1) {
        this.raw = x$1;
    }
    
    public Iterator<Tuple2<String, ConfigEntry>> iterator() {
        return (Iterator<Tuple2<String, ConfigEntry>>)this.raw().iterator();
    }
    
    public <T extends ConfigEntry> Iterable<Tuple2<String, T>> filterType(final Class<T> cls) {
        return (Iterable<Tuple2<String, T>>)((TraversableLike)this.raw().filter((Function1)new ConfigSection$$anonfun$filterType.ConfigSection$$anonfun$filterType$1(this, (Class)cls))).map((Function1)new ConfigSection$$anonfun$filterType.ConfigSection$$anonfun$filterType$2(this), Map$.MODULE$.canBuildFrom());
    }
    
    public Iterable<String> keys() {
        return (Iterable<String>)this.raw().keys();
    }
    
    public <T> T getRaw(final String id, final Class<T> t) {
        final ConfigEntry v = (ConfigEntry)this.raw().apply((Object)id);
        if (t.isInstance(v)) {
            return (T)v;
        }
        throw package$.MODULE$.error(new StringOps(Predef$.MODULE$.augmentString("Config value '%s%s' is of the wrong type, expected %s, got %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.pfx(), id, t.getName(), v.getClass().getName() })));
    }
    
    public void set(final String id, final ConfigEntry v) {
        this.raw_$eq((Map<String, ConfigEntry>)this.raw().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)id), (Object)v)));
    }
    
    public double getDouble(final String id) {
        return this.getRaw(id, EntryDouble.class).v();
    }
    
    public String getString(final String id) {
        return this.getRaw(id, EntryStr.class).v();
    }
    
    public List<Object> getDoubleList(final String id) {
        return this.getRaw(id, EntryNumList.class).v();
    }
    
    public ConfigSection getSection(final String id) {
        return this.getRaw(id, ConfigSection.class);
    }
    
    public List<String> getStringList(final String id) {
        return this.getRaw(id, EntryStrList.class).v();
    }
    
    public final Set<String> trueVals() {
        return this.trueVals;
    }
    
    public boolean getBoolean(final String id) {
        return this.trueVals().contains((Object)this.getString(id).toLowerCase(Locale.US));
    }
    
    public boolean hasValue(final String id) {
        return this.raw().isDefinedAt((Object)id);
    }
    
    public ConfigSection getOrAddSection(final String id) {
        ConfigSection configSection;
        if (this.raw().isDefinedAt((Object)id)) {
            configSection = this.getRaw(id, ConfigSection.class);
        }
        else {
            final ConfigSection newSection = new ConfigSection(new StringBuilder().append((Object)this.pfx()).append((Object)id).append((Object)".").toString());
            this.set(id, newSection);
            configSection = newSection;
        }
        return configSection;
    }
    
    public int getInt(final String id) {
        return (int)RichDouble$.MODULE$.round$extension(Predef$.MODULE$.doubleWrapper(this.getDouble(id)));
    }
    
    public float getFloat(final String id) {
        return (float)this.getDouble(id);
    }
    
    public List<Object> getIntList(final String id) {
        return (List<Object>)this.getDoubleList(id).map((Function1)new ConfigSection$$anonfun$getIntList.ConfigSection$$anonfun$getIntList$1(this), List$.MODULE$.canBuildFrom());
    }
    
    public List<Object> getFloatList(final String id) {
        return (List<Object>)this.getDoubleList(id).map((Function1)new ConfigSection$$anonfun$getFloatList.ConfigSection$$anonfun$getFloatList$1(this), List$.MODULE$.canBuildFrom());
    }
    
    public Color getColor(final String id) {
        final ConfigEntry configEntry = (ConfigEntry)this.raw().apply((Object)id);
        if (!(configEntry instanceof EntryDouble)) {
            if (configEntry instanceof EntryNumList) {
                final List<Object> v = ((EntryNumList)configEntry).v();
                if (v instanceof $colon$colon) {
                    final $colon$colon $colon$colon = ($colon$colon)v;
                    final double r = BoxesRunTime.unboxToDouble($colon$colon.head());
                    final List tl$1 = $colon$colon.tl$1();
                    if (tl$1 instanceof $colon$colon) {
                        final $colon$colon $colon$colon2 = ($colon$colon)tl$1;
                        final double g = BoxesRunTime.unboxToDouble($colon$colon2.head());
                        final List tl$2 = $colon$colon2.tl$1();
                        if (tl$2 instanceof $colon$colon) {
                            final $colon$colon $colon$colon3 = ($colon$colon)tl$2;
                            final double b = BoxesRunTime.unboxToDouble($colon$colon3.head());
                            if (Nil$.MODULE$.equals($colon$colon3.tl$1())) {
                                return new Color((float)r, (float)g, (float)b, Color$.MODULE$.apply$default$4());
                            }
                        }
                    }
                }
            }
            throw package$.MODULE$.error(new StringOps(Predef$.MODULE$.augmentString("Invalid color definition: %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { configEntry })));
        }
        final double c = ((EntryDouble)configEntry).v();
        return Color$.MODULE$.fromInt((int)c);
    }
    
    public ConfigSection copy(final String pfx) {
        return new ConfigSection(pfx);
    }
    
    public String copy$default$1() {
        return this.pfx();
    }
    
    public String productPrefix() {
        return "ConfigSection";
    }
    
    public int productArity() {
        return 1;
    }
    
    public Object productElement(final int x$1) {
        switch (x$1) {
            default: {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            }
            case 0: {
                return this.pfx();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof ConfigSection) {
                final ConfigSection configSection = (ConfigSection)x$1;
                final String pfx = this.pfx();
                final String pfx2 = configSection.pfx();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (pfx == null) {
                            if (pfx2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!pfx.equals(pfx2)) {
                            break Label_0076;
                        }
                        if (configSection.canEqual(this)) {
                            b = true;
                            break Label_0077;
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
    
    public ConfigSection(final String pfx) {
        this.pfx = pfx;
        TraversableOnce$class.$init$((TraversableOnce)this);
        Parallelizable$class.$init$((Parallelizable)this);
        TraversableLike$class.$init$((TraversableLike)this);
        GenericTraversableTemplate$class.$init$((GenericTraversableTemplate)this);
        GenTraversable$class.$init$((GenTraversable)this);
        Traversable$class.$init$((Traversable)this);
        GenIterable$class.$init$((GenIterable)this);
        IterableLike$class.$init$((IterableLike)this);
        Iterable$class.$init$((Iterable)this);
        Product$class.$init$((Product)this);
        this.raw = (Map<String, ConfigEntry>)Predef$.MODULE$.Map().empty().withDefault((Function1)new Serializable() {
            public final Nothing$ apply(final String x) {
                return package$.MODULE$.error(new StringOps(Predef$.MODULE$.augmentString("Config value '%s%s' is missing")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { ConfigSection.this.pfx(), x })));
            }
        });
        this.trueVals = (Set<String>)Predef$.MODULE$.Set().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { "y", "true", "yes", "on" }));
    }
}
