// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005Uc\u0001B\u0001\u0003\u0001.\u0011\u0011CU:SK\u000eL\u0007/Z*iCB,G.Z:t\u0015\t\u0019A!A\u0004sK\u000eL\u0007/Z:\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\u0011\u0001A\u0002\u0005\f\u0011\u00055qQ\"\u0001\u0002\n\u0005=\u0011!!E\"sC\u001a$\u0018N\\4Ti\u0006$X-\\3oiB\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t9\u0001K]8ek\u000e$\bCA\t\u0018\u0013\tA\"C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001b\u0001\tU\r\u0011\"\u0001\u001c\u0003\r\u0011XmY\u000b\u00029A\u0011Q\u0004\t\b\u0003#yI!a\b\n\u0002\rA\u0013X\rZ3g\u0013\t\t#E\u0001\u0004TiJLgn\u001a\u0006\u0003?IA\u0001\u0002\n\u0001\u0003\u0012\u0003\u0006I\u0001H\u0001\u0005e\u0016\u001c\u0007\u0005\u0003\u0005'\u0001\tU\r\u0011\"\u0001(\u0003\u0019\u0011Xm];miV\t\u0001\u0006\u0005\u0002\u000eS%\u0011!F\u0001\u0002\t'R\f7m\u001b*fM\"AA\u0006\u0001B\tB\u0003%\u0001&A\u0004sKN,H\u000e\u001e\u0011\t\u00119\u0002!Q3A\u0005\u0002=\n1a\u00198u+\u0005\u0001\u0004CA\t2\u0013\t\u0011$CA\u0002J]RD\u0001\u0002\u000e\u0001\u0003\u0012\u0003\u0006I\u0001M\u0001\u0005G:$\b\u0005C\u00037\u0001\u0011\u0005q'\u0001\u0004=S:LGO\u0010\u000b\u0005qeR4\b\u0005\u0002\u000e\u0001!)!$\u000ea\u00019!)a%\u000ea\u0001Q!)a&\u000ea\u0001a!9Q\bAA\u0001\n\u0003q\u0014\u0001B2paf$B\u0001O A\u0003\"9!\u0004\u0010I\u0001\u0002\u0004a\u0002b\u0002\u0014=!\u0003\u0005\r\u0001\u000b\u0005\b]q\u0002\n\u00111\u00011\u0011\u001d\u0019\u0005!%A\u0005\u0002\u0011\u000babY8qs\u0012\"WMZ1vYR$\u0013'F\u0001FU\tabiK\u0001H!\tAU*D\u0001J\u0015\tQ5*A\u0005v]\u000eDWmY6fI*\u0011AJE\u0001\u000bC:tw\u000e^1uS>t\u0017B\u0001(J\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b!\u0002\t\n\u0011\"\u0001R\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uII*\u0012A\u0015\u0016\u0003Q\u0019Cq\u0001\u0016\u0001\u0012\u0002\u0013\u0005Q+\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u001a\u0016\u0003YS#\u0001\r$\t\u000fa\u0003\u0011\u0011!C!3\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012A\u0017\t\u00037\u0002l\u0011\u0001\u0018\u0006\u0003;z\u000bA\u0001\\1oO*\tq,\u0001\u0003kCZ\f\u0017BA\u0011]\u0011\u001d\u0011\u0007!!A\u0005\u0002=\nA\u0002\u001d:pIV\u001cG/\u0011:jifDq\u0001\u001a\u0001\u0002\u0002\u0013\u0005Q-\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u0005\u0019L\u0007CA\th\u0013\tA'CA\u0002B]fDqA[2\u0002\u0002\u0003\u0007\u0001'A\u0002yIEBq\u0001\u001c\u0001\u0002\u0002\u0013\u0005S.A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u0005q\u0007cA8sM6\t\u0001O\u0003\u0002r%\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005M\u0004(\u0001C%uKJ\fGo\u001c:\t\u000fU\u0004\u0011\u0011!C\u0001m\u0006A1-\u00198FcV\fG\u000e\u0006\u0002xuB\u0011\u0011\u0003_\u0005\u0003sJ\u0011qAQ8pY\u0016\fg\u000eC\u0004ki\u0006\u0005\t\u0019\u00014\t\u000fq\u0004\u0011\u0011!C!{\u0006A\u0001.Y:i\u0007>$W\rF\u00011\u0011!y\b!!A\u0005B\u0005\u0005\u0011\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003iC\u0011\"!\u0002\u0001\u0003\u0003%\t%a\u0002\u0002\r\u0015\fX/\u00197t)\r9\u0018\u0011\u0002\u0005\tU\u0006\r\u0011\u0011!a\u0001M\u001eI\u0011Q\u0002\u0002\u0002\u0002#\u0005\u0011qB\u0001\u0012%N\u0014VmY5qKNC\u0017\r]3mKN\u001c\bcA\u0007\u0002\u0012\u0019A\u0011AAA\u0001\u0012\u0003\t\u0019bE\u0003\u0002\u0012\u0005Ua\u0003\u0005\u0005\u0002\u0018\u0005uA\u0004\u000b\u00199\u001b\t\tIBC\u0002\u0002\u001cI\tqA];oi&lW-\u0003\u0003\u0002 \u0005e!!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8og!9a'!\u0005\u0005\u0002\u0005\rBCAA\b\u0011%y\u0018\u0011CA\u0001\n\u000b\n\t\u0001\u0003\u0006\u0002*\u0005E\u0011\u0011!CA\u0003W\tQ!\u00199qYf$r\u0001OA\u0017\u0003_\t\t\u0004\u0003\u0004\u001b\u0003O\u0001\r\u0001\b\u0005\u0007M\u0005\u001d\u0002\u0019\u0001\u0015\t\r9\n9\u00031\u00011\u0011)\t)$!\u0005\u0002\u0002\u0013\u0005\u0015qG\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\tI$!\u0012\u0011\u000bE\tY$a\u0010\n\u0007\u0005u\"C\u0001\u0004PaRLwN\u001c\t\u0007#\u0005\u0005C\u0004\u000b\u0019\n\u0007\u0005\r#C\u0001\u0004UkBdWm\r\u0005\n\u0003\u000f\n\u0019$!AA\u0002a\n1\u0001\u001f\u00131\u0011)\tY%!\u0005\u0002\u0002\u0013%\u0011QJ\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002PA\u00191,!\u0015\n\u0007\u0005MCL\u0001\u0004PE*,7\r\u001e")
public class RsRecipeShapeless extends CraftingStatement implements Product, Serializable
{
    private final String rec;
    private final StackRef result;
    private final int cnt;
    
