// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors;

import net.bdew.lib.data.base.UpdateKind$;
import scala.Predef$;
import scala.Product$class;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.BoxedUnit;
import net.bdew.lib.Misc$;
import net.minecraft.nbt.NBTBase;
import scala.collection.Seq;
import scala.Function1;
import net.bdew.lib.data.base.DataSlot;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.data.base.DataSlotVal$class;
import scala.runtime.TraitSetter;
import scala.Tuple4;
import scala.Option;
import scala.Enumeration;
import scala.collection.immutable.Set;
import net.bdew.lib.sensors.multiblock.TileRedstoneSensorModule;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.data.base.DataSlotVal;

@ScalaSignature(bytes = "\u0006\u0001\teb\u0001B\u0001\u0003\u0001.\u0011a\u0002R1uCNcw\u000e^*f]N|'O\u0003\u0002\u0004\t\u000591/\u001a8t_J\u001c(BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001!F\u0002\rC-\u001aR\u0001A\u0007\u0014[A\u0002\"AD\t\u000e\u0003=Q\u0011\u0001E\u0001\u0006g\u000e\fG.Y\u0005\u0003%=\u0011a!\u00118z%\u00164\u0007c\u0001\u000b\u001a75\tQC\u0003\u0002\u0017/\u0005!!-Y:f\u0015\tAB!\u0001\u0003eCR\f\u0017B\u0001\u000e\u0016\u0005-!\u0015\r^1TY>$h+\u00197\u0011\tqirDK\u0007\u0002\u0005%\u0011aD\u0001\u0002\u000b'\u0016t7o\u001c:QC&\u0014\bC\u0001\u0011\"\u0019\u0001!QA\t\u0001C\u0002\r\u0012\u0011\u0001V\t\u0003I\u001d\u0002\"AD\u0013\n\u0005\u0019z!a\u0002(pi\"Lgn\u001a\t\u0003\u001d!J!!K\b\u0003\u0007\u0005s\u0017\u0010\u0005\u0002!W\u0011)A\u0006\u0001b\u0001G\t\t!\u000b\u0005\u0002\u000f]%\u0011qf\u0004\u0002\b!J|G-^2u!\tq\u0011'\u0003\u00023\u001f\ta1+\u001a:jC2L'0\u00192mK\"AA\u0007\u0001BK\u0002\u0013\u0005Q'\u0001\u0005sK\u001eL7\u000f\u001e:z+\u00051\u0004\u0003\u0002\u000f8?)J!\u0001\u000f\u0002\u0003\u0019M+gn]8s'f\u001cH/Z7\t\u0011i\u0002!\u0011#Q\u0001\nY\n\u0011B]3hSN$(/\u001f\u0011\t\u0011q\u0002!Q3A\u0005\u0002u\nAA\\1nKV\ta\b\u0005\u0002@\u0005:\u0011a\u0002Q\u0005\u0003\u0003>\ta\u0001\u0015:fI\u00164\u0017BA\"E\u0005\u0019\u0019FO]5oO*\u0011\u0011i\u0004\u0005\t\r\u0002\u0011\t\u0012)A\u0005}\u0005)a.Y7fA!A\u0001\n\u0001BK\u0002\u0013\u0005\u0011*\u0001\u0004qCJ,g\u000e^\u000b\u0002\u0015B\u00111JT\u0007\u0002\u0019*\u0011QJA\u0001\u000b[VdG/\u001b2m_\u000e\\\u0017BA(M\u0005a!\u0016\u000e\\3SK\u0012\u001cHo\u001c8f'\u0016t7o\u001c:N_\u0012,H.\u001a\u0005\t#\u0002\u0011\t\u0012)A\u0005\u0015\u00069\u0001/\u0019:f]R\u0004\u0003\u0002C*\u0001\u0005+\u0007I\u0011\u0001+\u0002\u0015M,gn]8s)f\u0004X-F\u0001V!\u0011abk\b\u0016\n\u0005]\u0013!!E$f]\u0016\u0014\u0018nY*f]N|'\u000fV=qK\"A\u0011\f\u0001B\tB\u0003%Q+A\u0006tK:\u001cxN\u001d+za\u0016\u0004\u0003\"B.\u0001\t\u0003a\u0016A\u0002\u001fj]&$h\bF\u0003^=~\u0003\u0017\r\u0005\u0003\u001d\u0001}Q\u0003\"\u0002\u001b[\u0001\u00041\u0004\"\u0002\u001f[\u0001\u0004q\u0004\"\u0002%[\u0001\u0004Q\u0005\"B*[\u0001\u0004)\u0006\"B2\u0001\t\u0003\"\u0017a\u00023fM\u0006,H\u000e^\u000b\u00027!)a\r\u0001C!O\u0006!1/\u0019<f)\rA7.\u001e\t\u0003\u001d%L!A[\b\u0003\tUs\u0017\u000e\u001e\u0005\u0006Y\u0016\u0004\r!\\\u0001\u0002iB\u0011an]\u0007\u0002_*\u0011\u0001/]\u0001\u0004]\n$(B\u0001:\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0002u_\nqaJ\u0011+UC\u001e\u001cu.\u001c9pk:$\u0007\"\u0002<f\u0001\u00049\u0018\u0001B6j]\u0012\u0004\"\u0001_>\u000f\u0005QI\u0018B\u0001>\u0016\u0003))\u0006\u000fZ1uK.Kg\u000eZ\u0005\u0003yv\u0014QAV1mk\u0016L!A`\b\u0003\u0017\u0015sW/\\3sCRLwN\u001c\u0005\b\u0003\u0003\u0001A\u0011IA\u0002\u0003%aw.\u00193WC2,X\rF\u0003\u001c\u0003\u000b\t9\u0001C\u0003m\u007f\u0002\u0007Q\u000eC\u0003w\u007f\u0002\u0007q\u000fC\u0004\u0002\f\u0001!\t!!\u0004\u0002\u0017\u0015t7/\u001e:f-\u0006d\u0017\u000e\u001a\u000b\u0004Q\u0006=\u0001bBA\t\u0003\u0013\u0001\raH\u0001\u0004_\nT\u0007\"CA\u000b\u0001\u0005\u0005I\u0011AA\f\u0003\u0011\u0019w\u000e]=\u0016\r\u0005e\u0011qDA\u0012))\tY\"!\n\u0002*\u0005-\u0012Q\u0006\t\u00079\u0001\ti\"!\t\u0011\u0007\u0001\ny\u0002\u0002\u0004#\u0003'\u0011\ra\t\t\u0004A\u0005\rBA\u0002\u0017\u0002\u0014\t\u00071\u0005C\u00055\u0003'\u0001\n\u00111\u0001\u0002(A1AdNA\u000f\u0003CA\u0001\u0002PA\n!\u0003\u0005\rA\u0010\u0005\t\u0011\u0006M\u0001\u0013!a\u0001\u0015\"I1+a\u0005\u0011\u0002\u0003\u0007\u0011q\u0006\t\u00079Y\u000bi\"!\t\t\u0013\u0005M\u0002!%A\u0005\u0002\u0005U\u0012AD2paf$C-\u001a4bk2$H%M\u000b\u0007\u0003o\ti%a\u0014\u0016\u0005\u0005e\"f\u0001\u001c\u0002<-\u0012\u0011Q\b\t\u0005\u0003\u007f\tI%\u0004\u0002\u0002B)!\u00111IA#\u0003%)hn\u00195fG.,GMC\u0002\u0002H=\t!\"\u00198o_R\fG/[8o\u0013\u0011\tY%!\u0011\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\r\u0002\u0004#\u0003c\u0011\ra\t\u0003\u0007Y\u0005E\"\u0019A\u0012\t\u0013\u0005M\u0003!%A\u0005\u0002\u0005U\u0013AD2paf$C-\u001a4bk2$HEM\u000b\u0007\u0003/\nY&!\u0018\u0016\u0005\u0005e#f\u0001 \u0002<\u00111!%!\u0015C\u0002\r\"a\u0001LA)\u0005\u0004\u0019\u0003\"CA1\u0001E\u0005I\u0011AA2\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIM*b!!\u001a\u0002j\u0005-TCAA4U\rQ\u00151\b\u0003\u0007E\u0005}#\u0019A\u0012\u0005\r1\nyF1\u0001$\u0011%\ty\u0007AI\u0001\n\u0003\t\t(\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001b\u0016\r\u0005M\u0014qOA=+\t\t)HK\u0002V\u0003w!aAIA7\u0005\u0004\u0019CA\u0002\u0017\u0002n\t\u00071\u0005C\u0005\u0002~\u0001\t\t\u0011\"\u0011\u0002\u0000\u0005i\u0001O]8ek\u000e$\bK]3gSb,\"!!!\u0011\t\u0005\r\u0015QR\u0007\u0003\u0003\u000bSA!a\"\u0002\n\u0006!A.\u00198h\u0015\t\tY)\u0001\u0003kCZ\f\u0017bA\"\u0002\u0006\"I\u0011\u0011\u0013\u0001\u0002\u0002\u0013\u0005\u00111S\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0003\u0003+\u00032ADAL\u0013\r\tIj\u0004\u0002\u0004\u0013:$\b\"CAO\u0001\u0005\u0005I\u0011AAP\u00039\u0001(o\u001c3vGR,E.Z7f]R$2aJAQ\u0011)\t\u0019+a'\u0002\u0002\u0003\u0007\u0011QS\u0001\u0004q\u0012\n\u0004\"CAT\u0001\u0005\u0005I\u0011IAU\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014XCAAV!\u0015\ti+a-(\u001b\t\tyKC\u0002\u00022>\t!bY8mY\u0016\u001cG/[8o\u0013\u0011\t),a,\u0003\u0011%#XM]1u_JD\u0011\"!/\u0001\u0003\u0003%\t!a/\u0002\u0011\r\fg.R9vC2$B!!0\u0002DB\u0019a\"a0\n\u0007\u0005\u0005wBA\u0004C_>dW-\u00198\t\u0013\u0005\r\u0016qWA\u0001\u0002\u00049\u0003\"CAd\u0001\u0005\u0005I\u0011IAe\u0003!A\u0017m\u001d5D_\u0012,GCAAK\u0011%\ti\rAA\u0001\n\u0003\ny-\u0001\u0005u_N#(/\u001b8h)\t\t\t\tC\u0005\u0002T\u0002\t\t\u0011\"\u0011\u0002V\u00061Q-];bYN$B!!0\u0002X\"I\u00111UAi\u0003\u0003\u0005\raJ\u0004\n\u00037\u0014\u0011\u0011!E\u0001\u0003;\fa\u0002R1uCNcw\u000e^*f]N|'\u000fE\u0002\u001d\u0003?4\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011\u0011]\n\u0005\u0003?l\u0001\u0007C\u0004\\\u0003?$\t!!:\u0015\u0005\u0005u\u0007BCAg\u0003?\f\t\u0011\"\u0012\u0002P\"Q\u00111^Ap\u0003\u0003%\t)!<\u0002\u000b\u0005\u0004\b\u000f\\=\u0016\r\u0005=\u0018Q_A}))\t\t0a?\u0002\u0000\n\u0005!1\u0001\t\u00079\u0001\t\u00190a>\u0011\u0007\u0001\n)\u0010\u0002\u0004#\u0003S\u0014\ra\t\t\u0004A\u0005eHA\u0002\u0017\u0002j\n\u00071\u0005C\u00045\u0003S\u0004\r!!@\u0011\rq9\u00141_A|\u0011\u0019a\u0014\u0011\u001ea\u0001}!1\u0001*!;A\u0002)CqaUAu\u0001\u0004\u0011)\u0001\u0005\u0004\u001d-\u0006M\u0018q\u001f\u0005\u000b\u0005\u0013\ty.!A\u0005\u0002\n-\u0011aB;oCB\u0004H._\u000b\u0007\u0005\u001b\u0011yBa\t\u0015\t\t=!q\u0005\t\u0006\u001d\tE!QC\u0005\u0004\u0005'y!AB(qi&|g\u000eE\u0005\u000f\u0005/\u0011YB\u0010&\u0003&%\u0019!\u0011D\b\u0003\rQ+\b\u000f\\35!\u0019arG!\b\u0003\"A\u0019\u0001Ea\b\u0005\r\t\u00129A1\u0001$!\r\u0001#1\u0005\u0003\u0007Y\t\u001d!\u0019A\u0012\u0011\rq1&Q\u0004B\u0011\u0011)\u0011ICa\u0002\u0002\u0002\u0003\u0007!1F\u0001\u0004q\u0012\u0002\u0004C\u0002\u000f\u0001\u0005;\u0011\t\u0003\u0003\u0006\u00030\u0005}\u0017\u0011!C\u0005\u0005c\t1B]3bIJ+7o\u001c7wKR\u0011!1\u0007\t\u0005\u0003\u0007\u0013)$\u0003\u0003\u00038\u0005\u0015%AB(cU\u0016\u001cG\u000f")
public class DataSlotSensor<T, R> implements DataSlotVal<SensorPair<T, R>>, Product, Serializable
{
    private final SensorSystem<T, R> registry;
    private final String name;
    private final TileRedstoneSensorModule parent;
    private final GenericSensorType<T, R> sensorType;
    private Object net$bdew$lib$data$base$DataSlotVal$$realValue;
    private Set<Enumeration.Value> updateKind;
    
