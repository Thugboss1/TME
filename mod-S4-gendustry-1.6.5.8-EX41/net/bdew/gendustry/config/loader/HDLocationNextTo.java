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
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005}a\u0001B\u0001\u0003\u00016\u0011\u0001\u0003\u0013#M_\u000e\fG/[8o\u001d\u0016DH\u000fV8\u000b\u0005\r!\u0011A\u00027pC\u0012,'O\u0003\u0002\u0006\r\u000511m\u001c8gS\u001eT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019R\u0001\u0001\b\u00151m\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007CA\u000b\u0017\u001b\u0005\u0011\u0011BA\f\u0003\u0005AA\u0015N^3EK\u001a\u001cuN\u001c3ji&|g\u000e\u0005\u0002\u00103%\u0011!\u0004\u0005\u0002\b!J|G-^2u!\tyA$\u0003\u0002\u001e!\ta1+\u001a:jC2L'0\u00192mK\"Aq\u0004\u0001BK\u0002\u0013\u0005\u0001%\u0001\u0004cY>\u001c7n]\u000b\u0002CA\u0011QCI\u0005\u0003G\t\u0011aB\u00117pG.4\u0015\u000e\u001c;fe\u0012+g\r\u0003\u0005&\u0001\tE\t\u0015!\u0003\"\u0003\u001d\u0011Gn\\2lg\u0002BQa\n\u0001\u0005\u0002!\na\u0001P5oSRtDCA\u0015+!\t)\u0002\u0001C\u0003 M\u0001\u0007\u0011\u0005C\u0004-\u0001\u0005\u0005I\u0011A\u0017\u0002\t\r|\u0007/\u001f\u000b\u0003S9BqaH\u0016\u0011\u0002\u0003\u0007\u0011\u0005C\u00041\u0001E\u0005I\u0011A\u0019\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\t!G\u000b\u0002\"g-\nA\u0007\u0005\u00026u5\taG\u0003\u00028q\u0005IQO\\2iK\u000e\\W\r\u001a\u0006\u0003sA\t!\"\u00198o_R\fG/[8o\u0013\tYdGA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016Dq!\u0010\u0001\u0002\u0002\u0013\u0005c(A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002\u007fA\u0011\u0001)R\u0007\u0002\u0003*\u0011!iQ\u0001\u0005Y\u0006twMC\u0001E\u0003\u0011Q\u0017M^1\n\u0005\u0019\u000b%AB*ue&tw\rC\u0004I\u0001\u0005\u0005I\u0011A%\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003)\u0003\"aD&\n\u00051\u0003\"aA%oi\"9a\nAA\u0001\n\u0003y\u0015A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003!N\u0003\"aD)\n\u0005I\u0003\"aA!os\"9A+TA\u0001\u0002\u0004Q\u0015a\u0001=%c!9a\u000bAA\u0001\n\u0003:\u0016a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003a\u00032!\u0017/Q\u001b\u0005Q&BA.\u0011\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003;j\u0013\u0001\"\u0013;fe\u0006$xN\u001d\u0005\b?\u0002\t\t\u0011\"\u0001a\u0003!\u0019\u0017M\\#rk\u0006dGCA1e!\ty!-\u0003\u0002d!\t9!i\\8mK\u0006t\u0007b\u0002+_\u0003\u0003\u0005\r\u0001\u0015\u0005\bM\u0002\t\t\u0011\"\u0011h\u0003!A\u0017m\u001d5D_\u0012,G#\u0001&\t\u000f%\u0004\u0011\u0011!C!U\u0006AAo\\*ue&tw\rF\u0001@\u0011\u001da\u0007!!A\u0005B5\fa!Z9vC2\u001cHCA1o\u0011\u001d!6.!AA\u0002A;q\u0001\u001d\u0002\u0002\u0002#\u0005\u0011/\u0001\tI\t2{7-\u0019;j_:tU\r\u001f;U_B\u0011QC\u001d\u0004\b\u0003\t\t\t\u0011#\u0001t'\r\u0011Ho\u0007\t\u0005kb\f\u0013&D\u0001w\u0015\t9\b#A\u0004sk:$\u0018.\\3\n\u0005e4(!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8oc!)qE\u001dC\u0001wR\t\u0011\u000fC\u0004je\u0006\u0005IQ\t6\t\u000fy\u0014\u0018\u0011!CA\u007f\u0006)\u0011\r\u001d9msR\u0019\u0011&!\u0001\t\u000b}i\b\u0019A\u0011\t\u0013\u0005\u0015!/!A\u0005\u0002\u0006\u001d\u0011aB;oCB\u0004H.\u001f\u000b\u0005\u0003\u0013\ty\u0001\u0005\u0003\u0010\u0003\u0017\t\u0013bAA\u0007!\t1q\n\u001d;j_:D\u0011\"!\u0005\u0002\u0004\u0005\u0005\t\u0019A\u0015\u0002\u0007a$\u0003\u0007C\u0005\u0002\u0016I\f\t\u0011\"\u0003\u0002\u0018\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\tI\u0002E\u0002A\u00037I1!!\bB\u0005\u0019y%M[3di\u0002")
public class HDLocationNextTo implements HiveDefCondition, Product, Serializable
{
    private final BlockFilterDef blocks;
    
    public static Option<BlockFilterDef> unapply(final HDLocationNextTo x$0) {
        return HDLocationNextTo$.MODULE$.unapply(x$0);
    }
    
    public static HDLocationNextTo apply(final BlockFilterDef blocks) {
        return HDLocationNextTo$.MODULE$.apply(blocks);
    }
    
    public static <A> Function1<BlockFilterDef, A> andThen(final Function1<HDLocationNextTo, A> function1) {
        return (Function1<BlockFilterDef, A>)HDLocationNextTo$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDLocationNextTo> compose(final Function1<A, BlockFilterDef> function1) {
        return (Function1<A, HDLocationNextTo>)HDLocationNextTo$.MODULE$.compose((Function1)function1);
    }
    
    public BlockFilterDef blocks() {
        return this.blocks;
    }
    
    public HDLocationNextTo copy(final BlockFilterDef blocks) {
        return new HDLocationNextTo(blocks);
    }
    
    public BlockFilterDef copy$default$1() {
        return this.blocks();
    }
    
    public String productPrefix() {
        return "HDLocationNextTo";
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
                return this.blocks();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDLocationNextTo;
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
            if (x$1 instanceof HDLocationNextTo) {
                final HDLocationNextTo hdLocationNextTo = (HDLocationNextTo)x$1;
                final BlockFilterDef blocks = this.blocks();
                final BlockFilterDef blocks2 = hdLocationNextTo.blocks();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (blocks == null) {
                            if (blocks2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!blocks.equals(blocks2)) {
                            break Label_0076;
                        }
                        if (hdLocationNextTo.canEqual(this)) {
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
    
    public HDLocationNextTo(final BlockFilterDef blocks) {
        this.blocks = blocks;
        Product$class.$init$((Product)this);
    }
}
