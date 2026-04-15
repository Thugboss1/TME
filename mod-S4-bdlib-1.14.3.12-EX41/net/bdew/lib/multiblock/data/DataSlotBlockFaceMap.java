// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import net.bdew.lib.data.base.UpdateKind$;
import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.collection.TraversableOnce;
import net.bdew.lib.nbt.Type$;
import scala.collection.mutable.Iterable$;
import scala.collection.Iterable;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import net.minecraft.nbt.NBTTagCompound;
import scala.runtime.BoxesRunTime;
import net.minecraft.util.EnumFacing;
import net.bdew.lib.block.BlockFace$;
import scala.Predef$;
import scala.Predef;
import scala.collection.mutable.Map$;
import scala.collection.Seq;
import scala.Function1;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import scala.runtime.TraitSetter;
import scala.Tuple2;
import scala.Option;
import scala.Enumeration;
import scala.collection.immutable.Set;
import net.bdew.lib.block.BlockFace;
import scala.collection.mutable.Map;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.data.base.DataSlot;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ug\u0001B\u0001\u0003\u00016\u0011A\u0003R1uCNcw\u000e\u001e\"m_\u000e\\g)Y2f\u001b\u0006\u0004(BA\u0002\u0005\u0003\u0011!\u0017\r^1\u000b\u0005\u00151\u0011AC7vYRL'\r\\8dW*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019R\u0001\u0001\b\u00157y\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007CA\u000b\u001a\u001b\u00051\"BA\f\u0019\u0003\u0011\u0011\u0017m]3\u000b\u0005\r1\u0011B\u0001\u000e\u0017\u0005!!\u0015\r^1TY>$\bCA\b\u001d\u0013\ti\u0002CA\u0004Qe>$Wo\u0019;\u0011\u0005=y\u0012B\u0001\u0011\u0011\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!\u0011\u0003A!f\u0001\n\u0003\u0019\u0013\u0001\u00028b[\u0016,\u0012\u0001\n\t\u0003K!r!a\u0004\u0014\n\u0005\u001d\u0002\u0012A\u0002)sK\u0012,g-\u0003\u0002*U\t11\u000b\u001e:j]\u001eT!a\n\t\t\u00111\u0002!\u0011#Q\u0001\n\u0011\nQA\\1nK\u0002B\u0001B\f\u0001\u0003\u0016\u0004%\taL\u0001\u0007a\u0006\u0014XM\u001c;\u0016\u0003A\u0002\"!F\u0019\n\u0005I2\"!\u0005#bi\u0006\u001cFn\u001c;D_:$\u0018-\u001b8fe\"AA\u0007\u0001B\tB\u0003%\u0001'A\u0004qCJ,g\u000e\u001e\u0011\t\u000bY\u0002A\u0011A\u001c\u0002\rqJg.\u001b;?)\rA$h\u000f\t\u0003s\u0001i\u0011A\u0001\u0005\u0006EU\u0002\r\u0001\n\u0005\u0006]U\u0002\r\u0001\r\u0005\b{\u0001\u0011\r\u0011\"\u0001?\u0003\ri\u0017\r]\u000b\u0002\u007fA!\u0001)R$N\u001b\u0005\t%B\u0001\"D\u0003\u001diW\u000f^1cY\u0016T!\u0001\u0012\t\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002G\u0003\n\u0019Q*\u00199\u0011\u0005![U\"A%\u000b\u0005)3\u0011!\u00022m_\u000e\\\u0017B\u0001'J\u0005%\u0011En\\2l\r\u0006\u001cW\r\u0005\u0002\u0010\u001d&\u0011q\n\u0005\u0002\u0004\u0013:$\bBB)\u0001A\u0003%q(\u0001\u0003nCB\u0004\u0003\"B*\u0001\t\u0003!\u0016\u0001C5om\u0016\u0014H/\u001a3\u0016\u0003U\u0003B\u0001Q#N\u000f\")q\u000b\u0001C\u00011\u00069QM\u001c;3CJ\u0014HCA-]!\ry!,T\u0005\u00037B\u0011Q!\u0011:sCfDQ!\u0018,A\u0002y\u000b\u0011\u0001\u001f\t\u0005\u001f};U*\u0003\u0002a!\t1A+\u001e9mKJBQA\u0019\u0001\u0005\u0002\r\fq!\u0019:se\u0015tG\u000f\u0006\u0002_I\")Q,\u0019a\u00013\")a\r\u0001C\u0001O\u0006!1/\u0019<f)\rA7.\u001e\t\u0003\u001f%L!A\u001b\t\u0003\tUs\u0017\u000e\u001e\u0005\u0006Y\u0016\u0004\r!\\\u0001\u0002iB\u0011an]\u0007\u0002_*\u0011\u0001/]\u0001\u0004]\n$(B\u0001:\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002u_\nqaJ\u0011+UC\u001e\u001cu.\u001c9pk:$\u0007\"\u0002<f\u0001\u00049\u0018\u0001B6j]\u0012\u0004\"\u0001_>\u000f\u0005UI\u0018B\u0001>\u0017\u0003))\u0006\u000fZ1uK.Kg\u000eZ\u0005\u0003yv\u0014QAV1mk\u0016L!A \t\u0003\u0017\u0015sW/\\3sCRLwN\u001c\u0005\b\u0003\u0003\u0001A\u0011AA\u0002\u0003\u0011aw.\u00193\u0015\u000b!\f)!a\u0002\t\u000b1|\b\u0019A7\t\u000bY|\b\u0019A<\t\u000f\u0005-\u0001\u0001\"\u0001\u0002\u000e\u00059Q\u000f\u001d3bi\u0016$G#\u00015\t\u0013\u0005E\u0001!!A\u0005\u0002\u0005M\u0011\u0001B2paf$R\u0001OA\u000b\u0003/A\u0001BIA\b!\u0003\u0005\r\u0001\n\u0005\t]\u0005=\u0001\u0013!a\u0001a!I\u00111\u0004\u0001\u0012\u0002\u0013\u0005\u0011QD\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\t\tyBK\u0002%\u0003CY#!a\t\u0011\t\u0005\u0015\u0012qF\u0007\u0003\u0003OQA!!\u000b\u0002,\u0005IQO\\2iK\u000e\\W\r\u001a\u0006\u0004\u0003[\u0001\u0012AC1o]>$\u0018\r^5p]&!\u0011\u0011GA\u0014\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\n\u0003k\u0001\u0011\u0013!C\u0001\u0003o\tabY8qs\u0012\"WMZ1vYR$#'\u0006\u0002\u0002:)\u001a\u0001'!\t\t\u0013\u0005u\u0002!!A\u0005B\u0005}\u0012!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070\u0006\u0002\u0002BA!\u00111IA'\u001b\t\t)E\u0003\u0003\u0002H\u0005%\u0013\u0001\u00027b]\u001eT!!a\u0013\u0002\t)\fg/Y\u0005\u0004S\u0005\u0015\u0003\"CA)\u0001\u0005\u0005I\u0011AA*\u00031\u0001(o\u001c3vGR\f%/\u001b;z+\u0005i\u0005\"CA,\u0001\u0005\u0005I\u0011AA-\u00039\u0001(o\u001c3vGR,E.Z7f]R$B!a\u0017\u0002bA\u0019q\"!\u0018\n\u0007\u0005}\u0003CA\u0002B]fD\u0011\"a\u0019\u0002V\u0005\u0005\t\u0019A'\u0002\u0007a$\u0013\u0007C\u0005\u0002h\u0001\t\t\u0011\"\u0011\u0002j\u0005y\u0001O]8ek\u000e$\u0018\n^3sCR|'/\u0006\u0002\u0002lA1\u0011QNA8\u00037j\u0011aQ\u0005\u0004\u0003c\u001a%\u0001C%uKJ\fGo\u001c:\t\u0013\u0005U\u0004!!A\u0005\u0002\u0005]\u0014\u0001C2b]\u0016\u000bX/\u00197\u0015\t\u0005e\u0014q\u0010\t\u0004\u001f\u0005m\u0014bAA?!\t9!i\\8mK\u0006t\u0007BCA2\u0003g\n\t\u00111\u0001\u0002\\!I\u00111\u0011\u0001\u0002\u0002\u0013\u0005\u0013QQ\u0001\tQ\u0006\u001c\bnQ8eKR\tQ\nC\u0005\u0002\n\u0002\t\t\u0011\"\u0011\u0002\f\u0006AAo\\*ue&tw\r\u0006\u0002\u0002B!I\u0011q\u0012\u0001\u0002\u0002\u0013\u0005\u0013\u0011S\u0001\u0007KF,\u0018\r\\:\u0015\t\u0005e\u00141\u0013\u0005\u000b\u0003G\ni)!AA\u0002\u0005msaBAL\u0005!\u0005\u0011\u0011T\u0001\u0015\t\u0006$\u0018m\u00157pi\ncwnY6GC\u000e,W*\u00199\u0011\u0007e\nYJ\u0002\u0004\u0002\u0005!\u0005\u0011QT\n\u0005\u00037sa\u0004C\u00047\u00037#\t!!)\u0015\u0005\u0005e\u0005\u0002CAS\u00037#\u0019!a*\u00021\u0011\fG/Y*m_R\u0014En\\2l\r\u0006\u001cW-T1qe5\f\u0007\u000fF\u0002@\u0003SCq!a+\u0002$\u0002\u0007\u0001(A\u0001w\u0011)\ty+a'\u0002\u0002\u0013\u0005\u0015\u0011W\u0001\u0006CB\u0004H.\u001f\u000b\u0006q\u0005M\u0016Q\u0017\u0005\u0007E\u00055\u0006\u0019\u0001\u0013\t\r9\ni\u000b1\u00011\u0011)\tI,a'\u0002\u0002\u0013\u0005\u00151X\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\ti,!2\u0011\u000b=\ty,a1\n\u0007\u0005\u0005\u0007C\u0001\u0004PaRLwN\u001c\t\u0005\u001f}#\u0003\u0007C\u0005\u0002H\u0006]\u0016\u0011!a\u0001q\u0005\u0019\u0001\u0010\n\u0019\t\u0015\u0005-\u00171TA\u0001\n\u0013\ti-A\u0006sK\u0006$'+Z:pYZ,GCAAh!\u0011\t\u0019%!5\n\t\u0005M\u0017Q\t\u0002\u0007\u001f\nTWm\u0019;")
public class DataSlotBlockFaceMap implements DataSlot, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final Map<BlockFace, Object> map;
    private Set<Enumeration.Value> updateKind;
    
    public static Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotBlockFaceMap x$0) {
        return DataSlotBlockFaceMap$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotBlockFaceMap apply(final String name, final DataSlotContainer parent) {
        return DataSlotBlockFaceMap$.MODULE$.apply(name, parent);
    }
    
    public static Map<BlockFace, Object> dataSlotBlockFaceMap2map(final DataSlotBlockFaceMap v) {
        return DataSlotBlockFaceMap$.MODULE$.dataSlotBlockFaceMap2map(v);
    }
    
    @Override
    public Set<Enumeration.Value> updateKind() {
        return this.updateKind;
    }
    
    @TraitSetter
    @Override
    public void updateKind_$eq(final Set<Enumeration.Value> x$1) {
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
    
    public Map<BlockFace, Object> map() {
        return this.map;
    }
    
    public Map<Object, BlockFace> inverted() {
        return (Map<Object, BlockFace>)this.map().map((Function1)new DataSlotBlockFaceMap$$anonfun$inverted.DataSlotBlockFaceMap$$anonfun$inverted$1(this), Map$.MODULE$.canBuildFrom());
    }
    
    public int[] ent2arr(final Tuple2<BlockFace, Object> x) {
        return new int[] { x._2$mcI$sp(), ((BlockFace)x._1()).x(), ((BlockFace)x._1()).y(), ((BlockFace)x._1()).z(), ((BlockFace)x._1()).face().ordinal() };
    }
    
    public Tuple2<BlockFace, Object> arr2ent(final int[] x) {
        return (Tuple2<BlockFace, Object>)Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)BlockFace$.MODULE$.apply(x[1], x[2], x[3], EnumFacing.func_82600_a(x[4]))), (Object)BoxesRunTime.boxToInteger(x[0]));
    }
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        RichNBTTagCompound$.MODULE$.setList$extension(PimpVanilla$.MODULE$.pimpNBT(t), this.name(), (scala.collection.Iterable<int[]>)this.map().map((Function1)new DataSlotBlockFaceMap$$anonfun$save.DataSlotBlockFaceMap$$anonfun$save$1(this), Iterable$.MODULE$.canBuildFrom()), Type$.MODULE$.TIntArray());
    }
    
    @Override
    public void load(final NBTTagCompound t, final Enumeration.Value kind) {
        this.map().clear();
        this.map().$plus$plus$eq((TraversableOnce)RichNBTTagCompound$.MODULE$.getList$extension(PimpVanilla$.MODULE$.pimpNBT(t), this.name(), Type$.MODULE$.TIntArray()).map((Function1)new DataSlotBlockFaceMap$$anonfun$load.DataSlotBlockFaceMap$$anonfun$load$1(this), scala.collection.Iterable$.MODULE$.canBuildFrom()));
    }
    
    public void updated() {
        this.parent().dataSlotChanged(this);
    }
    
    public DataSlotBlockFaceMap copy(final String name, final DataSlotContainer parent) {
        return new DataSlotBlockFaceMap(name, parent);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public String productPrefix() {
        return "DataSlotBlockFaceMap";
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
        return x$1 instanceof DataSlotBlockFaceMap;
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
            if (x$1 instanceof DataSlotBlockFaceMap) {
                final DataSlotBlockFaceMap dataSlotBlockFaceMap = (DataSlotBlockFaceMap)x$1;
                final String name = this.name();
                final String name2 = dataSlotBlockFaceMap.name();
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
                        final DataSlotContainer parent2 = dataSlotBlockFaceMap.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0108;
                        }
                        if (dataSlotBlockFaceMap.canEqual(this)) {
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
    
    public DataSlotBlockFaceMap(final String name, final DataSlotContainer parent) {
        this.name = name;
        this.parent = parent;
        DataSlot$class.$init$(this);
        Product$class.$init$((Product)this);
        this.map = (Map<BlockFace, Object>)Map$.MODULE$.empty();
        this.setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.WORLD() }));
    }
}
