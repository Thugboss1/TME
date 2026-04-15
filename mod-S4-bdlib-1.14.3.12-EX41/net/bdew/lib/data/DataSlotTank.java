// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Product$class;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple5;
import scala.Option;
import net.bdew.lib.data.base.DataSlotContainerTicking;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ue\u0001B\u0001\u0003\u0001.\u0011A\u0002R1uCNcw\u000e\u001e+b].T!a\u0001\u0003\u0002\t\u0011\fG/\u0019\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\t\u0001a\u0001C\u0006\t\u0003\u001b9i\u0011AA\u0005\u0003\u001f\t\u0011\u0001\u0003R1uCNcw\u000e\u001e+b].\u0014\u0015m]3\u0011\u0005E!R\"\u0001\n\u000b\u0003M\tQa]2bY\u0006L!!\u0006\n\u0003\u000fA\u0013x\u000eZ;diB\u0011\u0011cF\u0005\u00031I\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001B\u0007\u0001\u0003\u0016\u0004%\taG\u0001\u0005]\u0006lW-F\u0001\u001d!\ti\u0002E\u0004\u0002\u0012=%\u0011qDE\u0001\u0007!J,G-\u001a4\n\u0005\u0005\u0012#AB*ue&twM\u0003\u0002 %!AA\u0005\u0001B\tB\u0003%A$A\u0003oC6,\u0007\u0005\u0003\u0005'\u0001\tU\r\u0011\"\u0001(\u0003\u0019\u0001\u0018M]3oiV\t\u0001\u0006\u0005\u0002*Y5\t!F\u0003\u0002,\u0005\u0005!!-Y:f\u0013\ti#F\u0001\rECR\f7\u000b\\8u\u0007>tG/Y5oKJ$\u0016nY6j]\u001eD\u0001b\f\u0001\u0003\u0012\u0003\u0006I\u0001K\u0001\ba\u0006\u0014XM\u001c;!\u0011!\t\u0004A!f\u0001\n\u0003\u0011\u0014\u0001B:ju\u0016,\u0012a\r\t\u0003#QJ!!\u000e\n\u0003\u0007%sG\u000f\u0003\u00058\u0001\tE\t\u0015!\u00034\u0003\u0015\u0019\u0018N_3!\u0011!I\u0004A!f\u0001\n\u0003Q\u0014aD2b]\u001aKG\u000e\\#yi\u0016\u0014h.\u00197\u0016\u0003m\u0002\"!\u0005\u001f\n\u0005u\u0012\"a\u0002\"p_2,\u0017M\u001c\u0005\t\u007f\u0001\u0011\t\u0012)A\u0005w\u0005\u00012-\u00198GS2dW\t\u001f;fe:\fG\u000e\t\u0005\t\u0003\u0002\u0011)\u001a!C\u0001u\u0005\u00012-\u00198Ee\u0006Lg.\u0012=uKJt\u0017\r\u001c\u0005\t\u0007\u0002\u0011\t\u0012)A\u0005w\u0005\t2-\u00198Ee\u0006Lg.\u0012=uKJt\u0017\r\u001c\u0011\t\u000b\u0015\u0003A\u0011\u0001$\u0002\rqJg.\u001b;?)\u00199\u0005*\u0013&L\u0019B\u0011Q\u0002\u0001\u0005\u00065\u0011\u0003\r\u0001\b\u0005\u0006M\u0011\u0003\r\u0001\u000b\u0005\u0006c\u0011\u0003\ra\r\u0005\bs\u0011\u0003\n\u00111\u0001<\u0011\u001d\tE\t%AA\u0002mBqA\u0014\u0001\u0002\u0002\u0013\u0005q*\u0001\u0003d_BLHCB$Q#J\u001bF\u000bC\u0004\u001b\u001bB\u0005\t\u0019\u0001\u000f\t\u000f\u0019j\u0005\u0013!a\u0001Q!9\u0011'\u0014I\u0001\u0002\u0004\u0019\u0004bB\u001dN!\u0003\u0005\ra\u000f\u0005\b\u00036\u0003\n\u00111\u0001<\u0011\u001d1\u0006!%A\u0005\u0002]\u000babY8qs\u0012\"WMZ1vYR$\u0013'F\u0001YU\ta\u0012lK\u0001[!\tY\u0006-D\u0001]\u0015\tif,A\u0005v]\u000eDWmY6fI*\u0011qLE\u0001\u000bC:tw\u000e^1uS>t\u0017BA1]\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\bG\u0002\t\n\u0011\"\u0001e\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uII*\u0012!\u001a\u0016\u0003QeCqa\u001a\u0001\u0012\u0002\u0013\u0005\u0001.\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u001a\u0016\u0003%T#aM-\t\u000f-\u0004\u0011\u0013!C\u0001Y\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\"T#A7+\u0005mJ\u0006bB8\u0001#\u0003%\t\u0001\\\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00136\u0011\u001d\t\b!!A\u0005BI\fQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#A:\u0011\u0005QLX\"A;\u000b\u0005Y<\u0018\u0001\u00027b]\u001eT\u0011\u0001_\u0001\u0005U\u00064\u0018-\u0003\u0002\"k\"91\u0010AA\u0001\n\u0003\u0011\u0014\u0001\u00049s_\u0012,8\r^!sSRL\bbB?\u0001\u0003\u0003%\tA`\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\ry\u0018Q\u0001\t\u0004#\u0005\u0005\u0011bAA\u0002%\t\u0019\u0011I\\=\t\u0011\u0005\u001dA0!AA\u0002M\n1\u0001\u001f\u00132\u0011%\tY\u0001AA\u0001\n\u0003\ni!A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\t\ty\u0001E\u0003\u0002\u0012\u0005]q0\u0004\u0002\u0002\u0014)\u0019\u0011Q\u0003\n\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u0002\u001a\u0005M!\u0001C%uKJ\fGo\u001c:\t\u0013\u0005u\u0001!!A\u0005\u0002\u0005}\u0011\u0001C2b]\u0016\u000bX/\u00197\u0015\u0007m\n\t\u0003C\u0005\u0002\b\u0005m\u0011\u0011!a\u0001\u007f\"I\u0011Q\u0005\u0001\u0002\u0002\u0013\u0005\u0013qE\u0001\tQ\u0006\u001c\bnQ8eKR\t1\u0007C\u0005\u0002,\u0001\t\t\u0011\"\u0011\u0002.\u0005AAo\\*ue&tw\rF\u0001t\u0011%\t\t\u0004AA\u0001\n\u0003\n\u0019$\u0001\u0004fcV\fGn\u001d\u000b\u0004w\u0005U\u0002\"CA\u0004\u0003_\t\t\u00111\u0001\u0000\u000f%\tIDAA\u0001\u0012\u0003\tY$\u0001\u0007ECR\f7\u000b\\8u)\u0006t7\u000eE\u0002\u000e\u0003{1\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011qH\n\u0006\u0003{\t\tE\u0006\t\u000b\u0003\u0007\nI\u0005\b\u00154wm:UBAA#\u0015\r\t9EE\u0001\beVtG/[7f\u0013\u0011\tY%!\u0012\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>tW\u0007C\u0004F\u0003{!\t!a\u0014\u0015\u0005\u0005m\u0002BCA\u0016\u0003{\t\t\u0011\"\u0012\u0002.!Q\u0011QKA\u001f\u0003\u0003%\t)a\u0016\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0017\u001d\u000bI&a\u0017\u0002^\u0005}\u0013\u0011\r\u0005\u00075\u0005M\u0003\u0019\u0001\u000f\t\r\u0019\n\u0019\u00061\u0001)\u0011\u0019\t\u00141\u000ba\u0001g!A\u0011(a\u0015\u0011\u0002\u0003\u00071\b\u0003\u0005B\u0003'\u0002\n\u00111\u0001<\u0011)\t)'!\u0010\u0002\u0002\u0013\u0005\u0015qM\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\tI'!\u001e\u0011\u000bE\tY'a\u001c\n\u0007\u00055$C\u0001\u0004PaRLwN\u001c\t\t#\u0005ED\u0004K\u001a<w%\u0019\u00111\u000f\n\u0003\rQ+\b\u000f\\36\u0011%\t9(a\u0019\u0002\u0002\u0003\u0007q)A\u0002yIAB\u0011\"a\u001f\u0002>E\u0005I\u0011\u00017\u00027\u0011bWm]:j]&$He\u001a:fCR,'\u000f\n3fM\u0006,H\u000e\u001e\u00135\u0011%\ty(!\u0010\u0012\u0002\u0013\u0005A.A\u000e%Y\u0016\u001c8/\u001b8ji\u0012:'/Z1uKJ$C-\u001a4bk2$H%\u000e\u0005\n\u0003\u0007\u000bi$%A\u0005\u00021\fq\"\u00199qYf$C-\u001a4bk2$H\u0005\u000e\u0005\n\u0003\u000f\u000bi$%A\u0005\u00021\fq\"\u00199qYf$C-\u001a4bk2$H%\u000e\u0005\u000b\u0003\u0017\u000bi$!A\u0005\n\u00055\u0015a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a$\u0011\u0007Q\f\t*C\u0002\u0002\u0014V\u0014aa\u00142kK\u000e$\b")
public class DataSlotTank extends DataSlotTankBase implements Product, Serializable
{
    private final String name;
    private final DataSlotContainerTicking parent;
    private final int size;
    private final boolean canFillExternal;
    private final boolean canDrainExternal;
    
