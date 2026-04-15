// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Product$class;
import scala.collection.immutable.List;
import scala.collection.Seq;
import net.minecraft.util.EnumFacing;
import scala.Predef$;
import scala.collection.immutable.List$;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005ea\u0001B\u0001\u0003\u00016\u0011abQ8oI&$\u0018n\u001c8BE>4XM\u0003\u0002\u0004\t\u0005)\u0001.\u001b<fg*\u0011QAB\u0001\u0007GV\u001cHo\\7\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\t\u0001q!\u0003\u0007\t\u0003\u001fAi\u0011AA\u0005\u0003#\t\u0011!cQ8oI&$\u0018n\u001c8OK&<\u0007NY8veB\u00111CF\u0007\u0002))\tQ#A\u0003tG\u0006d\u0017-\u0003\u0002\u0018)\t9\u0001K]8ek\u000e$\bCA\n\u001a\u0013\tQBC\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001d\u0001\tU\r\u0011\"\u0001\u001e\u0003\u0019\u0011Gn\\2lgV\ta\u0004\u0005\u0002\u0010?%\u0011\u0001E\u0001\u0002\f\u00052|7m\u001b$jYR,'\u000f\u0003\u0005#\u0001\tE\t\u0015!\u0003\u001f\u0003\u001d\u0011Gn\\2lg\u0002BQ\u0001\n\u0001\u0005\u0002\u0015\na\u0001P5oSRtDC\u0001\u0014(!\ty\u0001\u0001C\u0003\u001dG\u0001\u0007a\u0004C\u0004*\u0001\u0005\u0005I\u0011\u0001\u0016\u0002\t\r|\u0007/\u001f\u000b\u0003M-Bq\u0001\b\u0015\u0011\u0002\u0003\u0007a\u0004C\u0004.\u0001E\u0005I\u0011\u0001\u0018\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\tqF\u000b\u0002\u001fa-\n\u0011\u0007\u0005\u00023o5\t1G\u0003\u00025k\u0005IQO\\2iK\u000e\\W\r\u001a\u0006\u0003mQ\t!\"\u00198o_R\fG/[8o\u0013\tA4GA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016DqA\u000f\u0001\u0002\u0002\u0013\u00053(A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002yA\u0011QHQ\u0007\u0002})\u0011q\bQ\u0001\u0005Y\u0006twMC\u0001B\u0003\u0011Q\u0017M^1\n\u0005\rs$AB*ue&tw\rC\u0004F\u0001\u0005\u0005I\u0011\u0001$\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003\u001d\u0003\"a\u0005%\n\u0005%#\"aA%oi\"91\nAA\u0001\n\u0003a\u0015A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003\u001bB\u0003\"a\u0005(\n\u0005=#\"aA!os\"9\u0011KSA\u0001\u0002\u00049\u0015a\u0001=%c!91\u000bAA\u0001\n\u0003\"\u0016a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003U\u00032AV-N\u001b\u00059&B\u0001-\u0015\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u00035^\u0013\u0001\"\u0013;fe\u0006$xN\u001d\u0005\b9\u0002\t\t\u0011\"\u0001^\u0003!\u0019\u0017M\\#rk\u0006dGC\u00010b!\t\u0019r,\u0003\u0002a)\t9!i\\8mK\u0006t\u0007bB)\\\u0003\u0003\u0005\r!\u0014\u0005\bG\u0002\t\t\u0011\"\u0011e\u0003!A\u0017m\u001d5D_\u0012,G#A$\t\u000f\u0019\u0004\u0011\u0011!C!O\u0006AAo\\*ue&tw\rF\u0001=\u0011\u001dI\u0007!!A\u0005B)\fa!Z9vC2\u001cHC\u00010l\u0011\u001d\t\u0006.!AA\u00025;q!\u001c\u0002\u0002\u0002#\u0005a.\u0001\bD_:$\u0017\u000e^5p]\u0006\u0013wN^3\u0011\u0005=ygaB\u0001\u0003\u0003\u0003E\t\u0001]\n\u0004_FD\u0002\u0003\u0002:v=\u0019j\u0011a\u001d\u0006\u0003iR\tqA];oi&lW-\u0003\u0002wg\n\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u0019\t\u000b\u0011zG\u0011\u0001=\u0015\u00039DqAZ8\u0002\u0002\u0013\u0015s\rC\u0004|_\u0006\u0005I\u0011\u0011?\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0005\u0019j\b\"\u0002\u000f{\u0001\u0004q\u0002\u0002C@p\u0003\u0003%\t)!\u0001\u0002\u000fUt\u0017\r\u001d9msR!\u00111AA\u0005!\u0011\u0019\u0012Q\u0001\u0010\n\u0007\u0005\u001dAC\u0001\u0004PaRLwN\u001c\u0005\t\u0003\u0017q\u0018\u0011!a\u0001M\u0005\u0019\u0001\u0010\n\u0019\t\u0013\u0005=q.!A\u0005\n\u0005E\u0011a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a\u0005\u0011\u0007u\n)\"C\u0002\u0002\u0018y\u0012aa\u00142kK\u000e$\b")
public class ConditionAbove extends ConditionNeighbour implements Product, Serializable
{
    private final BlockFilter blocks;
    
    public static Option<BlockFilter> unapply(final ConditionAbove x$0) {
        return ConditionAbove$.MODULE$.unapply(x$0);
    }
    
    public static ConditionAbove apply(final BlockFilter blocks) {
        return ConditionAbove$.MODULE$.apply(blocks);
    }
    
    public static <A> Function1<BlockFilter, A> andThen(final Function1<ConditionAbove, A> function1) {
        return (Function1<BlockFilter, A>)ConditionAbove$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, ConditionAbove> compose(final Function1<A, BlockFilter> function1) {
        return (Function1<A, ConditionAbove>)ConditionAbove$.MODULE$.compose((Function1)function1);
    }
    
    public BlockFilter blocks() {
        return this.blocks;
    }
    
    public ConditionAbove copy(final BlockFilter blocks) {
        return new ConditionAbove(blocks);
    }
    
    public BlockFilter copy$default$1() {
        return this.blocks();
    }
    
    public String productPrefix() {
        return "ConditionAbove";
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
        return x$1 instanceof ConditionAbove;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof ConditionAbove) {
                final ConditionAbove conditionAbove = (ConditionAbove)x$1;
                final BlockFilter blocks = this.blocks();
                final BlockFilter blocks2 = conditionAbove.blocks();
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
                        if (conditionAbove.canEqual(this)) {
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
    
    public ConditionAbove(final BlockFilter blocks) {
        super(this.blocks = blocks, "Above", (List<EnumFacing>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new EnumFacing[] { EnumFacing.DOWN })));
        Product$class.$init$((Product)this);
    }
}
