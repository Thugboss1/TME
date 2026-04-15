// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import net.bdew.lib.data.base.UpdateKind$;
import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Predef$;
import scala.runtime.RichInt$;
import net.minecraft.nbt.NBTTagCompound;
import scala.collection.mutable.Map$;
import scala.collection.Seq;
import scala.Function1;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import scala.runtime.TraitSetter;
import scala.Tuple3;
import scala.Option;
import scala.Enumeration;
import scala.collection.immutable.Set;
import scala.collection.mutable.Map;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.data.base.DataSlot;

@ScalaSignature(bytes = "\u0006\u0001\u0005-g\u0001B\u0001\u0003\u00016\u0011A\u0003R1uCNcw\u000e^(viB,HoQ8oM&<'BA\u0002\u0005\u0003\u0011!\u0017\r^1\u000b\u0005\u00151\u0011AC7vYRL'\r\\8dW*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019R\u0001\u0001\b\u00157y\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007CA\u000b\u001a\u001b\u00051\"BA\f\u0019\u0003\u0011\u0011\u0017m]3\u000b\u0005\r1\u0011B\u0001\u000e\u0017\u0005!!\u0015\r^1TY>$\bCA\b\u001d\u0013\ti\u0002CA\u0004Qe>$Wo\u0019;\u0011\u0005=y\u0012B\u0001\u0011\u0011\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!\u0011\u0003A!f\u0001\n\u0003\u0019\u0013\u0001\u00028b[\u0016,\u0012\u0001\n\t\u0003K!r!a\u0004\u0014\n\u0005\u001d\u0002\u0012A\u0002)sK\u0012,g-\u0003\u0002*U\t11\u000b\u001e:j]\u001eT!a\n\t\t\u00111\u0002!\u0011#Q\u0001\n\u0011\nQA\\1nK\u0002B\u0001B\f\u0001\u0003\u0016\u0004%\taL\u0001\u0007a\u0006\u0014XM\u001c;\u0016\u0003A\u0002\"!F\u0019\n\u0005I2\"!\u0005#bi\u0006\u001cFn\u001c;D_:$\u0018-\u001b8fe\"AA\u0007\u0001B\tB\u0003%\u0001'A\u0004qCJ,g\u000e\u001e\u0011\t\u0011Y\u0002!Q3A\u0005\u0002]\nQa\u001d7piN,\u0012\u0001\u000f\t\u0003\u001feJ!A\u000f\t\u0003\u0007%sG\u000f\u0003\u0005=\u0001\tE\t\u0015!\u00039\u0003\u0019\u0019Hn\u001c;tA!)a\b\u0001C\u0001\u007f\u00051A(\u001b8jiz\"B\u0001\u0011\"D\tB\u0011\u0011\tA\u0007\u0002\u0005!)!%\u0010a\u0001I!)a&\u0010a\u0001a!)a'\u0010a\u0001q!9a\t\u0001b\u0001\n\u00039\u0015aA7baV\t\u0001\n\u0005\u0003J\u001db\u0002V\"\u0001&\u000b\u0005-c\u0015aB7vi\u0006\u0014G.\u001a\u0006\u0003\u001bB\t!bY8mY\u0016\u001cG/[8o\u0013\ty%JA\u0002NCB\u0004\"!Q)\n\u0005I\u0013!\u0001D(viB,HoQ8oM&<\u0007B\u0002+\u0001A\u0003%\u0001*\u0001\u0003nCB\u0004\u0003\"\u0002,\u0001\t\u00039\u0016\u0001C5om\u0016\u0014H/\u001a3\u0016\u0003a\u0003B!\u0013(Qq!)!\f\u0001C\u00017\u0006!1/\u0019<f)\rav,\u001b\t\u0003\u001fuK!A\u0018\t\u0003\tUs\u0017\u000e\u001e\u0005\u0006Af\u0003\r!Y\u0001\u0002iB\u0011!mZ\u0007\u0002G*\u0011A-Z\u0001\u0004]\n$(B\u00014\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002iG\nqaJ\u0011+UC\u001e\u001cu.\u001c9pk:$\u0007\"\u00026Z\u0001\u0004Y\u0017\u0001B6j]\u0012\u0004\"\u0001\\8\u000f\u0005Ui\u0017B\u00018\u0017\u0003))\u0006\u000fZ1uK.Kg\u000eZ\u0005\u0003aF\u0014QAV1mk\u0016L!A\u001d\t\u0003\u0017\u0015sW/\\3sCRLwN\u001c\u0005\u0006i\u0002!\t!^\u0001\u0005Y>\fG\rF\u0002]m^DQ\u0001Y:A\u0002\u0005DQA[:A\u0002-DQ!\u001f\u0001\u0005\u0002i\fq!\u001e9eCR,G\rF\u0001]\u0011\u001da\b!!A\u0005\u0002u\fAaY8qsR)\u0001I`@\u0002\u0002!9!e\u001fI\u0001\u0002\u0004!\u0003b\u0002\u0018|!\u0003\u0005\r\u0001\r\u0005\bmm\u0004\n\u00111\u00019\u0011%\t)\u0001AI\u0001\n\u0003\t9!\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0005\u0005%!f\u0001\u0013\u0002\f-\u0012\u0011Q\u0002\t\u0005\u0003\u001f\tI\"\u0004\u0002\u0002\u0012)!\u00111CA\u000b\u0003%)hn\u00195fG.,GMC\u0002\u0002\u0018A\t!\"\u00198o_R\fG/[8o\u0013\u0011\tY\"!\u0005\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0005\u0002 \u0001\t\n\u0011\"\u0001\u0002\"\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012TCAA\u0012U\r\u0001\u00141\u0002\u0005\n\u0003O\u0001\u0011\u0013!C\u0001\u0003S\tabY8qs\u0012\"WMZ1vYR$3'\u0006\u0002\u0002,)\u001a\u0001(a\u0003\t\u0013\u0005=\u0002!!A\u0005B\u0005E\u0012!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070\u0006\u0002\u00024A!\u0011QGA \u001b\t\t9D\u0003\u0003\u0002:\u0005m\u0012\u0001\u00027b]\u001eT!!!\u0010\u0002\t)\fg/Y\u0005\u0004S\u0005]\u0002\u0002CA\"\u0001\u0005\u0005I\u0011A\u001c\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\t\u0013\u0005\u001d\u0003!!A\u0005\u0002\u0005%\u0013A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0005\u0003\u0017\n\t\u0006E\u0002\u0010\u0003\u001bJ1!a\u0014\u0011\u0005\r\te.\u001f\u0005\n\u0003'\n)%!AA\u0002a\n1\u0001\u001f\u00132\u0011%\t9\u0006AA\u0001\n\u0003\nI&A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\t\tY\u0006\u0005\u0004\u0002^\u0005}\u00131J\u0007\u0002\u0019&\u0019\u0011\u0011\r'\u0003\u0011%#XM]1u_JD\u0011\"!\u001a\u0001\u0003\u0003%\t!a\u001a\u0002\u0011\r\fg.R9vC2$B!!\u001b\u0002pA\u0019q\"a\u001b\n\u0007\u00055\u0004CA\u0004C_>dW-\u00198\t\u0015\u0005M\u00131MA\u0001\u0002\u0004\tY\u0005C\u0005\u0002t\u0001\t\t\u0011\"\u0011\u0002v\u0005A\u0001.Y:i\u0007>$W\rF\u00019\u0011%\tI\bAA\u0001\n\u0003\nY(\u0001\u0005u_N#(/\u001b8h)\t\t\u0019\u0004C\u0005\u0002\u0000\u0001\t\t\u0011\"\u0011\u0002\u0002\u00061Q-];bYN$B!!\u001b\u0002\u0004\"Q\u00111KA?\u0003\u0003\u0005\r!a\u0013\b\u000f\u0005\u001d%\u0001#\u0001\u0002\n\u0006!B)\u0019;b'2|GoT;uaV$8i\u001c8gS\u001e\u00042!QAF\r\u0019\t!\u0001#\u0001\u0002\u000eN!\u00111\u0012\b\u001f\u0011\u001dq\u00141\u0012C\u0001\u0003##\"!!#\t\u0011\u0005U\u00151\u0012C\u0002\u0003/\u000b\u0001\u0004Z1uCNcw\u000e^(viB,HoQ8oM&<''\\1q)\rA\u0015\u0011\u0014\u0005\b\u00037\u000b\u0019\n1\u0001A\u0003\u00051\bBCAP\u0003\u0017\u000b\t\u0011\"!\u0002\"\u0006)\u0011\r\u001d9msR9\u0001)a)\u0002&\u0006\u001d\u0006B\u0002\u0012\u0002\u001e\u0002\u0007A\u0005\u0003\u0004/\u0003;\u0003\r\u0001\r\u0005\u0007m\u0005u\u0005\u0019\u0001\u001d\t\u0015\u0005-\u00161RA\u0001\n\u0003\u000bi+A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005=\u00161\u0018\t\u0006\u001f\u0005E\u0016QW\u0005\u0004\u0003g\u0003\"AB(qi&|g\u000e\u0005\u0004\u0010\u0003o#\u0003\u0007O\u0005\u0004\u0003s\u0003\"A\u0002+va2,7\u0007C\u0005\u0002>\u0006%\u0016\u0011!a\u0001\u0001\u0006\u0019\u0001\u0010\n\u0019\t\u0015\u0005\u0005\u00171RA\u0001\n\u0013\t\u0019-A\u0006sK\u0006$'+Z:pYZ,GCAAc!\u0011\t)$a2\n\t\u0005%\u0017q\u0007\u0002\u0007\u001f\nTWm\u0019;")
public class DataSlotOutputConfig implements DataSlot, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final int slots;
    private final Map<Object, OutputConfig> map;
    private Set<Enumeration.Value> updateKind;
    
    public static Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotOutputConfig x$0) {
        return DataSlotOutputConfig$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotOutputConfig apply(final String name, final DataSlotContainer parent, final int slots) {
        return DataSlotOutputConfig$.MODULE$.apply(name, parent, slots);
    }
    
    public static Map<Object, OutputConfig> dataSlotOutputConfig2map(final DataSlotOutputConfig v) {
        return DataSlotOutputConfig$.MODULE$.dataSlotOutputConfig2map(v);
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
    
    public int slots() {
        return this.slots;
    }
    
    public Map<Object, OutputConfig> map() {
        return this.map;
    }
    
    public Map<OutputConfig, Object> inverted() {
        return (Map<OutputConfig, Object>)this.map().map((Function1)new DataSlotOutputConfig$$anonfun$inverted.DataSlotOutputConfig$$anonfun$inverted$1(this), Map$.MODULE$.canBuildFrom());
    }
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        this.map().withFilter((Function1)new DataSlotOutputConfig$$anonfun$save.DataSlotOutputConfig$$anonfun$save$1(this)).foreach((Function1)new DataSlotOutputConfig$$anonfun$save.DataSlotOutputConfig$$anonfun$save$2(this, t));
    }
    
    @Override
    public void load(final NBTTagCompound t, final Enumeration.Value kind) {
        this.map().clear();
        RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), this.slots()).foreach((Function1)new DataSlotOutputConfig$$anonfun$load.DataSlotOutputConfig$$anonfun$load$1(this, t));
    }
    
    public void updated() {
        this.parent().dataSlotChanged(this);
    }
    
    public DataSlotOutputConfig copy(final String name, final DataSlotContainer parent, final int slots) {
        return new DataSlotOutputConfig(name, parent, slots);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public int copy$default$3() {
        return this.slots();
    }
    
    public String productPrefix() {
        return "DataSlotOutputConfig";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToInteger(this.slots());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotOutputConfig;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), Statics.anyHash((Object)this.parent())), this.slots()), 3);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotOutputConfig) {
                final DataSlotOutputConfig dataSlotOutputConfig = (DataSlotOutputConfig)x$1;
                final String name = this.name();
                final String name2 = dataSlotOutputConfig.name();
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
                        final DataSlotContainer parent2 = dataSlotOutputConfig.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0120;
                        }
                        if (this.slots() == dataSlotOutputConfig.slots() && dataSlotOutputConfig.canEqual(this)) {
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
    
    public DataSlotOutputConfig(final String name, final DataSlotContainer parent, final int slots) {
        this.name = name;
        this.parent = parent;
        this.slots = slots;
        DataSlot$class.$init$(this);
        Product$class.$init$((Product)this);
        this.map = (Map<Object, OutputConfig>)Map$.MODULE$.empty();
        this.setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.GUI() }));
    }
}
