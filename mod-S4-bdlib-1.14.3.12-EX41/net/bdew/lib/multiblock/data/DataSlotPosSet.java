// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import net.bdew.lib.data.base.UpdateKind$;
import scala.Predef$;
import scala.collection.mutable.Set$;
import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.collection.TraversableOnce;
import net.bdew.lib.nbt.Type;
import scala.collection.Iterable;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import net.minecraft.nbt.NBTTagCompound;
import scala.collection.Seq;
import scala.Function1;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import scala.runtime.TraitSetter;
import scala.Tuple2;
import scala.Option;
import scala.Enumeration;
import net.minecraft.util.math.BlockPos;
import scala.collection.mutable.Set;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.data.base.DataSlot;

@ScalaSignature(bytes = "\u0006\u0001\u0005]f\u0001B\u0001\u0003\u00016\u0011a\u0002R1uCNcw\u000e\u001e)pgN+GO\u0003\u0002\u0004\t\u0005!A-\u0019;b\u0015\t)a!\u0001\u0006nk2$\u0018N\u00197pG.T!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011#\u0002\u0001\u000f)mq\u0002CA\b\u0013\u001b\u0005\u0001\"\"A\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005M\u0001\"AB!osJ+g\r\u0005\u0002\u001635\taC\u0003\u0002\u00181\u0005!!-Y:f\u0015\t\u0019a!\u0003\u0002\u001b-\tAA)\u0019;b'2|G\u000f\u0005\u0002\u00109%\u0011Q\u0004\u0005\u0002\b!J|G-^2u!\tyq$\u0003\u0002!!\ta1+\u001a:jC2L'0\u00192mK\"A!\u0005\u0001BK\u0002\u0013\u00051%\u0001\u0003oC6,W#\u0001\u0013\u0011\u0005\u0015BcBA\b'\u0013\t9\u0003#\u0001\u0004Qe\u0016$WMZ\u0005\u0003S)\u0012aa\u0015;sS:<'BA\u0014\u0011\u0011!a\u0003A!E!\u0002\u0013!\u0013!\u00028b[\u0016\u0004\u0003\u0002\u0003\u0018\u0001\u0005+\u0007I\u0011A\u0018\u0002\rA\f'/\u001a8u+\u0005\u0001\u0004CA\u000b2\u0013\t\u0011dCA\tECR\f7\u000b\\8u\u0007>tG/Y5oKJD\u0001\u0002\u000e\u0001\u0003\u0012\u0003\u0006I\u0001M\u0001\ba\u0006\u0014XM\u001c;!\u0011\u00151\u0004\u0001\"\u00018\u0003\u0019a\u0014N\\5u}Q\u0019\u0001HO\u001e\u0011\u0005e\u0002Q\"\u0001\u0002\t\u000b\t*\u0004\u0019\u0001\u0013\t\u000b9*\u0004\u0019\u0001\u0019\t\u000fu\u0002!\u0019!C\u0001}\u0005\u00191/\u001a;\u0016\u0003}\u00022\u0001Q#H\u001b\u0005\t%B\u0001\"D\u0003\u001diW\u000f^1cY\u0016T!\u0001\u0012\t\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002G\u0003\n\u00191+\u001a;\u0011\u0005!{U\"A%\u000b\u0005)[\u0015\u0001B7bi\"T!\u0001T'\u0002\tU$\u0018\u000e\u001c\u0006\u0003\u001d*\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005AK%\u0001\u0003\"m_\u000e\\\u0007k\\:\t\rI\u0003\u0001\u0015!\u0003@\u0003\u0011\u0019X\r\u001e\u0011\t\u000bQ\u0003A\u0011A+\u0002\tM\fg/\u001a\u000b\u0004-f\u000b\u0007CA\bX\u0013\tA\u0006C\u0001\u0003V]&$\b\"\u0002.T\u0001\u0004Y\u0016!\u0001;\u0011\u0005q{V\"A/\u000b\u0005yk\u0015a\u00018ci&\u0011\u0001-\u0018\u0002\u000f\u001d\n#F+Y4D_6\u0004x.\u001e8e\u0011\u0015\u00117\u000b1\u0001d\u0003\u0011Y\u0017N\u001c3\u0011\u0005\u0011<gBA\u000bf\u0013\t1g#\u0001\u0006Va\u0012\fG/Z&j]\u0012L!\u0001[5\u0003\u000bY\u000bG.^3\n\u0005)\u0004\"aC#ok6,'/\u0019;j_:DQ\u0001\u001c\u0001\u0005\u00025\fA\u0001\\8bIR\u0019aK\\8\t\u000bi[\u0007\u0019A.\t\u000b\t\\\u0007\u0019A2\t\u000bE\u0004A\u0011\u0001:\u0002\u000fU\u0004H-\u0019;fIR\ta\u000bC\u0004u\u0001\u0005\u0005I\u0011A;\u0002\t\r|\u0007/\u001f\u000b\u0004qY<\bb\u0002\u0012t!\u0003\u0005\r\u0001\n\u0005\b]M\u0004\n\u00111\u00011\u0011\u001dI\b!%A\u0005\u0002i\fabY8qs\u0012\"WMZ1vYR$\u0013'F\u0001|U\t!CpK\u0001~!\rq\u0018qA\u0007\u0002\u007f*!\u0011\u0011AA\u0002\u0003%)hn\u00195fG.,GMC\u0002\u0002\u0006A\t!\"\u00198o_R\fG/[8o\u0013\r\tIa \u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007\"CA\u0007\u0001E\u0005I\u0011AA\b\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uII*\"!!\u0005+\u0005Ab\b\"CA\u000b\u0001\u0005\u0005I\u0011IA\f\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\u0011\u0011\u0011\u0004\t\u0005\u00037\t)#\u0004\u0002\u0002\u001e)!\u0011qDA\u0011\u0003\u0011a\u0017M\\4\u000b\u0005\u0005\r\u0012\u0001\u00026bm\u0006L1!KA\u000f\u0011%\tI\u0003AA\u0001\n\u0003\tY#\u0001\u0007qe>$Wo\u0019;Be&$\u00180\u0006\u0002\u0002.A\u0019q\"a\f\n\u0007\u0005E\u0002CA\u0002J]RD\u0011\"!\u000e\u0001\u0003\u0003%\t!a\u000e\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR!\u0011\u0011HA !\ry\u00111H\u0005\u0004\u0003{\u0001\"aA!os\"Q\u0011\u0011IA\u001a\u0003\u0003\u0005\r!!\f\u0002\u0007a$\u0013\u0007C\u0005\u0002F\u0001\t\t\u0011\"\u0011\u0002H\u0005y\u0001O]8ek\u000e$\u0018\n^3sCR|'/\u0006\u0002\u0002JA1\u00111JA'\u0003si\u0011aQ\u0005\u0004\u0003\u001f\u001a%\u0001C%uKJ\fGo\u001c:\t\u0013\u0005M\u0003!!A\u0005\u0002\u0005U\u0013\u0001C2b]\u0016\u000bX/\u00197\u0015\t\u0005]\u0013Q\f\t\u0004\u001f\u0005e\u0013bAA.!\t9!i\\8mK\u0006t\u0007BCA!\u0003#\n\t\u00111\u0001\u0002:!I\u0011\u0011\r\u0001\u0002\u0002\u0013\u0005\u00131M\u0001\tQ\u0006\u001c\bnQ8eKR\u0011\u0011Q\u0006\u0005\n\u0003O\u0002\u0011\u0011!C!\u0003S\n\u0001\u0002^8TiJLgn\u001a\u000b\u0003\u00033A\u0011\"!\u001c\u0001\u0003\u0003%\t%a\u001c\u0002\r\u0015\fX/\u00197t)\u0011\t9&!\u001d\t\u0015\u0005\u0005\u00131NA\u0001\u0002\u0004\tIdB\u0004\u0002v\tA\t!a\u001e\u0002\u001d\u0011\u000bG/Y*m_R\u0004vn]*fiB\u0019\u0011(!\u001f\u0007\r\u0005\u0011\u0001\u0012AA>'\u0011\tIH\u0004\u0010\t\u000fY\nI\b\"\u0001\u0002\u0000Q\u0011\u0011q\u000f\u0005\t\u0003\u0007\u000bI\bb\u0001\u0002\u0006\u0006\u0011B-\u0019;b'2|G\u000fU8t'\u0016$(g]3u)\ry\u0014q\u0011\u0005\b\u0003\u0013\u000b\t\t1\u00019\u0003\u00051\bBCAG\u0003s\n\t\u0011\"!\u0002\u0010\u0006)\u0011\r\u001d9msR)\u0001(!%\u0002\u0014\"1!%a#A\u0002\u0011BaALAF\u0001\u0004\u0001\u0004BCAL\u0003s\n\t\u0011\"!\u0002\u001a\u00069QO\\1qa2LH\u0003BAN\u0003O\u0003RaDAO\u0003CK1!a(\u0011\u0005\u0019y\u0005\u000f^5p]B)q\"a)%a%\u0019\u0011Q\u0015\t\u0003\rQ+\b\u000f\\33\u0011%\tI+!&\u0002\u0002\u0003\u0007\u0001(A\u0002yIAB!\"!,\u0002z\u0005\u0005I\u0011BAX\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005E\u0006\u0003BA\u000e\u0003gKA!!.\u0002\u001e\t1qJ\u00196fGR\u0004")
public class DataSlotPosSet implements DataSlot, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final Set<BlockPos> set;
    private scala.collection.immutable.Set<Enumeration.Value> updateKind;
    
    public static Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotPosSet x$0) {
        return DataSlotPosSet$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotPosSet apply(final String name, final DataSlotContainer parent) {
        return DataSlotPosSet$.MODULE$.apply(name, parent);
    }
    
    public static Set<BlockPos> dataSlotPosSet2set(final DataSlotPosSet v) {
        return DataSlotPosSet$.MODULE$.dataSlotPosSet2set(v);
    }
    
    @Override
    public scala.collection.immutable.Set<Enumeration.Value> updateKind() {
        return this.updateKind;
    }
    
    @TraitSetter
    @Override
    public void updateKind_$eq(final scala.collection.immutable.Set<Enumeration.Value> x$1) {
        this.updateKind = x$1;
    }
    
    @Override
    public <T> T execWithChangeNotify(final Function0<T> f) {
        return (T)DataSlot$class.execWithChangeNotify(this, f);
    }
    
    @Override
    public <T> T execWithChangeNotifyConditional(final Function0<T> f, final Function1<T, Object> condition) {
        return (T)DataSlot$class.execWithChangeNotifyConditional(this, f, condition);
    }
    
    @Override
    public DataSlot setUpdate(final Seq<Enumeration.Value> vals) {
        return DataSlot$class.setUpdate(this, vals);
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public Set<BlockPos> set() {
        return this.set;
    }
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        RichNBTTagCompound$.MODULE$.setList$extension(PimpVanilla$.MODULE$.pimpNBT(t), this.name(), (scala.collection.Iterable<Object>)this.set().toList(), (Type<Object>)PimpVanilla$.MODULE$.tBlockPos());
    }
    
    @Override
    public void load(final NBTTagCompound t, final Enumeration.Value kind) {
        this.set().clear();
        this.set().$plus$plus$eq((TraversableOnce)RichNBTTagCompound$.MODULE$.getList$extension(PimpVanilla$.MODULE$.pimpNBT(t), this.name(), (Type<Object>)PimpVanilla$.MODULE$.tBlockPos()));
    }
    
    public void updated() {
        this.parent().dataSlotChanged(this);
    }
    
    public DataSlotPosSet copy(final String name, final DataSlotContainer parent) {
        return new DataSlotPosSet(name, parent);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public String productPrefix() {
        return "DataSlotPosSet";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotPosSet;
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
            if (x$1 instanceof DataSlotPosSet) {
                final DataSlotPosSet set = (DataSlotPosSet)x$1;
                final String name = this.name();
                final String name2 = set.name();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0108;
                        }
                        final DataSlotContainer parent = this.parent();
                        final DataSlotContainer parent2 = set.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0108;
                        }
                        if (set.canEqual(this)) {
                            b = true;
                            break Label_0109;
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
    
    public DataSlotPosSet(final String name, final DataSlotContainer parent) {
        this.name = name;
        this.parent = parent;
        DataSlot$class.$init$(this);
        Product$class.$init$((Product)this);
        this.set = (Set<BlockPos>)Set$.MODULE$.empty();
        this.setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.WORLD() }));
    }
}
