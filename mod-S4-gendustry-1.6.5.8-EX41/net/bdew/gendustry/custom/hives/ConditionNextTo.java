// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Product$class;
import scala.collection.immutable.List;
import net.minecraft.util.EnumFacing;
import scala.Predef$;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005ea\u0001B\u0001\u0003\u00016\u0011qbQ8oI&$\u0018n\u001c8OKb$Hk\u001c\u0006\u0003\u0007\u0011\tQ\u0001[5wKNT!!\u0002\u0004\u0002\r\r,8\u000f^8n\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0011\u0001aB\u0005\r\u0011\u0005=\u0001R\"\u0001\u0002\n\u0005E\u0011!AE\"p]\u0012LG/[8o\u001d\u0016Lw\r\u001b2pkJ\u0004\"a\u0005\f\u000e\u0003QQ\u0011!F\u0001\u0006g\u000e\fG.Y\u0005\u0003/Q\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u00143%\u0011!\u0004\u0006\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t9\u0001\u0011)\u001a!C\u0001;\u00051!\r\\8dWN,\u0012A\b\t\u0003\u001f}I!\u0001\t\u0002\u0003\u0017\tcwnY6GS2$XM\u001d\u0005\tE\u0001\u0011\t\u0012)A\u0005=\u00059!\r\\8dWN\u0004\u0003\"\u0002\u0013\u0001\t\u0003)\u0013A\u0002\u001fj]&$h\b\u0006\u0002'OA\u0011q\u0002\u0001\u0005\u00069\r\u0002\rA\b\u0005\bS\u0001\t\t\u0011\"\u0001+\u0003\u0011\u0019w\u000e]=\u0015\u0005\u0019Z\u0003b\u0002\u000f)!\u0003\u0005\rA\b\u0005\b[\u0001\t\n\u0011\"\u0001/\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012a\f\u0016\u0003=AZ\u0013!\r\t\u0003e]j\u0011a\r\u0006\u0003iU\n\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005Y\"\u0012AC1o]>$\u0018\r^5p]&\u0011\u0001h\r\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007b\u0002\u001e\u0001\u0003\u0003%\teO\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0003q\u0002\"!\u0010\"\u000e\u0003yR!a\u0010!\u0002\t1\fgn\u001a\u0006\u0002\u0003\u0006!!.\u0019<b\u0013\t\u0019eH\u0001\u0004TiJLgn\u001a\u0005\b\u000b\u0002\t\t\u0011\"\u0001G\u00031\u0001(o\u001c3vGR\f%/\u001b;z+\u00059\u0005CA\nI\u0013\tIECA\u0002J]RDqa\u0013\u0001\u0002\u0002\u0013\u0005A*\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u00055\u0003\u0006CA\nO\u0013\tyECA\u0002B]fDq!\u0015&\u0002\u0002\u0003\u0007q)A\u0002yIEBqa\u0015\u0001\u0002\u0002\u0013\u0005C+A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u0005)\u0006c\u0001,Z\u001b6\tqK\u0003\u0002Y)\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005i;&\u0001C%uKJ\fGo\u001c:\t\u000fq\u0003\u0011\u0011!C\u0001;\u0006A1-\u00198FcV\fG\u000e\u0006\u0002_CB\u00111cX\u0005\u0003AR\u0011qAQ8pY\u0016\fg\u000eC\u0004R7\u0006\u0005\t\u0019A'\t\u000f\r\u0004\u0011\u0011!C!I\u0006A\u0001.Y:i\u0007>$W\rF\u0001H\u0011\u001d1\u0007!!A\u0005B\u001d\f\u0001\u0002^8TiJLgn\u001a\u000b\u0002y!9\u0011\u000eAA\u0001\n\u0003R\u0017AB3rk\u0006d7\u000f\u0006\u0002_W\"9\u0011\u000b[A\u0001\u0002\u0004iuaB7\u0003\u0003\u0003E\tA\\\u0001\u0010\u0007>tG-\u001b;j_:tU\r\u001f;U_B\u0011qb\u001c\u0004\b\u0003\t\t\t\u0011#\u0001q'\ry\u0017\u000f\u0007\t\u0005eVtb%D\u0001t\u0015\t!H#A\u0004sk:$\u0018.\\3\n\u0005Y\u001c(!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8oc!)Ae\u001cC\u0001qR\ta\u000eC\u0004g_\u0006\u0005IQI4\t\u000fm|\u0017\u0011!CAy\u0006)\u0011\r\u001d9msR\u0011a% \u0005\u00069i\u0004\rA\b\u0005\t\u007f>\f\t\u0011\"!\u0002\u0002\u00059QO\\1qa2LH\u0003BA\u0002\u0003\u0013\u0001BaEA\u0003=%\u0019\u0011q\u0001\u000b\u0003\r=\u0003H/[8o\u0011!\tYA`A\u0001\u0002\u00041\u0013a\u0001=%a!I\u0011qB8\u0002\u0002\u0013%\u0011\u0011C\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002\u0014A\u0019Q(!\u0006\n\u0007\u0005]aH\u0001\u0004PE*,7\r\u001e")
public class ConditionNextTo extends ConditionNeighbour implements Product, Serializable
{
    private final BlockFilter blocks;
    
    public static Option<BlockFilter> unapply(final ConditionNextTo x$0) {
        return ConditionNextTo$.MODULE$.unapply(x$0);
    }
    
    public static ConditionNextTo apply(final BlockFilter blocks) {
        return ConditionNextTo$.MODULE$.apply(blocks);
    }
    
    public static <A> Function1<BlockFilter, A> andThen(final Function1<ConditionNextTo, A> function1) {
        return (Function1<BlockFilter, A>)ConditionNextTo$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, ConditionNextTo> compose(final Function1<A, BlockFilter> function1) {
        return (Function1<A, ConditionNextTo>)ConditionNextTo$.MODULE$.compose((Function1)function1);
    }
    
    public BlockFilter blocks() {
        return this.blocks;
    }
    
    public ConditionNextTo copy(final BlockFilter blocks) {
        return new ConditionNextTo(blocks);
    }
    
    public BlockFilter copy$default$1() {
        return this.blocks();
    }
    
    public String productPrefix() {
        return "ConditionNextTo";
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
        return x$1 instanceof ConditionNextTo;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof ConditionNextTo) {
                final ConditionNextTo conditionNextTo = (ConditionNextTo)x$1;
                final BlockFilter blocks = this.blocks();
                final BlockFilter blocks2 = conditionNextTo.blocks();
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
                        if (conditionNextTo.canEqual(this)) {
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
    
    public ConditionNextTo(final BlockFilter blocks) {
        super(this.blocks = blocks, "Next To", (List<EnumFacing>)Predef$.MODULE$.refArrayOps((Object[])EnumFacing.field_176754_o).toList());
        Product$class.$init$((Product)this);
    }
}
