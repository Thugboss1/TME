// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Product$class;
import net.bdew.lib.nbt.Type$;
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

@ScalaSignature(bytes = "\u0006\u0001\u0005}c\u0001B\u0001\u0003\u0001.\u0011a\u0002R1uCNcw\u000e^*ue&twM\u0003\u0002\u0004\t\u0005!A-\u0019;b\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M!\u0001\u0001\u0004\u000e\u001e!\ria\u0002E\u0007\u0002\u0005%\u0011qB\u0001\u0002\u0012\t\u0006$\u0018m\u00157piNKW\u000e\u001d7f\u001d\n#\u0006CA\t\u0018\u001d\t\u0011R#D\u0001\u0014\u0015\u0005!\u0012!B:dC2\f\u0017B\u0001\f\u0014\u0003\u0019\u0001&/\u001a3fM&\u0011\u0001$\u0007\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005Y\u0019\u0002C\u0001\n\u001c\u0013\ta2CA\u0004Qe>$Wo\u0019;\u0011\u0005Iq\u0012BA\u0010\u0014\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!\t\u0003A!f\u0001\n\u0003\u0011\u0013\u0001\u00028b[\u0016,\u0012\u0001\u0005\u0005\tI\u0001\u0011\t\u0012)A\u0005!\u0005)a.Y7fA!Aa\u0005\u0001BK\u0002\u0013\u0005q%\u0001\u0004qCJ,g\u000e^\u000b\u0002QA\u0011\u0011\u0006L\u0007\u0002U)\u00111FA\u0001\u0005E\u0006\u001cX-\u0003\u0002.U\t\tB)\u0019;b'2|GoQ8oi\u0006Lg.\u001a:\t\u0011=\u0002!\u0011#Q\u0001\n!\nq\u0001]1sK:$\b\u0005\u0003\u00052\u0001\tU\r\u0011\"\u0001#\u0003\u001d!WMZ1vYRD\u0001b\r\u0001\u0003\u0012\u0003\u0006I\u0001E\u0001\tI\u00164\u0017-\u001e7uA!)Q\u0007\u0001C\u0001m\u00051A(\u001b8jiz\"Ba\u000e\u001d:uA\u0011Q\u0002\u0001\u0005\u0006CQ\u0002\r\u0001\u0005\u0005\u0006MQ\u0002\r\u0001\u000b\u0005\bcQ\u0002\n\u00111\u0001\u0011\u0011\u001da\u0004!!A\u0005\u0002u\nAaY8qsR!qGP A\u0011\u001d\t3\b%AA\u0002AAqAJ\u001e\u0011\u0002\u0003\u0007\u0001\u0006C\u00042wA\u0005\t\u0019\u0001\t\t\u000f\t\u0003\u0011\u0013!C\u0001\u0007\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#\u0001#+\u0005A)5&\u0001$\u0011\u0005\u001dcU\"\u0001%\u000b\u0005%S\u0015!C;oG\",7m[3e\u0015\tY5#\u0001\u0006b]:|G/\u0019;j_:L!!\u0014%\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004P\u0001E\u0005I\u0011\u0001)\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%eU\t\u0011K\u000b\u0002)\u000b\"91\u000bAI\u0001\n\u0003\u0019\u0015AD2paf$C-\u001a4bk2$He\r\u0005\b+\u0002\t\t\u0011\"\u0011W\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\tq\u000b\u0005\u0002Y;6\t\u0011L\u0003\u0002[7\u0006!A.\u00198h\u0015\u0005a\u0016\u0001\u00026bm\u0006L!\u0001G-\t\u000f}\u0003\u0011\u0011!C\u0001A\u0006a\u0001O]8ek\u000e$\u0018I]5usV\t\u0011\r\u0005\u0002\u0013E&\u00111m\u0005\u0002\u0004\u0013:$\bbB3\u0001\u0003\u0003%\tAZ\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\t9'\u000e\u0005\u0002\u0013Q&\u0011\u0011n\u0005\u0002\u0004\u0003:L\bbB6e\u0003\u0003\u0005\r!Y\u0001\u0004q\u0012\n\u0004bB7\u0001\u0003\u0003%\tE\\\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\tq\u000eE\u0002qg\u001el\u0011!\u001d\u0006\u0003eN\t!bY8mY\u0016\u001cG/[8o\u0013\t!\u0018O\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001d1\b!!A\u0005\u0002]\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003qn\u0004\"AE=\n\u0005i\u001c\"a\u0002\"p_2,\u0017M\u001c\u0005\bWV\f\t\u00111\u0001h\u0011\u001di\b!!A\u0005By\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002C\"I\u0011\u0011\u0001\u0001\u0002\u0002\u0013\u0005\u00131A\u0001\ti>\u001cFO]5oOR\tq\u000bC\u0005\u0002\b\u0001\t\t\u0011\"\u0011\u0002\n\u00051Q-];bYN$2\u0001_A\u0006\u0011!Y\u0017QAA\u0001\u0002\u00049w!CA\b\u0005\u0005\u0005\t\u0012AA\t\u00039!\u0015\r^1TY>$8\u000b\u001e:j]\u001e\u00042!DA\n\r!\t!!!A\t\u0002\u0005U1#BA\n\u0003/i\u0002\u0003CA\r\u0003?\u0001\u0002\u0006E\u001c\u000e\u0005\u0005m!bAA\u000f'\u00059!/\u001e8uS6,\u0017\u0002BA\u0011\u00037\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c84\u0011\u001d)\u00141\u0003C\u0001\u0003K!\"!!\u0005\t\u0015\u0005\u0005\u00111CA\u0001\n\u000b\n\u0019\u0001\u0003\u0006\u0002,\u0005M\u0011\u0011!CA\u0003[\tQ!\u00199qYf$raNA\u0018\u0003c\t\u0019\u0004\u0003\u0004\"\u0003S\u0001\r\u0001\u0005\u0005\u0007M\u0005%\u0002\u0019\u0001\u0015\t\u0011E\nI\u0003%AA\u0002AA!\"a\u000e\u0002\u0014\u0005\u0005I\u0011QA\u001d\u0003\u001d)h.\u00199qYf$B!a\u000f\u0002HA)!#!\u0010\u0002B%\u0019\u0011qH\n\u0003\r=\u0003H/[8o!\u0019\u0011\u00121\t\t)!%\u0019\u0011QI\n\u0003\rQ+\b\u000f\\34\u0011%\tI%!\u000e\u0002\u0002\u0003\u0007q'A\u0002yIAB\u0011\"!\u0014\u0002\u0014E\u0005I\u0011A\"\u00027\u0011bWm]:j]&$He\u001a:fCR,'\u000f\n3fM\u0006,H\u000e\u001e\u00134\u0011%\t\t&a\u0005\u0012\u0002\u0013\u00051)A\bbaBd\u0017\u0010\n3fM\u0006,H\u000e\u001e\u00134\u0011)\t)&a\u0005\u0002\u0002\u0013%\u0011qK\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002ZA\u0019\u0001,a\u0017\n\u0007\u0005u\u0013L\u0001\u0004PE*,7\r\u001e")
public class DataSlotString extends DataSlotSimpleNBT<String> implements Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final String default;
    
    public static String apply$default$3() {
        return DataSlotString$.MODULE$.apply$default$3();
    }
    
    public static String $lessinit$greater$default$3() {
        return DataSlotString$.MODULE$.$lessinit$greater$default$3();
    }
    
    public static Option<Tuple3<String, DataSlotContainer, String>> unapply(final DataSlotString x$0) {
        return DataSlotString$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotString apply(final String name, final DataSlotContainer parent, final String default1) {
        return DataSlotString$.MODULE$.apply(name, parent, default1);
    }
    
    public static Function1<Tuple3<String, DataSlotContainer, String>, DataSlotString> tupled() {
        return (Function1<Tuple3<String, DataSlotContainer, String>, DataSlotString>)DataSlotString$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, Function1<String, DataSlotString>>> curried() {
        return (Function1<String, Function1<DataSlotContainer, Function1<String, DataSlotString>>>)DataSlotString$.MODULE$.curried();
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public String default() {
        return this.default;
    }
    
    public DataSlotString copy(final String name, final DataSlotContainer parent, final String default) {
        return new DataSlotString(name, parent, default);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public String copy$default$3() {
        return this.default();
    }
    
    public String productPrefix() {
        return "DataSlotString";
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
        return x$1 instanceof DataSlotString;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotString) {
                final DataSlotString dataSlotString = (DataSlotString)x$1;
                final String name = this.name();
                final String name2 = dataSlotString.name();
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
                        final DataSlotContainer parent2 = dataSlotString.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0140;
                        }
                        final String default1 = this.default();
                        final String default2 = dataSlotString.default();
                        if (default1 == null) {
                            if (default2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!default1.equals(default2)) {
                            break Label_0140;
                        }
                        if (dataSlotString.canEqual(this)) {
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
    
    public DataSlotString(final String name, final DataSlotContainer parent, final String default) {
        this.name = name;
        this.parent = parent;
        this.default = default;
        super(Type$.MODULE$.TString());
        Product$class.$init$((Product)this);
    }
}
