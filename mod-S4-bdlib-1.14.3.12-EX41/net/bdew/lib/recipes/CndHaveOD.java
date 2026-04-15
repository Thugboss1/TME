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

@ScalaSignature(bytes = "\u0006\u0001\u0005ma\u0001B\u0001\u0003\u0001.\u0011\u0011b\u00118e\u0011\u00064Xm\u0014#\u000b\u0005\r!\u0011a\u0002:fG&\u0004Xm\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\t\u0001a\u0001C\u0006\t\u0003\u001b9i\u0011AA\u0005\u0003\u001f\t\u0011\u0011bQ8oI&$\u0018n\u001c8\u0011\u0005E!R\"\u0001\n\u000b\u0003M\tQa]2bY\u0006L!!\u0006\n\u0003\u000fA\u0013x\u000eZ;diB\u0011\u0011cF\u0005\u00031I\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001B\u0007\u0001\u0003\u0016\u0004%\taG\u0001\u0003_\u0012,\u0012\u0001\b\t\u0003;\u0001r!!\u0005\u0010\n\u0005}\u0011\u0012A\u0002)sK\u0012,g-\u0003\u0002\"E\t11\u000b\u001e:j]\u001eT!a\b\n\t\u0011\u0011\u0002!\u0011#Q\u0001\nq\t1a\u001c3!\u0011\u00151\u0003\u0001\"\u0001(\u0003\u0019a\u0014N\\5u}Q\u0011\u0001&\u000b\t\u0003\u001b\u0001AQAG\u0013A\u0002qAqa\u000b\u0001\u0002\u0002\u0013\u0005A&\u0001\u0003d_BLHC\u0001\u0015.\u0011\u001dQ\"\u0006%AA\u0002qAqa\f\u0001\u0012\u0002\u0013\u0005\u0001'\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003ER#\u0001\b\u001a,\u0003M\u0002\"\u0001N\u001d\u000e\u0003UR!AN\u001c\u0002\u0013Ut7\r[3dW\u0016$'B\u0001\u001d\u0013\u0003)\tgN\\8uCRLwN\\\u0005\u0003uU\u0012\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001da\u0004!!A\u0005Bu\nQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#\u0001 \u0011\u0005}\"U\"\u0001!\u000b\u0005\u0005\u0013\u0015\u0001\u00027b]\u001eT\u0011aQ\u0001\u0005U\u00064\u0018-\u0003\u0002\"\u0001\"9a\tAA\u0001\n\u00039\u0015\u0001\u00049s_\u0012,8\r^!sSRLX#\u0001%\u0011\u0005EI\u0015B\u0001&\u0013\u0005\rIe\u000e\u001e\u0005\b\u0019\u0002\t\t\u0011\"\u0001N\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"AT)\u0011\u0005Ey\u0015B\u0001)\u0013\u0005\r\te.\u001f\u0005\b%.\u000b\t\u00111\u0001I\u0003\rAH%\r\u0005\b)\u0002\t\t\u0011\"\u0011V\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#\u0001,\u0011\u0007]Sf*D\u0001Y\u0015\tI&#\u0001\u0006d_2dWm\u0019;j_:L!a\u0017-\u0003\u0011%#XM]1u_JDq!\u0018\u0001\u0002\u0002\u0013\u0005a,\u0001\u0005dC:,\u0015/^1m)\ty&\r\u0005\u0002\u0012A&\u0011\u0011M\u0005\u0002\b\u0005>|G.Z1o\u0011\u001d\u0011F,!AA\u00029Cq\u0001\u001a\u0001\u0002\u0002\u0013\u0005S-\u0001\u0005iCND7i\u001c3f)\u0005A\u0005bB4\u0001\u0003\u0003%\t\u0005[\u0001\ti>\u001cFO]5oOR\ta\bC\u0004k\u0001\u0005\u0005I\u0011I6\u0002\r\u0015\fX/\u00197t)\tyF\u000eC\u0004SS\u0006\u0005\t\u0019\u0001(\b\u000f9\u0014\u0011\u0011!E\u0001_\u0006I1I\u001c3ICZ,w\n\u0012\t\u0003\u001bA4q!\u0001\u0002\u0002\u0002#\u0005\u0011oE\u0002qeZ\u0001Ba\u001d<\u001dQ5\tAO\u0003\u0002v%\u00059!/\u001e8uS6,\u0017BA<u\u0005E\t%m\u001d;sC\u000e$h)\u001e8di&|g.\r\u0005\u0006MA$\t!\u001f\u000b\u0002_\"9q\r]A\u0001\n\u000bB\u0007b\u0002?q\u0003\u0003%\t)`\u0001\u0006CB\u0004H.\u001f\u000b\u0003QyDQAG>A\u0002qA\u0011\"!\u0001q\u0003\u0003%\t)a\u0001\u0002\u000fUt\u0017\r\u001d9msR!\u0011QAA\u0006!\u0011\t\u0012q\u0001\u000f\n\u0007\u0005%!C\u0001\u0004PaRLwN\u001c\u0005\t\u0003\u001by\u0018\u0011!a\u0001Q\u0005\u0019\u0001\u0010\n\u0019\t\u0013\u0005E\u0001/!A\u0005\n\u0005M\u0011a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!!\u0006\u0011\u0007}\n9\"C\u0002\u0002\u001a\u0001\u0013aa\u00142kK\u000e$\b")
public class CndHaveOD extends Condition implements Product, Serializable
{
    private final String od;
    
    public static Option<String> unapply(final CndHaveOD x$0) {
        return CndHaveOD$.MODULE$.unapply(x$0);
    }
    
    public static CndHaveOD apply(final String od) {
        return CndHaveOD$.MODULE$.apply(od);
    }
    
    public static <A> Function1<String, A> andThen(final Function1<CndHaveOD, A> function1) {
        return (Function1<String, A>)CndHaveOD$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, CndHaveOD> compose(final Function1<A, String> function1) {
        return (Function1<A, CndHaveOD>)CndHaveOD$.MODULE$.compose((Function1)function1);
    }
    
    public String od() {
        return this.od;
    }
    
    public CndHaveOD copy(final String od) {
        return new CndHaveOD(od);
    }
    
    public String copy$default$1() {
        return this.od();
    }
    
    public String productPrefix() {
        return "CndHaveOD";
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
                return this.od();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CndHaveOD;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CndHaveOD) {
                final CndHaveOD cndHaveOD = (CndHaveOD)x$1;
                final String od = this.od();
                final String od2 = cndHaveOD.od();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (od == null) {
                            if (od2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!od.equals(od2)) {
                            break Label_0076;
                        }
                        if (cndHaveOD.canEqual(this)) {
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
    
    public CndHaveOD(final String od) {
        this.od = od;
        Product$class.$init$((Product)this);
    }
}
