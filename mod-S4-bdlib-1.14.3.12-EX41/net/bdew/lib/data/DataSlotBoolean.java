// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Product$class;
import net.bdew.lib.nbt.Type;
import net.bdew.lib.PimpVanilla$;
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

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015d\u0001B\u0001\u0003\u0001.\u0011q\u0002R1uCNcw\u000e\u001e\"p_2,\u0017M\u001c\u0006\u0003\u0007\u0011\tA\u0001Z1uC*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u00173A\u0019QB\u0004\t\u000e\u0003\tI!a\u0004\u0002\u0003#\u0011\u000bG/Y*m_R\u001c\u0016.\u001c9mK:\u0013E\u000b\u0005\u0002\u0012)5\t!CC\u0001\u0014\u0003\u0015\u00198-\u00197b\u0013\t)\"CA\u0004C_>dW-\u00198\u0011\u0005E9\u0012B\u0001\r\u0013\u0005\u001d\u0001&o\u001c3vGR\u0004\"!\u0005\u000e\n\u0005m\u0011\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002C\u000f\u0001\u0005+\u0007I\u0011\u0001\u0010\u0002\t9\fW.Z\u000b\u0002?A\u0011\u0001e\t\b\u0003#\u0005J!A\t\n\u0002\rA\u0013X\rZ3g\u0013\t!SE\u0001\u0004TiJLgn\u001a\u0006\u0003EIA\u0001b\n\u0001\u0003\u0012\u0003\u0006IaH\u0001\u0006]\u0006lW\r\t\u0005\tS\u0001\u0011)\u001a!C\u0001U\u00051\u0001/\u0019:f]R,\u0012a\u000b\t\u0003Y=j\u0011!\f\u0006\u0003]\t\tAAY1tK&\u0011\u0001'\f\u0002\u0012\t\u0006$\u0018m\u00157pi\u000e{g\u000e^1j]\u0016\u0014\b\u0002\u0003\u001a\u0001\u0005#\u0005\u000b\u0011B\u0016\u0002\u000fA\f'/\u001a8uA!AA\u0007\u0001BK\u0002\u0013\u0005Q'A\u0004eK\u001a\fW\u000f\u001c;\u0016\u0003AA\u0001b\u000e\u0001\u0003\u0012\u0003\u0006I\u0001E\u0001\tI\u00164\u0017-\u001e7uA!)\u0011\b\u0001C\u0001u\u00051A(\u001b8jiz\"Ba\u000f\u001f>}A\u0011Q\u0002\u0001\u0005\u0006;a\u0002\ra\b\u0005\u0006Sa\u0002\ra\u000b\u0005\bia\u0002\n\u00111\u0001\u0011\u0011\u001d\u0001\u0005!!A\u0005\u0002\u0005\u000bAaY8qsR!1HQ\"E\u0011\u001dir\b%AA\u0002}Aq!K \u0011\u0002\u0003\u00071\u0006C\u00045\u007fA\u0005\t\u0019\u0001\t\t\u000f\u0019\u0003\u0011\u0013!C\u0001\u000f\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#\u0001%+\u0005}I5&\u0001&\u0011\u0005-\u0003V\"\u0001'\u000b\u00055s\u0015!C;oG\",7m[3e\u0015\ty%#\u0001\u0006b]:|G/\u0019;j_:L!!\u0015'\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004T\u0001E\u0005I\u0011\u0001+\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%eU\tQK\u000b\u0002,\u0013\"9q\u000bAI\u0001\n\u0003A\u0016AD2paf$C-\u001a4bk2$HeM\u000b\u00023*\u0012\u0001#\u0013\u0005\b7\u0002\t\t\u0011\"\u0011]\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\tQ\f\u0005\u0002_G6\tqL\u0003\u0002aC\u0006!A.\u00198h\u0015\u0005\u0011\u0017\u0001\u00026bm\u0006L!\u0001J0\t\u000f\u0015\u0004\u0011\u0011!C\u0001M\u0006a\u0001O]8ek\u000e$\u0018I]5usV\tq\r\u0005\u0002\u0012Q&\u0011\u0011N\u0005\u0002\u0004\u0013:$\bbB6\u0001\u0003\u0003%\t\u0001\\\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\ti\u0007\u000f\u0005\u0002\u0012]&\u0011qN\u0005\u0002\u0004\u0003:L\bbB9k\u0003\u0003\u0005\raZ\u0001\u0004q\u0012\n\u0004bB:\u0001\u0003\u0003%\t\u0005^\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\tQ\u000fE\u0002ws6l\u0011a\u001e\u0006\u0003qJ\t!bY8mY\u0016\u001cG/[8o\u0013\tQxO\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001da\b!!A\u0005\u0002u\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003!yDq!]>\u0002\u0002\u0003\u0007Q\u000eC\u0005\u0002\u0002\u0001\t\t\u0011\"\u0011\u0002\u0004\u0005A\u0001.Y:i\u0007>$W\rF\u0001h\u0011%\t9\u0001AA\u0001\n\u0003\nI!\u0001\u0005u_N#(/\u001b8h)\u0005i\u0006\"CA\u0007\u0001\u0005\u0005I\u0011IA\b\u0003\u0019)\u0017/^1mgR\u0019\u0001#!\u0005\t\u0011E\fY!!AA\u00025<\u0011\"!\u0006\u0003\u0003\u0003E\t!a\u0006\u0002\u001f\u0011\u000bG/Y*m_R\u0014un\u001c7fC:\u00042!DA\r\r!\t!!!A\t\u0002\u0005m1#BA\r\u0003;I\u0002\u0003CA\u0010\u0003Ky2\u0006E\u001e\u000e\u0005\u0005\u0005\"bAA\u0012%\u00059!/\u001e8uS6,\u0017\u0002BA\u0014\u0003C\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c84\u0011\u001dI\u0014\u0011\u0004C\u0001\u0003W!\"!a\u0006\t\u0015\u0005\u001d\u0011\u0011DA\u0001\n\u000b\nI\u0001\u0003\u0006\u00022\u0005e\u0011\u0011!CA\u0003g\tQ!\u00199qYf$raOA\u001b\u0003o\tI\u0004\u0003\u0004\u001e\u0003_\u0001\ra\b\u0005\u0007S\u0005=\u0002\u0019A\u0016\t\u0011Q\ny\u0003%AA\u0002AA!\"!\u0010\u0002\u001a\u0005\u0005I\u0011QA \u0003\u001d)h.\u00199qYf$B!!\u0011\u0002NA)\u0011#a\u0011\u0002H%\u0019\u0011Q\t\n\u0003\r=\u0003H/[8o!\u0019\t\u0012\u0011J\u0010,!%\u0019\u00111\n\n\u0003\rQ+\b\u000f\\34\u0011%\ty%a\u000f\u0002\u0002\u0003\u00071(A\u0002yIAB\u0011\"a\u0015\u0002\u001aE\u0005I\u0011\u0001-\u00027\u0011bWm]:j]&$He\u001a:fCR,'\u000f\n3fM\u0006,H\u000e\u001e\u00134\u0011%\t9&!\u0007\u0012\u0002\u0013\u0005\u0001,A\bbaBd\u0017\u0010\n3fM\u0006,H\u000e\u001e\u00134\u0011)\tY&!\u0007\u0002\u0002\u0013%\u0011QL\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002`A\u0019a,!\u0019\n\u0007\u0005\rtL\u0001\u0004PE*,7\r\u001e")
public class DataSlotBoolean extends DataSlotSimpleNBT<Object> implements Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final boolean default;
    
    public static boolean apply$default$3() {
        return DataSlotBoolean$.MODULE$.apply$default$3();
    }
    
    public static boolean $lessinit$greater$default$3() {
        return DataSlotBoolean$.MODULE$.$lessinit$greater$default$3();
    }
    
    public static Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotBoolean x$0) {
        return DataSlotBoolean$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotBoolean apply(final String name, final DataSlotContainer parent, final boolean default1) {
        return DataSlotBoolean$.MODULE$.apply(name, parent, default1);
    }
    
    public static Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotBoolean> tupled() {
        return (Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotBoolean>)DataSlotBoolean$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotBoolean>>> curried() {
        return (Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotBoolean>>>)DataSlotBoolean$.MODULE$.curried();
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public boolean default() {
        return this.default;
    }
    
    public DataSlotBoolean copy(final String name, final DataSlotContainer parent, final boolean default) {
        return new DataSlotBoolean(name, parent, default);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public boolean copy$default$3() {
        return this.default();
    }
    
    public String productPrefix() {
        return "DataSlotBoolean";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToBoolean(this.default());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotBoolean;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), Statics.anyHash((Object)this.parent())), this.default() ? 1231 : 1237), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotBoolean) {
                final DataSlotBoolean dataSlotBoolean = (DataSlotBoolean)x$1;
                final String name = this.name();
                final String name2 = dataSlotBoolean.name();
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
                        final DataSlotContainer parent2 = dataSlotBoolean.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0120;
                        }
                        if (this.default() == dataSlotBoolean.default() && dataSlotBoolean.canEqual(this)) {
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
    
    public DataSlotBoolean(final String name, final DataSlotContainer parent, final boolean default) {
        this.name = name;
        this.parent = parent;
        this.default = default;
        super(PimpVanilla$.MODULE$.tBoolean());
        Product$class.$init$((Product)this);
    }
}
