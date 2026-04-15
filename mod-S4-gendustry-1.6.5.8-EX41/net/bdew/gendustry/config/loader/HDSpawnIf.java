// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import net.bdew.lib.recipes.Condition;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005%b\u0001B\u0001\u0003\u00016\u0011\u0011\u0002\u0013#Ta\u0006<h.\u00134\u000b\u0005\r!\u0011A\u00027pC\u0012,'O\u0003\u0002\u0006\r\u000511m\u001c8gS\u001eT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019R\u0001\u0001\b\u00151m\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007CA\u000b\u0017\u001b\u0005\u0011\u0011BA\f\u0003\u0005AA\u0015N^3EK\u001a\u001cF/\u0019;f[\u0016tG\u000f\u0005\u0002\u00103%\u0011!\u0004\u0005\u0002\b!J|G-^2u!\tyA$\u0003\u0002\u001e!\ta1+\u001a:jC2L'0\u00192mK\"Aq\u0004\u0001BK\u0002\u0013\u0005\u0001%A\u0005d_:$\u0017\u000e^5p]V\t\u0011\u0005\u0005\u0002#O5\t1E\u0003\u0002%K\u00059!/Z2ja\u0016\u001c(B\u0001\u0014\t\u0003\ra\u0017NY\u0005\u0003Q\r\u0012\u0011bQ8oI&$\u0018n\u001c8\t\u0011)\u0002!\u0011#Q\u0001\n\u0005\n!bY8oI&$\u0018n\u001c8!\u0011\u0015a\u0003\u0001\"\u0001.\u0003\u0019a\u0014N\\5u}Q\u0011af\f\t\u0003+\u0001AQaH\u0016A\u0002\u0005Bq!\r\u0001\u0002\u0002\u0013\u0005!'\u0001\u0003d_BLHC\u0001\u00184\u0011\u001dy\u0002\u0007%AA\u0002\u0005Bq!\u000e\u0001\u0012\u0002\u0013\u0005a'\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003]R#!\t\u001d,\u0003e\u0002\"AO \u000e\u0003mR!\u0001P\u001f\u0002\u0013Ut7\r[3dW\u0016$'B\u0001 \u0011\u0003)\tgN\\8uCRLwN\\\u0005\u0003\u0001n\u0012\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001d\u0011\u0005!!A\u0005B\r\u000bQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#\u0001#\u0011\u0005\u0015SU\"\u0001$\u000b\u0005\u001dC\u0015\u0001\u00027b]\u001eT\u0011!S\u0001\u0005U\u00064\u0018-\u0003\u0002L\r\n11\u000b\u001e:j]\u001eDq!\u0014\u0001\u0002\u0002\u0013\u0005a*\u0001\u0007qe>$Wo\u0019;Be&$\u00180F\u0001P!\ty\u0001+\u0003\u0002R!\t\u0019\u0011J\u001c;\t\u000fM\u0003\u0011\u0011!C\u0001)\u0006q\u0001O]8ek\u000e$X\t\\3nK:$HCA+Y!\tya+\u0003\u0002X!\t\u0019\u0011I\\=\t\u000fe\u0013\u0016\u0011!a\u0001\u001f\u0006\u0019\u0001\u0010J\u0019\t\u000fm\u0003\u0011\u0011!C!9\u0006y\u0001O]8ek\u000e$\u0018\n^3sCR|'/F\u0001^!\rq\u0016-V\u0007\u0002?*\u0011\u0001\rE\u0001\u000bG>dG.Z2uS>t\u0017B\u00012`\u0005!IE/\u001a:bi>\u0014\bb\u00023\u0001\u0003\u0003%\t!Z\u0001\tG\u0006tW)];bYR\u0011a-\u001b\t\u0003\u001f\u001dL!\u0001\u001b\t\u0003\u000f\t{w\u000e\\3b]\"9\u0011lYA\u0001\u0002\u0004)\u0006bB6\u0001\u0003\u0003%\t\u0005\\\u0001\tQ\u0006\u001c\bnQ8eKR\tq\nC\u0004o\u0001\u0005\u0005I\u0011I8\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012\u0001\u0012\u0005\bc\u0002\t\t\u0011\"\u0011s\u0003\u0019)\u0017/^1mgR\u0011am\u001d\u0005\b3B\f\t\u00111\u0001V\u000f\u001d)(!!A\t\u0002Y\f\u0011\u0002\u0013#Ta\u0006<h.\u00134\u0011\u0005U9haB\u0001\u0003\u0003\u0003E\t\u0001_\n\u0004of\\\u0002\u0003\u0002>~C9j\u0011a\u001f\u0006\u0003yB\tqA];oi&lW-\u0003\u0002\u007fw\n\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u0019\t\r1:H\u0011AA\u0001)\u00051\bb\u00028x\u0003\u0003%)e\u001c\u0005\n\u0003\u000f9\u0018\u0011!CA\u0003\u0013\tQ!\u00199qYf$2ALA\u0006\u0011\u0019y\u0012Q\u0001a\u0001C!I\u0011qB<\u0002\u0002\u0013\u0005\u0015\u0011C\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\t\u0019\"!\u0007\u0011\t=\t)\"I\u0005\u0004\u0003/\u0001\"AB(qi&|g\u000eC\u0005\u0002\u001c\u00055\u0011\u0011!a\u0001]\u0005\u0019\u0001\u0010\n\u0019\t\u0013\u0005}q/!A\u0005\n\u0005\u0005\u0012a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a\t\u0011\u0007\u0015\u000b)#C\u0002\u0002(\u0019\u0013aa\u00142kK\u000e$\b")
public class HDSpawnIf implements HiveDefStatement, Product, Serializable
{
    private final Condition condition;
    
    public static Option<Condition> unapply(final HDSpawnIf x$0) {
        return HDSpawnIf$.MODULE$.unapply(x$0);
    }
    
    public static HDSpawnIf apply(final Condition condition) {
        return HDSpawnIf$.MODULE$.apply(condition);
    }
    
    public static <A> Function1<Condition, A> andThen(final Function1<HDSpawnIf, A> function1) {
        return (Function1<Condition, A>)HDSpawnIf$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDSpawnIf> compose(final Function1<A, Condition> function1) {
        return (Function1<A, HDSpawnIf>)HDSpawnIf$.MODULE$.compose((Function1)function1);
    }
    
    public Condition condition() {
        return this.condition;
    }
    
    public HDSpawnIf copy(final Condition condition) {
        return new HDSpawnIf(condition);
    }
    
    public Condition copy$default$1() {
        return this.condition();
    }
    
    public String productPrefix() {
        return "HDSpawnIf";
    }
    
    public int productArity() {
        return 1;
    }
    
    public Object productElement(final int x$1) {
        switch (x$1) {
            default: {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            }
            case 0: {
                return this.condition();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDSpawnIf;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof HDSpawnIf) {
                final HDSpawnIf hdSpawnIf = (HDSpawnIf)x$1;
                final Condition condition = this.condition();
                final Condition condition2 = hdSpawnIf.condition();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (condition == null) {
                            if (condition2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!condition.equals(condition2)) {
                            break Label_0076;
                        }
                        if (hdSpawnIf.canEqual(this)) {
                            b = true;
                            break Label_0077;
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
    
    public HDSpawnIf(final Condition condition) {
        this.condition = condition;
        Product$class.$init$((Product)this);
    }
}