    public static boolean apply$default$5() {
        return DataSlotTank$.MODULE$.apply$default$5();
    }
    
    public static boolean apply$default$4() {
        return DataSlotTank$.MODULE$.apply$default$4();
    }
    
    public static boolean $lessinit$greater$default$5() {
        return DataSlotTank$.MODULE$.$lessinit$greater$default$5();
    }
    
    public static boolean $lessinit$greater$default$4() {
        return DataSlotTank$.MODULE$.$lessinit$greater$default$4();
    }
    
    public static Option<Tuple5<String, DataSlotContainerTicking, Object, Object, Object>> unapply(final DataSlotTank x$0) {
        return DataSlotTank$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotTank apply(final String name, final DataSlotContainerTicking parent, final int size, final boolean canFillExternal, final boolean canDrainExternal) {
        return DataSlotTank$.MODULE$.apply(name, parent, size, canFillExternal, canDrainExternal);
    }
    
    public static Function1<Tuple5<String, DataSlotContainerTicking, Object, Object, Object>, DataSlotTank> tupled() {
        return (Function1<Tuple5<String, DataSlotContainerTicking, Object, Object, Object>, DataSlotTank>)DataSlotTank$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainerTicking, Function1<Object, Function1<Object, Function1<Object, DataSlotTank>>>>> curried() {
        return (Function1<String, Function1<DataSlotContainerTicking, Function1<Object, Function1<Object, Function1<Object, DataSlotTank>>>>>)DataSlotTank$.MODULE$.curried();
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainerTicking parent() {
        return this.parent;
    }
    
    public int size() {
        return this.size;
    }
    
    public boolean canFillExternal() {
        return this.canFillExternal;
    }
    
    public boolean canDrainExternal() {
        return this.canDrainExternal;
    }
    
    public DataSlotTank copy(final String name, final DataSlotContainerTicking parent, final int size, final boolean canFillExternal, final boolean canDrainExternal) {
        return new DataSlotTank(name, parent, size, canFillExternal, canDrainExternal);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainerTicking copy$default$2() {
        return this.parent();
    }
    
    public int copy$default$3() {
        return this.size();
    }
    
    public boolean copy$default$4() {
        return this.canFillExternal();
    }
    
    public boolean copy$default$5() {
        return this.canDrainExternal();
    }
    
    public String productPrefix() {
        return "DataSlotTank";
    }
    
    public int productArity() {
        return 5;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 4 -> BoxesRunTime.boxToBoolean(this.canDrainExternal());
            case 3 -> BoxesRunTime.boxToBoolean(this.canFillExternal());
            case 2 -> BoxesRunTime.boxToInteger(this.size());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotTank;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), Statics.anyHash((Object)this.parent())), this.size()), this.canFillExternal() ? 1231 : 1237), this.canDrainExternal() ? 1231 : 1237), 5);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotTank) {
                final DataSlotTank dataSlotTank = (DataSlotTank)x$1;
                final String name = this.name();
                final String name2 = dataSlotTank.name();
                boolean b = false;
                Label_0145: {
                    Label_0144: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0144;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0144;
                        }
                        final DataSlotContainerTicking parent = this.parent();
                        final DataSlotContainerTicking parent2 = dataSlotTank.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0144;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0144;
                        }
                        if (this.size() == dataSlotTank.size() && this.canFillExternal() == dataSlotTank.canFillExternal() && this.canDrainExternal() == dataSlotTank.canDrainExternal() && dataSlotTank.canEqual(this)) {
                            b = true;
                            break Label_0145;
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
    
    public DataSlotTank(final String name, final DataSlotContainerTicking parent, final int size, final boolean canFillExternal, final boolean canDrainExternal) {
        this.name = name;
        this.parent = parent;
        this.size = size;
        this.canFillExternal = canFillExternal;
        this.canDrainExternal = canDrainExternal;
        super(size);
        Product$class.$init$((Product)this);
        super.canFill = canFillExternal;
        super.canDrain = canDrainExternal;
    }
}
