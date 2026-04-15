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
import net.bdew.lib.recipes.Condition;

@ScalaSignature(bytes = "\u0006\u0001\u0005%b\u0001B\u0001\u0003\u00016\u00111b\u00118e\u0011\u00064XMU8pi*\u00111\u0001B\u0001\u0007Y>\fG-\u001a:\u000b\u0005\u00151\u0011AB2p]\u001aLwM\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0003\u0001\u001dYa\u0002CA\b\u0015\u001b\u0005\u0001\"BA\t\u0013\u0003\u001d\u0011XmY5qKNT!a\u0005\u0005\u0002\u00071L'-\u0003\u0002\u0016!\tI1i\u001c8eSRLwN\u001c\t\u0003/ii\u0011\u0001\u0007\u0006\u00023\u0005)1oY1mC&\u00111\u0004\u0007\u0002\b!J|G-^2u!\t9R$\u0003\u0002\u001f1\ta1+\u001a:jC2L'0\u00192mK\"A\u0001\u0005\u0001BK\u0002\u0013\u0005\u0011%\u0001\u0003oC6,W#\u0001\u0012\u0011\u0005\r2cBA\f%\u0013\t)\u0003$\u0001\u0004Qe\u0016$WMZ\u0005\u0003O!\u0012aa\u0015;sS:<'BA\u0013\u0019\u0011!Q\u0003A!E!\u0002\u0013\u0011\u0013!\u00028b[\u0016\u0004\u0003\"\u0002\u0017\u0001\t\u0003i\u0013A\u0002\u001fj]&$h\b\u0006\u0002/aA\u0011q\u0006A\u0007\u0002\u0005!)\u0001e\u000ba\u0001E!9!\u0007AA\u0001\n\u0003\u0019\u0014\u0001B2paf$\"A\f\u001b\t\u000f\u0001\n\u0004\u0013!a\u0001E!9a\u0007AI\u0001\n\u00039\u0014AD2paf$C-\u001a4bk2$H%M\u000b\u0002q)\u0012!%O\u0016\u0002uA\u00111\bQ\u0007\u0002y)\u0011QHP\u0001\nk:\u001c\u0007.Z2lK\u0012T!a\u0010\r\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002By\t\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000f\r\u0003\u0011\u0011!C!\t\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012!\u0012\t\u0003\r.k\u0011a\u0012\u0006\u0003\u0011&\u000bA\u0001\\1oO*\t!*\u0001\u0003kCZ\f\u0017BA\u0014H\u0011\u001di\u0005!!A\u0005\u00029\u000bA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012a\u0014\t\u0003/AK!!\u0015\r\u0003\u0007%sG\u000fC\u0004T\u0001\u0005\u0005I\u0011\u0001+\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0011Q\u000b\u0017\t\u0003/YK!a\u0016\r\u0003\u0007\u0005s\u0017\u0010C\u0004Z%\u0006\u0005\t\u0019A(\u0002\u0007a$\u0013\u0007C\u0004\\\u0001\u0005\u0005I\u0011\t/\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\u0012!\u0018\t\u0004=\u0006,V\"A0\u000b\u0005\u0001D\u0012AC2pY2,7\r^5p]&\u0011!m\u0018\u0002\t\u0013R,'/\u0019;pe\"9A\rAA\u0001\n\u0003)\u0017\u0001C2b]\u0016\u000bX/\u00197\u0015\u0005\u0019L\u0007CA\fh\u0013\tA\u0007DA\u0004C_>dW-\u00198\t\u000fe\u001b\u0017\u0011!a\u0001+\"91\u000eAA\u0001\n\u0003b\u0017\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003=CqA\u001c\u0001\u0002\u0002\u0013\u0005s.\u0001\u0005u_N#(/\u001b8h)\u0005)\u0005bB9\u0001\u0003\u0003%\tE]\u0001\u0007KF,\u0018\r\\:\u0015\u0005\u0019\u001c\bbB-q\u0003\u0003\u0005\r!V\u0004\bk\n\t\t\u0011#\u0001w\u0003-\u0019e\u000e\u001a%bm\u0016\u0014vn\u001c;\u0011\u0005=:haB\u0001\u0003\u0003\u0003E\t\u0001_\n\u0004ofd\u0002\u0003\u0002>~E9j\u0011a\u001f\u0006\u0003yb\tqA];oi&lW-\u0003\u0002\u007fw\n\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u0019\t\r1:H\u0011AA\u0001)\u00051\bb\u00028x\u0003\u0003%)e\u001c\u0005\n\u0003\u000f9\u0018\u0011!CA\u0003\u0013\tQ!\u00199qYf$2ALA\u0006\u0011\u0019\u0001\u0013Q\u0001a\u0001E!I\u0011qB<\u0002\u0002\u0013\u0005\u0015\u0011C\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\t\u0019\"!\u0007\u0011\t]\t)BI\u0005\u0004\u0003/A\"AB(qi&|g\u000eC\u0005\u0002\u001c\u00055\u0011\u0011!a\u0001]\u0005\u0019\u0001\u0010\n\u0019\t\u0013\u0005}q/!A\u0005\n\u0005\u0005\u0012a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a\t\u0011\u0007\u0019\u000b)#C\u0002\u0002(\u001d\u0013aa\u00142kK\u000e$\b")
public class CndHaveRoot extends Condition implements Product, Serializable
{
    private final String name;
    
    public static Option<String> unapply(final CndHaveRoot x$0) {
        return CndHaveRoot$.MODULE$.unapply(x$0);
    }
    
    public static CndHaveRoot apply(final String name) {
        return CndHaveRoot$.MODULE$.apply(name);
    }
    
    public static <A> Function1<String, A> andThen(final Function1<CndHaveRoot, A> function1) {
        return (Function1<String, A>)CndHaveRoot$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, CndHaveRoot> compose(final Function1<A, String> function1) {
        return (Function1<A, CndHaveRoot>)CndHaveRoot$.MODULE$.compose((Function1)function1);
    }
    
    public String name() {
        return this.name;
    }
    
    public CndHaveRoot copy(final String name) {
        return new CndHaveRoot(name);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public String productPrefix() {
        return "CndHaveRoot";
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
                return this.name();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CndHaveRoot;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CndHaveRoot) {
                final CndHaveRoot cndHaveRoot = (CndHaveRoot)x$1;
                final String name = this.name();
                final String name2 = cndHaveRoot.name();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0076;
                        }
                        if (cndHaveRoot.canEqual(this)) {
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
    
    public CndHaveRoot(final String name) {
        this.name = name;
        Product$class.$init$((Product)this);
    }
}
