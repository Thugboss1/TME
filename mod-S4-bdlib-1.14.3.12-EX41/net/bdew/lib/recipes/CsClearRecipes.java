// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ua\u0001B\u0001\u0003\u0001.\u0011abQ:DY\u0016\f'OU3dSB,7O\u0003\u0002\u0004\t\u00059!/Z2ja\u0016\u001c(BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001a\u0005\u0003\u0001\u0019A1\u0002CA\u0007\u000f\u001b\u0005\u0011\u0011BA\b\u0003\u0005=\u0019uN\u001c4jON#\u0018\r^3nK:$\bCA\t\u0015\u001b\u0005\u0011\"\"A\n\u0002\u000bM\u001c\u0017\r\\1\n\u0005U\u0011\"a\u0002)s_\u0012,8\r\u001e\t\u0003#]I!\u0001\u0007\n\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011i\u0001!Q3A\u0005\u0002m\t1A]3t+\u0005a\u0002CA\u0007\u001e\u0013\tq\"A\u0001\u0005Ti\u0006\u001c7NU3g\u0011!\u0001\u0003A!E!\u0002\u0013a\u0012\u0001\u0002:fg\u0002BQA\t\u0001\u0005\u0002\r\na\u0001P5oSRtDC\u0001\u0013&!\ti\u0001\u0001C\u0003\u001bC\u0001\u0007A\u0004C\u0004(\u0001\u0005\u0005I\u0011\u0001\u0015\u0002\t\r|\u0007/\u001f\u000b\u0003I%BqA\u0007\u0014\u0011\u0002\u0003\u0007A\u0004C\u0004,\u0001E\u0005I\u0011\u0001\u0017\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\tQF\u000b\u0002\u001d]-\nq\u0006\u0005\u00021k5\t\u0011G\u0003\u00023g\u0005IQO\\2iK\u000e\\W\r\u001a\u0006\u0003iI\t!\"\u00198o_R\fG/[8o\u0013\t1\u0014GA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016Dq\u0001\u000f\u0001\u0002\u0002\u0013\u0005\u0013(A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002uA\u00111\bQ\u0007\u0002y)\u0011QHP\u0001\u0005Y\u0006twMC\u0001@\u0003\u0011Q\u0017M^1\n\u0005\u0005c$AB*ue&tw\rC\u0004D\u0001\u0005\u0005I\u0011\u0001#\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003\u0015\u0003\"!\u0005$\n\u0005\u001d\u0013\"aA%oi\"9\u0011\nAA\u0001\n\u0003Q\u0015A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003\u0017:\u0003\"!\u0005'\n\u00055\u0013\"aA!os\"9q\nSA\u0001\u0002\u0004)\u0015a\u0001=%c!9\u0011\u000bAA\u0001\n\u0003\u0012\u0016a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003M\u00032\u0001V,L\u001b\u0005)&B\u0001,\u0013\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u00031V\u0013\u0001\"\u0013;fe\u0006$xN\u001d\u0005\b5\u0002\t\t\u0011\"\u0001\\\u0003!\u0019\u0017M\\#rk\u0006dGC\u0001/`!\t\tR,\u0003\u0002_%\t9!i\\8mK\u0006t\u0007bB(Z\u0003\u0003\u0005\ra\u0013\u0005\bC\u0002\t\t\u0011\"\u0011c\u0003!A\u0017m\u001d5D_\u0012,G#A#\t\u000f\u0011\u0004\u0011\u0011!C!K\u0006AAo\\*ue&tw\rF\u0001;\u0011\u001d9\u0007!!A\u0005B!\fa!Z9vC2\u001cHC\u0001/j\u0011\u001dye-!AA\u0002-;qa\u001b\u0002\u0002\u0002#\u0005A.\u0001\bDg\u000ecW-\u0019:SK\u000eL\u0007/Z:\u0011\u00055igaB\u0001\u0003\u0003\u0003E\tA\\\n\u0004[>4\u0002\u0003\u00029t9\u0011j\u0011!\u001d\u0006\u0003eJ\tqA];oi&lW-\u0003\u0002uc\n\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u0019\t\u000b\tjG\u0011\u0001<\u0015\u00031Dq\u0001Z7\u0002\u0002\u0013\u0015S\rC\u0004z[\u0006\u0005I\u0011\u0011>\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0005\u0011Z\b\"\u0002\u000ey\u0001\u0004a\u0002bB?n\u0003\u0003%\tI`\u0001\bk:\f\u0007\u000f\u001d7z)\ry\u0018Q\u0001\t\u0005#\u0005\u0005A$C\u0002\u0002\u0004I\u0011aa\u00149uS>t\u0007\u0002CA\u0004y\u0006\u0005\t\u0019\u0001\u0013\u0002\u0007a$\u0003\u0007C\u0005\u0002\f5\f\t\u0011\"\u0003\u0002\u000e\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\ty\u0001E\u0002<\u0003#I1!a\u0005=\u0005\u0019y%M[3di\u0002")
public class CsClearRecipes extends ConfigStatement implements Product, Serializable
{
    private final StackRef res;
    
    public static Option<StackRef> unapply(final CsClearRecipes x$0) {
        return CsClearRecipes$.MODULE$.unapply(x$0);
    }
    
    public static CsClearRecipes apply(final StackRef res) {
        return CsClearRecipes$.MODULE$.apply(res);
    }
    
    public static <A> Function1<StackRef, A> andThen(final Function1<CsClearRecipes, A> function1) {
        return (Function1<StackRef, A>)CsClearRecipes$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, CsClearRecipes> compose(final Function1<A, StackRef> function1) {
        return (Function1<A, CsClearRecipes>)CsClearRecipes$.MODULE$.compose((Function1)function1);
    }
    
    public StackRef res() {
        return this.res;
    }
    
    public CsClearRecipes copy(final StackRef res) {
        return new CsClearRecipes(res);
    }
    
    public StackRef copy$default$1() {
        return this.res();
    }
    
    public String productPrefix() {
        return "CsClearRecipes";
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
                return this.res();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CsClearRecipes;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CsClearRecipes) {
                final CsClearRecipes csClearRecipes = (CsClearRecipes)x$1;
                final StackRef res = this.res();
                final StackRef res2 = csClearRecipes.res();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (res == null) {
                            if (res2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!res.equals(res2)) {
                            break Label_0076;
                        }
                        if (csClearRecipes.canEqual(this)) {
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
    
    public CsClearRecipes(final StackRef res) {
        this.res = res;
        Product$class.$init$((Product)this);
    }
}
