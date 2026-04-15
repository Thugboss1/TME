// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTUtil;
import scala.collection.Seq;
import net.bdew.lib.data.base.DataSlot;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.data.base.DataSlotVal$class;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import scala.Enumeration;
import scala.collection.immutable.Set;
import scala.runtime.Null$;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import com.mojang.authlib.GameProfile;
import net.bdew.lib.data.base.DataSlotVal;

@ScalaSignature(bytes = "\u0006\u0001\u00055f\u0001B\u0001\u0003\u0001.\u00111\u0003R1uCNcw\u000e^$b[\u0016\u0004&o\u001c4jY\u0016T!a\u0001\u0003\u0002\t\u0011\fG/\u0019\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u000b\u0001a!CI\u0013\u0011\u00055\u0001R\"\u0001\b\u000b\u0003=\tQa]2bY\u0006L!!\u0005\b\u0003\r\u0005s\u0017PU3g!\r\u0019b\u0003G\u0007\u0002))\u0011QCA\u0001\u0005E\u0006\u001cX-\u0003\u0002\u0018)\tYA)\u0019;b'2|GOV1m!\tI\u0002%D\u0001\u001b\u0015\tYB$A\u0004bkRDG.\u001b2\u000b\u0005uq\u0012AB7pU\u0006twMC\u0001 \u0003\r\u0019w.\\\u0005\u0003Ci\u00111bR1nKB\u0013xNZ5mKB\u0011QbI\u0005\u0003I9\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u000eM%\u0011qE\u0004\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\tS\u0001\u0011)\u001a!C\u0001U\u0005!a.Y7f+\u0005Y\u0003C\u0001\u00170\u001d\tiQ&\u0003\u0002/\u001d\u00051\u0001K]3eK\u001aL!\u0001M\u0019\u0003\rM#(/\u001b8h\u0015\tqc\u0002\u0003\u00054\u0001\tE\t\u0015!\u0003,\u0003\u0015q\u0017-\\3!\u0011!)\u0004A!f\u0001\n\u00031\u0014A\u00029be\u0016tG/F\u00018!\t\u0019\u0002(\u0003\u0002:)\t\tB)\u0019;b'2|GoQ8oi\u0006Lg.\u001a:\t\u0011m\u0002!\u0011#Q\u0001\n]\nq\u0001]1sK:$\b\u0005C\u0003>\u0001\u0011\u0005a(\u0001\u0004=S:LGO\u0010\u000b\u0004\u007f\u0005\u0013\u0005C\u0001!\u0001\u001b\u0005\u0011\u0001\"B\u0015=\u0001\u0004Y\u0003\"B\u001b=\u0001\u00049\u0004b\u0002#\u0001\u0005\u0004%\t%R\u0001\bI\u00164\u0017-\u001e7u+\u00051\u0005CA\u0007H\u0013\tAeB\u0001\u0003Ok2d\u0007B\u0002&\u0001A\u0003%a)\u0001\u0005eK\u001a\fW\u000f\u001c;!\u0011\u0015a\u0005\u0001\"\u0011N\u0003%aw.\u00193WC2,X\rF\u0002\u0019\u001dbCQaT&A\u0002A\u000b\u0011\u0001\u001e\t\u0003#Zk\u0011A\u0015\u0006\u0003'R\u000b1A\u001c2u\u0015\t)\u0006\"A\u0005nS:,7M]1gi&\u0011qK\u0015\u0002\u000f\u001d\n#F+Y4D_6\u0004x.\u001e8e\u0011\u0015I6\n1\u0001[\u0003\u0011Y\u0017N\u001c3\u0011\u0005msfBA\n]\u0013\tiF#\u0001\u0006Va\u0012\fG/Z&j]\u0012L!a\u00181\u0003\u000bY\u000bG.^3\n\u0005\u0005t!aC#ok6,'/\u0019;j_:DQa\u0019\u0001\u0005B\u0011\fAa]1wKR\u0019Q\r[5\u0011\u000551\u0017BA4\u000f\u0005\u0011)f.\u001b;\t\u000b=\u0013\u0007\u0019\u0001)\t\u000be\u0013\u0007\u0019\u0001.\t\u000f-\u0004\u0011\u0011!C\u0001Y\u0006!1m\u001c9z)\ryTN\u001c\u0005\bS)\u0004\n\u00111\u0001,\u0011\u001d)$\u000e%AA\u0002]Bq\u0001\u001d\u0001\u0012\u0002\u0013\u0005\u0011/\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003IT#aK:,\u0003Q\u0004\"!\u001e>\u000e\u0003YT!a\u001e=\u0002\u0013Ut7\r[3dW\u0016$'BA=\u000f\u0003)\tgN\\8uCRLwN\\\u0005\u0003wZ\u0014\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001di\b!%A\u0005\u0002y\fabY8qs\u0012\"WMZ1vYR$#'F\u0001\u0000U\t94\u000fC\u0005\u0002\u0004\u0001\t\t\u0011\"\u0011\u0002\u0006\u0005i\u0001O]8ek\u000e$\bK]3gSb,\"!a\u0002\u0011\t\u0005%\u00111C\u0007\u0003\u0003\u0017QA!!\u0004\u0002\u0010\u0005!A.\u00198h\u0015\t\t\t\"\u0001\u0003kCZ\f\u0017b\u0001\u0019\u0002\f!I\u0011q\u0003\u0001\u0002\u0002\u0013\u0005\u0011\u0011D\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0003\u00037\u00012!DA\u000f\u0013\r\tyB\u0004\u0002\u0004\u0013:$\b\"CA\u0012\u0001\u0005\u0005I\u0011AA\u0013\u00039\u0001(o\u001c3vGR,E.Z7f]R$B!a\n\u0002.A\u0019Q\"!\u000b\n\u0007\u0005-bBA\u0002B]fD!\"a\f\u0002\"\u0005\u0005\t\u0019AA\u000e\u0003\rAH%\r\u0005\n\u0003g\u0001\u0011\u0011!C!\u0003k\tq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0003\u0003o\u0001b!!\u000f\u0002@\u0005\u001dRBAA\u001e\u0015\r\tiDD\u0001\u000bG>dG.Z2uS>t\u0017\u0002BA!\u0003w\u0011\u0001\"\u0013;fe\u0006$xN\u001d\u0005\n\u0003\u000b\u0002\u0011\u0011!C\u0001\u0003\u000f\n\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0005\u0003\u0013\ny\u0005E\u0002\u000e\u0003\u0017J1!!\u0014\u000f\u0005\u001d\u0011un\u001c7fC:D!\"a\f\u0002D\u0005\u0005\t\u0019AA\u0014\u0011%\t\u0019\u0006AA\u0001\n\u0003\n)&\u0001\u0005iCND7i\u001c3f)\t\tY\u0002C\u0005\u0002Z\u0001\t\t\u0011\"\u0011\u0002\\\u0005AAo\\*ue&tw\r\u0006\u0002\u0002\b!I\u0011q\f\u0001\u0002\u0002\u0013\u0005\u0013\u0011M\u0001\u0007KF,\u0018\r\\:\u0015\t\u0005%\u00131\r\u0005\u000b\u0003_\ti&!AA\u0002\u0005\u001dr!CA4\u0005\u0005\u0005\t\u0012AA5\u0003M!\u0015\r^1TY>$x)Y7f!J|g-\u001b7f!\r\u0001\u00151\u000e\u0004\t\u0003\t\t\t\u0011#\u0001\u0002nM)\u00111NA8KA9\u0011\u0011OA<W]zTBAA:\u0015\r\t)HD\u0001\beVtG/[7f\u0013\u0011\tI(a\u001d\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t'\u0007C\u0004>\u0003W\"\t!! \u0015\u0005\u0005%\u0004BCA-\u0003W\n\t\u0011\"\u0012\u0002\\!Q\u00111QA6\u0003\u0003%\t)!\"\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u000b}\n9)!#\t\r%\n\t\t1\u0001,\u0011\u0019)\u0014\u0011\u0011a\u0001o!Q\u0011QRA6\u0003\u0003%\t)a$\u0002\u000fUt\u0017\r\u001d9msR!\u0011\u0011SAO!\u0015i\u00111SAL\u0013\r\t)J\u0004\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u000b5\tIjK\u001c\n\u0007\u0005meB\u0001\u0004UkBdWM\r\u0005\n\u0003?\u000bY)!AA\u0002}\n1\u0001\u001f\u00131\u0011)\t\u0019+a\u001b\u0002\u0002\u0013%\u0011QU\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002(B!\u0011\u0011BAU\u0013\u0011\tY+a\u0003\u0003\r=\u0013'.Z2u\u0001")
public class DataSlotGameProfile implements DataSlotVal<GameProfile>, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final Null$ default;
    private Object net$bdew$lib$data$base$DataSlotVal$$realValue;
    private Set<Enumeration.Value> updateKind;
    
    public static Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotGameProfile x$0) {
        return DataSlotGameProfile$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotGameProfile apply(final String name, final DataSlotContainer parent) {
        return DataSlotGameProfile$.MODULE$.apply(name, parent);
    }
    
    public static Function1<Tuple2<String, DataSlotContainer>, DataSlotGameProfile> tupled() {
        return (Function1<Tuple2<String, DataSlotContainer>, DataSlotGameProfile>)DataSlotGameProfile$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, DataSlotGameProfile>> curried() {
        return (Function1<String, Function1<DataSlotContainer, DataSlotGameProfile>>)DataSlotGameProfile$.MODULE$.curried();
    }
    
    @Override
    public Object net$bdew$lib$data$base$DataSlotVal$$realValue() {
        return this.net$bdew$lib$data$base$DataSlotVal$$realValue;
    }
    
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
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public Null$ default() {
        final Null$ default1 = this.default;
        return null;
    }
    
    @Override
    public GameProfile loadValue(final NBTTagCompound t, final Enumeration.Value kind) {
        return t.func_74764_b(this.name()) ? NBTUtil.func_152459_a(t.func_74775_l(this.name())) : null;
    }
    
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        if (this.value() != null) {
            t.func_74782_a(this.name(), (NBTBase)NBTUtil.func_180708_a(new NBTTagCompound(), (GameProfile)this.value()));
        }
    }
    
    public DataSlotGameProfile copy(final String name, final DataSlotContainer parent) {
        return new DataSlotGameProfile(name, parent);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public String productPrefix() {
        return "DataSlotGameProfile";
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
        return x$1 instanceof DataSlotGameProfile;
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
            if (x$1 instanceof DataSlotGameProfile) {
                final DataSlotGameProfile dataSlotGameProfile = (DataSlotGameProfile)x$1;
                final String name = this.name();
                final String name2 = dataSlotGameProfile.name();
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
                        final DataSlotContainer parent2 = dataSlotGameProfile.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0108;
                        }
                        if (dataSlotGameProfile.canEqual(this)) {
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
    
    public DataSlotGameProfile(final String name, final DataSlotContainer parent) {
        this.name = name;
        this.parent = parent;
        DataSlot$class.$init$(this);
        DataSlotVal$class.$init$(this);
        Product$class.$init$((Product)this);
        this.default = null;
    }
}
