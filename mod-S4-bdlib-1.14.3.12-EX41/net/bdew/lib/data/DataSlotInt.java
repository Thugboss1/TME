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

@ScalaSignature(bytes = "\u0006\u0001\u0005\rd\u0001B\u0001\u0003\u0001.\u00111\u0002R1uCNcw\u000e^%oi*\u00111\u0001B\u0001\u0005I\u0006$\u0018M\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0005\u000111\u0012\u0004E\u0002\u000e\u001dAi\u0011AA\u0005\u0003\u001f\t\u0011!\u0003R1uCNcw\u000e\u001e(v[\u0016\u0014\u0018n\u0019(C)B\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t\u0019\u0011J\u001c;\u0011\u0005E9\u0012B\u0001\r\u0013\u0005\u001d\u0001&o\u001c3vGR\u0004\"!\u0005\u000e\n\u0005m\u0011\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002C\u000f\u0001\u0005+\u0007I\u0011\u0001\u0010\u0002\t9\fW.Z\u000b\u0002?A\u0011\u0001e\t\b\u0003#\u0005J!A\t\n\u0002\rA\u0013X\rZ3g\u0013\t!SE\u0001\u0004TiJLgn\u001a\u0006\u0003EIA\u0001b\n\u0001\u0003\u0012\u0003\u0006IaH\u0001\u0006]\u0006lW\r\t\u0005\tS\u0001\u0011)\u001a!C\u0001U\u00051\u0001/\u0019:f]R,\u0012a\u000b\t\u0003Y=j\u0011!\f\u0006\u0003]\t\tAAY1tK&\u0011\u0001'\f\u0002\u0012\t\u0006$\u0018m\u00157pi\u000e{g\u000e^1j]\u0016\u0014\b\u0002\u0003\u001a\u0001\u0005#\u0005\u000b\u0011B\u0016\u0002\u000fA\f'/\u001a8uA!AA\u0007\u0001BK\u0002\u0013\u0005Q'A\u0004eK\u001a\fW\u000f\u001c;\u0016\u0003AA\u0001b\u000e\u0001\u0003\u0012\u0003\u0006I\u0001E\u0001\tI\u00164\u0017-\u001e7uA!)\u0011\b\u0001C\u0001u\u00051A(\u001b8jiz\"Ba\u000f\u001f>}A\u0011Q\u0002\u0001\u0005\u0006;a\u0002\ra\b\u0005\u0006Sa\u0002\ra\u000b\u0005\bia\u0002\n\u00111\u0001\u0011\u0011\u001d\u0001\u0005!!A\u0005\u0002\u0005\u000bAaY8qsR!1HQ\"E\u0011\u001dir\b%AA\u0002}Aq!K \u0011\u0002\u0003\u00071\u0006C\u00045\u007fA\u0005\t\u0019\u0001\t\t\u000f\u0019\u0003\u0011\u0013!C\u0001\u000f\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#\u0001%+\u0005}I5&\u0001&\u0011\u0005-\u0003V\"\u0001'\u000b\u00055s\u0015!C;oG\",7m[3e\u0015\ty%#\u0001\u0006b]:|G/\u0019;j_:L!!\u0015'\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004T\u0001E\u0005I\u0011\u0001+\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%eU\tQK\u000b\u0002,\u0013\"9q\u000bAI\u0001\n\u0003A\u0016AD2paf$C-\u001a4bk2$HeM\u000b\u00023*\u0012\u0001#\u0013\u0005\b7\u0002\t\t\u0011\"\u0011]\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\tQ\f\u0005\u0002_G6\tqL\u0003\u0002aC\u0006!A.\u00198h\u0015\u0005\u0011\u0017\u0001\u00026bm\u0006L!\u0001J0\t\u000f\u0015\u0004\u0011\u0011!C\u0001k\u0005a\u0001O]8ek\u000e$\u0018I]5us\"9q\rAA\u0001\n\u0003A\u0017A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003S2\u0004\"!\u00056\n\u0005-\u0014\"aA!os\"9QNZA\u0001\u0002\u0004\u0001\u0012a\u0001=%c!9q\u000eAA\u0001\n\u0003\u0002\u0018a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003E\u00042A];j\u001b\u0005\u0019(B\u0001;\u0013\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003mN\u0014\u0001\"\u0013;fe\u0006$xN\u001d\u0005\bq\u0002\t\t\u0011\"\u0001z\u0003!\u0019\u0017M\\#rk\u0006dGC\u0001>~!\t\t20\u0003\u0002}%\t9!i\\8mK\u0006t\u0007bB7x\u0003\u0003\u0005\r!\u001b\u0005\t\u007f\u0002\t\t\u0011\"\u0011\u0002\u0002\u0005A\u0001.Y:i\u0007>$W\rF\u0001\u0011\u0011%\t)\u0001AA\u0001\n\u0003\n9!\u0001\u0005u_N#(/\u001b8h)\u0005i\u0006\"CA\u0006\u0001\u0005\u0005I\u0011IA\u0007\u0003\u0019)\u0017/^1mgR\u0019!0a\u0004\t\u00115\fI!!AA\u0002%<\u0011\"a\u0005\u0003\u0003\u0003E\t!!\u0006\u0002\u0017\u0011\u000bG/Y*m_RLe\u000e\u001e\t\u0004\u001b\u0005]a\u0001C\u0001\u0003\u0003\u0003E\t!!\u0007\u0014\u000b\u0005]\u00111D\r\u0011\u0011\u0005u\u00111E\u0010,!mj!!a\b\u000b\u0007\u0005\u0005\"#A\u0004sk:$\u0018.\\3\n\t\u0005\u0015\u0012q\u0004\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\u001c\u0004bB\u001d\u0002\u0018\u0011\u0005\u0011\u0011\u0006\u000b\u0003\u0003+A!\"!\u0002\u0002\u0018\u0005\u0005IQIA\u0004\u0011)\ty#a\u0006\u0002\u0002\u0013\u0005\u0015\u0011G\u0001\u0006CB\u0004H.\u001f\u000b\bw\u0005M\u0012QGA\u001c\u0011\u0019i\u0012Q\u0006a\u0001?!1\u0011&!\fA\u0002-B\u0001\u0002NA\u0017!\u0003\u0005\r\u0001\u0005\u0005\u000b\u0003w\t9\"!A\u0005\u0002\u0006u\u0012aB;oCB\u0004H.\u001f\u000b\u0005\u0003\u007f\tY\u0005E\u0003\u0012\u0003\u0003\n)%C\u0002\u0002DI\u0011aa\u00149uS>t\u0007CB\t\u0002H}Y\u0003#C\u0002\u0002JI\u0011a\u0001V;qY\u0016\u001c\u0004\"CA'\u0003s\t\t\u00111\u0001<\u0003\rAH\u0005\r\u0005\n\u0003#\n9\"%A\u0005\u0002a\u000b1\u0004\n7fgNLg.\u001b;%OJ,\u0017\r^3sI\u0011,g-Y;mi\u0012\u001a\u0004\"CA+\u0003/\t\n\u0011\"\u0001Y\u0003=\t\u0007\u000f\u001d7zI\u0011,g-Y;mi\u0012\u001a\u0004BCA-\u0003/\t\t\u0011\"\u0003\u0002\\\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\ti\u0006E\u0002_\u0003?J1!!\u0019`\u0005\u0019y%M[3di\u0002")
public class DataSlotInt extends DataSlotNumericNBT<Object> implements Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final int default;
    
    public static int apply$default$3() {
        return DataSlotInt$.MODULE$.apply$default$3();
    }
    
    public static int $lessinit$greater$default$3() {
        return DataSlotInt$.MODULE$.$lessinit$greater$default$3();
    }
    
    public static Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotInt x$0) {
        return DataSlotInt$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotInt apply(final String name, final DataSlotContainer parent, final int default1) {
        return DataSlotInt$.MODULE$.apply(name, parent, default1);
    }
    
    public static Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotInt> tupled() {
        return (Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotInt>)DataSlotInt$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotInt>>> curried() {
        return (Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotInt>>>)DataSlotInt$.MODULE$.curried();
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public int default() {
        return this.default;
    }
    
    public DataSlotInt copy(final String name, final DataSlotContainer parent, final int default) {
        return new DataSlotInt(name, parent, default);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public int copy$default$3() {
        return this.default();
    }
    
    public String productPrefix() {
        return "DataSlotInt";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToInteger(this.default());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotInt;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), Statics.anyHash((Object)this.parent())), this.default()), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotInt) {
                final DataSlotInt dataSlotInt = (DataSlotInt)x$1;
                final String name = this.name();
                final String name2 = dataSlotInt.name();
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
                        final DataSlotContainer parent2 = dataSlotInt.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0120;
                        }
                        if (this.default() == dataSlotInt.default() && dataSlotInt.canEqual(this)) {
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
    
    public DataSlotInt(final String name, final DataSlotContainer parent, final int default) {
        this.name = name;
        this.parent = parent;
        this.default = default;
        super((scala.math.Numeric<Object>)Numeric.Numeric$IntIsIntegral$.MODULE$, Type$.MODULE$.TInt());
        Product$class.$init$((Product)this);
    }
}
