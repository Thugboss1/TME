// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Product$class;
import net.bdew.lib.nbt.Type$;
import scala.math.Numeric;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005-d\u0001B\u0001\u0003\u0001.\u0011A\u0002R1uCNcw\u000e\u001e'p]\u001eT!a\u0001\u0003\u0002\t\u0011\fG/\u0019\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\t\u0001aa#\u0007\t\u0004\u001b9\u0001R\"\u0001\u0002\n\u0005=\u0011!A\u0005#bi\u0006\u001cFn\u001c;Ok6,'/[2O\u0005R\u0003\"!\u0005\u000b\u000e\u0003IQ\u0011aE\u0001\u0006g\u000e\fG.Y\u0005\u0003+I\u0011A\u0001T8oOB\u0011\u0011cF\u0005\u00031I\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u00125%\u00111D\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t;\u0001\u0011)\u001a!C\u0001=\u0005!a.Y7f+\u0005y\u0002C\u0001\u0011$\u001d\t\t\u0012%\u0003\u0002#%\u00051\u0001K]3eK\u001aL!\u0001J\u0013\u0003\rM#(/\u001b8h\u0015\t\u0011#\u0003\u0003\u0005(\u0001\tE\t\u0015!\u0003 \u0003\u0015q\u0017-\\3!\u0011!I\u0003A!f\u0001\n\u0003Q\u0013A\u00029be\u0016tG/F\u0001,!\tas&D\u0001.\u0015\tq#!\u0001\u0003cCN,\u0017B\u0001\u0019.\u0005E!\u0015\r^1TY>$8i\u001c8uC&tWM\u001d\u0005\te\u0001\u0011\t\u0012)A\u0005W\u00059\u0001/\u0019:f]R\u0004\u0003\u0002\u0003\u001b\u0001\u0005+\u0007I\u0011A\u001b\u0002\u000f\u0011,g-Y;miV\t\u0001\u0003\u0003\u00058\u0001\tE\t\u0015!\u0003\u0011\u0003!!WMZ1vYR\u0004\u0003\"B\u001d\u0001\t\u0003Q\u0014A\u0002\u001fj]&$h\b\u0006\u0003<yur\u0004CA\u0007\u0001\u0011\u0015i\u0002\b1\u0001 \u0011\u0015I\u0003\b1\u0001,\u0011\u001d!\u0004\b%AA\u0002AAq\u0001\u0011\u0001\u0002\u0002\u0013\u0005\u0011)\u0001\u0003d_BLH\u0003B\u001eC\u0007\u0012Cq!H \u0011\u0002\u0003\u0007q\u0004C\u0004*\u007fA\u0005\t\u0019A\u0016\t\u000fQz\u0004\u0013!a\u0001!!9a\tAI\u0001\n\u00039\u0015AD2paf$C-\u001a4bk2$H%M\u000b\u0002\u0011*\u0012q$S\u0016\u0002\u0015B\u00111\nU\u0007\u0002\u0019*\u0011QJT\u0001\nk:\u001c\u0007.Z2lK\u0012T!a\u0014\n\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002R\u0019\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000fM\u0003\u0011\u0013!C\u0001)\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012T#A++\u0005-J\u0005bB,\u0001#\u0003%\t\u0001W\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00134+\u0005I&F\u0001\tJ\u0011\u001dY\u0006!!A\u0005Bq\u000bQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#A/\u0011\u0005y\u001bW\"A0\u000b\u0005\u0001\f\u0017\u0001\u00027b]\u001eT\u0011AY\u0001\u0005U\u00064\u0018-\u0003\u0002%?\"9Q\rAA\u0001\n\u00031\u0017\u0001\u00049s_\u0012,8\r^!sSRLX#A4\u0011\u0005EA\u0017BA5\u0013\u0005\rIe\u000e\u001e\u0005\bW\u0002\t\t\u0011\"\u0001m\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"!\u001c9\u0011\u0005Eq\u0017BA8\u0013\u0005\r\te.\u001f\u0005\bc*\f\t\u00111\u0001h\u0003\rAH%\r\u0005\bg\u0002\t\t\u0011\"\u0011u\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#A;\u0011\u0007YLX.D\u0001x\u0015\tA(#\u0001\u0006d_2dWm\u0019;j_:L!A_<\u0003\u0011%#XM]1u_JDq\u0001 \u0001\u0002\u0002\u0013\u0005Q0\u0001\u0005dC:,\u0015/^1m)\rq\u00181\u0001\t\u0003#}L1!!\u0001\u0013\u0005\u001d\u0011un\u001c7fC:Dq!]>\u0002\u0002\u0003\u0007Q\u000eC\u0005\u0002\b\u0001\t\t\u0011\"\u0011\u0002\n\u0005A\u0001.Y:i\u0007>$W\rF\u0001h\u0011%\ti\u0001AA\u0001\n\u0003\ny!\u0001\u0005u_N#(/\u001b8h)\u0005i\u0006\"CA\n\u0001\u0005\u0005I\u0011IA\u000b\u0003\u0019)\u0017/^1mgR\u0019a0a\u0006\t\u0011E\f\t\"!AA\u00025<\u0011\"a\u0007\u0003\u0003\u0003E\t!!\b\u0002\u0019\u0011\u000bG/Y*m_RduN\\4\u0011\u00075\tyB\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA\u0011'\u0015\ty\"a\t\u001a!!\t)#a\u000b WAYTBAA\u0014\u0015\r\tICE\u0001\beVtG/[7f\u0013\u0011\ti#a\n\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t7\u0007C\u0004:\u0003?!\t!!\r\u0015\u0005\u0005u\u0001BCA\u0007\u0003?\t\t\u0011\"\u0012\u0002\u0010!Q\u0011qGA\u0010\u0003\u0003%\t)!\u000f\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u000fm\nY$!\u0010\u0002@!1Q$!\u000eA\u0002}Aa!KA\u001b\u0001\u0004Y\u0003\u0002\u0003\u001b\u00026A\u0005\t\u0019\u0001\t\t\u0015\u0005\r\u0013qDA\u0001\n\u0003\u000b)%A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005\u001d\u00131\u000b\t\u0006#\u0005%\u0013QJ\u0005\u0004\u0003\u0017\u0012\"AB(qi&|g\u000e\u0005\u0004\u0012\u0003\u001fz2\u0006E\u0005\u0004\u0003#\u0012\"A\u0002+va2,7\u0007C\u0005\u0002V\u0005\u0005\u0013\u0011!a\u0001w\u0005\u0019\u0001\u0010\n\u0019\t\u0013\u0005e\u0013qDI\u0001\n\u0003A\u0016a\u0007\u0013mKN\u001c\u0018N\\5uI\u001d\u0014X-\u0019;fe\u0012\"WMZ1vYR$3\u0007C\u0005\u0002^\u0005}\u0011\u0013!C\u00011\u0006y\u0011\r\u001d9ms\u0012\"WMZ1vYR$3\u0007\u0003\u0006\u0002b\u0005}\u0011\u0011!C\u0005\u0003G\n1B]3bIJ+7o\u001c7wKR\u0011\u0011Q\r\t\u0004=\u0006\u001d\u0014bAA5?\n1qJ\u00196fGR\u0004")
public class DataSlotLong extends DataSlotNumericNBT<Object> implements Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final long default;
    
    public static long apply$default$3() {
        return DataSlotLong$.MODULE$.apply$default$3();
    }
    
    public static long $lessinit$greater$default$3() {
        return DataSlotLong$.MODULE$.$lessinit$greater$default$3();
    }
    
    public static Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotLong x$0) {
        return DataSlotLong$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotLong apply(final String name, final DataSlotContainer parent, final long default1) {
        return DataSlotLong$.MODULE$.apply(name, parent, default1);
    }
    
    public static Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotLong> tupled() {
        return (Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotLong>)DataSlotLong$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotLong>>> curried() {
        return (Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotLong>>>)DataSlotLong$.MODULE$.curried();
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public long default() {
        return this.default;
    }
    
    public DataSlotLong copy(final String name, final DataSlotContainer parent, final long default) {
        return new DataSlotLong(name, parent, default);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public long copy$default$3() {
        return this.default();
    }
    
    public String productPrefix() {
        return "DataSlotLong";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToLong(this.default());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotLong;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), Statics.anyHash((Object)this.parent())), Statics.longHash(this.default())), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotLong) {
                final DataSlotLong dataSlotLong = (DataSlotLong)x$1;
                final String name = this.name();
                final String name2 = dataSlotLong.name();
                boolean b = false;
                Label_0122: {
                    Label_0121: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0121;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0121;
                        }
                        final DataSlotContainer parent = this.parent();
                        final DataSlotContainer parent2 = dataSlotLong.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0121;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0121;
                        }
                        if (this.default() == dataSlotLong.default() && dataSlotLong.canEqual(this)) {
                            b = true;
                            break Label_0122;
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
    
    public DataSlotLong(final String name, final DataSlotContainer parent, final long default) {
        this.name = name;
        this.parent = parent;
        this.default = default;
        super((scala.math.Numeric<Object>)Numeric.Numeric$LongIsIntegral$.MODULE$, Type$.MODULE$.TLong());
        Product$class.$init$((Product)this);
    }
}
