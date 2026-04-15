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
import net.bdew.lib.recipes.StackRef;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005c\u0001B\u0001\u0003\u00016\u0011!BR!E\u0003\u000e\u001cW\r\u001d;t\u0015\t\u0019A!\u0001\u0004m_\u0006$WM\u001d\u0006\u0003\u000b\u0019\taaY8oM&<'BA\u0004\t\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011#\u0002\u0001\u000f)aY\u0002CA\b\u0013\u001b\u0005\u0001\"\"A\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005M\u0001\"AB!osJ+g\r\u0005\u0002\u0016-5\t!!\u0003\u0002\u0018\u0005\tAb\t\\8xKJ\fE\u000e\\3mK\u0012+gm\u0015;bi\u0016lWM\u001c;\u0011\u0005=I\u0012B\u0001\u000e\u0011\u0005\u001d\u0001&o\u001c3vGR\u0004\"a\u0004\u000f\n\u0005u\u0001\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002C\u0010\u0001\u0005+\u0007I\u0011\u0001\u0011\u0002\u000f\u0005\u001c7-\u001a9ugV\t\u0011\u0005E\u0002#U5r!a\t\u0015\u000f\u0005\u0011:S\"A\u0013\u000b\u0005\u0019b\u0011A\u0002\u001fs_>$h(C\u0001\u0012\u0013\tI\u0003#A\u0004qC\u000e\\\u0017mZ3\n\u0005-b#\u0001\u0002'jgRT!!\u000b\t\u0011\u00059\u001aT\"A\u0018\u000b\u0005A\n\u0014a\u0002:fG&\u0004Xm\u001d\u0006\u0003e!\t1\u0001\\5c\u0013\t!tF\u0001\u0005Ti\u0006\u001c7NU3g\u0011!1\u0004A!E!\u0002\u0013\t\u0013\u0001C1dG\u0016\u0004Ho\u001d\u0011\t\u000ba\u0002A\u0011A\u001d\u0002\rqJg.\u001b;?)\tQ4\b\u0005\u0002\u0016\u0001!)qd\u000ea\u0001C!9Q\bAA\u0001\n\u0003q\u0014\u0001B2paf$\"AO \t\u000f}a\u0004\u0013!a\u0001C!9\u0011\tAI\u0001\n\u0003\u0011\u0015AD2paf$C-\u001a4bk2$H%M\u000b\u0002\u0007*\u0012\u0011\u0005R\u0016\u0002\u000bB\u0011aiS\u0007\u0002\u000f*\u0011\u0001*S\u0001\nk:\u001c\u0007.Z2lK\u0012T!A\u0013\t\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002M\u000f\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000f9\u0003\u0011\u0011!C!\u001f\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012\u0001\u0015\t\u0003#Zk\u0011A\u0015\u0006\u0003'R\u000bA\u0001\\1oO*\tQ+\u0001\u0003kCZ\f\u0017BA,S\u0005\u0019\u0019FO]5oO\"9\u0011\fAA\u0001\n\u0003Q\u0016\u0001\u00049s_\u0012,8\r^!sSRLX#A.\u0011\u0005=a\u0016BA/\u0011\u0005\rIe\u000e\u001e\u0005\b?\u0002\t\t\u0011\"\u0001a\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"!\u00193\u0011\u0005=\u0011\u0017BA2\u0011\u0005\r\te.\u001f\u0005\bKz\u000b\t\u00111\u0001\\\u0003\rAH%\r\u0005\bO\u0002\t\t\u0011\"\u0011i\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#A5\u0011\u0007)l\u0017-D\u0001l\u0015\ta\u0007#\u0001\u0006d_2dWm\u0019;j_:L!A\\6\u0003\u0011%#XM]1u_JDq\u0001\u001d\u0001\u0002\u0002\u0013\u0005\u0011/\u0001\u0005dC:,\u0015/^1m)\t\u0011X\u000f\u0005\u0002\u0010g&\u0011A\u000f\u0005\u0002\b\u0005>|G.Z1o\u0011\u001d)w.!AA\u0002\u0005Dqa\u001e\u0001\u0002\u0002\u0013\u0005\u00030\u0001\u0005iCND7i\u001c3f)\u0005Y\u0006b\u0002>\u0001\u0003\u0003%\te_\u0001\ti>\u001cFO]5oOR\t\u0001\u000bC\u0004~\u0001\u0005\u0005I\u0011\t@\u0002\r\u0015\fX/\u00197t)\t\u0011x\u0010C\u0004fy\u0006\u0005\t\u0019A1\b\u0013\u0005\r!!!A\t\u0002\u0005\u0015\u0011A\u0003$B\t\u0006\u001b7-\u001a9ugB\u0019Q#a\u0002\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u0003\u0013\u0019R!a\u0002\u0002\fm\u0001b!!\u0004\u0002\u0014\u0005RTBAA\b\u0015\r\t\t\u0002E\u0001\beVtG/[7f\u0013\u0011\t)\"a\u0004\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t\u0017\u0007C\u00049\u0003\u000f!\t!!\u0007\u0015\u0005\u0005\u0015\u0001\u0002\u0003>\u0002\b\u0005\u0005IQI>\t\u0015\u0005}\u0011qAA\u0001\n\u0003\u000b\t#A\u0003baBd\u0017\u0010F\u0002;\u0003GAaaHA\u000f\u0001\u0004\t\u0003BCA\u0014\u0003\u000f\t\t\u0011\"!\u0002*\u00059QO\\1qa2LH\u0003BA\u0016\u0003c\u0001BaDA\u0017C%\u0019\u0011q\u0006\t\u0003\r=\u0003H/[8o\u0011%\t\u0019$!\n\u0002\u0002\u0003\u0007!(A\u0002yIAB!\"a\u000e\u0002\b\u0005\u0005I\u0011BA\u001d\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005m\u0002cA)\u0002>%\u0019\u0011q\b*\u0003\r=\u0013'.Z2u\u0001")
public class FADAccepts implements FlowerAlleleDefStatement, Product, Serializable
{
    private final List<StackRef> accepts;
    
    public static Option<List<StackRef>> unapply(final FADAccepts x$0) {
        return FADAccepts$.MODULE$.unapply(x$0);
    }
    
    public static FADAccepts apply(final List<StackRef> accepts) {
        return FADAccepts$.MODULE$.apply(accepts);
    }
    
    public static <A> Function1<List<StackRef>, A> andThen(final Function1<FADAccepts, A> function1) {
        return (Function1<List<StackRef>, A>)FADAccepts$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, FADAccepts> compose(final Function1<A, List<StackRef>> function1) {
        return (Function1<A, FADAccepts>)FADAccepts$.MODULE$.compose((Function1)function1);
    }
    
    public List<StackRef> accepts() {
        return this.accepts;
    }
    
    public FADAccepts copy(final List<StackRef> accepts) {
        return new FADAccepts(accepts);
    }
    
    public List<StackRef> copy$default$1() {
        return this.accepts();
    }
    
    public String productPrefix() {
        return "FADAccepts";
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
                return this.accepts();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof FADAccepts;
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
            if (x$1 instanceof FADAccepts) {
                final FADAccepts fadAccepts = (FADAccepts)x$1;
                final List<StackRef> accepts = this.accepts();
                final List<StackRef> accepts2 = fadAccepts.accepts();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (accepts == null) {
                            if (accepts2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!accepts.equals(accepts2)) {
                            break Label_0076;
                        }
                        if (fadAccepts.canEqual(this)) {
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
    
    public FADAccepts(final List<StackRef> accepts) {
        this.accepts = accepts;
        Product$class.$init$((Product)this);
    }
}
