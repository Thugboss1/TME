// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.power;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import net.minecraft.nbt.NBTBase;
import net.bdew.lib.data.base.UpdateKind$;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.machine.PoweredMachine;
import scala.math.Ordering;
import scala.Predef$;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.Misc$;
import scala.collection.Seq;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import scala.runtime.TraitSetter;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import scala.Enumeration;
import scala.collection.immutable.Set;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.data.base.DataSlot;

@ScalaSignature(bytes = "\u0006\u0001\u0005Mh\u0001B\u0001\u0003\u0001.\u0011Q\u0002R1uCNcw\u000e\u001e)po\u0016\u0014(BA\u0002\u0005\u0003\u0015\u0001xn^3s\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M)\u0001\u0001\u0004\n\u001b;A\u0011Q\u0002E\u0007\u0002\u001d)\tq\"A\u0003tG\u0006d\u0017-\u0003\u0002\u0012\u001d\t1\u0011I\\=SK\u001a\u0004\"a\u0005\r\u000e\u0003QQ!!\u0006\f\u0002\t\t\f7/\u001a\u0006\u0003/\u0011\tA\u0001Z1uC&\u0011\u0011\u0004\u0006\u0002\t\t\u0006$\u0018m\u00157piB\u0011QbG\u0005\u000399\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u000e=%\u0011qD\u0004\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\tC\u0001\u0011)\u001a!C\u0001E\u0005!a.Y7f+\u0005\u0019\u0003C\u0001\u0013(\u001d\tiQ%\u0003\u0002'\u001d\u00051\u0001K]3eK\u001aL!\u0001K\u0015\u0003\rM#(/\u001b8h\u0015\t1c\u0002\u0003\u0005,\u0001\tE\t\u0015!\u0003$\u0003\u0015q\u0017-\\3!\u0011!i\u0003A!f\u0001\n\u0003q\u0013A\u00029be\u0016tG/F\u00010!\t\u0019\u0002'\u0003\u00022)\t\tB)\u0019;b'2|GoQ8oi\u0006Lg.\u001a:\t\u0011M\u0002!\u0011#Q\u0001\n=\nq\u0001]1sK:$\b\u0005C\u00036\u0001\u0011\u0005a'\u0001\u0004=S:LGO\u0010\u000b\u0004oeR\u0004C\u0001\u001d\u0001\u001b\u0005\u0011\u0001\"B\u00115\u0001\u0004\u0019\u0003\"B\u00175\u0001\u0004y\u0003b\u0002\u001f\u0001\u0001\u0004%\t!P\u0001\u0007gR|'/\u001a3\u0016\u0003y\u0002\"!D \n\u0005\u0001s!!\u0002$m_\u0006$\bb\u0002\"\u0001\u0001\u0004%\taQ\u0001\u000bgR|'/\u001a3`I\u0015\fHC\u0001#H!\tiQ)\u0003\u0002G\u001d\t!QK\\5u\u0011\u001dA\u0015)!AA\u0002y\n1\u0001\u001f\u00132\u0011\u0019Q\u0005\u0001)Q\u0005}\u000591\u000f^8sK\u0012\u0004\u0003b\u0002'\u0001\u0001\u0004%\t!P\u0001\tG\u0006\u0004\u0018mY5us\"9a\n\u0001a\u0001\n\u0003y\u0015\u0001D2ba\u0006\u001c\u0017\u000e^=`I\u0015\fHC\u0001#Q\u0011\u001dAU*!AA\u0002yBaA\u0015\u0001!B\u0013q\u0014!C2ba\u0006\u001c\u0017\u000e^=!\u0011\u001d!\u0006\u00011A\u0005\u0002u\n!\"\\1y%\u0016\u001cW-\u001b<f\u0011\u001d1\u0006\u00011A\u0005\u0002]\u000ba\"\\1y%\u0016\u001cW-\u001b<f?\u0012*\u0017\u000f\u0006\u0002E1\"9\u0001*VA\u0001\u0002\u0004q\u0004B\u0002.\u0001A\u0003&a(A\u0006nCb\u0014VmY3jm\u0016\u0004\u0003\"\u0002/\u0001\t\u0003i\u0016AB5oU\u0016\u001cG\u000fF\u0002?=\u0002DQaX.A\u0002y\n\u0011A\u001e\u0005\u0006Cn\u0003\rAY\u0001\tg&lW\u000f\\1uKB\u0011QbY\u0005\u0003I:\u0011qAQ8pY\u0016\fg\u000eC\u0003g\u0001\u0011\u0005q-A\u0004fqR\u0014\u0018m\u0019;\u0015\u0007yB\u0017\u000eC\u0003`K\u0002\u0007a\bC\u0003bK\u0002\u0007!\rC\u0003l\u0001\u0011\u0005A.A\u0005d_:4\u0017nZ;sKR\u0011A)\u001c\u0005\u0006]*\u0004\ra\\\u0001\u0004G\u001a<\u0007C\u00019t\u001b\u0005\t(B\u0001:\u0005\u0003\u001di\u0017m\u00195j]\u0016L!\u0001^9\u0003\u001dA{w/\u001a:fI6\u000b7\r[5oK\")a\u000f\u0001C\u0001o\u0006!1/\u0019<f)\u0011!\u00050!\u0002\t\u000be,\b\u0019\u0001>\u0002\u0003Q\u00042a_A\u0001\u001b\u0005a(BA?\u007f\u0003\rq'\r\u001e\u0006\u0003\u007f\"\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0007\u0005\rAP\u0001\bO\u0005R#\u0016mZ\"p[B|WO\u001c3\t\u000f\u0005\u001dQ\u000f1\u0001\u0002\n\u0005!1.\u001b8e!\u0011\tY!!\u0005\u000f\u0007M\ti!C\u0002\u0002\u0010Q\t!\"\u00169eCR,7*\u001b8e\u0013\u0011\t\u0019\"!\u0006\u0003\u000bY\u000bG.^3\n\u0007\u0005]aBA\u0006F]VlWM]1uS>t\u0007bBA\u000e\u0001\u0011\u0005\u0011QD\u0001\u0005Y>\fG\rF\u0003E\u0003?\t\t\u0003\u0003\u0004z\u00033\u0001\rA\u001f\u0005\t\u0003\u000f\tI\u00021\u0001\u0002\n!I\u0011Q\u0005\u0001\u0002\u0002\u0013\u0005\u0011qE\u0001\u0005G>\u0004\u0018\u0010F\u00038\u0003S\tY\u0003\u0003\u0005\"\u0003G\u0001\n\u00111\u0001$\u0011!i\u00131\u0005I\u0001\u0002\u0004y\u0003\"CA\u0018\u0001E\u0005I\u0011AA\u0019\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\"!a\r+\u0007\r\n)d\u000b\u0002\u00028A!\u0011\u0011HA\"\u001b\t\tYD\u0003\u0003\u0002>\u0005}\u0012!C;oG\",7m[3e\u0015\r\t\tED\u0001\u000bC:tw\u000e^1uS>t\u0017\u0002BA#\u0003w\u0011\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011%\tI\u0005AI\u0001\n\u0003\tY%\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001a\u0016\u0005\u00055#fA\u0018\u00026!I\u0011\u0011\u000b\u0001\u0002\u0002\u0013\u0005\u00131K\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0005\u0005U\u0003\u0003BA,\u0003Cj!!!\u0017\u000b\t\u0005m\u0013QL\u0001\u0005Y\u0006twM\u0003\u0002\u0002`\u0005!!.\u0019<b\u0013\rA\u0013\u0011\f\u0005\n\u0003K\u0002\u0011\u0011!C\u0001\u0003O\nA\u0002\u001d:pIV\u001cG/\u0011:jif,\"!!\u001b\u0011\u00075\tY'C\u0002\u0002n9\u00111!\u00138u\u0011%\t\t\bAA\u0001\n\u0003\t\u0019(\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\t\u0005U\u00141\u0010\t\u0004\u001b\u0005]\u0014bAA=\u001d\t\u0019\u0011I\\=\t\u0013!\u000by'!AA\u0002\u0005%\u0004\"CA@\u0001\u0005\u0005I\u0011IAA\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014XCAAB!\u0019\t))a#\u0002v5\u0011\u0011q\u0011\u0006\u0004\u0003\u0013s\u0011AC2pY2,7\r^5p]&!\u0011QRAD\u0005!IE/\u001a:bi>\u0014\b\"CAI\u0001\u0005\u0005I\u0011AAJ\u0003!\u0019\u0017M\\#rk\u0006dGc\u00012\u0002\u0016\"I\u0001*a$\u0002\u0002\u0003\u0007\u0011Q\u000f\u0005\n\u00033\u0003\u0011\u0011!C!\u00037\u000b\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0003\u0003SB\u0011\"a(\u0001\u0003\u0003%\t%!)\u0002\u0011Q|7\u000b\u001e:j]\u001e$\"!!\u0016\t\u0013\u0005\u0015\u0006!!A\u0005B\u0005\u001d\u0016AB3rk\u0006d7\u000fF\u0002c\u0003SC\u0011\u0002SAR\u0003\u0003\u0005\r!!\u001e\b\u0013\u00055&!!A\t\u0002\u0005=\u0016!\u0004#bi\u0006\u001cFn\u001c;Q_^,'\u000fE\u00029\u0003c3\u0001\"\u0001\u0002\u0002\u0002#\u0005\u00111W\n\u0006\u0003c\u000b),\b\t\b\u0003o\u000bilI\u00188\u001b\t\tILC\u0002\u0002<:\tqA];oi&lW-\u0003\u0003\u0002@\u0006e&!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8oe!9Q'!-\u0005\u0002\u0005\rGCAAX\u0011)\ty*!-\u0002\u0002\u0013\u0015\u0013\u0011\u0015\u0005\u000b\u0003\u0013\f\t,!A\u0005\u0002\u0006-\u0017!B1qa2LH#B\u001c\u0002N\u0006=\u0007BB\u0011\u0002H\u0002\u00071\u0005\u0003\u0004.\u0003\u000f\u0004\ra\f\u0005\u000b\u0003'\f\t,!A\u0005\u0002\u0006U\u0017aB;oCB\u0004H.\u001f\u000b\u0005\u0003/\f\u0019\u000fE\u0003\u000e\u00033\fi.C\u0002\u0002\\:\u0011aa\u00149uS>t\u0007#B\u0007\u0002`\u000ez\u0013bAAq\u001d\t1A+\u001e9mKJB\u0011\"!:\u0002R\u0006\u0005\t\u0019A\u001c\u0002\u0007a$\u0003\u0007\u0003\u0006\u0002j\u0006E\u0016\u0011!C\u0005\u0003W\f1B]3bIJ+7o\u001c7wKR\u0011\u0011Q\u001e\t\u0005\u0003/\ny/\u0003\u0003\u0002r\u0006e#AB(cU\u0016\u001cG\u000f")
public class DataSlotPower implements DataSlot, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private float stored;
    private float capacity;
    private float maxReceive;
    private Set<Enumeration.Value> updateKind;
    
    public static Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotPower x$0) {
        return DataSlotPower$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotPower apply(final String name, final DataSlotContainer parent) {
        return DataSlotPower$.MODULE$.apply(name, parent);
    }
    
    public static Function1<Tuple2<String, DataSlotContainer>, DataSlotPower> tupled() {
        return (Function1<Tuple2<String, DataSlotContainer>, DataSlotPower>)DataSlotPower$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, DataSlotPower>> curried() {
        return (Function1<String, Function1<DataSlotContainer, DataSlotPower>>)DataSlotPower$.MODULE$.curried();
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
    
    public float stored() {
        return this.stored;
    }
    
    public void stored_$eq(final float x$1) {
        this.stored = x$1;
    }
    
    public float capacity() {
        return this.capacity;
    }
    
    public void capacity_$eq(final float x$1) {
        this.capacity = x$1;
    }
    
    public float maxReceive() {
        return this.maxReceive;
    }
    
    public void maxReceive_$eq(final float x$1) {
        this.maxReceive = x$1;
    }
    
    public float inject(final float v, final boolean simulate) {
        final float canAdd = BoxesRunTime.unboxToFloat((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToFloat(v), BoxesRunTime.boxToFloat(0.0f), (Float)Misc$.MODULE$.min((scala.collection.Seq<T>)Predef$.MODULE$.wrapFloatArray(new float[] { this.capacity() - this.stored(), this.maxReceive() }), (scala.math.Ordering<T>)Ordering.Ordering$Float$.MODULE$), (scala.math.Ordering<Float>)Ordering.Ordering$Float$.MODULE$));
        if (canAdd > 0 && !simulate) {
            this.stored_$eq(this.stored() + canAdd);
            this.parent().dataSlotChanged(this);
        }
        return canAdd;
    }
    
    public float extract(final float v, final boolean simulate) {
        final float canExtract = BoxesRunTime.unboxToFloat((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToFloat(v), BoxesRunTime.boxToFloat(0.0f), BoxesRunTime.boxToFloat(this.stored()), (scala.math.Ordering<Float>)Ordering.Ordering$Float$.MODULE$));
        if (canExtract > 0 && !simulate) {
            this.stored_$eq(this.stored() - canExtract);
            if (this.stored() < 1) {
                this.stored_$eq(0.0f);
            }
            this.parent().dataSlotChanged(this);
        }
        return canExtract;
    }
    
    public void configure(final PoweredMachine cfg) {
        this.capacity_$eq(cfg.maxStoredEnergy());
        this.maxReceive_$eq(cfg.maxReceivedEnergy());
    }
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74776_a("stored", this.stored());
        final Enumeration.Value gui = UpdateKind$.MODULE$.GUI();
        Label_0058: {
            if (kind == null) {
                if (gui != null) {
                    break Label_0058;
                }
            }
            else if (!kind.equals(gui)) {
                break Label_0058;
            }
            tag.func_74776_a("capacity", this.capacity());
        }
        t.func_74782_a(this.name(), (NBTBase)tag);
    }
    
    @Override
    public void load(final NBTTagCompound t, final Enumeration.Value kind) {
        if (t.func_74764_b(this.name())) {
            final NBTTagCompound tag = t.func_74775_l(this.name());
            this.stored_$eq(tag.func_74760_g("stored"));
            final Enumeration.Value gui = UpdateKind$.MODULE$.GUI();
            if (kind == null) {
                if (gui != null) {
                    return;
                }
            }
            else if (!kind.equals(gui)) {
                return;
            }
            this.capacity_$eq(tag.func_74760_g("capacity"));
        }
    }
    
    public DataSlotPower copy(final String name, final DataSlotContainer parent) {
        return new DataSlotPower(name, parent);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public String productPrefix() {
        return "DataSlotPower";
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
        return x$1 instanceof DataSlotPower;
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
            if (x$1 instanceof DataSlotPower) {
                final DataSlotPower dataSlotPower = (DataSlotPower)x$1;
                final String name = this.name();
                final String name2 = dataSlotPower.name();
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
                        final DataSlotContainer parent2 = dataSlotPower.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0108;
                        }
                        if (dataSlotPower.canEqual(this)) {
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
    
    public DataSlotPower(final String name, final DataSlotContainer parent) {
        this.name = name;
        this.parent = parent;
        DataSlot$class.$init$(this);
        Product$class.$init$((Product)this);
        this.updateKind_$eq((Set<Enumeration.Value>)Predef$.MODULE$.Set().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.GUI(), UpdateKind$.MODULE$.SAVE() })));
        this.stored = 0.0f;
        this.capacity = 0.0f;
        this.maxReceive = 0.0f;
    }
}