    public static Option<Tuple3<String, StackRef, Object>> unapply(final RsRecipeShapeless x$0) {
        return RsRecipeShapeless$.MODULE$.unapply(x$0);
    }
    
    public static RsRecipeShapeless apply(final String rec, final StackRef result, final int cnt) {
        return RsRecipeShapeless$.MODULE$.apply(rec, result, cnt);
    }
    
    public static Function1<Tuple3<String, StackRef, Object>, RsRecipeShapeless> tupled() {
        return (Function1<Tuple3<String, StackRef, Object>, RsRecipeShapeless>)RsRecipeShapeless$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<StackRef, Function1<Object, RsRecipeShapeless>>> curried() {
        return (Function1<String, Function1<StackRef, Function1<Object, RsRecipeShapeless>>>)RsRecipeShapeless$.MODULE$.curried();
    }
    
    public String rec() {
        return this.rec;
    }
    
    @Override
    public StackRef result() {
        return this.result;
    }
    
    public int cnt() {
        return this.cnt;
    }
    
    public RsRecipeShapeless copy(final String rec, final StackRef result, final int cnt) {
        return new RsRecipeShapeless(rec, result, cnt);
    }
    
    public String copy$default$1() {
        return this.rec();
    }
    
    public StackRef copy$default$2() {
        return this.result();
    }
    
    public int copy$default$3() {
        return this.cnt();
    }
    
    public String productPrefix() {
        return "RsRecipeShapeless";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToInteger(this.cnt());
            case 1 -> this.result();
            case 0 -> this.rec();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsRecipeShapeless;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.rec())), Statics.anyHash((Object)this.result())), this.cnt()), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsRecipeShapeless) {
                final RsRecipeShapeless rsRecipeShapeless = (RsRecipeShapeless)x$1;
                final String rec = this.rec();
                final String rec2 = rsRecipeShapeless.rec();
                boolean b = false;
                Label_0121: {
                    Label_0120: {
                        if (rec == null) {
                            if (rec2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!rec.equals(rec2)) {
                            break Label_0120;
                        }
                        final StackRef result = this.result();
                        final StackRef result2 = rsRecipeShapeless.result();
                        if (result == null) {
                            if (result2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!result.equals(result2)) {
                            break Label_0120;
                        }
                        if (this.cnt() == rsRecipeShapeless.cnt() && rsRecipeShapeless.canEqual(this)) {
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
    
    public RsRecipeShapeless(final String rec, final StackRef result, final int cnt) {
        this.rec = rec;
        this.result = result;
        this.cnt = cnt;
        Product$class.$init$((Product)this);
    }
}
