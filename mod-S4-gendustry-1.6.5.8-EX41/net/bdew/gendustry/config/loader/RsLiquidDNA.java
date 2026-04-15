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
import scala.Tuple2;
import scala.Option;
import net.bdew.lib.recipes.StackRef;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.recipes.RecipeStatement;

@ScalaSignature(bytes = "\u0006\u0001\u0005}b\u0001B\u0001\u0003\u00016\u00111BU:MSF,\u0018\u000e\u001a#O\u0003*\u00111\u0001B\u0001\u0007Y>\fG-\u001a:\u000b\u0005\u00151\u0011AB2p]\u001aLwM\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0003\u0001\u001dYa\u0002CA\b\u0015\u001b\u0005\u0001\"BA\t\u0013\u0003\u001d\u0011XmY5qKNT!a\u0005\u0005\u0002\u00071L'-\u0003\u0002\u0016!\ty!+Z2ja\u0016\u001cF/\u0019;f[\u0016tG\u000f\u0005\u0002\u001855\t\u0001DC\u0001\u001a\u0003\u0015\u00198-\u00197b\u0013\tY\u0002DA\u0004Qe>$Wo\u0019;\u0011\u0005]i\u0012B\u0001\u0010\u0019\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!\u0001\u0003A!f\u0001\n\u0003\t\u0013AA:u+\u0005\u0011\u0003CA\b$\u0013\t!\u0003C\u0001\u0005Ti\u0006\u001c7NU3g\u0011!1\u0003A!E!\u0002\u0013\u0011\u0013aA:uA!A\u0001\u0006\u0001BK\u0002\u0013\u0005\u0011&\u0001\u0002nEV\t!\u0006\u0005\u0002\u0018W%\u0011A\u0006\u0007\u0002\u0004\u0013:$\b\u0002\u0003\u0018\u0001\u0005#\u0005\u000b\u0011\u0002\u0016\u0002\u00075\u0014\u0007\u0005C\u00031\u0001\u0011\u0005\u0011'\u0001\u0004=S:LGO\u0010\u000b\u0004eQ*\u0004CA\u001a\u0001\u001b\u0005\u0011\u0001\"\u0002\u00110\u0001\u0004\u0011\u0003\"\u0002\u00150\u0001\u0004Q\u0003bB\u001c\u0001\u0003\u0003%\t\u0001O\u0001\u0005G>\u0004\u0018\u0010F\u00023siBq\u0001\t\u001c\u0011\u0002\u0003\u0007!\u0005C\u0004)mA\u0005\t\u0019\u0001\u0016\t\u000fq\u0002\u0011\u0013!C\u0001{\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#\u0001 +\u0005\tz4&\u0001!\u0011\u0005\u00053U\"\u0001\"\u000b\u0005\r#\u0015!C;oG\",7m[3e\u0015\t)\u0005$\u0001\u0006b]:|G/\u0019;j_:L!a\u0012\"\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004J\u0001E\u0005I\u0011\u0001&\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%eU\t1J\u000b\u0002+\u007f!9Q\nAA\u0001\n\u0003r\u0015!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001P!\t\u0001V+D\u0001R\u0015\t\u00116+\u0001\u0003mC:<'\"\u0001+\u0002\t)\fg/Y\u0005\u0003-F\u0013aa\u0015;sS:<\u0007b\u0002-\u0001\u0003\u0003%\t!K\u0001\raJ|G-^2u\u0003JLG/\u001f\u0005\b5\u0002\t\t\u0011\"\u0001\\\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"\u0001X0\u0011\u0005]i\u0016B\u00010\u0019\u0005\r\te.\u001f\u0005\bAf\u000b\t\u00111\u0001+\u0003\rAH%\r\u0005\bE\u0002\t\t\u0011\"\u0011d\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#\u00013\u0011\u0007\u0015DG,D\u0001g\u0015\t9\u0007$\u0001\u0006d_2dWm\u0019;j_:L!!\u001b4\u0003\u0011%#XM]1u_JDqa\u001b\u0001\u0002\u0002\u0013\u0005A.\u0001\u0005dC:,\u0015/^1m)\ti\u0007\u000f\u0005\u0002\u0018]&\u0011q\u000e\u0007\u0002\b\u0005>|G.Z1o\u0011\u001d\u0001'.!AA\u0002qCqA\u001d\u0001\u0002\u0002\u0013\u00053/\u0001\u0005iCND7i\u001c3f)\u0005Q\u0003bB;\u0001\u0003\u0003%\tE^\u0001\ti>\u001cFO]5oOR\tq\nC\u0004y\u0001\u0005\u0005I\u0011I=\u0002\r\u0015\fX/\u00197t)\ti'\u0010C\u0004ao\u0006\u0005\t\u0019\u0001/\b\u000fq\u0014\u0011\u0011!E\u0001{\u0006Y!k\u001d'jcVLG\r\u0012(B!\t\u0019dPB\u0004\u0002\u0005\u0005\u0005\t\u0012A@\u0014\ty\f\t\u0001\b\t\b\u0003\u0007\tIA\t\u00163\u001b\t\t)AC\u0002\u0002\ba\tqA];oi&lW-\u0003\u0003\u0002\f\u0005\u0015!!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8oe!1\u0001G C\u0001\u0003\u001f!\u0012! \u0005\bkz\f\t\u0011\"\u0012w\u0011%\t)B`A\u0001\n\u0003\u000b9\"A\u0003baBd\u0017\u0010F\u00033\u00033\tY\u0002\u0003\u0004!\u0003'\u0001\rA\t\u0005\u0007Q\u0005M\u0001\u0019\u0001\u0016\t\u0013\u0005}a0!A\u0005\u0002\u0006\u0005\u0012aB;oCB\u0004H.\u001f\u000b\u0005\u0003G\ty\u0003E\u0003\u0018\u0003K\tI#C\u0002\u0002(a\u0011aa\u00149uS>t\u0007#B\f\u0002,\tR\u0013bAA\u00171\t1A+\u001e9mKJB\u0011\"!\r\u0002\u001e\u0005\u0005\t\u0019\u0001\u001a\u0002\u0007a$\u0003\u0007C\u0005\u00026y\f\t\u0011\"\u0003\u00028\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\tI\u0004E\u0002Q\u0003wI1!!\u0010R\u0005\u0019y%M[3di\u0002")
public class RsLiquidDNA extends RecipeStatement implements Product, Serializable
{
    private final StackRef st;
    private final int mb;
    
