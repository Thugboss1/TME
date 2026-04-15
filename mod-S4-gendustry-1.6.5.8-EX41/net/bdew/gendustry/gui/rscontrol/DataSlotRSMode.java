// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui.rscontrol;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.collection.Seq;
import net.bdew.lib.data.base.DataSlot;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.data.base.DataSlotVal$class;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import scala.collection.immutable.Set;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import scala.Enumeration;
import net.bdew.lib.data.base.DataSlotVal;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rf\u0001B\u0001\u0003\u00016\u0011a\u0002R1uCNcw\u000e\u001e*T\u001b>$WM\u0003\u0002\u0004\t\u0005I!o]2p]R\u0014x\u000e\u001c\u0006\u0003\u000b\u0019\t1aZ;j\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0015\u0001a\u0002F\u0014+!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fMB\u0019Q\u0003\b\u0010\u000e\u0003YQ!a\u0006\r\u0002\t\t\f7/\u001a\u0006\u00033i\tA\u0001Z1uC*\u00111\u0004C\u0001\u0004Y&\u0014\u0017BA\u000f\u0017\u0005-!\u0015\r^1TY>$h+\u00197\u0011\u0005}\u0019cB\u0001\u0011\"\u001b\u0005\u0011\u0011B\u0001\u0012\u0003\u0003\u0019\u00116+T8eK&\u0011A%\n\u0002\u0006-\u0006dW/Z\u0005\u0003MA\u00111\"\u00128v[\u0016\u0014\u0018\r^5p]B\u0011q\u0002K\u0005\u0003SA\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u0010W%\u0011A\u0006\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t]\u0001\u0011)\u001a!C\u0001_\u0005!a.Y7f+\u0005\u0001\u0004CA\u00195\u001d\ty!'\u0003\u00024!\u00051\u0001K]3eK\u001aL!!\u000e\u001c\u0003\rM#(/\u001b8h\u0015\t\u0019\u0004\u0003\u0003\u00059\u0001\tE\t\u0015!\u00031\u0003\u0015q\u0017-\\3!\u0011!Q\u0004A!f\u0001\n\u0003Y\u0014A\u00029be\u0016tG/F\u0001=!\t)R(\u0003\u0002?-\t\tB)\u0019;b'2|GoQ8oi\u0006Lg.\u001a:\t\u0011\u0001\u0003!\u0011#Q\u0001\nq\nq\u0001]1sK:$\b\u0005C\u0003C\u0001\u0011\u00051)\u0001\u0004=S:LGO\u0010\u000b\u0004\t\u00163\u0005C\u0001\u0011\u0001\u0011\u0015q\u0013\t1\u00011\u0011\u0015Q\u0014\t1\u0001=\u0011\u0015A\u0005\u0001\"\u0011J\u0003\u001d!WMZ1vYR,\u0012A\b\u0005\u0006\u0017\u0002!\t\u0005T\u0001\u0005g\u00064X\rF\u0002N!j\u0003\"a\u0004(\n\u0005=\u0003\"\u0001B+oSRDQ!\u0015&A\u0002I\u000b\u0011\u0001\u001e\t\u0003'bk\u0011\u0001\u0016\u0006\u0003+Z\u000b1A\u001c2u\u0015\t9&\"A\u0005nS:,7M]1gi&\u0011\u0011\f\u0016\u0002\u000f\u001d\n#F+Y4D_6\u0004x.\u001e8e\u0011\u0015Y&\n1\u0001]\u0003\u0011Y\u0017N\u001c3\u0011\u0005u\u001bcBA\u000b_\u0013\tyf#\u0001\u0006Va\u0012\fG/Z&j]\u0012DQ!\u0019\u0001\u0005B\t\f\u0011\u0002\\8bIZ\u000bG.^3\u0015\u0007y\u0019G\rC\u0003RA\u0002\u0007!\u000bC\u0003\\A\u0002\u0007A\fC\u0004g\u0001\u0005\u0005I\u0011A4\u0002\t\r|\u0007/\u001f\u000b\u0004\t\"L\u0007b\u0002\u0018f!\u0003\u0005\r\u0001\r\u0005\bu\u0015\u0004\n\u00111\u0001=\u0011\u001dY\u0007!%A\u0005\u00021\fabY8qs\u0012\"WMZ1vYR$\u0013'F\u0001nU\t\u0001dnK\u0001p!\t\u0001X/D\u0001r\u0015\t\u00118/A\u0005v]\u000eDWmY6fI*\u0011A\u000fE\u0001\u000bC:tw\u000e^1uS>t\u0017B\u0001<r\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\bq\u0002\t\n\u0011\"\u0001z\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uII*\u0012A\u001f\u0016\u0003y9Dq\u0001 \u0001\u0002\u0002\u0013\u0005S0A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002}B\u0019q0!\u0003\u000e\u0005\u0005\u0005!\u0002BA\u0002\u0003\u000b\tA\u0001\\1oO*\u0011\u0011qA\u0001\u0005U\u00064\u0018-C\u00026\u0003\u0003A\u0011\"!\u0004\u0001\u0003\u0003%\t!a\u0004\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0005\u0005E\u0001cA\b\u0002\u0014%\u0019\u0011Q\u0003\t\u0003\u0007%sG\u000fC\u0005\u0002\u001a\u0001\t\t\u0011\"\u0001\u0002\u001c\u0005q\u0001O]8ek\u000e$X\t\\3nK:$H\u0003BA\u000f\u0003G\u00012aDA\u0010\u0013\r\t\t\u0003\u0005\u0002\u0004\u0003:L\bBCA\u0013\u0003/\t\t\u00111\u0001\u0002\u0012\u0005\u0019\u0001\u0010J\u0019\t\u0013\u0005%\u0002!!A\u0005B\u0005-\u0012a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\u00055\u0002CBA\u0018\u0003k\ti\"\u0004\u0002\u00022)\u0019\u00111\u0007\t\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u00028\u0005E\"\u0001C%uKJ\fGo\u001c:\t\u0013\u0005m\u0002!!A\u0005\u0002\u0005u\u0012\u0001C2b]\u0016\u000bX/\u00197\u0015\t\u0005}\u0012Q\t\t\u0004\u001f\u0005\u0005\u0013bAA\"!\t9!i\\8mK\u0006t\u0007BCA\u0013\u0003s\t\t\u00111\u0001\u0002\u001e!I\u0011\u0011\n\u0001\u0002\u0002\u0013\u0005\u00131J\u0001\tQ\u0006\u001c\bnQ8eKR\u0011\u0011\u0011\u0003\u0005\n\u0003\u001f\u0002\u0011\u0011!C!\u0003#\n\u0001\u0002^8TiJLgn\u001a\u000b\u0002}\"I\u0011Q\u000b\u0001\u0002\u0002\u0013\u0005\u0013qK\u0001\u0007KF,\u0018\r\\:\u0015\t\u0005}\u0012\u0011\f\u0005\u000b\u0003K\t\u0019&!AA\u0002\u0005uq!CA/\u0005\u0005\u0005\t\u0012AA0\u00039!\u0015\r^1TY>$(kU'pI\u0016\u00042\u0001IA1\r!\t!!!A\t\u0002\u0005\r4#BA1\u0003KR\u0003cBA4\u0003[\u0002D\bR\u0007\u0003\u0003SR1!a\u001b\u0011\u0003\u001d\u0011XO\u001c;j[\u0016LA!a\u001c\u0002j\t\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\u001c\u001a\t\u000f\t\u000b\t\u0007\"\u0001\u0002tQ\u0011\u0011q\f\u0005\u000b\u0003\u001f\n\t'!A\u0005F\u0005E\u0003BCA=\u0003C\n\t\u0011\"!\u0002|\u0005)\u0011\r\u001d9msR)A)! \u0002\u0000!1a&a\u001eA\u0002ABaAOA<\u0001\u0004a\u0004BCAB\u0003C\n\t\u0011\"!\u0002\u0006\u00069QO\\1qa2LH\u0003BAD\u0003'\u0003RaDAE\u0003\u001bK1!a#\u0011\u0005\u0019y\u0005\u000f^5p]B)q\"a$1y%\u0019\u0011\u0011\u0013\t\u0003\rQ+\b\u000f\\33\u0011%\t)*!!\u0002\u0002\u0003\u0007A)A\u0002yIAB!\"!'\u0002b\u0005\u0005I\u0011BAN\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005u\u0005cA@\u0002 &!\u0011\u0011UA\u0001\u0005\u0019y%M[3di\u0002")
public class DataSlotRSMode implements DataSlotVal<Enumeration.Value>, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private Object net$bdew$lib$data$base$DataSlotVal$$realValue;
    private Set<Enumeration.Value> updateKind;
    
    public static Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotRSMode x$0) {
        return DataSlotRSMode$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotRSMode apply(final String name, final DataSlotContainer parent) {
        return DataSlotRSMode$.MODULE$.apply(name, parent);
    }
    
    public static Function1<Tuple2<String, DataSlotContainer>, DataSlotRSMode> tupled() {
        return (Function1<Tuple2<String, DataSlotContainer>, DataSlotRSMode>)DataSlotRSMode$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, DataSlotRSMode>> curried() {
        return (Function1<String, Function1<DataSlotContainer, DataSlotRSMode>>)DataSlotRSMode$.MODULE$.curried();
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
    
    public void changed() {
        DataSlotVal$class.changed((DataSlotVal)this);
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
    
    public Enumeration.Value default() {
        return RSMode$.MODULE$.ALWAYS();
    }
    
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        t.func_74774_a(this.name(), (byte)((Enumeration.Value)this.value()).id());
    }
    
    public Enumeration.Value loadValue(final NBTTagCompound t, final Enumeration.Value kind) {
        return RSMode$.MODULE$.apply((int)t.func_74771_c(this.name()));
    }
    
    public DataSlotRSMode copy(final String name, final DataSlotContainer parent) {
        return new DataSlotRSMode(name, parent);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public String productPrefix() {
        return "DataSlotRSMode";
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
        return x$1 instanceof DataSlotRSMode;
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
            if (x$1 instanceof DataSlotRSMode) {
                final DataSlotRSMode dataSlotRSMode = (DataSlotRSMode)x$1;
                final String name = this.name();
                final String name2 = dataSlotRSMode.name();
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
                        final DataSlotContainer parent2 = dataSlotRSMode.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0108;
                        }
                        if (dataSlotRSMode.canEqual(this)) {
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
    
    public DataSlotRSMode(final String name, final DataSlotContainer parent) {
        this.name = name;
        this.parent = parent;
        DataSlot$class.$init$((DataSlot)this);
        DataSlotVal$class.$init$((DataSlotVal)this);
        Product$class.$init$((Product)this);
    }
}
