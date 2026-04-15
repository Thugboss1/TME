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
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ua\u0001B\u0001\u0003\u0001.\u0011!b\u0015;bG.l\u0015m\u0019:p\u0015\t\u0019A!A\u0004sK\u000eL\u0007/Z:\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\u0011\u0001A\u0002\u0005\f\u0011\u00055qQ\"\u0001\u0002\n\u0005=\u0011!\u0001C*uC\u000e\\'+\u001a4\u0011\u0005E!R\"\u0001\n\u000b\u0003M\tQa]2bY\u0006L!!\u0006\n\u0003\u000fA\u0013x\u000eZ;diB\u0011\u0011cF\u0005\u00031I\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001B\u0007\u0001\u0003\u0016\u0004%\taG\u0001\u0003S\u0012,\u0012\u0001\b\t\u0003#uI!A\b\n\u0003\t\rC\u0017M\u001d\u0005\tA\u0001\u0011\t\u0012)A\u00059\u0005\u0019\u0011\u000e\u001a\u0011\t\u000b\t\u0002A\u0011A\u0012\u0002\rqJg.\u001b;?)\t!S\u0005\u0005\u0002\u000e\u0001!)!$\ta\u00019!9q\u0005AA\u0001\n\u0003A\u0013\u0001B2paf$\"\u0001J\u0015\t\u000fi1\u0003\u0013!a\u00019!91\u0006AI\u0001\n\u0003a\u0013AD2paf$C-\u001a4bk2$H%M\u000b\u0002[)\u0012ADL\u0016\u0002_A\u0011\u0001'N\u0007\u0002c)\u0011!gM\u0001\nk:\u001c\u0007.Z2lK\u0012T!\u0001\u000e\n\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u00027c\t\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000fa\u0002\u0011\u0011!C!s\u0005i\u0001O]8ek\u000e$\bK]3gSb,\u0012A\u000f\t\u0003w\u0001k\u0011\u0001\u0010\u0006\u0003{y\nA\u0001\\1oO*\tq(\u0001\u0003kCZ\f\u0017BA!=\u0005\u0019\u0019FO]5oO\"91\tAA\u0001\n\u0003!\u0015\u0001\u00049s_\u0012,8\r^!sSRLX#A#\u0011\u0005E1\u0015BA$\u0013\u0005\rIe\u000e\u001e\u0005\b\u0013\u0002\t\t\u0011\"\u0001K\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"a\u0013(\u0011\u0005Ea\u0015BA'\u0013\u0005\r\te.\u001f\u0005\b\u001f\"\u000b\t\u00111\u0001F\u0003\rAH%\r\u0005\b#\u0002\t\t\u0011\"\u0011S\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#A*\u0011\u0007Q;6*D\u0001V\u0015\t1&#\u0001\u0006d_2dWm\u0019;j_:L!\u0001W+\u0003\u0011%#XM]1u_JDqA\u0017\u0001\u0002\u0002\u0013\u00051,\u0001\u0005dC:,\u0015/^1m)\tav\f\u0005\u0002\u0012;&\u0011aL\u0005\u0002\b\u0005>|G.Z1o\u0011\u001dy\u0015,!AA\u0002-Cq!\u0019\u0001\u0002\u0002\u0013\u0005#-\u0001\u0005iCND7i\u001c3f)\u0005)\u0005b\u00023\u0001\u0003\u0003%\t%Z\u0001\ti>\u001cFO]5oOR\t!\bC\u0004h\u0001\u0005\u0005I\u0011\t5\u0002\r\u0015\fX/\u00197t)\ta\u0016\u000eC\u0004PM\u0006\u0005\t\u0019A&\b\u000f-\u0014\u0011\u0011!E\u0001Y\u0006Q1\u000b^1dW6\u000b7M]8\u0011\u00055igaB\u0001\u0003\u0003\u0003E\tA\\\n\u0004[>4\u0002\u0003\u00029t9\u0011j\u0011!\u001d\u0006\u0003eJ\tqA];oi&lW-\u0003\u0002uc\n\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u0019\t\u000b\tjG\u0011\u0001<\u0015\u00031Dq\u0001Z7\u0002\u0002\u0013\u0015S\rC\u0004z[\u0006\u0005I\u0011\u0011>\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0005\u0011Z\b\"\u0002\u000ey\u0001\u0004a\u0002bB?n\u0003\u0003%\tI`\u0001\bk:\f\u0007\u000f\u001d7z)\ry\u0018Q\u0001\t\u0005#\u0005\u0005A$C\u0002\u0002\u0004I\u0011aa\u00149uS>t\u0007\u0002CA\u0004y\u0006\u0005\t\u0019\u0001\u0013\u0002\u0007a$\u0003\u0007C\u0005\u0002\f5\f\t\u0011\"\u0003\u0002\u000e\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\ty\u0001E\u0002<\u0003#I1!a\u0005=\u0005\u0019y%M[3di\u0002")
public class StackMacro extends StackRef implements Product, Serializable
{
    private final char id;
    
    public static Option<Object> unapply(final StackMacro x$0) {
        return StackMacro$.MODULE$.unapply(x$0);
    }
    
    public static StackMacro apply(final char id) {
        return StackMacro$.MODULE$.apply(id);
    }
    
    public static <A> Function1<Object, A> andThen(final Function1<StackMacro, A> function1) {
        return (Function1<Object, A>)StackMacro$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, StackMacro> compose(final Function1<A, Object> function1) {
        return (Function1<A, StackMacro>)StackMacro$.MODULE$.compose((Function1)function1);
    }
    
    public char id() {
        return this.id;
    }
    
    public StackMacro copy(final char id) {
        return new StackMacro(id);
    }
    
    public char copy$default$1() {
        return this.id();
    }
    
    public String productPrefix() {
        return "StackMacro";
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
                return BoxesRunTime.boxToCharacter(this.id());
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof StackMacro;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(-889275714, (int)this.id()), 1);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof StackMacro) {
                final StackMacro stackMacro = (StackMacro)x$1;
                if (this.id() == stackMacro.id() && stackMacro.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public StackMacro(final char id) {
        this.id = id;
        Product$class.$init$((Product)this);
    }
}
