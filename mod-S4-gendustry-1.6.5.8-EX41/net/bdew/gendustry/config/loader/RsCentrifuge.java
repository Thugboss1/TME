// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple4;
import scala.Option;
import scala.Tuple2;
import scala.collection.immutable.List;
import net.bdew.lib.recipes.StackRef;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.recipes.RecipeStatement;

@ScalaSignature(bytes = "\u0006\u0001\u0005ee\u0001B\u0001\u0003\u00016\u0011ABU:DK:$(/\u001b4vO\u0016T!a\u0001\u0003\u0002\r1|\u0017\rZ3s\u0015\t)a!\u0001\u0004d_:4\u0017n\u001a\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0005\u000191B\u0004\u0005\u0002\u0010)5\t\u0001C\u0003\u0002\u0012%\u00059!/Z2ja\u0016\u001c(BA\n\t\u0003\ra\u0017NY\u0005\u0003+A\u0011qBU3dSB,7\u000b^1uK6,g\u000e\u001e\t\u0003/ii\u0011\u0001\u0007\u0006\u00023\u0005)1oY1mC&\u00111\u0004\u0007\u0002\b!J|G-^2u!\t9R$\u0003\u0002\u001f1\ta1+\u001a:jC2L'0\u00192mK\"A\u0001\u0005\u0001BK\u0002\u0013\u0005\u0011%\u0001\u0002tiV\t!\u0005\u0005\u0002\u0010G%\u0011A\u0005\u0005\u0002\t'R\f7m\u001b*fM\"Aa\u0005\u0001B\tB\u0003%!%A\u0002ti\u0002B\u0001\u0002\u000b\u0001\u0003\u0016\u0004%\t!K\u0001\u0004_V$X#\u0001\u0016\u0011\u0007-\u001adG\u0004\u0002-c9\u0011Q\u0006M\u0007\u0002])\u0011q\u0006D\u0001\u0007yI|w\u000e\u001e \n\u0003eI!A\r\r\u0002\u000fA\f7m[1hK&\u0011A'\u000e\u0002\u0005\u0019&\u001cHO\u0003\u000231A!qcN\u001d#\u0013\tA\u0004D\u0001\u0004UkBdWM\r\t\u0003/iJ!a\u000f\r\u0003\r\u0011{WO\u00197f\u0011!i\u0004A!E!\u0002\u0013Q\u0013\u0001B8vi\u0002B\u0001b\u0010\u0001\u0003\u0016\u0004%\t\u0001Q\u0001\u0005i&lW-F\u0001B!\t9\")\u0003\u0002D1\t\u0019\u0011J\u001c;\t\u0011\u0015\u0003!\u0011#Q\u0001\n\u0005\u000bQ\u0001^5nK\u0002B\u0001b\u0012\u0001\u0003\u0016\u0004%\t\u0001S\u0001\u0005[>$W-F\u0001J!\tQ5*D\u0001\u0003\u0013\ta%A\u0001\u0006SK\u000eL\u0007/Z'pI\u0016D\u0001B\u0014\u0001\u0003\u0012\u0003\u0006I!S\u0001\u0006[>$W\r\t\u0005\u0006!\u0002!\t!U\u0001\u0007y%t\u0017\u000e\u001e \u0015\u000bI\u001bF+\u0016,\u0011\u0005)\u0003\u0001\"\u0002\u0011P\u0001\u0004\u0011\u0003\"\u0002\u0015P\u0001\u0004Q\u0003\"B P\u0001\u0004\t\u0005\"B$P\u0001\u0004I\u0005b\u0002-\u0001\u0003\u0003%\t!W\u0001\u0005G>\u0004\u0018\u0010F\u0003S5ncV\fC\u0004!/B\u0005\t\u0019\u0001\u0012\t\u000f!:\u0006\u0013!a\u0001U!9qh\u0016I\u0001\u0002\u0004\t\u0005bB$X!\u0003\u0005\r!\u0013\u0005\b?\u0002\t\n\u0011\"\u0001a\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012!\u0019\u0016\u0003E\t\\\u0013a\u0019\t\u0003I&l\u0011!\u001a\u0006\u0003M\u001e\f\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005!D\u0012AC1o]>$\u0018\r^5p]&\u0011!.\u001a\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007b\u00027\u0001#\u0003%\t!\\\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00133+\u0005q'F\u0001\u0016c\u0011\u001d\u0001\b!%A\u0005\u0002E\fabY8qs\u0012\"WMZ1vYR$3'F\u0001sU\t\t%\rC\u0004u\u0001E\u0005I\u0011A;\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%iU\taO\u000b\u0002JE\"9\u0001\u0010AA\u0001\n\u0003J\u0018!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001{!\rY\u0018\u0011A\u0007\u0002y*\u0011QP`\u0001\u0005Y\u0006twMC\u0001\u0000\u0003\u0011Q\u0017M^1\n\u0007\u0005\rAP\u0001\u0004TiJLgn\u001a\u0005\t\u0003\u000f\u0001\u0011\u0011!C\u0001\u0001\u0006a\u0001O]8ek\u000e$\u0018I]5us\"I\u00111\u0002\u0001\u0002\u0002\u0013\u0005\u0011QB\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\u0011\ty!!\u0006\u0011\u0007]\t\t\"C\u0002\u0002\u0014a\u00111!\u00118z\u0011%\t9\"!\u0003\u0002\u0002\u0003\u0007\u0011)A\u0002yIEB\u0011\"a\u0007\u0001\u0003\u0003%\t%!\b\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\"!a\b\u0011\r\u0005\u0005\u0012qEA\b\u001b\t\t\u0019CC\u0002\u0002&a\t!bY8mY\u0016\u001cG/[8o\u0013\u0011\tI#a\t\u0003\u0011%#XM]1u_JD\u0011\"!\f\u0001\u0003\u0003%\t!a\f\u0002\u0011\r\fg.R9vC2$B!!\r\u00028A\u0019q#a\r\n\u0007\u0005U\u0002DA\u0004C_>dW-\u00198\t\u0015\u0005]\u00111FA\u0001\u0002\u0004\ty\u0001C\u0005\u0002<\u0001\t\t\u0011\"\u0011\u0002>\u0005A\u0001.Y:i\u0007>$W\rF\u0001B\u0011%\t\t\u0005AA\u0001\n\u0003\n\u0019%\u0001\u0005u_N#(/\u001b8h)\u0005Q\b\"CA$\u0001\u0005\u0005I\u0011IA%\u0003\u0019)\u0017/^1mgR!\u0011\u0011GA&\u0011)\t9\"!\u0012\u0002\u0002\u0003\u0007\u0011qB\u0004\n\u0003\u001f\u0012\u0011\u0011!E\u0001\u0003#\nABU:DK:$(/\u001b4vO\u0016\u00042ASA*\r!\t!!!A\t\u0002\u0005U3#BA*\u0003/b\u0002#CA-\u0003?\u0012#&Q%S\u001b\t\tYFC\u0002\u0002^a\tqA];oi&lW-\u0003\u0003\u0002b\u0005m#!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8oi!9\u0001+a\u0015\u0005\u0002\u0005\u0015DCAA)\u0011)\t\t%a\u0015\u0002\u0002\u0013\u0015\u00131\t\u0005\u000b\u0003W\n\u0019&!A\u0005\u0002\u00065\u0014!B1qa2LH#\u0003*\u0002p\u0005E\u00141OA;\u0011\u0019\u0001\u0013\u0011\u000ea\u0001E!1\u0001&!\u001bA\u0002)BaaPA5\u0001\u0004\t\u0005BB$\u0002j\u0001\u0007\u0011\n\u0003\u0006\u0002z\u0005M\u0013\u0011!CA\u0003w\nq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002~\u0005%\u0005#B\f\u0002\u0000\u0005\r\u0015bAAA1\t1q\n\u001d;j_:\u0004raFACE)\n\u0015*C\u0002\u0002\bb\u0011a\u0001V;qY\u0016$\u0004\"CAF\u0003o\n\t\u00111\u0001S\u0003\rAH\u0005\r\u0005\u000b\u0003\u001f\u000b\u0019&!A\u0005\n\u0005E\u0015a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a%\u0011\u0007m\f)*C\u0002\u0002\u0018r\u0014aa\u00142kK\u000e$\b")
public class RsCentrifuge extends RecipeStatement implements Product, Serializable
{
    private final StackRef st;
    private final List<Tuple2<Object, StackRef>> out;
    private final int time;
    private final RecipeMode mode;
    
