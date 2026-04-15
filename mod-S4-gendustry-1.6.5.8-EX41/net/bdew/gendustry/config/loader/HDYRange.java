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
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005=b\u0001B\u0001\u0003\u00016\u0011\u0001\u0002\u0013#Z%\u0006tw-\u001a\u0006\u0003\u0007\u0011\ta\u0001\\8bI\u0016\u0014(BA\u0003\u0007\u0003\u0019\u0019wN\u001c4jO*\u0011q\u0001C\u0001\nO\u0016tG-^:uefT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M)\u0001A\u0004\u000b\u00197A\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001a\u0004\"!\u0006\f\u000e\u0003\tI!a\u0006\u0002\u0003!!Kg/\u001a#fMN#\u0018\r^3nK:$\bCA\b\u001a\u0013\tQ\u0002CA\u0004Qe>$Wo\u0019;\u0011\u0005=a\u0012BA\u000f\u0011\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!y\u0002A!f\u0001\n\u0003\u0001\u0013aA7j]V\t\u0011\u0005\u0005\u0002\u0010E%\u00111\u0005\u0005\u0002\u0004\u0013:$\b\u0002C\u0013\u0001\u0005#\u0005\u000b\u0011B\u0011\u0002\t5Lg\u000e\t\u0005\tO\u0001\u0011)\u001a!C\u0001A\u0005\u0019Q.\u0019=\t\u0011%\u0002!\u0011#Q\u0001\n\u0005\nA!\\1yA!)1\u0006\u0001C\u0001Y\u00051A(\u001b8jiz\"2!\f\u00180!\t)\u0002\u0001C\u0003 U\u0001\u0007\u0011\u0005C\u0003(U\u0001\u0007\u0011\u0005C\u00042\u0001\u0005\u0005I\u0011\u0001\u001a\u0002\t\r|\u0007/\u001f\u000b\u0004[M\"\u0004bB\u00101!\u0003\u0005\r!\t\u0005\bOA\u0002\n\u00111\u0001\"\u0011\u001d1\u0004!%A\u0005\u0002]\nabY8qs\u0012\"WMZ1vYR$\u0013'F\u00019U\t\t\u0013hK\u0001;!\tY\u0004)D\u0001=\u0015\tid(A\u0005v]\u000eDWmY6fI*\u0011q\bE\u0001\u000bC:tw\u000e^1uS>t\u0017BA!=\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b\u0007\u0002\t\n\u0011\"\u00018\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIIBq!\u0012\u0001\u0002\u0002\u0013\u0005c)A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002\u000fB\u0011\u0001*T\u0007\u0002\u0013*\u0011!jS\u0001\u0005Y\u0006twMC\u0001M\u0003\u0011Q\u0017M^1\n\u00059K%AB*ue&tw\rC\u0004Q\u0001\u0005\u0005I\u0011\u0001\u0011\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\t\u000fI\u0003\u0011\u0011!C\u0001'\u0006q\u0001O]8ek\u000e$X\t\\3nK:$HC\u0001+X!\tyQ+\u0003\u0002W!\t\u0019\u0011I\\=\t\u000fa\u000b\u0016\u0011!a\u0001C\u0005\u0019\u0001\u0010J\u0019\t\u000fi\u0003\u0011\u0011!C!7\u0006y\u0001O]8ek\u000e$\u0018\n^3sCR|'/F\u0001]!\ri\u0006\rV\u0007\u0002=*\u0011q\fE\u0001\u000bG>dG.Z2uS>t\u0017BA1_\u0005!IE/\u001a:bi>\u0014\bbB2\u0001\u0003\u0003%\t\u0001Z\u0001\tG\u0006tW)];bYR\u0011Q\r\u001b\t\u0003\u001f\u0019L!a\u001a\t\u0003\u000f\t{w\u000e\\3b]\"9\u0001LYA\u0001\u0002\u0004!\u0006b\u00026\u0001\u0003\u0003%\te[\u0001\tQ\u0006\u001c\bnQ8eKR\t\u0011\u0005C\u0004n\u0001\u0005\u0005I\u0011\t8\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012a\u0012\u0005\ba\u0002\t\t\u0011\"\u0011r\u0003\u0019)\u0017/^1mgR\u0011QM\u001d\u0005\b1>\f\t\u00111\u0001U\u000f\u001d!(!!A\t\u0002U\f\u0001\u0002\u0013#Z%\u0006tw-\u001a\t\u0003+Y4q!\u0001\u0002\u0002\u0002#\u0005qoE\u0002wqn\u0001R!\u001f?\"C5j\u0011A\u001f\u0006\u0003wB\tqA];oi&lW-\u0003\u0002~u\n\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\u001c\u001a\t\u000b-2H\u0011A@\u0015\u0003UDq!\u001c<\u0002\u0002\u0013\u0015c\u000eC\u0005\u0002\u0006Y\f\t\u0011\"!\u0002\b\u0005)\u0011\r\u001d9msR)Q&!\u0003\u0002\f!1q$a\u0001A\u0002\u0005BaaJA\u0002\u0001\u0004\t\u0003\"CA\bm\u0006\u0005I\u0011QA\t\u0003\u001d)h.\u00199qYf$B!a\u0005\u0002 A)q\"!\u0006\u0002\u001a%\u0019\u0011q\u0003\t\u0003\r=\u0003H/[8o!\u0015y\u00111D\u0011\"\u0013\r\ti\u0002\u0005\u0002\u0007)V\u0004H.\u001a\u001a\t\u0013\u0005\u0005\u0012QBA\u0001\u0002\u0004i\u0013a\u0001=%a!I\u0011Q\u0005<\u0002\u0002\u0013%\u0011qE\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002*A\u0019\u0001*a\u000b\n\u0007\u00055\u0012J\u0001\u0004PE*,7\r\u001e")
public class HDYRange implements HiveDefStatement, Product, Serializable
{
    private final int min;
    private final int max;
    
    public static Option<Tuple2<Object, Object>> unapply(final HDYRange x$0) {
        return HDYRange$.MODULE$.unapply(x$0);
    }
    
    public static HDYRange apply(final int min, final int max) {
        return HDYRange$.MODULE$.apply(min, max);
    }
    
    public static Function1<Tuple2<Object, Object>, HDYRange> tupled() {
        return (Function1<Tuple2<Object, Object>, HDYRange>)HDYRange$.MODULE$.tupled();
    }
    
    public static Function1<Object, Function1<Object, HDYRange>> curried() {
        return (Function1<Object, Function1<Object, HDYRange>>)HDYRange$.MODULE$.curried();
    }
    
    public int min() {
        return this.min;
    }
    
    public int max() {
        return this.max;
    }
    
    public HDYRange copy(final int min, final int max) {
        return new HDYRange(min, max);
    }
    
    public int copy$default$1() {
        return this.min();
    }
    
    public int copy$default$2() {
        return this.max();
    }
    
    public String productPrefix() {
        return "HDYRange";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> BoxesRunTime.boxToInteger(this.max());
            case 0 -> BoxesRunTime.boxToInteger(this.min());
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDYRange;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, this.min()), this.max()), 2);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof HDYRange) {
                final HDYRange hdyRange = (HDYRange)x$1;
                if (this.min() == hdyRange.min() && this.max() == hdyRange.max() && hdyRange.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public HDYRange(final int min, final int max) {
        this.min = min;
        this.max = max;
        Product$class.$init$((Product)this);
    }
}
