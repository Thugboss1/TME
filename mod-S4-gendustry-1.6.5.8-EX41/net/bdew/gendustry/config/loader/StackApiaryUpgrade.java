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
import net.bdew.lib.recipes.StackRef;

@ScalaSignature(bytes = "\u0006\u0001\u0005%b\u0001B\u0001\u0003\u00016\u0011!c\u0015;bG.\f\u0005/[1ssV\u0003xM]1eK*\u00111\u0001B\u0001\u0007Y>\fG-\u001a:\u000b\u0005\u00151\u0011AB2p]\u001aLwM\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0003\u0001\u001dYa\u0002CA\b\u0015\u001b\u0005\u0001\"BA\t\u0013\u0003\u001d\u0011XmY5qKNT!a\u0005\u0005\u0002\u00071L'-\u0003\u0002\u0016!\tA1\u000b^1dWJ+g\r\u0005\u0002\u001855\t\u0001DC\u0001\u001a\u0003\u0015\u00198-\u00197b\u0013\tY\u0002DA\u0004Qe>$Wo\u0019;\u0011\u0005]i\u0012B\u0001\u0010\u0019\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!\u0001\u0003A!f\u0001\n\u0003\t\u0013\u0001\u00028b[\u0016,\u0012A\t\t\u0003G\u0019r!a\u0006\u0013\n\u0005\u0015B\u0012A\u0002)sK\u0012,g-\u0003\u0002(Q\t11\u000b\u001e:j]\u001eT!!\n\r\t\u0011)\u0002!\u0011#Q\u0001\n\t\nQA\\1nK\u0002BQ\u0001\f\u0001\u0005\u00025\na\u0001P5oSRtDC\u0001\u00181!\ty\u0003!D\u0001\u0003\u0011\u0015\u00013\u00061\u0001#\u0011\u001d\u0011\u0004!!A\u0005\u0002M\nAaY8qsR\u0011a\u0006\u000e\u0005\bAE\u0002\n\u00111\u0001#\u0011\u001d1\u0004!%A\u0005\u0002]\nabY8qs\u0012\"WMZ1vYR$\u0013'F\u00019U\t\u0011\u0013hK\u0001;!\tY\u0004)D\u0001=\u0015\tid(A\u0005v]\u000eDWmY6fI*\u0011q\bG\u0001\u000bC:tw\u000e^1uS>t\u0017BA!=\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b\u0007\u0002\t\t\u0011\"\u0011E\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\tQ\t\u0005\u0002G\u00176\tqI\u0003\u0002I\u0013\u0006!A.\u00198h\u0015\u0005Q\u0015\u0001\u00026bm\u0006L!aJ$\t\u000f5\u0003\u0011\u0011!C\u0001\u001d\u0006a\u0001O]8ek\u000e$\u0018I]5usV\tq\n\u0005\u0002\u0018!&\u0011\u0011\u000b\u0007\u0002\u0004\u0013:$\bbB*\u0001\u0003\u0003%\t\u0001V\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\t)\u0006\f\u0005\u0002\u0018-&\u0011q\u000b\u0007\u0002\u0004\u0003:L\bbB-S\u0003\u0003\u0005\raT\u0001\u0004q\u0012\n\u0004bB.\u0001\u0003\u0003%\t\u0005X\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\tQ\fE\u0002_CVk\u0011a\u0018\u0006\u0003Ab\t!bY8mY\u0016\u001cG/[8o\u0013\t\u0011wL\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001d!\u0007!!A\u0005\u0002\u0015\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003M&\u0004\"aF4\n\u0005!D\"a\u0002\"p_2,\u0017M\u001c\u0005\b3\u000e\f\t\u00111\u0001V\u0011\u001dY\u0007!!A\u0005B1\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002\u001f\"9a\u000eAA\u0001\n\u0003z\u0017\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003\u0015Cq!\u001d\u0001\u0002\u0002\u0013\u0005#/\u0001\u0004fcV\fGn\u001d\u000b\u0003MNDq!\u00179\u0002\u0002\u0003\u0007QkB\u0004v\u0005\u0005\u0005\t\u0012\u0001<\u0002%M#\u0018mY6Ba&\f'/_+qOJ\fG-\u001a\t\u0003_]4q!\u0001\u0002\u0002\u0002#\u0005\u0001pE\u0002xsr\u0001BA_?#]5\t1P\u0003\u0002}1\u00059!/\u001e8uS6,\u0017B\u0001@|\u0005E\t%m\u001d;sC\u000e$h)\u001e8di&|g.\r\u0005\u0007Y]$\t!!\u0001\u0015\u0003YDqA\\<\u0002\u0002\u0013\u0015s\u000eC\u0005\u0002\b]\f\t\u0011\"!\u0002\n\u0005)\u0011\r\u001d9msR\u0019a&a\u0003\t\r\u0001\n)\u00011\u0001#\u0011%\tya^A\u0001\n\u0003\u000b\t\"A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005M\u0011\u0011\u0004\t\u0005/\u0005U!%C\u0002\u0002\u0018a\u0011aa\u00149uS>t\u0007\"CA\u000e\u0003\u001b\t\t\u00111\u0001/\u0003\rAH\u0005\r\u0005\n\u0003?9\u0018\u0011!C\u0005\u0003C\t1B]3bIJ+7o\u001c7wKR\u0011\u00111\u0005\t\u0004\r\u0006\u0015\u0012bAA\u0014\u000f\n1qJ\u00196fGR\u0004")
public class StackApiaryUpgrade extends StackRef implements Product, Serializable
{
    private final String name;
    
    public static Option<String> unapply(final StackApiaryUpgrade x$0) {
        return StackApiaryUpgrade$.MODULE$.unapply(x$0);
    }
    
    public static StackApiaryUpgrade apply(final String name) {
        return StackApiaryUpgrade$.MODULE$.apply(name);
    }
    
    public static <A> Function1<String, A> andThen(final Function1<StackApiaryUpgrade, A> function1) {
        return (Function1<String, A>)StackApiaryUpgrade$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, StackApiaryUpgrade> compose(final Function1<A, String> function1) {
        return (Function1<A, StackApiaryUpgrade>)StackApiaryUpgrade$.MODULE$.compose((Function1)function1);
    }
    
    public String name() {
        return this.name;
    }
    
    public StackApiaryUpgrade copy(final String name) {
        return new StackApiaryUpgrade(name);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public String productPrefix() {
        return "StackApiaryUpgrade";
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
        return x$1 instanceof StackApiaryUpgrade;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof StackApiaryUpgrade) {
                final StackApiaryUpgrade stackApiaryUpgrade = (StackApiaryUpgrade)x$1;
                final String name = this.name();
                final String name2 = stackApiaryUpgrade.name();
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
                        if (stackApiaryUpgrade.canEqual(this)) {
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
    
    public StackApiaryUpgrade(final String name) {
        this.name = name;
        Product$class.$init$((Product)this);
    }
}