    public static <T, R> Option<Tuple4<SensorSystem<T, R>, String, TileRedstoneSensorModule, GenericSensorType<T, R>>> unapply(final DataSlotSensor<T, R> x$0) {
        return DataSlotSensor$.MODULE$.unapply(x$0);
    }
    
    public static <T, R> DataSlotSensor<T, R> apply(final SensorSystem<T, R> registry, final String name, final TileRedstoneSensorModule parent, final GenericSensorType<T, R> sensorType) {
        return DataSlotSensor$.MODULE$.apply(registry, name, parent, sensorType);
    }
    
    @Override
    public Object net$bdew$lib$data$base$DataSlotVal$$realValue() {
        return this.net$bdew$lib$data$base$DataSlotVal$$realValue;
    }
    
    @TraitSetter
    @Override
    public void net$bdew$lib$data$base$DataSlotVal$$realValue_$eq(final Object x$1) {
        this.net$bdew$lib$data$base$DataSlotVal$$realValue = x$1;
    }
    
    @Override
    public Object value() {
        return DataSlotVal$class.value(this);
    }
    
    @Override
    public boolean isSame(final Object v) {
        return DataSlotVal$class.isSame(this, v);
    }
    
    @Override
    public void $colon$eq(final Object that) {
        DataSlotVal$class.$colon$eq(this, that);
    }
    