    public static Option<Tuple4<StackRef, List<Tuple2<Object, StackRef>>, Object, RecipeMode>> unapply(final RsCentrifuge x$0) {
        return RsCentrifuge$.MODULE$.unapply(x$0);
    }
    
    public static RsCentrifuge apply(final StackRef st, final List<Tuple2<Object, StackRef>> out, final int time, final RecipeMode mode) {
        return RsCentrifuge$.MODULE$.apply(st, out, time, mode);
    }
    
    public static Function1<Tuple4<StackRef, List<Tuple2<Object, StackRef>>, Object, RecipeMode>, RsCentrifuge> tupled() {
        return (Function1<Tuple4<StackRef, List<Tuple2<Object, StackRef>>, Object, RecipeMode>, RsCentrifuge>)RsCentrifuge$.MODULE$.tupled();
    }
    
    public static Function1<StackRef, Function1<List<Tuple2<Object, StackRef>>, Function1<Object, Function1<RecipeMode, RsCentrifuge>>>> curried() {
        return (Function1<StackRef, Function1<List<Tuple2<Object, StackRef>>, Function1<Object, Function1<RecipeMode, RsCentrifuge>>>>)RsCentrifuge$.MODULE$.curried();
    }
    
    public StackRef st() {
        return this.st;
    }
    
