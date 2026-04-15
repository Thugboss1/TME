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

@ScalaSignature(bytes = "\u0006\u0001\u0005-d\u0001B\u0001\u0003\u0001.\u0011Q\u0002R1uCNcw\u000e\u001e$m_\u0006$(BA\u0002\u0005\u0003\u0011!\u0017\r^1\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\u0011\u0001ABF\r\u0011\u00075q\u0001#D\u0001\u0003\u0013\ty!A\u0001\nECR\f7\u000b\\8u\u001dVlWM]5d\u001d\n#\u0006CA\t\u0015\u001b\u0005\u0011\"\"A\n\u0002\u000bM\u001c\u0017\r\\1\n\u0005U\u0011\"!\u0002$m_\u0006$\bCA\t\u0018\u0013\tA\"CA\u0004Qe>$Wo\u0019;\u0011\u0005EQ\u0012BA\u000e\u0013\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!i\u0002A!f\u0001\n\u0003q\u0012\u0001\u00028b[\u0016,\u0012a\b\t\u0003A\rr!!E\u0011\n\u0005\t\u0012\u0012A\u0002)sK\u0012,g-\u0003\u0002%K\t11\u000b\u001e:j]\u001eT!A\t\n\t\u0011\u001d\u0002!\u0011#Q\u0001\n}\tQA\\1nK\u0002B\u0001\"\u000b\u0001\u0003\u0016\u0004%\tAK\u0001\u0007a\u0006\u0014XM\u001c;\u0016\u0003-\u0002\"\u0001L\u0018\u000e\u00035R!A\f\u0002\u0002\t\t\f7/Z\u0005\u0003a5\u0012\u0011\u0003R1uCNcw\u000e^\"p]R\f\u0017N\\3s\u0011!\u0011\u0004A!E!\u0002\u0013Y\u0013a\u00029be\u0016tG\u000f\t\u0005\ti\u0001\u0011)\u001a!C\u0001k\u00059A-\u001a4bk2$X#\u0001\t\t\u0011]\u0002!\u0011#Q\u0001\nA\t\u0001\u0002Z3gCVdG\u000f\t\u0005\u0006s\u0001!\tAO\u0001\u0007y%t\u0017\u000e\u001e \u0015\tmbTH\u0010\t\u0003\u001b\u0001AQ!\b\u001dA\u0002}AQ!\u000b\u001dA\u0002-Bq\u0001\u000e\u001d\u0011\u0002\u0003\u0007\u0001\u0003C\u0004A\u0001\u0005\u0005I\u0011A!\u0002\t\r|\u0007/\u001f\u000b\u0005w\t\u001bE\tC\u0004\u001e\u007fA\u0005\t\u0019A\u0010\t\u000f%z\u0004\u0013!a\u0001W!9Ag\u0010I\u0001\u0002\u0004\u0001\u0002b\u0002$\u0001#\u0003%\taR\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005A%FA\u0010JW\u0005Q\u0005CA&Q\u001b\u0005a%BA'O\u0003%)hn\u00195fG.,GM\u0003\u0002P%\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005Ec%!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"91\u000bAI\u0001\n\u0003!\u0016AD2paf$C-\u001a4bk2$HEM\u000b\u0002+*\u00121&\u0013\u0005\b/\u0002\t\n\u0011\"\u0001Y\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIM*\u0012!\u0017\u0016\u0003!%Cqa\u0017\u0001\u0002\u0002\u0013\u0005C,A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002;B\u0011alY\u0007\u0002?*\u0011\u0001-Y\u0001\u0005Y\u0006twMC\u0001c\u0003\u0011Q\u0017M^1\n\u0005\u0011z\u0006bB3\u0001\u0003\u0003%\tAZ\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002OB\u0011\u0011\u0003[\u0005\u0003SJ\u00111!\u00138u\u0011\u001dY\u0007!!A\u0005\u00021\fa\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002naB\u0011\u0011C\\\u0005\u0003_J\u00111!\u00118z\u0011\u001d\t(.!AA\u0002\u001d\f1\u0001\u001f\u00132\u0011\u001d\u0019\b!!A\u0005BQ\fq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0002kB\u0019a/_7\u000e\u0003]T!\u0001\u001f\n\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002{o\nA\u0011\n^3sCR|'\u000fC\u0004}\u0001\u0005\u0005I\u0011A?\u0002\u0011\r\fg.R9vC2$2A`A\u0002!\t\tr0C\u0002\u0002\u0002I\u0011qAQ8pY\u0016\fg\u000eC\u0004rw\u0006\u0005\t\u0019A7\t\u0013\u0005\u001d\u0001!!A\u0005B\u0005%\u0011\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003\u001dD\u0011\"!\u0004\u0001\u0003\u0003%\t%a\u0004\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012!\u0018\u0005\n\u0003'\u0001\u0011\u0011!C!\u0003+\ta!Z9vC2\u001cHc\u0001@\u0002\u0018!A\u0011/!\u0005\u0002\u0002\u0003\u0007QnB\u0005\u0002\u001c\t\t\t\u0011#\u0001\u0002\u001e\u0005iA)\u0019;b'2|GO\u00127pCR\u00042!DA\u0010\r!\t!!!A\t\u0002\u0005\u00052#BA\u0010\u0003GI\u0002\u0003CA\u0013\u0003Wy2\u0006E\u001e\u000e\u0005\u0005\u001d\"bAA\u0015%\u00059!/\u001e8uS6,\u0017\u0002BA\u0017\u0003O\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c84\u0011\u001dI\u0014q\u0004C\u0001\u0003c!\"!!\b\t\u0015\u00055\u0011qDA\u0001\n\u000b\ny\u0001\u0003\u0006\u00028\u0005}\u0011\u0011!CA\u0003s\tQ!\u00199qYf$raOA\u001e\u0003{\ty\u0004\u0003\u0004\u001e\u0003k\u0001\ra\b\u0005\u0007S\u0005U\u0002\u0019A\u0016\t\u0011Q\n)\u0004%AA\u0002AA!\"a\u0011\u0002 \u0005\u0005I\u0011QA#\u0003\u001d)h.\u00199qYf$B!a\u0012\u0002TA)\u0011#!\u0013\u0002N%\u0019\u00111\n\n\u0003\r=\u0003H/[8o!\u0019\t\u0012qJ\u0010,!%\u0019\u0011\u0011\u000b\n\u0003\rQ+\b\u000f\\34\u0011%\t)&!\u0011\u0002\u0002\u0003\u00071(A\u0002yIAB\u0011\"!\u0017\u0002 E\u0005I\u0011\u0001-\u00027\u0011bWm]:j]&$He\u001a:fCR,'\u000f\n3fM\u0006,H\u000e\u001e\u00134\u0011%\ti&a\b\u0012\u0002\u0013\u0005\u0001,A\bbaBd\u0017\u0010\n3fM\u0006,H\u000e\u001e\u00134\u0011)\t\t'a\b\u0002\u0002\u0013%\u00111M\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002fA\u0019a,a\u001a\n\u0007\u0005%tL\u0001\u0004PE*,7\r\u001e")
public class DataSlotFloat extends DataSlotNumericNBT<Object> implements Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final float default;
    
    public static float apply$default$3() {
        return DataSlotFloat$.MODULE$.apply$default$3();
    }
    
    public static float $lessinit$greater$default$3() {
        return DataSlotFloat$.MODULE$.$lessinit$greater$default$3();
    }
    
    public static Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotFloat x$0) {
        return DataSlotFloat$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotFloat apply(final String name, final DataSlotContainer parent, final float default1) {
        return DataSlotFloat$.MODULE$.apply(name, parent, default1);
    }
    
    public static Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotFloat> tupled() {
        return (Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotFloat>)DataSlotFloat$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotFloat>>> curried() {
        return (Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotFloat>>>)DataSlotFloat$.MODULE$.curried();
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public float default() {
        return this.default;
    }
    
    public DataSlotFloat copy(final String name, final DataSlotContainer parent, final float default) {
        return new DataSlotFloat(name, parent, default);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public float copy$default$3() {
        return this.default();
    }
    
    public String productPrefix() {
        return "DataSlotFloat";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToFloat(this.default());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotFloat;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), Statics.anyHash((Object)this.parent())), Statics.floatHash(this.default())), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotFloat) {
                final DataSlotFloat dataSlotFloat = (DataSlotFloat)x$1;
                final String name = this.name();
                final String name2 = dataSlotFloat.name();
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
                        final DataSlotContainer parent2 = dataSlotFloat.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0121;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0121;
                        }
                        if (this.default() == dataSlotFloat.default() && dataSlotFloat.canEqual(this)) {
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
    
    public DataSlotFloat(final String name, final DataSlotContainer parent, final float default) {
        this.name = name;
        this.parent = parent;
        this.default = default;
        super((scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$, Type$.MODULE$.TFloat());
        Product$class.$init$((Product)this);
    }
}
