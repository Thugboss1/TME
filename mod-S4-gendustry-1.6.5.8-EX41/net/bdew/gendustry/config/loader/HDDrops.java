// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005]b\u0001B\u0001\u0003\u00016\u0011q\u0001\u0013#Ee>\u00048O\u0003\u0002\u0004\t\u00051An\\1eKJT!!\u0002\u0004\u0002\r\r|gNZ5h\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0015\u0001a\u0002\u0006\r\u001c!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fMB\u0011QCF\u0007\u0002\u0005%\u0011qC\u0001\u0002\u0011\u0011&4X\rR3g'R\fG/Z7f]R\u0004\"aD\r\n\u0005i\u0001\"a\u0002)s_\u0012,8\r\u001e\t\u0003\u001fqI!!\b\t\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011}\u0001!Q3A\u0005\u0002\u0001\nQ\u0001\u001a:paN,\u0012!\t\t\u0004E)jcBA\u0012)\u001d\t!s%D\u0001&\u0015\t1C\"\u0001\u0004=e>|GOP\u0005\u0002#%\u0011\u0011\u0006E\u0001\ba\u0006\u001c7.Y4f\u0013\tYCF\u0001\u0003MSN$(BA\u0015\u0011!\t)b&\u0003\u00020\u0005\ti\u0001*\u001b<f\tJ|\u0007/\u00128uefD\u0001\"\r\u0001\u0003\u0012\u0003\u0006I!I\u0001\u0007IJ|\u0007o\u001d\u0011\t\u000bM\u0002A\u0011\u0001\u001b\u0002\rqJg.\u001b;?)\t)d\u0007\u0005\u0002\u0016\u0001!)qD\ra\u0001C!9\u0001\bAA\u0001\n\u0003I\u0014\u0001B2paf$\"!\u000e\u001e\t\u000f}9\u0004\u0013!a\u0001C!9A\bAI\u0001\n\u0003i\u0014AD2paf$C-\u001a4bk2$H%M\u000b\u0002})\u0012\u0011eP\u0016\u0002\u0001B\u0011\u0011IR\u0007\u0002\u0005*\u00111\tR\u0001\nk:\u001c\u0007.Z2lK\u0012T!!\u0012\t\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002H\u0005\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000f%\u0003\u0011\u0011!C!\u0015\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012a\u0013\t\u0003\u0019Fk\u0011!\u0014\u0006\u0003\u001d>\u000bA\u0001\\1oO*\t\u0001+\u0001\u0003kCZ\f\u0017B\u0001*N\u0005\u0019\u0019FO]5oO\"9A\u000bAA\u0001\n\u0003)\u0016\u0001\u00049s_\u0012,8\r^!sSRLX#\u0001,\u0011\u0005=9\u0016B\u0001-\u0011\u0005\rIe\u000e\u001e\u0005\b5\u0002\t\t\u0011\"\u0001\\\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"\u0001X0\u0011\u0005=i\u0016B\u00010\u0011\u0005\r\te.\u001f\u0005\bAf\u000b\t\u00111\u0001W\u0003\rAH%\r\u0005\bE\u0002\t\t\u0011\"\u0011d\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#\u00013\u0011\u0007\u0015DG,D\u0001g\u0015\t9\u0007#\u0001\u0006d_2dWm\u0019;j_:L!!\u001b4\u0003\u0011%#XM]1u_JDqa\u001b\u0001\u0002\u0002\u0013\u0005A.\u0001\u0005dC:,\u0015/^1m)\ti\u0007\u000f\u0005\u0002\u0010]&\u0011q\u000e\u0005\u0002\b\u0005>|G.Z1o\u0011\u001d\u0001'.!AA\u0002qCqA\u001d\u0001\u0002\u0002\u0013\u00053/\u0001\u0005iCND7i\u001c3f)\u00051\u0006bB;\u0001\u0003\u0003%\tE^\u0001\ti>\u001cFO]5oOR\t1\nC\u0004y\u0001\u0005\u0005I\u0011I=\u0002\r\u0015\fX/\u00197t)\ti'\u0010C\u0004ao\u0006\u0005\t\u0019\u0001/\b\u000fq\u0014\u0011\u0011!E\u0001{\u00069\u0001\n\u0012#s_B\u001c\bCA\u000b\u007f\r\u001d\t!!!A\t\u0002}\u001cBA`A\u00017A1\u00111AA\u0005CUj!!!\u0002\u000b\u0007\u0005\u001d\u0001#A\u0004sk:$\u0018.\\3\n\t\u0005-\u0011Q\u0001\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\f\u0004BB\u001a\u007f\t\u0003\ty\u0001F\u0001~\u0011\u001d)h0!A\u0005FYD\u0011\"!\u0006\u007f\u0003\u0003%\t)a\u0006\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0007U\nI\u0002\u0003\u0004 \u0003'\u0001\r!\t\u0005\n\u0003;q\u0018\u0011!CA\u0003?\tq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002\"\u0005\u001d\u0002\u0003B\b\u0002$\u0005J1!!\n\u0011\u0005\u0019y\u0005\u000f^5p]\"I\u0011\u0011FA\u000e\u0003\u0003\u0005\r!N\u0001\u0004q\u0012\u0002\u0004\"CA\u0017}\u0006\u0005I\u0011BA\u0018\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005E\u0002c\u0001'\u00024%\u0019\u0011QG'\u0003\r=\u0013'.Z2u\u0001")
public class HDDrops implements HiveDefStatement, Product, Serializable
{
    private final List<HiveDropEntry> drops;
    
    public static Option<List<HiveDropEntry>> unapply(final HDDrops x$0) {
        return HDDrops$.MODULE$.unapply(x$0);
    }
    
    public static HDDrops apply(final List<HiveDropEntry> drops) {
        return HDDrops$.MODULE$.apply(drops);
    }
    
    public static <A> Function1<List<HiveDropEntry>, A> andThen(final Function1<HDDrops, A> function1) {
        return (Function1<List<HiveDropEntry>, A>)HDDrops$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDDrops> compose(final Function1<A, List<HiveDropEntry>> function1) {
        return (Function1<A, HDDrops>)HDDrops$.MODULE$.compose((Function1)function1);
    }
    
    public List<HiveDropEntry> drops() {
        return this.drops;
    }
    
    public HDDrops copy(final List<HiveDropEntry> drops) {
        return new HDDrops(drops);
    }
    
    public List<HiveDropEntry> copy$default$1() {
        return this.drops();
    }
    
    public String productPrefix() {
        return "HDDrops";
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
                return this.drops();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDDrops;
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
            if (x$1 instanceof HDDrops) {
                final HDDrops hdDrops = (HDDrops)x$1;
                final List<HiveDropEntry> drops = this.drops();
                final List<HiveDropEntry> drops2 = hdDrops.drops();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (drops == null) {
                            if (drops2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!drops.equals(drops2)) {
                            break Label_0076;
                        }
                        if (hdDrops.canEqual(this)) {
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
    
    public HDDrops(final List<HiveDropEntry> drops) {
        this.drops = drops;
        Product$class.$init$((Product)this);
    }
}
