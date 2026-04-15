// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Product$class;
import net.bdew.lib.nbt.Type;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.nbt.converters.TEnumFacing$;
import scala.collection.Seq;
import net.bdew.lib.data.base.DataSlot;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$class;
import net.bdew.lib.data.mixins.DataSlotNBT$class;
import net.minecraft.nbt.NBTTagCompound;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.Enumeration;
import scala.collection.immutable.Set;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.minecraft.util.EnumFacing;
import net.bdew.lib.data.mixins.DataSlotNBT;

@ScalaSignature(bytes = "\u0006\u0001\u0005]e\u0001B\u0001\u0003\u0001.\u0011\u0011\u0003R1uCNcw\u000e\u001e#je\u0016\u001cG/[8o\u0015\t\u0019A!\u0001\u0003eCR\f'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001aE\u0003\u0001\u0019I\u00013\u0005\u0005\u0002\u000e!5\taBC\u0001\u0010\u0003\u0015\u00198-\u00197b\u0013\t\tbB\u0001\u0004B]f\u0014VM\u001a\t\u0004'YAR\"\u0001\u000b\u000b\u0005U\u0011\u0011AB7jq&t7/\u0003\u0002\u0018)\tYA)\u0019;b'2|GO\u0014\"U!\tIb$D\u0001\u001b\u0015\tYB$\u0001\u0003vi&d'BA\u000f\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0002 5\tQQI\\;n\r\u0006\u001c\u0017N\\4\u0011\u00055\t\u0013B\u0001\u0012\u000f\u0005\u001d\u0001&o\u001c3vGR\u0004\"!\u0004\u0013\n\u0005\u0015r!\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002C\u0014\u0001\u0005+\u0007I\u0011\u0001\u0015\u0002\t9\fW.Z\u000b\u0002SA\u0011!&\f\b\u0003\u001b-J!\u0001\f\b\u0002\rA\u0013X\rZ3g\u0013\tqsF\u0001\u0004TiJLgn\u001a\u0006\u0003Y9A\u0001\"\r\u0001\u0003\u0012\u0003\u0006I!K\u0001\u0006]\u0006lW\r\t\u0005\tg\u0001\u0011)\u001a!C\u0001i\u00051\u0001/\u0019:f]R,\u0012!\u000e\t\u0003mej\u0011a\u000e\u0006\u0003q\t\tAAY1tK&\u0011!h\u000e\u0002\u0012\t\u0006$\u0018m\u00157pi\u000e{g\u000e^1j]\u0016\u0014\b\u0002\u0003\u001f\u0001\u0005#\u0005\u000b\u0011B\u001b\u0002\u000fA\f'/\u001a8uA!Aa\b\u0001BK\u0002\u0013\u0005q(A\u0004eK\u001a\fW\u000f\u001c;\u0016\u0003aA\u0001\"\u0011\u0001\u0003\u0012\u0003\u0006I\u0001G\u0001\tI\u00164\u0017-\u001e7uA!)1\t\u0001C\u0001\t\u00061A(\u001b8jiz\"B!R$I\u0013B\u0011a\tA\u0007\u0002\u0005!)qE\u0011a\u0001S!)1G\u0011a\u0001k!9aH\u0011I\u0001\u0002\u0004A\u0002\"B&\u0001\t\u0003b\u0015a\u00028ciRK\b/Z\u000b\u0002\u001b:\u0011ajU\u0007\u0002\u001f*\u0011\u0001+U\u0001\u000bG>tg/\u001a:uKJ\u001c(B\u0001*\u0005\u0003\rq'\r^\u0005\u0003)>\u000b1\u0002V#ok64\u0015mY5oO\"9a\u000bAA\u0001\n\u00039\u0016\u0001B2paf$B!\u0012-Z5\"9q%\u0016I\u0001\u0002\u0004I\u0003bB\u001aV!\u0003\u0005\r!\u000e\u0005\b}U\u0003\n\u00111\u0001\u0019\u0011\u001da\u0006!%A\u0005\u0002u\u000babY8qs\u0012\"WMZ1vYR$\u0013'F\u0001_U\tIslK\u0001a!\t\tg-D\u0001c\u0015\t\u0019G-A\u0005v]\u000eDWmY6fI*\u0011QMD\u0001\u000bC:tw\u000e^1uS>t\u0017BA4c\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\bS\u0002\t\n\u0011\"\u0001k\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uII*\u0012a\u001b\u0016\u0003k}Cq!\u001c\u0001\u0012\u0002\u0013\u0005a.\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u001a\u0016\u0003=T#\u0001G0\t\u000fE\u0004\u0011\u0011!C!e\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012a\u001d\t\u0003ifl\u0011!\u001e\u0006\u0003m^\fA\u0001\\1oO*\t\u00010\u0001\u0003kCZ\f\u0017B\u0001\u0018v\u0011\u001dY\b!!A\u0005\u0002q\fA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012! \t\u0003\u001byL!a \b\u0003\u0007%sG\u000fC\u0005\u0002\u0004\u0001\t\t\u0011\"\u0001\u0002\u0006\u0005q\u0001O]8ek\u000e$X\t\\3nK:$H\u0003BA\u0004\u0003\u001b\u00012!DA\u0005\u0013\r\tYA\u0004\u0002\u0004\u0003:L\b\"CA\b\u0003\u0003\t\t\u00111\u0001~\u0003\rAH%\r\u0005\n\u0003'\u0001\u0011\u0011!C!\u0003+\tq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0003\u0003/\u0001b!!\u0007\u0002 \u0005\u001dQBAA\u000e\u0015\r\tiBD\u0001\u000bG>dG.Z2uS>t\u0017\u0002BA\u0011\u00037\u0011\u0001\"\u0013;fe\u0006$xN\u001d\u0005\n\u0003K\u0001\u0011\u0011!C\u0001\u0003O\t\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0005\u0003S\ty\u0003E\u0002\u000e\u0003WI1!!\f\u000f\u0005\u001d\u0011un\u001c7fC:D!\"a\u0004\u0002$\u0005\u0005\t\u0019AA\u0004\u0011%\t\u0019\u0004AA\u0001\n\u0003\n)$\u0001\u0005iCND7i\u001c3f)\u0005i\b\"CA\u001d\u0001\u0005\u0005I\u0011IA\u001e\u0003!!xn\u0015;sS:<G#A:\t\u0013\u0005}\u0002!!A\u0005B\u0005\u0005\u0013AB3rk\u0006d7\u000f\u0006\u0003\u0002*\u0005\r\u0003BCA\b\u0003{\t\t\u00111\u0001\u0002\b\u001dI\u0011q\t\u0002\u0002\u0002#\u0005\u0011\u0011J\u0001\u0012\t\u0006$\u0018m\u00157pi\u0012K'/Z2uS>t\u0007c\u0001$\u0002L\u0019A\u0011AAA\u0001\u0012\u0003\tieE\u0003\u0002L\u0005=3\u0005\u0005\u0005\u0002R\u0005]\u0013&\u000e\rF\u001b\t\t\u0019FC\u0002\u0002V9\tqA];oi&lW-\u0003\u0003\u0002Z\u0005M#!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8og!91)a\u0013\u0005\u0002\u0005uCCAA%\u0011)\tI$a\u0013\u0002\u0002\u0013\u0015\u00131\b\u0005\u000b\u0003G\nY%!A\u0005\u0002\u0006\u0015\u0014!B1qa2LHcB#\u0002h\u0005%\u00141\u000e\u0005\u0007O\u0005\u0005\u0004\u0019A\u0015\t\rM\n\t\u00071\u00016\u0011!q\u0014\u0011\rI\u0001\u0002\u0004A\u0002BCA8\u0003\u0017\n\t\u0011\"!\u0002r\u00059QO\\1qa2LH\u0003BA:\u0003\u007f\u0002R!DA;\u0003sJ1!a\u001e\u000f\u0005\u0019y\u0005\u000f^5p]B1Q\"a\u001f*kaI1!! \u000f\u0005\u0019!V\u000f\u001d7fg!I\u0011\u0011QA7\u0003\u0003\u0005\r!R\u0001\u0004q\u0012\u0002\u0004\"CAC\u0003\u0017\n\n\u0011\"\u0001o\u0003m!C.Z:tS:LG\u000fJ4sK\u0006$XM\u001d\u0013eK\u001a\fW\u000f\u001c;%g!I\u0011\u0011RA&#\u0003%\tA\\\u0001\u0010CB\u0004H.\u001f\u0013eK\u001a\fW\u000f\u001c;%g!Q\u0011QRA&\u0003\u0003%I!a$\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003#\u00032\u0001^AJ\u0013\r\t)*\u001e\u0002\u0007\u001f\nTWm\u0019;")
public class DataSlotDirection implements DataSlotNBT<EnumFacing>, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final EnumFacing default;
    private Object net$bdew$lib$data$base$DataSlotVal$$realValue;
    private Set<Enumeration.Value> updateKind;
    
    public static EnumFacing apply$default$3() {
        return DataSlotDirection$.MODULE$.apply$default$3();
    }
    
    public static EnumFacing $lessinit$greater$default$3() {
        return DataSlotDirection$.MODULE$.$lessinit$greater$default$3();
    }
    
    public static Option<Tuple3<String, DataSlotContainer, EnumFacing>> unapply(final DataSlotDirection x$0) {
        return DataSlotDirection$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotDirection apply(final String name, final DataSlotContainer parent, final EnumFacing default1) {
        return DataSlotDirection$.MODULE$.apply(name, parent, default1);
    }
    
    public static Function1<Tuple3<String, DataSlotContainer, EnumFacing>, DataSlotDirection> tupled() {
        return (Function1<Tuple3<String, DataSlotContainer, EnumFacing>, DataSlotDirection>)DataSlotDirection$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, Function1<EnumFacing, DataSlotDirection>>> curried() {
        return (Function1<String, Function1<DataSlotContainer, Function1<EnumFacing, DataSlotDirection>>>)DataSlotDirection$.MODULE$.curried();
    }
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        DataSlotNBT$class.save(this, t, kind);
    }
    
    @Override
    public Object loadValue(final NBTTagCompound t, final Enumeration.Value kind) {
        return DataSlotNBT$class.loadValue(this, t, kind);
    }
    
    public Object net$bdew$lib$data$base$DataSlotVal$$realValue() {
        return this.net$bdew$lib$data$base$DataSlotVal$$realValue;
    }
    
    public void net$bdew$lib$data$base$DataSlotVal$$realValue_$eq(final Object x$1) {
        this.net$bdew$lib$data$base$DataSlotVal$$realValue = x$1;
    }
    
    public Object value() {
        return DataSlotVal$class.value(this);
    }
    
    public boolean isSame(final Object v) {
        return DataSlotVal$class.isSame(this, v);
    }
    
    public void $colon$eq(final Object that) {
        DataSlotVal$class.$colon$eq(this, that);
    }
    
    public boolean $colon$bang$eq(final Object that) {
        return DataSlotVal$class.$colon$bang$eq(this, that);
    }
    
    public boolean $colon$eq$eq(final Object that) {
        return DataSlotVal$class.$colon$eq$eq(this, that);
    }
    
    public final void load(final NBTTagCompound t, final Enumeration.Value kind) {
        DataSlotVal$class.load(this, t, kind);
    }
    
    public void update(final Object v, final boolean notify) {
        DataSlotVal$class.update(this, v, notify);
    }
    
    public void changed() {
        DataSlotVal$class.changed(this);
    }
    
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
    
    public EnumFacing default() {
        return this.default;
    }
    
    @Override
    public TEnumFacing$ nbtType() {
        return TEnumFacing$.MODULE$;
    }
    
    public DataSlotDirection copy(final String name, final DataSlotContainer parent, final EnumFacing default) {
        return new DataSlotDirection(name, parent, default);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public EnumFacing copy$default$3() {
        return this.default();
    }
    
    public String productPrefix() {
        return "DataSlotDirection";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> this.default();
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotDirection;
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
            if (x$1 instanceof DataSlotDirection) {
                final DataSlotDirection dataSlotDirection = (DataSlotDirection)x$1;
                final String name = this.name();
                final String name2 = dataSlotDirection.name();
                boolean b = false;
                Label_0141: {
                    Label_0140: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0140;
                        }
                        final DataSlotContainer parent = this.parent();
                        final DataSlotContainer parent2 = dataSlotDirection.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0140;
                        }
                        final EnumFacing default1 = this.default();
                        final EnumFacing default2 = dataSlotDirection.default();
                        if (default1 == null) {
                            if (default2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!default1.equals(default2)) {
                            break Label_0140;
                        }
                        if (dataSlotDirection.canEqual(this)) {
                            b = true;
                            break Label_0141;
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
    
    public DataSlotDirection(final String name, final DataSlotContainer parent, final EnumFacing default) {
        this.name = name;
        this.parent = parent;
        this.default = default;
        DataSlot$class.$init$(this);
        DataSlotVal$class.$init$(this);
        DataSlotNBT$class.$init$(this);
        Product$class.$init$((Product)this);
    }
}
