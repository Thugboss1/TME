// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import net.bdew.lib.Event$;
import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.collection.immutable.Set$;
import scala.collection.Iterable;
import scala.collection.Iterable$;
import net.bdew.lib.nbt.Type$;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.IndexedSeq$;
import scala.runtime.RichInt$;
import scala.collection.immutable.IndexedSeq;
import scala.collection.IterableLike;
import net.minecraft.network.PacketBuffer;
import scala.collection.SetLike;
import scala.reflect.ClassTag$;
import scala.collection.TraversableOnce;
import com.google.common.collect.ImmutableSet;
import scala.Predef$;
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
import net.bdew.lib.Event0;
import scala.util.DynamicVariable;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import forestry.api.core.IErrorLogic;
import forestry.api.core.IErrorState;
import scala.collection.immutable.Set;
import net.bdew.lib.data.base.DataSlotVal;

@ScalaSignature(bytes = "\u0006\u0001\ted\u0001B\u0001\u0003\u0001.\u00111\u0003R1uCNcw\u000e^#se>\u00148\u000b^1uKNT!a\u0001\u0003\u0002\t5L7o\u0019\u0006\u0003\u000b\u0019\t\u0011bZ3oIV\u001cHO]=\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0007\u00011\u0011R\u0006M\u001a\u0011\u00055\u0001R\"\u0001\b\u000b\u0003=\tQa]2bY\u0006L!!\u0005\b\u0003\r\u0005s\u0017PU3g!\r\u0019\"\u0004H\u0007\u0002))\u0011QCF\u0001\u0005E\u0006\u001cXM\u0003\u0002\u00181\u0005!A-\u0019;b\u0015\tIb!A\u0002mS\nL!a\u0007\u000b\u0003\u0017\u0011\u000bG/Y*m_R4\u0016\r\u001c\t\u0004;\u0001\u001acBA\u0007\u001f\u0013\tyb\"\u0001\u0004Qe\u0016$WMZ\u0005\u0003C\t\u00121aU3u\u0015\tyb\u0002\u0005\u0002%W5\tQE\u0003\u0002'O\u0005!1m\u001c:f\u0015\tA\u0013&A\u0002ba&T\u0011AK\u0001\tM>\u0014Xm\u001d;ss&\u0011A&\n\u0002\f\u0013\u0016\u0013(o\u001c:Ti\u0006$X\r\u0005\u0002%]%\u0011q&\n\u0002\f\u0013\u0016\u0013(o\u001c:M_\u001eL7\r\u0005\u0002\u000ec%\u0011!G\u0004\u0002\b!J|G-^2u!\tiA'\u0003\u00026\u001d\ta1+\u001a:jC2L'0\u00192mK\"Aq\u0007\u0001BK\u0002\u0013\u0005\u0001(\u0001\u0003oC6,W#A\u001d\u0011\u0005uQ\u0014BA\u001e#\u0005\u0019\u0019FO]5oO\"AQ\b\u0001B\tB\u0003%\u0011(A\u0003oC6,\u0007\u0005\u0003\u0005@\u0001\tU\r\u0011\"\u0001A\u0003\u0019\u0001\u0018M]3oiV\t\u0011\t\u0005\u0002\u0014\u0005&\u00111\t\u0006\u0002\u0012\t\u0006$\u0018m\u00157pi\u000e{g\u000e^1j]\u0016\u0014\b\u0002C#\u0001\u0005#\u0005\u000b\u0011B!\u0002\u000fA\f'/\u001a8uA!)q\t\u0001C\u0001\u0011\u00061A(\u001b8jiz\"2!S&M!\tQ\u0005!D\u0001\u0003\u0011\u00159d\t1\u0001:\u0011\u0015yd\t1\u0001B\u0011\u0015q\u0005\u0001\"\u0011P\u0003\u001d!WMZ1vYR,\u0012\u0001\b\u0005\b#\u0002\u0011\r\u0011\"\u0001S\u00039\u0019Xo\u001d9f]\u0012,\u0006\u000fZ1uKN,\u0012a\u0015\t\u0004)^KV\"A+\u000b\u0005Ys\u0011\u0001B;uS2L!\u0001W+\u0003\u001f\u0011Kh.Y7jGZ\u000b'/[1cY\u0016\u0004\"!\u0004.\n\u0005ms!a\u0002\"p_2,\u0017M\u001c\u0005\u0007;\u0002\u0001\u000b\u0011B*\u0002\u001fM,8\u000f]3oIV\u0003H-\u0019;fg\u0002BQa\u0018\u0001\u0005B\u0001\fabZ3u\u000bJ\u0014xN]*uCR,7\u000fF\u0001b!\r\u00117nI\u0007\u0002G*\u0011A-Z\u0001\bG>dG.Z2u\u0015\t1w-\u0001\u0004d_6lwN\u001c\u0006\u0003Q&\faaZ8pO2,'\"\u00016\u0002\u0007\r|W.\u0003\u0002mG\na\u0011*\\7vi\u0006\u0014G.Z*fi\")a\u000e\u0001C!_\u0006a1/\u001a;D_:$\u0017\u000e^5p]R\u0019\u0011\f\u001d:\t\u000bEl\u0007\u0019A-\u0002\u0013\r|g\u000eZ5uS>t\u0007\"B:n\u0001\u0004\u0019\u0013AC3se>\u00148\u000b^1uK\")Q\u000f\u0001C!m\u0006I\u0001.Y:FeJ|'o\u001d\u000b\u00023\")\u0001\u0010\u0001C!s\u0006Y1\r\\3be\u0016\u0013(o\u001c:t)\u0005Q\bCA\u0007|\u0013\tahB\u0001\u0003V]&$\b\"\u0002@\u0001\t\u0003z\u0018\u0001C2p]R\f\u0017N\\:\u0015\u0007e\u000b\t\u0001\u0003\u0004\u0002\u0004u\u0004\raI\u0001\u0006gR\fG/\u001a\u0005\b\u0003\u000f\u0001A\u0011IA\u0005\u0003%9(/\u001b;f\t\u0006$\u0018\rF\u0002{\u0003\u0017AqaFA\u0003\u0001\u0004\ti\u0001\u0005\u0003\u0002\u0010\u0005eQBAA\t\u0015\u0011\t\u0019\"!\u0006\u0002\u000f9,Go^8sW*\u0019\u0011q\u0003\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018\u0002BA\u000e\u0003#\u0011A\u0002U1dW\u0016$()\u001e4gKJDq!a\b\u0001\t\u0003\n\t#\u0001\u0005sK\u0006$G)\u0019;b)\rQ\u00181\u0005\u0005\b/\u0005u\u0001\u0019AA\u0007\u0011\u001d\t9\u0003\u0001C\u0001\u0003S\t1a]3u)\rQ\u00181\u0006\u0005\b\u0003[\t)\u00031\u0001$\u0003\u00051\bbBA\u0019\u0001\u0011\u0005\u00111G\u0001\u0006G2,\u0017M\u001d\u000b\u0004u\u0006U\u0002bBA\u0017\u0003_\u0001\ra\t\u0005\u0007\u0003s\u0001A\u0011A=\u0002\u0011\rdW-\u0019:BY2Dq!!\u0010\u0001\t\u0003\ty$\u0001\u0004u_\u001e<G.\u001a\u000b\u0006u\u0006\u0005\u00131\t\u0005\b\u0003[\tY\u00041\u0001$\u0011\u001d\t)%a\u000fA\u0002e\u000b!a\u001c8\t\u000f\u0005%\u0003\u0001\"\u0001\u0002L\u0005!r/\u001b;i'V\u001c\b/\u001a8eK\u0012,\u0006\u000fZ1uKN$2A_A'\u0011%\ty%a\u0012\u0005\u0002\u0004\t\t&A\u0001g!\u0011i\u00111\u000b>\n\u0007\u0005UcB\u0001\u0005=Eft\u0017-\\3?\u0011%\tI\u0006\u0001b\u0001\n\u0003\tY&\u0001\u0005p]\u000eC\u0017M\\4f+\t\ti\u0006\u0005\u0003\u0002`\u0005\u0005T\"\u0001\r\n\u0007\u0005\r\u0004D\u0001\u0004Fm\u0016tG\u000f\r\u0005\t\u0003O\u0002\u0001\u0015!\u0003\u0002^\u0005IqN\\\"iC:<W\r\t\u0005\u0007\u0003W\u0002A\u0011I=\u0002\u000f\rD\u0017M\\4fI\"9\u0011q\u000e\u0001\u0005\u0002\u0005E\u0014\u0001B5t\u001f.,\u0012!\u0017\u0005\b\u0003k\u0002A\u0011IA<\u0003%aw.\u00193WC2,X\rF\u0003\u001d\u0003s\nI\t\u0003\u0005\u0002|\u0005M\u0004\u0019AA?\u0003\u0005!\b\u0003BA@\u0003\u000bk!!!!\u000b\t\u0005\r\u0015QC\u0001\u0004]\n$\u0018\u0002BAD\u0003\u0003\u0013aB\u0014\"U)\u0006<7i\\7q_VtG\r\u0003\u0005\u0002\f\u0006M\u0004\u0019AAG\u0003\u0011Y\u0017N\u001c3\u0011\t\u0005=\u0015Q\u0013\b\u0004'\u0005E\u0015bAAJ)\u0005QQ\u000b\u001d3bi\u0016\\\u0015N\u001c3\n\t\u0005]\u0015\u0011\u0014\u0002\u0006-\u0006dW/Z\u0005\u0004\u00037s!aC#ok6,'/\u0019;j_:Dq!a(\u0001\t\u0003\n\t+\u0001\u0003tCZ,G#\u0002>\u0002$\u0006\u0015\u0006\u0002CA>\u0003;\u0003\r!! \t\u0011\u0005-\u0015Q\u0014a\u0001\u0003\u001bC\u0011\"!+\u0001\u0003\u0003%\t!a+\u0002\t\r|\u0007/\u001f\u000b\u0006\u0013\u00065\u0016q\u0016\u0005\to\u0005\u001d\u0006\u0013!a\u0001s!Aq(a*\u0011\u0002\u0003\u0007\u0011\tC\u0005\u00024\u0002\t\n\u0011\"\u0001\u00026\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\nTCAA\\U\rI\u0014\u0011X\u0016\u0003\u0003w\u0003B!!0\u0002H6\u0011\u0011q\u0018\u0006\u0005\u0003\u0003\f\u0019-A\u0005v]\u000eDWmY6fI*\u0019\u0011Q\u0019\b\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0003\u0002J\u0006}&!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"I\u0011Q\u001a\u0001\u0012\u0002\u0013\u0005\u0011qZ\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00133+\t\t\tNK\u0002B\u0003sC\u0011\"!6\u0001\u0003\u0003%\t%a6\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\t\tI\u000e\u0005\u0003\u0002\\\u0006\u0015XBAAo\u0015\u0011\ty.!9\u0002\t1\fgn\u001a\u0006\u0003\u0003G\fAA[1wC&\u00191(!8\t\u0013\u0005%\b!!A\u0005\u0002\u0005-\u0018\u0001\u00049s_\u0012,8\r^!sSRLXCAAw!\ri\u0011q^\u0005\u0004\u0003ct!aA%oi\"I\u0011Q\u001f\u0001\u0002\u0002\u0013\u0005\u0011q_\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\u0011\tI0a@\u0011\u00075\tY0C\u0002\u0002~:\u00111!\u00118z\u0011)\u0011\t!a=\u0002\u0002\u0003\u0007\u0011Q^\u0001\u0004q\u0012\n\u0004\"\u0003B\u0003\u0001\u0005\u0005I\u0011\tB\u0004\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014XC\u0001B\u0005!\u0019\u0011YA!\u0005\u0002z6\u0011!Q\u0002\u0006\u0004\u0005\u001fq\u0011AC2pY2,7\r^5p]&!!1\u0003B\u0007\u0005!IE/\u001a:bi>\u0014\b\"\u0003B\f\u0001\u0005\u0005I\u0011\u0001B\r\u0003!\u0019\u0017M\\#rk\u0006dGcA-\u0003\u001c!Q!\u0011\u0001B\u000b\u0003\u0003\u0005\r!!?\t\u0013\t}\u0001!!A\u0005B\t\u0005\u0012\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0005\u00055\b\"\u0003B\u0013\u0001\u0005\u0005I\u0011\tB\u0014\u0003!!xn\u0015;sS:<GCAAm\u0011%\u0011Y\u0003AA\u0001\n\u0003\u0012i#\u0001\u0004fcV\fGn\u001d\u000b\u00043\n=\u0002B\u0003B\u0001\u0005S\t\t\u00111\u0001\u0002z\u001eI!1\u0007\u0002\u0002\u0002#\u0005!QG\u0001\u0014\t\u0006$\u0018m\u00157pi\u0016\u0013(o\u001c:Ti\u0006$Xm\u001d\t\u0004\u0015\n]b\u0001C\u0001\u0003\u0003\u0003E\tA!\u000f\u0014\u000b\t]\"1H\u001a\u0011\u000f\tu\"1I\u001dB\u00136\u0011!q\b\u0006\u0004\u0005\u0003r\u0011a\u0002:v]RLW.Z\u0005\u0005\u0005\u000b\u0012yDA\tBEN$(/Y2u\rVt7\r^5p]JBqa\u0012B\u001c\t\u0003\u0011I\u0005\u0006\u0002\u00036!Q!Q\u0005B\u001c\u0003\u0003%)Ea\n\t\u0015\t=#qGA\u0001\n\u0003\u0013\t&A\u0003baBd\u0017\u0010F\u0003J\u0005'\u0012)\u0006\u0003\u00048\u0005\u001b\u0002\r!\u000f\u0005\u0007\u007f\t5\u0003\u0019A!\t\u0015\te#qGA\u0001\n\u0003\u0013Y&A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\tu#\u0011\u000e\t\u0006\u001b\t}#1M\u0005\u0004\u0005Cr!AB(qi&|g\u000eE\u0003\u000e\u0005KJ\u0014)C\u0002\u0003h9\u0011a\u0001V;qY\u0016\u0014\u0004\"\u0003B6\u0005/\n\t\u00111\u0001J\u0003\rAH\u0005\r\u0005\u000b\u0005_\u00129$!A\u0005\n\tE\u0014a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"Aa\u001d\u0011\t\u0005m'QO\u0005\u0005\u0005o\niN\u0001\u0004PE*,7\r\u001e")
public class DataSlotErrorStates implements DataSlotVal<Set<IErrorState>>, IErrorLogic, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final DynamicVariable<Object> suspendUpdates;
    private final Event0 onChange;
    private Object net$bdew$lib$data$base$DataSlotVal$$realValue;
    private Set<Enumeration.Value> updateKind;
    
    public static Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotErrorStates x$0) {
        return DataSlotErrorStates$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotErrorStates apply(final String name, final DataSlotContainer parent) {
        return DataSlotErrorStates$.MODULE$.apply(name, parent);
    }
    
    public static Function1<Tuple2<String, DataSlotContainer>, DataSlotErrorStates> tupled() {
        return (Function1<Tuple2<String, DataSlotContainer>, DataSlotErrorStates>)DataSlotErrorStates$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, DataSlotErrorStates>> curried() {
        return (Function1<String, Function1<DataSlotContainer, DataSlotErrorStates>>)DataSlotErrorStates$.MODULE$.curried();
    }
    
    public Object net$bdew$lib$data$base$DataSlotVal$$realValue() {
        return this.net$bdew$lib$data$base$DataSlotVal$$realValue;
    }
    
    public void net$bdew$lib$data$base$DataSlotVal$$realValue_$eq(final Object x$1) {
        this.net$bdew$lib$data$base$DataSlotVal$$realValue = x$1;
    }
    
    public Object value() {
        return DataSlotVal$class.value((DataSlotVal)this);
    }
    
    public boolean isSame(final Object v) {
        return DataSlotVal$class.isSame((DataSlotVal)this, v);
    }
    
    public void $colon$eq(final Object that) {
        DataSlotVal$class.$colon$eq((DataSlotVal)this, that);
    }
    
    public boolean $colon$bang$eq(final Object that) {
        return DataSlotVal$class.$colon$bang$eq((DataSlotVal)this, that);
    }
    
    public boolean $colon$eq$eq(final Object that) {
        return DataSlotVal$class.$colon$eq$eq((DataSlotVal)this, that);
    }
    
    public final void load(final NBTTagCompound t, final Enumeration.Value kind) {
        DataSlotVal$class.load((DataSlotVal)this, t, kind);
    }
    
    public void update(final Object v, final boolean notify) {
        DataSlotVal$class.update((DataSlotVal)this, v, notify);
    }
    
    public boolean update$default$2() {
        return DataSlotVal$class.update$default$2((DataSlotVal)this);
    }
    
    public Set<Enumeration.Value> updateKind() {
        return this.updateKind;
    }
    
    public void updateKind_$eq(final Set<Enumeration.Value> x$1) {
        this.updateKind = x$1;
    }
    
    public <T> T execWithChangeNotify(final Function0<T> f) {
        return (T)DataSlot$class.execWithChangeNotify((DataSlot)this, (Function0)f);
    }
    
    public <T> T execWithChangeNotifyConditional(final Function0<T> f, final Function1<T, Object> condition) {
        return (T)DataSlot$class.execWithChangeNotifyConditional((DataSlot)this, (Function0)f, (Function1)condition);
    }
    
    public DataSlot setUpdate(final Seq<Enumeration.Value> vals) {
        return DataSlot$class.setUpdate((DataSlot)this, (Seq)vals);
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public Set<IErrorState> default() {
        return (Set<IErrorState>)Predef$.MODULE$.Set().empty();
    }
    
    public DynamicVariable<Object> suspendUpdates() {
        return this.suspendUpdates;
    }
    
    public ImmutableSet<IErrorState> getErrorStates() {
        return (ImmutableSet<IErrorState>)ImmutableSet.copyOf((Object[])((TraversableOnce)this.value()).toArray(ClassTag$.MODULE$.apply((Class)IErrorState.class)));
    }
    
    public boolean setCondition(final boolean condition, final IErrorState errorState) {
        if (condition) {
            this.set(errorState);
        }
        else {
            this.clear(errorState);
        }
        return condition;
    }
    
    public boolean hasErrors() {
        return !this.isOk();
    }
    
    public void clearErrors() {
        this.clearAll();
    }
    
    public boolean contains(final IErrorState state) {
        return ((SetLike)this.value()).contains((Object)state);
    }
    
    public void writeData(final PacketBuffer data) {
        data.writeInt(((TraversableOnce)this.value()).size());
        ((IterableLike)this.value()).foreach((Function1)new DataSlotErrorStates$$anonfun$writeData.DataSlotErrorStates$$anonfun$writeData$1(this, data));
    }
    
    public void readData(final PacketBuffer data) {
        final int errNum = data.readInt();
        final IndexedSeq errors = (IndexedSeq)RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), errNum).map((Function1)new DataSlotErrorStates$$anonfun.DataSlotErrorStates$$anonfun$1(this, data), IndexedSeq$.MODULE$.canBuildFrom());
        this.update(((TraversableOnce)errors.flatten((Function1)new DataSlotErrorStates$$anonfun$readData.DataSlotErrorStates$$anonfun$readData$1(this))).toSet(), this.update$default$2());
    }
    
    public void set(final IErrorState v) {
        Predef$.MODULE$.require(v != null);
        this.update(((SetLike)this.value()).$plus((Object)v), !BoxesRunTime.unboxToBoolean(this.suspendUpdates().value()));
    }
    
    public void clear(final IErrorState v) {
        Predef$.MODULE$.require(v != null);
        this.update(((SetLike)this.value()).$minus((Object)v), !BoxesRunTime.unboxToBoolean(this.suspendUpdates().value()));
    }
    
    public void clearAll() {
        this.update(Predef$.MODULE$.Set().empty(), !BoxesRunTime.unboxToBoolean(this.suspendUpdates().value()));
    }
    
    public void toggle(final IErrorState v, final boolean on) {
        Predef$.MODULE$.require(v != null);
        if (on) {
            this.set(v);
        }
        else {
            this.clear(v);
        }
    }
    
    public void withSuspendedUpdates(final Function0<BoxedUnit> f) {
        final Set oldValue = (Set)this.value();
        this.suspendUpdates().withValue((Object)BoxesRunTime.boxToBoolean(true), (Function0)f);
        final Object value = this.value();
        final Set set = oldValue;
        if (value == null) {
            if (set == null) {
                return;
            }
        }
        else if (value.equals(set)) {
            return;
        }
        this.changed();
    }
    
    public Event0 onChange() {
        return this.onChange;
    }
    
    public void changed() {
        DataSlotVal$class.changed((DataSlotVal)this);
        this.onChange().trigger();
    }
    
    public boolean isOk() {
        return ((SetLike)this.value()).isEmpty();
    }
    
    public Set<IErrorState> loadValue(final NBTTagCompound t, final Enumeration.Value kind) {
        return (Set<IErrorState>)((TraversableOnce)RichNBTTagCompound$.MODULE$.getList$extension(PimpVanilla$.MODULE$.pimpNBT(t), this.name(), Type$.MODULE$.TString()).flatMap((Function1)new DataSlotErrorStates$$anonfun$loadValue.DataSlotErrorStates$$anonfun$loadValue$1(this), Iterable$.MODULE$.canBuildFrom())).toSet();
    }
    
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        RichNBTTagCompound$.MODULE$.setList$extension(PimpVanilla$.MODULE$.pimpNBT(t), this.name(), (Iterable)((SetLike)this.value()).map((Function1)new DataSlotErrorStates$$anonfun$save.DataSlotErrorStates$$anonfun$save$1(this), Set$.MODULE$.canBuildFrom()), Type$.MODULE$.TString());
    }
    
    public DataSlotErrorStates copy(final String name, final DataSlotContainer parent) {
        return new DataSlotErrorStates(name, parent);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public String productPrefix() {
        return "DataSlotErrorStates";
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
        return x$1 instanceof DataSlotErrorStates;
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
            if (x$1 instanceof DataSlotErrorStates) {
                final DataSlotErrorStates dataSlotErrorStates = (DataSlotErrorStates)x$1;
                final String name = this.name();
                final String name2 = dataSlotErrorStates.name();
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
                        final DataSlotContainer parent2 = dataSlotErrorStates.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0108;
                        }
                        if (dataSlotErrorStates.canEqual(this)) {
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
    
    public DataSlotErrorStates(final String name, final DataSlotContainer parent) {
        this.name = name;
        this.parent = parent;
        DataSlot$class.$init$((DataSlot)this);
        DataSlotVal$class.$init$((DataSlotVal)this);
        Product$class.$init$((Product)this);
        this.suspendUpdates = (DynamicVariable<Object>)new DynamicVariable((Object)BoxesRunTime.boxToBoolean(false));
        this.onChange = Event$.MODULE$.apply();
    }
}