    public List<Tuple2<Object, StackRef>> out() {
        return this.out;
    }
    
    public int time() {
        return this.time;
    }
    
    public RecipeMode mode() {
        return this.mode;
    }
    
    public RsCentrifuge copy(final StackRef st, final List<Tuple2<Object, StackRef>> out, final int time, final RecipeMode mode) {
        return new RsCentrifuge(st, out, time, mode);
    }
    
    public StackRef copy$default$1() {
        return this.st();
    }
    
    public List<Tuple2<Object, StackRef>> copy$default$2() {
        return this.out();
    }
    
    public int copy$default$3() {
        return this.time();
    }
    
    public RecipeMode copy$default$4() {
        return this.mode();
    }
    
    public String productPrefix() {
        return "RsCentrifuge";
    }
    
    public int productArity() {
        return 4;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 3 -> this.mode();
            case 2 -> BoxesRunTime.boxToInteger(this.time());
            case 1 -> this.out();
            case 0 -> this.st();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsCentrifuge;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.st())), Statics.anyHash((Object)this.out())), this.time()), Statics.anyHash((Object)this.mode())), 4);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsCentrifuge) {
                final RsCentrifuge rsCentrifuge = (RsCentrifuge)x$1;
                final StackRef st = this.st();
                final StackRef st2 = rsCentrifuge.st();
                boolean b = false;
                Label_0153: {
                    Label_0152: {
                        if (st == null) {
                            if (st2 != null) {
                                break Label_0152;
                            }
                        }
                        else if (!st.equals(st2)) {
                            break Label_0152;
                        }
                        final List<Tuple2<Object, StackRef>> out = this.out();
                        final List<Tuple2<Object, StackRef>> out2 = rsCentrifuge.out();
                        if (out == null) {
                            if (out2 != null) {
                                break Label_0152;
                            }
                        }
                        else if (!out.equals(out2)) {
                            break Label_0152;
                        }
                        if (this.time() == rsCentrifuge.time()) {
                            final RecipeMode mode = this.mode();
                            final RecipeMode mode2 = rsCentrifuge.mode();
                            if (mode == null) {
                                if (mode2 != null) {
                                    break Label_0152;
                                }
                            }
                            else if (!mode.equals(mode2)) {
                                break Label_0152;
                            }
                            if (rsCentrifuge.canEqual(this)) {
                                b = true;
                                break Label_0153;
                            }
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
    
    public RsCentrifuge(final StackRef st, final List<Tuple2<Object, StackRef>> out, final int time, final RecipeMode mode) {
        this.st = st;
        this.out = out;
        this.time = time;
        this.mode = mode;
        Product$class.$init$((Product)this);
    }
}