    @Override
    public boolean $colon$bang$eq(final Object that) {
        return DataSlotVal$class.$colon$bang$eq(this, that);
    }
    
    @Override
    public boolean $colon$eq$eq(final Object that) {
        return DataSlotVal$class.$colon$eq$eq(this, that);
    }
    
    @Override
    public final void load(final NBTTagCompound t, final Enumeration.Value kind) {
        DataSlotVal$class.load(this, t, kind);
    }
    
    @Override
    public void update(final Object v, final boolean notify) {
        DataSlotVal$class.update(this, v, notify);
    }
    
    @Override
    public void changed() {
        DataSlotVal$class.changed(this);
    }
    
    @Override
    public boolean update$default$2() {
        return DataSlotVal$class.update$default$2(this);
    }
    
    public Set<Enumeration.Value> updateKind() {
        return this.updateKind;
    }
    
    @TraitSetter
    public void updateKind_$eq(final Set<Enumeration.Value> x$1) {
        this.updateKind = x$1;
    }
    
    public <T> T execWithChangeNotify(final Function0<T> f) {
        return (T)DataSlot$class.execWithChangeNotify(this, f);
    }
    
    public <T> T execWithChangeNotifyConditional(final Function0<T> f, final Function1<T, Object> condition) {
        return (T)DataSlot$class.execWithChangeNotifyConditional(this, f, condition);
    }
    
