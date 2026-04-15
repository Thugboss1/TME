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

@ScalaSignature(bytes = "\u0006\u0001\u0005Eb\u0001B\u0001\u0003\u00016\u0011A\"\u00128ueftU/\u001c'jgRT!a\u0001\u0003\u0002\r\u001d,gn\u00194h\u0015\t)a!A\u0004sK\u000eL\u0007/Z:\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0011\u0001aB\u0005\r\u0011\u0005=\u0001R\"\u0001\u0002\n\u0005E\u0011!aC\"p]\u001aLw-\u00128uef\u0004\"a\u0005\f\u000e\u0003QQ\u0011!F\u0001\u0006g\u000e\fG.Y\u0005\u0003/Q\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u00143%\u0011!\u0004\u0006\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t9\u0001\u0011)\u001a!C\u0001;\u0005\ta/F\u0001\u001f!\ryrE\u000b\b\u0003A\u0015r!!\t\u0013\u000e\u0003\tR!a\t\u0007\u0002\rq\u0012xn\u001c;?\u0013\u0005)\u0012B\u0001\u0014\u0015\u0003\u001d\u0001\u0018mY6bO\u0016L!\u0001K\u0015\u0003\t1K7\u000f\u001e\u0006\u0003MQ\u0001\"aE\u0016\n\u00051\"\"A\u0002#pk\ndW\r\u0003\u0005/\u0001\tE\t\u0015!\u0003\u001f\u0003\t1\b\u0005C\u00031\u0001\u0011\u0005\u0011'\u0001\u0004=S:LGO\u0010\u000b\u0003eM\u0002\"a\u0004\u0001\t\u000bqy\u0003\u0019\u0001\u0010\t\u000fU\u0002\u0011\u0011!C\u0001m\u0005!1m\u001c9z)\t\u0011t\u0007C\u0004\u001diA\u0005\t\u0019\u0001\u0010\t\u000fe\u0002\u0011\u0013!C\u0001u\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#A\u001e+\u0005ya4&A\u001f\u0011\u0005y\u001aU\"A \u000b\u0005\u0001\u000b\u0015!C;oG\",7m[3e\u0015\t\u0011E#\u0001\u0006b]:|G/\u0019;j_:L!\u0001R \u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004G\u0001\u0005\u0005I\u0011I$\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005A\u0005CA%O\u001b\u0005Q%BA&M\u0003\u0011a\u0017M\\4\u000b\u00035\u000bAA[1wC&\u0011qJ\u0013\u0002\u0007'R\u0014\u0018N\\4\t\u000fE\u0003\u0011\u0011!C\u0001%\u0006a\u0001O]8ek\u000e$\u0018I]5usV\t1\u000b\u0005\u0002\u0014)&\u0011Q\u000b\u0006\u0002\u0004\u0013:$\bbB,\u0001\u0003\u0003%\t\u0001W\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\tIF\f\u0005\u0002\u00145&\u00111\f\u0006\u0002\u0004\u0003:L\bbB/W\u0003\u0003\u0005\raU\u0001\u0004q\u0012\n\u0004bB0\u0001\u0003\u0003%\t\u0005Y\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\t\u0011\rE\u0002cKfk\u0011a\u0019\u0006\u0003IR\t!bY8mY\u0016\u001cG/[8o\u0013\t17M\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001dA\u0007!!A\u0005\u0002%\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003U6\u0004\"aE6\n\u00051$\"a\u0002\"p_2,\u0017M\u001c\u0005\b;\u001e\f\t\u00111\u0001Z\u0011\u001dy\u0007!!A\u0005BA\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002'\"9!\u000fAA\u0001\n\u0003\u001a\u0018\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003!Cq!\u001e\u0001\u0002\u0002\u0013\u0005c/\u0001\u0004fcV\fGn\u001d\u000b\u0003U^Dq!\u0018;\u0002\u0002\u0003\u0007\u0011lB\u0004z\u0005\u0005\u0005\t\u0012\u0001>\u0002\u0019\u0015sGO]=Ok6d\u0015n\u001d;\u0011\u0005=YhaB\u0001\u0003\u0003\u0003E\t\u0001`\n\u0004wvD\u0002#\u0002@\u0002\u0004y\u0011T\"A@\u000b\u0007\u0005\u0005A#A\u0004sk:$\u0018.\\3\n\u0007\u0005\u0015qPA\tBEN$(/Y2u\rVt7\r^5p]FBa\u0001M>\u0005\u0002\u0005%A#\u0001>\t\u000fI\\\u0018\u0011!C#g\"I\u0011qB>\u0002\u0002\u0013\u0005\u0015\u0011C\u0001\u0006CB\u0004H.\u001f\u000b\u0004e\u0005M\u0001B\u0002\u000f\u0002\u000e\u0001\u0007a\u0004C\u0005\u0002\u0018m\f\t\u0011\"!\u0002\u001a\u00059QO\\1qa2LH\u0003BA\u000e\u0003C\u0001BaEA\u000f=%\u0019\u0011q\u0004\u000b\u0003\r=\u0003H/[8o\u0011%\t\u0019#!\u0006\u0002\u0002\u0003\u0007!'A\u0002yIAB\u0011\"a\n|\u0003\u0003%I!!\u000b\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003W\u00012!SA\u0017\u0013\r\tyC\u0013\u0002\u0007\u001f\nTWm\u0019;")
public class EntryNumList extends ConfigEntry implements Product, Serializable
{
    private final List<Object> v;
    
    public static Option<List<Object>> unapply(final EntryNumList x$0) {
        return EntryNumList$.MODULE$.unapply(x$0);
    }
    
    public static EntryNumList apply(final List<Object> v) {
        return EntryNumList$.MODULE$.apply(v);
    }
    
    public static <A> Function1<List<Object>, A> andThen(final Function1<EntryNumList, A> function1) {
        return (Function1<List<Object>, A>)EntryNumList$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, EntryNumList> compose(final Function1<A, List<Object>> function1) {
        return (Function1<A, EntryNumList>)EntryNumList$.MODULE$.compose((Function1)function1);
    }
    
    public List<Object> v() {
        return this.v;
    }
    
    public EntryNumList copy(final List<Object> v) {
        return new EntryNumList(v);
    }
    
    public List<Object> copy$default$1() {
        return this.v();
    }
    
    public String productPrefix() {
        return "EntryNumList";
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
        return x$1 instanceof EntryNumList;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof EntryNumList) {
                final EntryNumList list = (EntryNumList)x$1;
                final List<Object> v = this.v();
                final List<Object> v2 = list.v();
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
    
    public EntryNumList(final List<Object> v) {
        this.v = v;
        Product$class.$init$((Product)this);
    }
}
