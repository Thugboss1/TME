// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.nbt.Type$;
import net.bdew.lib.data.mixins.DataSlotNBTOption$class;
import scala.Enumeration;
import net.minecraft.nbt.NBTTagCompound;
import scala.Tuple2;
import scala.Option;
import net.bdew.lib.nbt.Type;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.data.mixins.DataSlotNBTOption;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005f\u0001B\u0001\u0003\u0001.\u0011a\u0002R1uCNcw\u000e^(qi&|gN\u0003\u0002\u0004\t\u0005!A-\u0019;b\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001U\u0011A\u0002F\n\u0006\u00015\u00013E\n\t\u0004\u001dE\u0011R\"A\b\u000b\u0005A\u0011\u0011AB7jq&t7/\u0003\u0002\u0002\u001fA\u00111\u0003\u0006\u0007\u0001\t\u0015)\u0002A1\u0001\u0017\u0005\u0005!\u0016CA\f\u001e!\tA2$D\u0001\u001a\u0015\u0005Q\u0012!B:dC2\f\u0017B\u0001\u000f\u001a\u0005\u001dqu\u000e\u001e5j]\u001e\u0004\"\u0001\u0007\u0010\n\u0005}I\"aA!osB\u0019a\"\t\n\n\u0005\tz!!\u0005#bi\u0006\u001cFn\u001c;O\u0005R{\u0005\u000f^5p]B\u0011\u0001\u0004J\u0005\u0003Ke\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u0019O%\u0011\u0001&\u0007\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\tU\u0001\u0011)\u001a!C\u0001W\u0005!a.Y7f+\u0005a\u0003CA\u00171\u001d\tAb&\u0003\u000203\u00051\u0001K]3eK\u001aL!!\r\u001a\u0003\rM#(/\u001b8h\u0015\ty\u0013\u0004\u0003\u00055\u0001\tE\t\u0015!\u0003-\u0003\u0015q\u0017-\\3!\u0011!1\u0004A!f\u0001\n\u00039\u0014A\u00029be\u0016tG/F\u00019!\tID(D\u0001;\u0015\tY$!\u0001\u0003cCN,\u0017BA\u001f;\u0005E!\u0015\r^1TY>$8i\u001c8uC&tWM\u001d\u0005\t\u007f\u0001\u0011\t\u0012)A\u0005q\u00059\u0001/\u0019:f]R\u0004\u0003\u0002C!\u0001\u0005\u0007\u0005\u000b1\u0002\"\u0002\u0015\u00154\u0018\u000eZ3oG\u0016$C\u0007E\u0002D\rJi\u0011\u0001\u0012\u0006\u0003\u000b\u0012\t1A\u001c2u\u0013\t9EI\u0001\u0003UsB,\u0007\"B%\u0001\t\u0003Q\u0015A\u0002\u001fj]&$h\bF\u0002L\u001fB#\"\u0001\u0014(\u0011\u00075\u0003!#D\u0001\u0003\u0011\u0015\t\u0005\nq\u0001C\u0011\u0015Q\u0003\n1\u0001-\u0011\u00151\u0004\n1\u00019\u0011\u0015\u0011\u0006\u0001\"\u0011T\u0003\u001dq'\r\u001e+za\u0016,\u0012A\u0011\u0005\b+\u0002\t\t\u0011\"\u0001W\u0003\u0011\u0019w\u000e]=\u0016\u0005][Fc\u0001-_?R\u0011\u0011\f\u0018\t\u0004\u001b\u0002Q\u0006CA\n\\\t\u0015)BK1\u0001\u0017\u0011\u0015\tE\u000bq\u0001^!\r\u0019eI\u0017\u0005\bUQ\u0003\n\u00111\u0001-\u0011\u001d1D\u000b%AA\u0002aBq!\u0019\u0001\u0012\u0002\u0013\u0005!-\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0005\rtW#\u00013+\u00051*7&\u00014\u0011\u0005\u001ddW\"\u00015\u000b\u0005%T\u0017!C;oG\",7m[3e\u0015\tY\u0017$\u0001\u0006b]:|G/\u0019;j_:L!!\u001c5\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rB\u0003\u0016A\n\u0007a\u0003C\u0004q\u0001E\u0005I\u0011A9\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%eU\u0011!\u000f^\u000b\u0002g*\u0012\u0001(\u001a\u0003\u0006+=\u0014\rA\u0006\u0005\bm\u0002\t\t\u0011\"\u0011x\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\t\u0001\u0010\u0005\u0002z}6\t!P\u0003\u0002|y\u0006!A.\u00198h\u0015\u0005i\u0018\u0001\u00026bm\u0006L!!\r>\t\u0013\u0005\u0005\u0001!!A\u0005\u0002\u0005\r\u0011\u0001\u00049s_\u0012,8\r^!sSRLXCAA\u0003!\rA\u0012qA\u0005\u0004\u0003\u0013I\"aA%oi\"I\u0011Q\u0002\u0001\u0002\u0002\u0013\u0005\u0011qB\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\ri\u0012\u0011\u0003\u0005\u000b\u0003'\tY!!AA\u0002\u0005\u0015\u0011a\u0001=%c!I\u0011q\u0003\u0001\u0002\u0002\u0013\u0005\u0013\u0011D\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\u0011\u00111\u0004\t\u0006\u0003;\t\u0019#H\u0007\u0003\u0003?Q1!!\t\u001a\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0005\u0003K\tyB\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011%\tI\u0003AA\u0001\n\u0003\tY#\u0001\u0005dC:,\u0015/^1m)\u0011\ti#a\r\u0011\u0007a\ty#C\u0002\u00022e\u0011qAQ8pY\u0016\fg\u000eC\u0005\u0002\u0014\u0005\u001d\u0012\u0011!a\u0001;!I\u0011q\u0007\u0001\u0002\u0002\u0013\u0005\u0013\u0011H\u0001\tQ\u0006\u001c\bnQ8eKR\u0011\u0011Q\u0001\u0005\n\u0003{\u0001\u0011\u0011!C!\u0003\u007f\t\u0001\u0002^8TiJLgn\u001a\u000b\u0002q\"I\u00111\t\u0001\u0002\u0002\u0013\u0005\u0013QI\u0001\u0007KF,\u0018\r\\:\u0015\t\u00055\u0012q\t\u0005\n\u0003'\t\t%!AA\u0002u9\u0011\"a\u0013\u0003\u0003\u0003E\t!!\u0014\u0002\u001d\u0011\u000bG/Y*m_R|\u0005\u000f^5p]B\u0019Q*a\u0014\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u0003#\u001aR!a\u0014\u0002T\u0019\u00022\u0001GA+\u0013\r\t9&\u0007\u0002\u0007\u0003:L(+\u001a4\t\u000f%\u000by\u0005\"\u0001\u0002\\Q\u0011\u0011Q\n\u0005\u000b\u0003{\ty%!A\u0005F\u0005}\u0002BCA1\u0003\u001f\n\t\u0011\"!\u0002d\u0005)\u0011\r\u001d9msV!\u0011QMA7)\u0019\t9'a\u001d\u0002vQ!\u0011\u0011NA8!\u0011i\u0005!a\u001b\u0011\u0007M\ti\u0007\u0002\u0004\u0016\u0003?\u0012\rA\u0006\u0005\b\u0003\u0006}\u00039AA9!\u0011\u0019e)a\u001b\t\r)\ny\u00061\u0001-\u0011\u00191\u0014q\fa\u0001q!Q\u0011\u0011PA(\u0003\u0003%\t)a\u001f\u0002\u000fUt\u0017\r\u001d9msV!\u0011QPAJ)\u0011\ty(a#\u0011\u000ba\t\t)!\"\n\u0007\u0005\r\u0015D\u0001\u0004PaRLwN\u001c\t\u00061\u0005\u001dE\u0006O\u0005\u0004\u0003\u0013K\"A\u0002+va2,'\u0007\u0003\u0006\u0002\u000e\u0006]\u0014\u0011!a\u0001\u0003\u001f\u000b1\u0001\u001f\u00131!\u0011i\u0005!!%\u0011\u0007M\t\u0019\n\u0002\u0004\u0016\u0003o\u0012\rA\u0006\u0005\u000b\u0003/\u000by%!A\u0005\n\u0005e\u0015a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a'\u0011\u0007e\fi*C\u0002\u0002 j\u0014aa\u00142kK\u000e$\b")
public class DataSlotOption<T> extends net.bdew.lib.data.mixins.DataSlotOption<T> implements DataSlotNBTOption<T>, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final Type<T> evidence$4;
    
    public static <T> Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotOption<T> x$0) {
        return DataSlotOption$.MODULE$.unapply(x$0);
    }
    
    public static <T> DataSlotOption<T> apply(final String name, final DataSlotContainer parent, final Type<T> evidence$4) {
        return DataSlotOption$.MODULE$.apply(name, parent, evidence$4);
    }
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        DataSlotNBTOption$class.save(this, t, kind);
    }
    
    @Override
    public Option<T> loadValue(final NBTTagCompound t, final Enumeration.Value kind) {
        return (Option<T>)DataSlotNBTOption$class.loadValue(this, t, kind);
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    @Override
    public Type<T> nbtType() {
        return Type$.MODULE$.apply(this.evidence$4);
    }
    
    public <T> DataSlotOption<T> copy(final String name, final DataSlotContainer parent, final Type<T> evidence$4) {
        return new DataSlotOption<T>(name, parent, evidence$4);
    }
    
    public <T> String copy$default$1() {
        return this.name();
    }
    
    public <T> DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public String productPrefix() {
        return "DataSlotOption";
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
        return x$1 instanceof DataSlotOption;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotOption) {
                final DataSlotOption dataSlotOption = (DataSlotOption)x$1;
                final String name = this.name();
                final String name2 = dataSlotOption.name();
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
                        final DataSlotContainer parent2 = dataSlotOption.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0108;
                        }
                        if (dataSlotOption.canEqual(this)) {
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
    
    public DataSlotOption(final String name, final DataSlotContainer parent, final Type<T> evidence$4) {
        this.name = name;
        this.parent = parent;
        this.evidence$4 = evidence$4;
        DataSlotNBTOption$class.$init$(this);
        Product$class.$init$((Product)this);
    }
}