    public static Option<Tuple2<StackRef, Object>> unapply(final RsLiquidDNA x$0) {
        return RsLiquidDNA$.MODULE$.unapply(x$0);
    }
    
    public static RsLiquidDNA apply(final StackRef st, final int mb) {
        return RsLiquidDNA$.MODULE$.apply(st, mb);
    }
    
    public static Function1<Tuple2<StackRef, Object>, RsLiquidDNA> tupled() {
        return (Function1<Tuple2<StackRef, Object>, RsLiquidDNA>)RsLiquidDNA$.MODULE$.tupled();
    }
    
    public static Function1<StackRef, Function1<Object, RsLiquidDNA>> curried() {
        return (Function1<StackRef, Function1<Object, RsLiquidDNA>>)RsLiquidDNA$.MODULE$.curried();
    }
    
    public StackRef st() {
        return this.st;
    }
    
    public int mb() {
        return this.mb;
    }
    
    public RsLiquidDNA copy(final StackRef st, final int mb) {
        return new RsLiquidDNA(st, mb);
    }
    
    public StackRef copy$default$1() {
        return this.st();
    }
    
    public int copy$default$2() {
        return this.mb();
    }
    
    public String productPrefix() {
        return "RsLiquidDNA";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> BoxesRunTime.boxToInteger(this.mb());
            case 0 -> this.st();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsLiquidDNA;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.st())), this.mb()), 2);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsLiquidDNA) {
                final RsLiquidDNA rsLiquidDNA = (RsLiquidDNA)x$1;
                final StackRef st = this.st();
                final StackRef st2 = rsLiquidDNA.st();
                boolean b = false;
                Label_0089: {
                    Label_0088: {
                        if (st == null) {
                            if (st2 != null) {
                                break Label_0088;
                            }
                        }
                        else if (!st.equals(st2)) {
                            break Label_0088;
                        }
                        if (this.mb() == rsLiquidDNA.mb() && rsLiquidDNA.canEqual(this)) {
                            b = true;
                            break Label_0089;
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
    
    public RsLiquidDNA(final StackRef st, final int mb) {
        this.st = st;
        this.mb = mb;
        Product$class.$init$((Product)this);
    }
}
