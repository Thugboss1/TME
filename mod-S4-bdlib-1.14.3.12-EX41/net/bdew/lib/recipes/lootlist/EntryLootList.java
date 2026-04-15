// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.lootlist;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import net.bdew.lib.recipes.StackRef;
import scala.Tuple2;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.recipes.gencfg.ConfigEntry;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015c\u0001B\u0001\u0003\u00016\u0011Q\"\u00128uefdun\u001c;MSN$(BA\u0002\u0005\u0003!awn\u001c;mSN$(BA\u0003\u0007\u0003\u001d\u0011XmY5qKNT!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\u000f)i\u0001\"a\u0004\n\u000e\u0003AQ!!\u0005\u0003\u0002\r\u001d,gn\u00194h\u0013\t\u0019\u0002CA\u0006D_:4\u0017nZ#oiJL\bCA\u000b\u0019\u001b\u00051\"\"A\f\u0002\u000bM\u001c\u0017\r\\1\n\u0005e1\"a\u0002)s_\u0012,8\r\u001e\t\u0003+mI!\u0001\b\f\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011y\u0001!Q3A\u0005\u0002}\tA\u0001\\5tiV\t\u0001\u0005E\u0002\"S1r!AI\u0014\u000f\u0005\r2S\"\u0001\u0013\u000b\u0005\u0015b\u0011A\u0002\u001fs_>$h(C\u0001\u0018\u0013\tAc#A\u0004qC\u000e\\\u0017mZ3\n\u0005)Z#\u0001\u0002'jgRT!\u0001\u000b\f\u0011\tUisFM\u0005\u0003]Y\u0011a\u0001V;qY\u0016\u0014\u0004CA\u000b1\u0013\t\tdC\u0001\u0004E_V\u0014G.\u001a\t\u0003gQj\u0011\u0001B\u0005\u0003k\u0011\u0011\u0001b\u0015;bG.\u0014VM\u001a\u0005\to\u0001\u0011\t\u0012)A\u0005A\u0005)A.[:uA!)\u0011\b\u0001C\u0001u\u00051A(\u001b8jiz\"\"aO\u001f\u0011\u0005q\u0002Q\"\u0001\u0002\t\u000byA\u0004\u0019\u0001\u0011\t\u000f}\u0002\u0011\u0011!C\u0001\u0001\u0006!1m\u001c9z)\tY\u0014\tC\u0004\u001f}A\u0005\t\u0019\u0001\u0011\t\u000f\r\u0003\u0011\u0013!C\u0001\t\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#A#+\u0005\u000125&A$\u0011\u0005!kU\"A%\u000b\u0005)[\u0015!C;oG\",7m[3e\u0015\tae#\u0001\u0006b]:|G/\u0019;j_:L!AT%\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004Q\u0001\u0005\u0005I\u0011I)\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005\u0011\u0006CA*Y\u001b\u0005!&BA+W\u0003\u0011a\u0017M\\4\u000b\u0003]\u000bAA[1wC&\u0011\u0011\f\u0016\u0002\u0007'R\u0014\u0018N\\4\t\u000fm\u0003\u0011\u0011!C\u00019\u0006a\u0001O]8ek\u000e$\u0018I]5usV\tQ\f\u0005\u0002\u0016=&\u0011qL\u0006\u0002\u0004\u0013:$\bbB1\u0001\u0003\u0003%\tAY\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\t\u0019g\r\u0005\u0002\u0016I&\u0011QM\u0006\u0002\u0004\u0003:L\bbB4a\u0003\u0003\u0005\r!X\u0001\u0004q\u0012\n\u0004bB5\u0001\u0003\u0003%\tE[\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\t1\u000eE\u0002m_\u000el\u0011!\u001c\u0006\u0003]Z\t!bY8mY\u0016\u001cG/[8o\u0013\t\u0001XN\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001d\u0011\b!!A\u0005\u0002M\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003i^\u0004\"!F;\n\u0005Y4\"a\u0002\"p_2,\u0017M\u001c\u0005\bOF\f\t\u00111\u0001d\u0011\u001dI\b!!A\u0005Bi\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002;\"9A\u0010AA\u0001\n\u0003j\u0018\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003IC\u0001b \u0001\u0002\u0002\u0013\u0005\u0013\u0011A\u0001\u0007KF,\u0018\r\\:\u0015\u0007Q\f\u0019\u0001C\u0004h}\u0006\u0005\t\u0019A2\b\u0013\u0005\u001d!!!A\t\u0002\u0005%\u0011!D#oiJLHj\\8u\u0019&\u001cH\u000fE\u0002=\u0003\u00171\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011QB\n\u0006\u0003\u0017\tyA\u0007\t\u0007\u0003#\t9\u0002I\u001e\u000e\u0005\u0005M!bAA\u000b-\u00059!/\u001e8uS6,\u0017\u0002BA\r\u0003'\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c82\u0011\u001dI\u00141\u0002C\u0001\u0003;!\"!!\u0003\t\u0011q\fY!!A\u0005FuD!\"a\t\u0002\f\u0005\u0005I\u0011QA\u0013\u0003\u0015\t\u0007\u000f\u001d7z)\rY\u0014q\u0005\u0005\u0007=\u0005\u0005\u0002\u0019\u0001\u0011\t\u0015\u0005-\u00121BA\u0001\n\u0003\u000bi#A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005=\u0012Q\u0007\t\u0005+\u0005E\u0002%C\u0002\u00024Y\u0011aa\u00149uS>t\u0007\"CA\u001c\u0003S\t\t\u00111\u0001<\u0003\rAH\u0005\r\u0005\u000b\u0003w\tY!!A\u0005\n\u0005u\u0012a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a\u0010\u0011\u0007M\u000b\t%C\u0002\u0002DQ\u0013aa\u00142kK\u000e$\b")
public class EntryLootList extends ConfigEntry implements Product, Serializable
{
    private final List<Tuple2<Object, StackRef>> list;
    
    public static Option<List<Tuple2<Object, StackRef>>> unapply(final EntryLootList x$0) {
        return EntryLootList$.MODULE$.unapply(x$0);
    }
    
    public static EntryLootList apply(final List<Tuple2<Object, StackRef>> list) {
        return EntryLootList$.MODULE$.apply(list);
    }
    
    public static <A> Function1<List<Tuple2<Object, StackRef>>, A> andThen(final Function1<EntryLootList, A> function1) {
        return (Function1<List<Tuple2<Object, StackRef>>, A>)EntryLootList$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, EntryLootList> compose(final Function1<A, List<Tuple2<Object, StackRef>>> function1) {
        return (Function1<A, EntryLootList>)EntryLootList$.MODULE$.compose((Function1)function1);
    }
    
    public List<Tuple2<Object, StackRef>> list() {
        return this.list;
    }
    
    public EntryLootList copy(final List<Tuple2<Object, StackRef>> list) {
        return new EntryLootList(list);
    }
    
    public List<Tuple2<Object, StackRef>> copy$default$1() {
        return this.list();
    }
    
    public String productPrefix() {
        return "EntryLootList";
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
                return this.list();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof EntryLootList;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof EntryLootList) {
                final EntryLootList list = (EntryLootList)x$1;
                final List<Tuple2<Object, StackRef>> list2 = this.list();
                final List<Tuple2<Object, StackRef>> list3 = list.list();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (list2 == null) {
                            if (list3 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!list2.equals(list3)) {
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
    
    public EntryLootList(final List<Tuple2<Object, StackRef>> list) {
        this.list = list;
        Product$class.$init$((Product)this);
    }
}