    public DataSlot setUpdate(final Seq<Enumeration.Value> vals) {
        return DataSlot$class.setUpdate(this, vals);
    }
    
    public SensorSystem<T, R> registry() {
        return this.registry;
    }
    
    public String name() {
        return this.name;
    }
    
    public TileRedstoneSensorModule parent() {
        return this.parent;
    }
    
    public GenericSensorType<T, R> sensorType() {
        return this.sensorType;
    }
    
    @Override
    public SensorPair<T, R> default() {
        return new SensorPair<T, R>(this.sensorType(), this.sensorType().defaultParameter());
    }
    
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        t.func_74782_a(this.name(), (NBTBase)Misc$.MODULE$.applyMutator((NBTBase)new NBTTagCompound(), (scala.Function1<NBTBase, BoxedUnit>)new DataSlotSensor$$anonfun$save.DataSlotSensor$$anonfun$save$1(this)));
    }
    
    @Override
    public SensorPair<T, R> loadValue(final NBTTagCompound t, final Enumeration.Value kind) {
        return (SensorPair)this.registry().get(t.func_74775_l(this.name()).func_74779_i("uid")).map((Function1)new DataSlotSensor$$anonfun$loadValue.DataSlotSensor$$anonfun$loadValue$1(this, t)).getOrElse((Function0)new DataSlotSensor$$anonfun$loadValue.DataSlotSensor$$anonfun$loadValue$2(this));
    }
    
    public void ensureValid(final T obj) {
        if (!((SensorPair)this.value()).sensor().isValidParameter(((SensorPair)this.value()).param(), obj)) {
            final SensorPair qual$1 = (SensorPair)this.value();
            final GenericSensorParameter x$1 = ((SensorPair)this.value()).sensor().defaultParameter();
            final GenericSensorType x$2 = qual$1.copy$default$1();
            this.update(qual$1.copy(x$2, x$1), this.update$default$2());
        }
    }
    
    public <T, R> DataSlotSensor<T, R> copy(final SensorSystem<T, R> registry, final String name, final TileRedstoneSensorModule parent, final GenericSensorType<T, R> sensorType) {
        return new DataSlotSensor<T, R>(registry, name, parent, sensorType);
    }
    
    public <T, R> SensorSystem<T, R> copy$default$1() {
        return this.registry();
    }
    
    public <T, R> String copy$default$2() {
        return this.name();
    }
    
    public <T, R> TileRedstoneSensorModule copy$default$3() {
        return this.parent();
    }
    
    public <T, R> GenericSensorType<T, R> copy$default$4() {
        return this.sensorType();
    }
    
    public String productPrefix() {
        return "DataSlotSensor";
    }
    
    public int productArity() {
        return 4;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 3 -> this.sensorType();
            case 2 -> this.parent();
            case 1 -> this.name();
            case 0 -> this.registry();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotSensor;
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
            if (x$1 instanceof DataSlotSensor) {
                final DataSlotSensor dataSlotSensor = (DataSlotSensor)x$1;
                final SensorSystem<T, R> registry = this.registry();
                final SensorSystem registry2 = dataSlotSensor.registry();
                boolean b = false;
                Label_0173: {
                    Label_0172: {
                        if (registry == null) {
                            if (registry2 != null) {
                                break Label_0172;
                            }
                        }
                        else if (!registry.equals(registry2)) {
                            break Label_0172;
                        }
                        final String name = this.name();
                        final String name2 = dataSlotSensor.name();
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0172;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0172;
                        }
                        final TileRedstoneSensorModule parent = this.parent();
                        final TileRedstoneSensorModule parent2 = dataSlotSensor.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0172;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0172;
                        }
                        final GenericSensorType<T, R> sensorType = this.sensorType();
                        final GenericSensorType sensorType2 = dataSlotSensor.sensorType();
                        if (sensorType == null) {
                            if (sensorType2 != null) {
                                break Label_0172;
                            }
                        }
                        else if (!sensorType.equals(sensorType2)) {
                            break Label_0172;
                        }
                        if (dataSlotSensor.canEqual(this)) {
                            b = true;
                            break Label_0173;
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
    
    public DataSlotSensor(final SensorSystem<T, R> registry, final String name, final TileRedstoneSensorModule parent, final GenericSensorType<T, R> sensorType) {
        this.registry = registry;
        this.name = name;
        this.parent = parent;
        this.sensorType = sensorType;
        DataSlot$class.$init$(this);
        DataSlotVal$class.$init$(this);
        Product$class.$init$((Product)this);
        this.setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.GUI() }));
    }
}
