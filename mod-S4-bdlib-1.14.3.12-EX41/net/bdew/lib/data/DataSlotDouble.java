// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Product$class;
import net.bdew.lib.nbt.Type$;
import scala.math.Numeric;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005-d\u0001B\u0001\u0003\u0001.\u0011a\u0002R1uCNcw\u000e\u001e#pk\ndWM\u0003\u0002\u0004\t\u0005!A-\u0019;b\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M!\u0001\u0001\u0004\f\u001a!\ria\u0002E\u0007\u0002\u0005%\u0011qB\u0001\u0002\u0013\t\u0006$\u0018m\u00157pi:+X.\u001a:jG:\u0013E\u000b\u0005\u0002\u0012)5\t!CC\u0001\u0014\u0003\u0015\u00198-\u00197b\u0013\t)\"C\u0001\u0004E_V\u0014G.\u001a\t\u0003#]I!\u0001\u0007\n\u0003\u000fA\u0013x\u000eZ;diB\u0011\u0011CG\u0005\u00037I\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001\"\b\u0001\u0003\u0016\u0004%\tAH\u0001\u0005]\u0006lW-F\u0001 !\t\u00013E\u0004\u0002\u0012C%\u0011!EE\u0001\u0007!J,G-\u001a4\n\u0005\u0011*#AB*ue&twM\u0003\u0002#%!Aq\u0005\u0001B\tB\u0003%q$A\u0003oC6,\u0007\u0005\u0003\u0005*\u0001\tU\r\u0011\"\u0001+\u0003\u0019\u0001\u0018M]3oiV\t1\u0006\u0005\u0002-_5\tQF\u0003\u0002/\u0005\u0005!!-Y:f\u0013\t\u0001TFA\tECR\f7\u000b\\8u\u0007>tG/Y5oKJD\u0001B\r\u0001\u0003\u0012\u0003\u0006IaK\u0001\ba\u0006\u0014XM\u001c;!\u0011!!\u0004A!f\u0001\n\u0003)\u0014a\u00023fM\u0006,H\u000e^\u000b\u0002!!Aq\u0007\u0001B\tB\u0003%\u0001#\u0001\u0005eK\u001a\fW\u000f\u001c;!\u0011\u0015I\u0004\u0001\"\u0001;\u0003\u0019a\u0014N\\5u}Q!1\bP\u001f?!\ti\u0001\u0001C\u0003\u001eq\u0001\u0007q\u0004C\u0003*q\u0001\u00071\u0006C\u00045qA\u0005\t\u0019\u0001\t\t\u000f\u0001\u0003\u0011\u0011!C\u0001\u0003\u0006!1m\u001c9z)\u0011Y$i\u0011#\t\u000fuy\u0004\u0013!a\u0001?!9\u0011f\u0010I\u0001\u0002\u0004Y\u0003b\u0002\u001b@!\u0003\u0005\r\u0001\u0005\u0005\b\r\u0002\t\n\u0011\"\u0001H\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012\u0001\u0013\u0016\u0003?%[\u0013A\u0013\t\u0003\u0017Bk\u0011\u0001\u0014\u0006\u0003\u001b:\u000b\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005=\u0013\u0012AC1o]>$\u0018\r^5p]&\u0011\u0011\u000b\u0014\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007bB*\u0001#\u0003%\t\u0001V\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00133+\u0005)&FA\u0016J\u0011\u001d9\u0006!%A\u0005\u0002a\u000babY8qs\u0012\"WMZ1vYR$3'F\u0001ZU\t\u0001\u0012\nC\u0004\\\u0001\u0005\u0005I\u0011\t/\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005i\u0006C\u00010d\u001b\u0005y&B\u00011b\u0003\u0011a\u0017M\\4\u000b\u0003\t\fAA[1wC&\u0011Ae\u0018\u0005\bK\u0002\t\t\u0011\"\u0001g\u00031\u0001(o\u001c3vGR\f%/\u001b;z+\u00059\u0007CA\ti\u0013\tI'CA\u0002J]RDqa\u001b\u0001\u0002\u0002\u0013\u0005A.\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u00055\u0004\bCA\to\u0013\ty'CA\u0002B]fDq!\u001d6\u0002\u0002\u0003\u0007q-A\u0002yIEBqa\u001d\u0001\u0002\u0002\u0013\u0005C/A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u0005)\bc\u0001<z[6\tqO\u0003\u0002y%\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005i<(\u0001C%uKJ\fGo\u001c:\t\u000fq\u0004\u0011\u0011!C\u0001{\u0006A1-\u00198FcV\fG\u000eF\u0002\u007f\u0003\u0007\u0001\"!E@\n\u0007\u0005\u0005!CA\u0004C_>dW-\u00198\t\u000fE\\\u0018\u0011!a\u0001[\"I\u0011q\u0001\u0001\u0002\u0002\u0013\u0005\u0013\u0011B\u0001\tQ\u0006\u001c\bnQ8eKR\tq\rC\u0005\u0002\u000e\u0001\t\t\u0011\"\u0011\u0002\u0010\u0005AAo\\*ue&tw\rF\u0001^\u0011%\t\u0019\u0002AA\u0001\n\u0003\n)\"\u0001\u0004fcV\fGn\u001d\u000b\u0004}\u0006]\u0001\u0002C9\u0002\u0012\u0005\u0005\t\u0019A7\b\u0013\u0005m!!!A\t\u0002\u0005u\u0011A\u0004#bi\u0006\u001cFn\u001c;E_V\u0014G.\u001a\t\u0004\u001b\u0005}a\u0001C\u0001\u0003\u0003\u0003E\t!!\t\u0014\u000b\u0005}\u00111E\r\u0011\u0011\u0005\u0015\u00121F\u0010,!mj!!a\n\u000b\u0007\u0005%\"#A\u0004sk:$\u0018.\\3\n\t\u00055\u0012q\u0005\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\u001c\u0004bB\u001d\u0002 \u0011\u0005\u0011\u0011\u0007\u000b\u0003\u0003;A!\"!\u0004\u0002 \u0005\u0005IQIA\b\u0011)\t9$a\b\u0002\u0002\u0013\u0005\u0015\u0011H\u0001\u0006CB\u0004H.\u001f\u000b\bw\u0005m\u0012QHA \u0011\u0019i\u0012Q\u0007a\u0001?!1\u0011&!\u000eA\u0002-B\u0001\u0002NA\u001b!\u0003\u0005\r\u0001\u0005\u0005\u000b\u0003\u0007\ny\"!A\u0005\u0002\u0006\u0015\u0013aB;oCB\u0004H.\u001f\u000b\u0005\u0003\u000f\n\u0019\u0006E\u0003\u0012\u0003\u0013\ni%C\u0002\u0002LI\u0011aa\u00149uS>t\u0007CB\t\u0002P}Y\u0003#C\u0002\u0002RI\u0011a\u0001V;qY\u0016\u001c\u0004\"CA+\u0003\u0003\n\t\u00111\u0001<\u0003\rAH\u0005\r\u0005\n\u00033\ny\"%A\u0005\u0002a\u000b1\u0004\n7fgNLg.\u001b;%OJ,\u0017\r^3sI\u0011,g-Y;mi\u0012\u001a\u0004\"CA/\u0003?\t\n\u0011\"\u0001Y\u0003=\t\u0007\u000f\u001d7zI\u0011,g-Y;mi\u0012\u001a\u0004BCA1\u0003?\t\t\u0011\"\u0003\u0002d\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t)\u0007E\u0002_\u0003OJ1!!\u001b`\u0005\u0019y%M[3di\u0002")
public class DataSlotDouble extends DataSlotNumericNBT<Object> implements Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final double default;
    
    public static double apply$default$3() {
        return DataSlotDouble$.MODULE$.apply$default$3();
    }
    
    public static double $lessinit$greater$default$3() {
        return DataSlotDouble$.MODULE$.$lessinit$greater$default$3();
    }
    
    public static Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotDouble x$0) {
        return DataSlotDouble$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotDouble apply(final String name, final DataSlotContainer parent, final double default1) {
        return DataSlotDouble$.MODULE$.apply(name, parent, default1);
    }
    
    public static Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotDouble> tupled() {
        return (Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotDouble>)DataSlotDouble$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotDouble>>> curried() {
        return (Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotDouble>>>)DataSlotDouble$.MODULE$.curried();
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public double default() {
        return this.default;
    }
    
    public DataSlotDouble copy(final String name, final DataSlotContainer parent, final double default) {
        return new DataSlotDouble(name, parent, default);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public double copy$default$3() {
        return this.default();
    }
    
    public String productPrefix() {
        return "DataSlotDouble";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToDouble(this.default());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotDouble;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), Statics.anyHash((Object)this.parent())), Statics.doubleHash(this.default())), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotDouble) {
                final DataSlotDouble dataSlotDouble = (DataSlotDouble)x$1;
                final String name = this.name();
                final String name2 = dataSlotDouble.name();
                boolean b = false;
                Label_0122: {
                    Label_0121: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0121;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0121;
                        }
                        final DataSlotContainer parent = this.parent();
                        final DataSlotContainer parent2 = dataSlotDouble.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0121;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0121;
                        }
                        if (this.default() == dataSlotDouble.default() && dataSlotDouble.canEqual(this)) {
                            b = true;
                            break Label_0122;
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
    
    public DataSlotDouble(final String name, final DataSlotContainer parent, final double default) {
        this.name = name;
        this.parent = parent;
        this.default = default;
        super((scala.math.Numeric<Object>)Numeric.Numeric$DoubleIsFractional$.MODULE$, Type$.MODULE$.TDouble());
        Product$class.$init$((Product)this);
    }
}
