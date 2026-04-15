// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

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

@ScalaSignature(bytes = "\u0006\u0001\u0005]b\u0001B\u0001\u0003\u00016\u0011A\"\u00128uef\u001cFO\u001d'jgRT!a\u0001\u0003\u0002\r\u001d,gn\u00194h\u0015\t)a!A\u0004sK\u000eL\u0007/Z:\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0011\u0001aB\u0005\r\u0011\u0005=\u0001R\"\u0001\u0002\n\u0005E\u0011!aC\"p]\u001aLw-\u00128uef\u0004\"a\u0005\f\u000e\u0003QQ\u0011!F\u0001\u0006g\u000e\fG.Y\u0005\u0003/Q\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u00143%\u0011!\u0004\u0006\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t9\u0001\u0011)\u001a!C\u0001;\u0005\ta/F\u0001\u001f!\ryrE\u000b\b\u0003A\u0015r!!\t\u0013\u000e\u0003\tR!a\t\u0007\u0002\rq\u0012xn\u001c;?\u0013\u0005)\u0012B\u0001\u0014\u0015\u0003\u001d\u0001\u0018mY6bO\u0016L!\u0001K\u0015\u0003\t1K7\u000f\u001e\u0006\u0003MQ\u0001\"a\u000b\u0018\u000f\u0005Ma\u0013BA\u0017\u0015\u0003\u0019\u0001&/\u001a3fM&\u0011q\u0006\r\u0002\u0007'R\u0014\u0018N\\4\u000b\u00055\"\u0002\u0002\u0003\u001a\u0001\u0005#\u0005\u000b\u0011\u0002\u0010\u0002\u0005Y\u0004\u0003\"\u0002\u001b\u0001\t\u0003)\u0014A\u0002\u001fj]&$h\b\u0006\u00027oA\u0011q\u0002\u0001\u0005\u00069M\u0002\rA\b\u0005\bs\u0001\t\t\u0011\"\u0001;\u0003\u0011\u0019w\u000e]=\u0015\u0005YZ\u0004b\u0002\u000f9!\u0003\u0005\rA\b\u0005\b{\u0001\t\n\u0011\"\u0001?\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012a\u0010\u0016\u0003=\u0001[\u0013!\u0011\t\u0003\u0005\u001ek\u0011a\u0011\u0006\u0003\t\u0016\u000b\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005\u0019#\u0012AC1o]>$\u0018\r^5p]&\u0011\u0001j\u0011\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007b\u0002&\u0001\u0003\u0003%\teS\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u00031\u0003\"!\u0014*\u000e\u00039S!a\u0014)\u0002\t1\fgn\u001a\u0006\u0002#\u0006!!.\u0019<b\u0013\tyc\nC\u0004U\u0001\u0005\u0005I\u0011A+\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003Y\u0003\"aE,\n\u0005a#\"aA%oi\"9!\fAA\u0001\n\u0003Y\u0016A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u00039~\u0003\"aE/\n\u0005y#\"aA!os\"9\u0001-WA\u0001\u0002\u00041\u0016a\u0001=%c!9!\rAA\u0001\n\u0003\u001a\u0017a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003\u0011\u00042!\u001a5]\u001b\u00051'BA4\u0015\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003S\u001a\u0014\u0001\"\u0013;fe\u0006$xN\u001d\u0005\bW\u0002\t\t\u0011\"\u0001m\u0003!\u0019\u0017M\\#rk\u0006dGCA7q!\t\u0019b.\u0003\u0002p)\t9!i\\8mK\u0006t\u0007b\u00021k\u0003\u0003\u0005\r\u0001\u0018\u0005\be\u0002\t\t\u0011\"\u0011t\u0003!A\u0017m\u001d5D_\u0012,G#\u0001,\t\u000fU\u0004\u0011\u0011!C!m\u0006AAo\\*ue&tw\rF\u0001M\u0011\u001dA\b!!A\u0005Be\fa!Z9vC2\u001cHCA7{\u0011\u001d\u0001w/!AA\u0002q;q\u0001 \u0002\u0002\u0002#\u0005Q0\u0001\u0007F]R\u0014\u0018p\u0015;s\u0019&\u001cH\u000f\u0005\u0002\u0010}\u001a9\u0011AAA\u0001\u0012\u0003y8\u0003\u0002@\u0002\u0002a\u0001b!a\u0001\u0002\ny1TBAA\u0003\u0015\r\t9\u0001F\u0001\beVtG/[7f\u0013\u0011\tY!!\u0002\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t\u0017\u0007\u0003\u00045}\u0012\u0005\u0011q\u0002\u000b\u0002{\"9QO`A\u0001\n\u000b2\b\"CA\u000b}\u0006\u0005I\u0011QA\f\u0003\u0015\t\u0007\u000f\u001d7z)\r1\u0014\u0011\u0004\u0005\u00079\u0005M\u0001\u0019\u0001\u0010\t\u0013\u0005ua0!A\u0005\u0002\u0006}\u0011aB;oCB\u0004H.\u001f\u000b\u0005\u0003C\t9\u0003\u0005\u0003\u0014\u0003Gq\u0012bAA\u0013)\t1q\n\u001d;j_:D\u0011\"!\u000b\u0002\u001c\u0005\u0005\t\u0019\u0001\u001c\u0002\u0007a$\u0003\u0007C\u0005\u0002.y\f\t\u0011\"\u0003\u00020\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t\t\u0004E\u0002N\u0003gI1!!\u000eO\u0005\u0019y%M[3di\u0002")
public class EntryStrList extends ConfigEntry implements Product, Serializable
{
    private final List<String> v;
    
    public static Option<List<String>> unapply(final EntryStrList x$0) {
        return EntryStrList$.MODULE$.unapply(x$0);
    }
    
    public static EntryStrList apply(final List<String> v) {
        return EntryStrList$.MODULE$.apply(v);
    }
    
    public static <A> Function1<List<String>, A> andThen(final Function1<EntryStrList, A> function1) {
        return (Function1<List<String>, A>)EntryStrList$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, EntryStrList> compose(final Function1<A, List<String>> function1) {
        return (Function1<A, EntryStrList>)EntryStrList$.MODULE$.compose((Function1)function1);
    }
    
    public List<String> v() {
        return this.v;
    }
    
    public EntryStrList copy(final List<String> v) {
        return new EntryStrList(v);
    }
    
    public List<String> copy$default$1() {
        return this.v();
    }
    
    public String productPrefix() {
        return "EntryStrList";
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
                return this.v();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof EntryStrList;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof EntryStrList) {
                final EntryStrList list = (EntryStrList)x$1;
                final List<String> v = this.v();
                final List<String> v2 = list.v();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (v == null) {
                            if (v2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!v.equals(v2)) {
                            break Label_0076;
                        }
                        if (list.canEqual(this)) {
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
    
    public EntryStrList(final List<String> v) {
        this.v = v;
        Product$class.$init$((Product)this);
    }
}
