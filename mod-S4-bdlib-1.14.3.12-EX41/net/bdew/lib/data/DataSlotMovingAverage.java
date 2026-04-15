// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.collection.mutable.Queue$;
import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.collection.immutable.IndexedSeq$;
import scala.Predef$;
import scala.runtime.RichInt$;
import scala.collection.TraversableOnce;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import net.bdew.lib.data.base.UpdateKind$;
import net.minecraft.nbt.NBTTagCompound;
import scala.math.Numeric;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.collection.Seq;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.Enumeration;
import scala.collection.immutable.Set;
import scala.collection.mutable.Queue;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.data.base.DataSlot;

@ScalaSignature(bytes = "\u0006\u0001\u0005ug\u0001B\u0001\u0003\u0001.\u0011Q\u0003R1uCNcw\u000e^'pm&tw-\u0011<fe\u0006<WM\u0003\u0002\u0004\t\u0005!A-\u0019;b\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M)\u0001\u0001\u0004\n\u00197A\u0011Q\u0002E\u0007\u0002\u001d)\tq\"A\u0003tG\u0006d\u0017-\u0003\u0002\u0012\u001d\t1\u0011I\\=SK\u001a\u0004\"a\u0005\f\u000e\u0003QQ!!\u0006\u0002\u0002\t\t\f7/Z\u0005\u0003/Q\u0011\u0001\u0002R1uCNcw\u000e\u001e\t\u0003\u001beI!A\u0007\b\u0003\u000fA\u0013x\u000eZ;diB\u0011Q\u0002H\u0005\u0003;9\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001b\b\u0001\u0003\u0016\u0004%\t\u0001I\u0001\u0005]\u0006lW-F\u0001\"!\t\u0011SE\u0004\u0002\u000eG%\u0011AED\u0001\u0007!J,G-\u001a4\n\u0005\u0019:#AB*ue&twM\u0003\u0002%\u001d!A\u0011\u0006\u0001B\tB\u0003%\u0011%A\u0003oC6,\u0007\u0005\u0003\u0005,\u0001\tU\r\u0011\"\u0001-\u0003\u0019\u0001\u0018M]3oiV\tQ\u0006\u0005\u0002\u0014]%\u0011q\u0006\u0006\u0002\u0012\t\u0006$\u0018m\u00157pi\u000e{g\u000e^1j]\u0016\u0014\b\u0002C\u0019\u0001\u0005#\u0005\u000b\u0011B\u0017\u0002\u000fA\f'/\u001a8uA!A1\u0007\u0001BK\u0002\u0013\u0005A'\u0001\u0003tSj,W#A\u001b\u0011\u000551\u0014BA\u001c\u000f\u0005\rIe\u000e\u001e\u0005\ts\u0001\u0011\t\u0012)A\u0005k\u0005)1/\u001b>fA!)1\b\u0001C\u0001y\u00051A(\u001b8jiz\"B!P A\u0003B\u0011a\bA\u0007\u0002\u0005!)qD\u000fa\u0001C!)1F\u000fa\u0001[!)1G\u000fa\u0001k!91\t\u0001b\u0001\n\u0003!\u0015A\u0002<bYV,7/F\u0001F!\r15*T\u0007\u0002\u000f*\u0011\u0001*S\u0001\b[V$\u0018M\u00197f\u0015\tQe\"\u0001\u0006d_2dWm\u0019;j_:L!\u0001T$\u0003\u000bE+X-^3\u0011\u00055q\u0015BA(\u000f\u0005\u0019!u.\u001e2mK\"1\u0011\u000b\u0001Q\u0001\n\u0015\u000bqA^1mk\u0016\u001c\b\u0005C\u0004T\u0001\u0001\u0007I\u0011\u0001+\u0002\u000f\u00054XM]1hKV\tQ\nC\u0004W\u0001\u0001\u0007I\u0011A,\u0002\u0017\u00054XM]1hK~#S-\u001d\u000b\u00031n\u0003\"!D-\n\u0005is!\u0001B+oSRDq\u0001X+\u0002\u0002\u0003\u0007Q*A\u0002yIEBaA\u0018\u0001!B\u0013i\u0015\u0001C1wKJ\fw-\u001a\u0011\t\u000b\u0001\u0004A\u0011A1\u0002\u000bI,7/\u001a;\u0015\u0003aCQa\u0019\u0001\u0005\u0002\u0011\fa!\u001e9eCR,GC\u0001-f\u0011\u00151'\r1\u0001N\u0003\u00051\b\"\u00025\u0001\t\u0003J\u0017\u0001B:bm\u0016$2\u0001\u00176u\u0011\u0015Yw\r1\u0001m\u0003\u0005!\bCA7s\u001b\u0005q'BA8q\u0003\rq'\r\u001e\u0006\u0003c\"\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005Mt'A\u0004(C)R\u000bwmQ8na>,h\u000e\u001a\u0005\u0006k\u001e\u0004\rA^\u0001\u0005W&tG\r\u0005\u0002xu:\u00111\u0003_\u0005\u0003sR\t!\"\u00169eCR,7*\u001b8e\u0013\tYHPA\u0003WC2,X-\u0003\u0002~\u001d\tYQI\\;nKJ\fG/[8o\u0011\u0019y\b\u0001\"\u0011\u0002\u0002\u0005!An\\1e)\u0015A\u00161AA\u0003\u0011\u0015Yg\u00101\u0001m\u0011\u0015)h\u00101\u0001w\u0011%\tI\u0001AA\u0001\n\u0003\tY!\u0001\u0003d_BLHcB\u001f\u0002\u000e\u0005=\u0011\u0011\u0003\u0005\t?\u0005\u001d\u0001\u0013!a\u0001C!A1&a\u0002\u0011\u0002\u0003\u0007Q\u0006\u0003\u00054\u0003\u000f\u0001\n\u00111\u00016\u0011%\t)\u0002AI\u0001\n\u0003\t9\"\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0005\u0005e!fA\u0011\u0002\u001c-\u0012\u0011Q\u0004\t\u0005\u0003?\tI#\u0004\u0002\u0002\")!\u00111EA\u0013\u0003%)hn\u00195fG.,GMC\u0002\u0002(9\t!\"\u00198o_R\fG/[8o\u0013\u0011\tY#!\t\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0005\u00020\u0001\t\n\u0011\"\u0001\u00022\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012TCAA\u001aU\ri\u00131\u0004\u0005\n\u0003o\u0001\u0011\u0013!C\u0001\u0003s\tabY8qs\u0012\"WMZ1vYR$3'\u0006\u0002\u0002<)\u001aQ'a\u0007\t\u0013\u0005}\u0002!!A\u0005B\u0005\u0005\u0013!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070\u0006\u0002\u0002DA!\u0011QIA(\u001b\t\t9E\u0003\u0003\u0002J\u0005-\u0013\u0001\u00027b]\u001eT!!!\u0014\u0002\t)\fg/Y\u0005\u0004M\u0005\u001d\u0003\u0002CA*\u0001\u0005\u0005I\u0011\u0001\u001b\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\t\u0013\u0005]\u0003!!A\u0005\u0002\u0005e\u0013A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0005\u00037\n\t\u0007E\u0002\u000e\u0003;J1!a\u0018\u000f\u0005\r\te.\u001f\u0005\t9\u0006U\u0013\u0011!a\u0001k!I\u0011Q\r\u0001\u0002\u0002\u0013\u0005\u0013qM\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\u0011\u0011\u0011\u000e\t\u0007\u0003W\ni'a\u0017\u000e\u0003%K1!a\u001cJ\u0005!IE/\u001a:bi>\u0014\b\"CA:\u0001\u0005\u0005I\u0011AA;\u0003!\u0019\u0017M\\#rk\u0006dG\u0003BA<\u0003{\u00022!DA=\u0013\r\tYH\u0004\u0002\b\u0005>|G.Z1o\u0011%a\u0016\u0011OA\u0001\u0002\u0004\tY\u0006C\u0005\u0002\u0002\u0002\t\t\u0011\"\u0011\u0002\u0004\u0006A\u0001.Y:i\u0007>$W\rF\u00016\u0011%\t9\tAA\u0001\n\u0003\nI)\u0001\u0005u_N#(/\u001b8h)\t\t\u0019\u0005C\u0005\u0002\u000e\u0002\t\t\u0011\"\u0011\u0002\u0010\u00061Q-];bYN$B!a\u001e\u0002\u0012\"IA,a#\u0002\u0002\u0003\u0007\u00111L\u0004\n\u0003+\u0013\u0011\u0011!E\u0001\u0003/\u000bQ\u0003R1uCNcw\u000e^'pm&tw-\u0011<fe\u0006<W\rE\u0002?\u000333\u0001\"\u0001\u0002\u0002\u0002#\u0005\u00111T\n\u0006\u00033\u000bij\u0007\t\t\u0003?\u000b)+I\u00176{5\u0011\u0011\u0011\u0015\u0006\u0004\u0003Gs\u0011a\u0002:v]RLW.Z\u0005\u0005\u0003O\u000b\tKA\tBEN$(/Y2u\rVt7\r^5p]NBqaOAM\t\u0003\tY\u000b\u0006\u0002\u0002\u0018\"Q\u0011qQAM\u0003\u0003%)%!#\t\u0015\u0005E\u0016\u0011TA\u0001\n\u0003\u000b\u0019,A\u0003baBd\u0017\u0010F\u0004>\u0003k\u000b9,!/\t\r}\ty\u000b1\u0001\"\u0011\u0019Y\u0013q\u0016a\u0001[!11'a,A\u0002UB!\"!0\u0002\u001a\u0006\u0005I\u0011QA`\u0003\u001d)h.\u00199qYf$B!!1\u0002NB)Q\"a1\u0002H&\u0019\u0011Q\u0019\b\u0003\r=\u0003H/[8o!\u0019i\u0011\u0011Z\u0011.k%\u0019\u00111\u001a\b\u0003\rQ+\b\u000f\\34\u0011%\ty-a/\u0002\u0002\u0003\u0007Q(A\u0002yIAB!\"a5\u0002\u001a\u0006\u0005I\u0011BAk\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005]\u0007\u0003BA#\u00033LA!a7\u0002H\t1qJ\u00196fGR\u0004")
public class DataSlotMovingAverage implements DataSlot, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final int size;
    private final Queue<Object> values;
    private double average;
    private Set<Enumeration.Value> updateKind;
    
    public static Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotMovingAverage x$0) {
        return DataSlotMovingAverage$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotMovingAverage apply(final String name, final DataSlotContainer parent, final int size) {
        return DataSlotMovingAverage$.MODULE$.apply(name, parent, size);
    }
    
    public static Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotMovingAverage> tupled() {
        return (Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotMovingAverage>)DataSlotMovingAverage$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotMovingAverage>>> curried() {
        return (Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotMovingAverage>>>)DataSlotMovingAverage$.MODULE$.curried();
    }
    
    @Override
    public Set<Enumeration.Value> updateKind() {
        return this.updateKind;
    }
    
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
    
    public int size() {
        return this.size;
    }
    
    public Queue<Object> values() {
        return this.values;
    }
    
    public double average() {
        return this.average;
    }
    
    public void average_$eq(final double x$1) {
        this.average = x$1;
    }
    
    public void reset() {
        this.values().clear();
        this.average_$eq(0.0);
    }
    
    public void update(final double v) {
        this.values().$plus$eq((Object)BoxesRunTime.boxToDouble(v));
        if (this.values().length() > this.size()) {
            this.values().dequeue();
        }
        else {
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        this.average_$eq(BoxesRunTime.unboxToDouble(this.values().sum((Numeric)Numeric.Numeric$DoubleIsFractional$.MODULE$)) / this.values().length());
        this.parent().dataSlotChanged(this);
    }
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        final Enumeration.Value gui = UpdateKind$.MODULE$.GUI();
        Label_0042: {
            if (kind == null) {
                if (gui != null) {
                    break Label_0042;
                }
            }
            else if (!kind.equals(gui)) {
                break Label_0042;
            }
            t.func_74780_a(this.name(), this.average());
            return;
        }
        final ByteArrayOutputStream b = new ByteArrayOutputStream();
        final DataOutputStream o = new DataOutputStream(b);
        o.writeByte(this.values().size());
        this.values().foreach((Function1)new DataSlotMovingAverage$$anonfun$save.DataSlotMovingAverage$$anonfun$save$1(this, o));
        t.func_74773_a(this.name(), b.toByteArray());
        o.close();
    }
    
    @Override
    public void load(final NBTTagCompound t, final Enumeration.Value kind) {
        final Enumeration.Value gui = UpdateKind$.MODULE$.GUI();
        Label_0042: {
            if (kind == null) {
                if (gui != null) {
                    break Label_0042;
                }
            }
            else if (!kind.equals(gui)) {
                break Label_0042;
            }
            this.average_$eq(t.func_74769_h(this.name()));
            return;
        }
        this.values().clear();
        if (t.func_74764_b(this.name())) {
            final DataInputStream i = new DataInputStream(new ByteArrayInputStream(t.func_74770_j(this.name())));
            final byte len = i.readByte();
            this.values().$plus$plus$eq((TraversableOnce)RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), Math.min(len, this.size())).map((Function1)new DataSlotMovingAverage$$anonfun$load.DataSlotMovingAverage$$anonfun$load$1(this, i), IndexedSeq$.MODULE$.canBuildFrom()));
            i.close();
        }
    }
    
    public DataSlotMovingAverage copy(final String name, final DataSlotContainer parent, final int size) {
        return new DataSlotMovingAverage(name, parent, size);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public int copy$default$3() {
        return this.size();
    }
    
    public String productPrefix() {
        return "DataSlotMovingAverage";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToInteger(this.size());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotMovingAverage;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), Statics.anyHash((Object)this.parent())), this.size()), 3);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotMovingAverage) {
                final DataSlotMovingAverage dataSlotMovingAverage = (DataSlotMovingAverage)x$1;
                final String name = this.name();
                final String name2 = dataSlotMovingAverage.name();
                boolean b = false;
                Label_0121: {
                    Label_0120: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0120;
                        }
                        final DataSlotContainer parent = this.parent();
                        final DataSlotContainer parent2 = dataSlotMovingAverage.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0120;
                        }
                        if (this.size() == dataSlotMovingAverage.size() && dataSlotMovingAverage.canEqual(this)) {
                            b = true;
                            break Label_0121;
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
    
    public DataSlotMovingAverage(final String name, final DataSlotContainer parent, final int size) {
        this.name = name;
        this.parent = parent;
        this.size = size;
        DataSlot$class.$init$(this);
        Product$class.$init$((Product)this);
        this.values = (Queue<Object>)Queue$.MODULE$.empty();
        this.average = 0.0;
        this.setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.GUI(), UpdateKind$.MODULE$.SAVE() }));
    }
}
