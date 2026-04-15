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

@ScalaSignature(bytes = "\u0006\u0001\u0005}b\u0001B\u0001\u0003\u00016\u0011\u0011BU:NkR\fw-\u001a8\u000b\u0005\r!\u0011A\u00027pC\u0012,'O\u0003\u0002\u0006\r\u000511m\u001c8gS\u001eT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\b\u00179A\u0011q\u0002F\u0007\u0002!)\u0011\u0011CE\u0001\be\u0016\u001c\u0017\u000e]3t\u0015\t\u0019\u0002\"A\u0002mS\nL!!\u0006\t\u0003\u001fI+7-\u001b9f'R\fG/Z7f]R\u0004\"a\u0006\u000e\u000e\u0003aQ\u0011!G\u0001\u0006g\u000e\fG.Y\u0005\u00037a\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u0018;%\u0011a\u0004\u0007\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\tA\u0001\u0011)\u001a!C\u0001C\u0005\u00111\u000f^\u000b\u0002EA\u0011qbI\u0005\u0003IA\u0011\u0001b\u0015;bG.\u0014VM\u001a\u0005\tM\u0001\u0011\t\u0012)A\u0005E\u0005\u00191\u000f\u001e\u0011\t\u0011!\u0002!Q3A\u0005\u0002%\n!!\u001c2\u0016\u0003)\u0002\"aF\u0016\n\u00051B\"aA%oi\"Aa\u0006\u0001B\tB\u0003%!&A\u0002nE\u0002BQ\u0001\r\u0001\u0005\u0002E\na\u0001P5oSRtDc\u0001\u001a5kA\u00111\u0007A\u0007\u0002\u0005!)\u0001e\fa\u0001E!)\u0001f\fa\u0001U!9q\u0007AA\u0001\n\u0003A\u0014\u0001B2paf$2AM\u001d;\u0011\u001d\u0001c\u0007%AA\u0002\tBq\u0001\u000b\u001c\u0011\u0002\u0003\u0007!\u0006C\u0004=\u0001E\u0005I\u0011A\u001f\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\taH\u000b\u0002#\u007f-\n\u0001\t\u0005\u0002B\r6\t!I\u0003\u0002D\t\u0006IQO\\2iK\u000e\\W\r\u001a\u0006\u0003\u000bb\t!\"\u00198o_R\fG/[8o\u0013\t9%IA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016Dq!\u0013\u0001\u0012\u0002\u0013\u0005!*\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001a\u0016\u0003-S#AK \t\u000f5\u0003\u0011\u0011!C!\u001d\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012a\u0014\t\u0003!Vk\u0011!\u0015\u0006\u0003%N\u000bA\u0001\\1oO*\tA+\u0001\u0003kCZ\f\u0017B\u0001,R\u0005\u0019\u0019FO]5oO\"9\u0001\fAA\u0001\n\u0003I\u0013\u0001\u00049s_\u0012,8\r^!sSRL\bb\u0002.\u0001\u0003\u0003%\taW\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\tav\f\u0005\u0002\u0018;&\u0011a\f\u0007\u0002\u0004\u0003:L\bb\u00021Z\u0003\u0003\u0005\rAK\u0001\u0004q\u0012\n\u0004b\u00022\u0001\u0003\u0003%\teY\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\tA\rE\u0002fQrk\u0011A\u001a\u0006\u0003Ob\t!bY8mY\u0016\u001cG/[8o\u0013\tIgM\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001dY\u0007!!A\u0005\u00021\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003[B\u0004\"a\u00068\n\u0005=D\"a\u0002\"p_2,\u0017M\u001c\u0005\bA*\f\t\u00111\u0001]\u0011\u001d\u0011\b!!A\u0005BM\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002U!9Q\u000fAA\u0001\n\u00032\u0018\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003=Cq\u0001\u001f\u0001\u0002\u0002\u0013\u0005\u00130\u0001\u0004fcV\fGn\u001d\u000b\u0003[jDq\u0001Y<\u0002\u0002\u0003\u0007AlB\u0004}\u0005\u0005\u0005\t\u0012A?\u0002\u0013I\u001bX*\u001e;bO\u0016t\u0007CA\u001a\u007f\r\u001d\t!!!A\t\u0002}\u001cBA`A\u00019A9\u00111AA\u0005E)\u0012TBAA\u0003\u0015\r\t9\u0001G\u0001\beVtG/[7f\u0013\u0011\tY!!\u0002\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t'\u0007\u0003\u00041}\u0012\u0005\u0011q\u0002\u000b\u0002{\"9QO`A\u0001\n\u000b2\b\"CA\u000b}\u0006\u0005I\u0011QA\f\u0003\u0015\t\u0007\u000f\u001d7z)\u0015\u0011\u0014\u0011DA\u000e\u0011\u0019\u0001\u00131\u0003a\u0001E!1\u0001&a\u0005A\u0002)B\u0011\"a\b\u007f\u0003\u0003%\t)!\t\u0002\u000fUt\u0017\r\u001d9msR!\u00111EA\u0018!\u00159\u0012QEA\u0015\u0013\r\t9\u0003\u0007\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u000b]\tYC\t\u0016\n\u0007\u00055\u0002D\u0001\u0004UkBdWM\r\u0005\n\u0003c\ti\"!AA\u0002I\n1\u0001\u001f\u00131\u0011%\t)D`A\u0001\n\u0013\t9$A\u0006sK\u0006$'+Z:pYZ,GCAA\u001d!\r\u0001\u00161H\u0005\u0004\u0003{\t&AB(cU\u0016\u001cG\u000f")
public class RsMutagen extends RecipeStatement implements Product, Serializable
{
    private final StackRef st;
    private final int mb;
    
    public static Option<Tuple2<StackRef, Object>> unapply(final RsMutagen x$0) {
        return RsMutagen$.MODULE$.unapply(x$0);
    }
    
    public static RsMutagen apply(final StackRef st, final int mb) {
        return RsMutagen$.MODULE$.apply(st, mb);
    }
    
    public static Function1<Tuple2<StackRef, Object>, RsMutagen> tupled() {
        return (Function1<Tuple2<StackRef, Object>, RsMutagen>)RsMutagen$.MODULE$.tupled();
    }
    
    public static Function1<StackRef, Function1<Object, RsMutagen>> curried() {
        return (Function1<StackRef, Function1<Object, RsMutagen>>)RsMutagen$.MODULE$.curried();
    }
    
    public StackRef st() {
        return this.st;
    }
    
    public int mb() {
        return this.mb;
    }
    
    public RsMutagen copy(final StackRef st, final int mb) {
        return new RsMutagen(st, mb);
    }
    
    public StackRef copy$default$1() {
        return this.st();
    }
    
    public int copy$default$2() {
        return this.mb();
    }
    
    public String productPrefix() {
        return "RsMutagen";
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
        return x$1 instanceof RsMutagen;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.st())), this.mb()), 2);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsMutagen) {
                final RsMutagen rsMutagen = (RsMutagen)x$1;
                final StackRef st = this.st();
                final StackRef st2 = rsMutagen.st();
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
                        if (this.mb() == rsMutagen.mb() && rsMutagen.canEqual(this)) {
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
    
    public RsMutagen(final StackRef st, final int mb) {
        this.st = st;
        this.mb = mb;
        Product$class.$init$((Product)this);
    }
}
