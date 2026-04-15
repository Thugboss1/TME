// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005uc\u0001B\u0001\u0003\u0001.\u0011QBU:D_:$\u0017\u000e^5p]\u0006d'BA\u0002\u0005\u0003\u001d\u0011XmY5qKNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\r!Y\u0001\"!\u0004\b\u000e\u0003\tI!a\u0004\u0002\u0003\u001fI+7-\u001b9f'R\fG/Z7f]R\u0004\"!\u0005\u000b\u000e\u0003IQ\u0011aE\u0001\u0006g\u000e\fG.Y\u0005\u0003+I\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u0012/%\u0011\u0001D\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t5\u0001\u0011)\u001a!C\u00017\u0005!1m\u001c8e+\u0005a\u0002CA\u0007\u001e\u0013\tq\"AA\u0005D_:$\u0017\u000e^5p]\"A\u0001\u0005\u0001B\tB\u0003%A$A\u0003d_:$\u0007\u0005\u0003\u0005#\u0001\tU\r\u0011\"\u0001$\u0003\r!\bN\\\u000b\u0002IA\u0019Q%\f\u0007\u000f\u0005\u0019ZcBA\u0014+\u001b\u0005A#BA\u0015\u000b\u0003\u0019a$o\\8u}%\t1#\u0003\u0002-%\u00059\u0001/Y2lC\u001e,\u0017B\u0001\u00180\u0005\u0011a\u0015n\u001d;\u000b\u00051\u0012\u0002\u0002C\u0019\u0001\u0005#\u0005\u000b\u0011\u0002\u0013\u0002\tQDg\u000e\t\u0005\tg\u0001\u0011)\u001a!C\u0001G\u0005\u0019Q\r\\:\t\u0011U\u0002!\u0011#Q\u0001\n\u0011\nA!\u001a7tA!)q\u0007\u0001C\u0001q\u00051A(\u001b8jiz\"B!\u000f\u001e<yA\u0011Q\u0002\u0001\u0005\u00065Y\u0002\r\u0001\b\u0005\u0006EY\u0002\r\u0001\n\u0005\u0006gY\u0002\r\u0001\n\u0005\b}\u0001\t\t\u0011\"\u0001@\u0003\u0011\u0019w\u000e]=\u0015\te\u0002\u0015I\u0011\u0005\b5u\u0002\n\u00111\u0001\u001d\u0011\u001d\u0011S\b%AA\u0002\u0011BqaM\u001f\u0011\u0002\u0003\u0007A\u0005C\u0004E\u0001E\u0005I\u0011A#\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\taI\u000b\u0002\u001d\u000f.\n\u0001\n\u0005\u0002J\u001d6\t!J\u0003\u0002L\u0019\u0006IQO\\2iK\u000e\\W\r\u001a\u0006\u0003\u001bJ\t!\"\u00198o_R\fG/[8o\u0013\ty%JA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016Dq!\u0015\u0001\u0012\u0002\u0013\u0005!+\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001a\u0016\u0003MS#\u0001J$\t\u000fU\u0003\u0011\u0013!C\u0001%\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\u001a\u0004bB,\u0001\u0003\u0003%\t\u0005W\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0003e\u0003\"AW0\u000e\u0003mS!\u0001X/\u0002\t1\fgn\u001a\u0006\u0002=\u0006!!.\u0019<b\u0013\t\u00017L\u0001\u0004TiJLgn\u001a\u0005\bE\u0002\t\t\u0011\"\u0001d\u00031\u0001(o\u001c3vGR\f%/\u001b;z+\u0005!\u0007CA\tf\u0013\t1'CA\u0002J]RDq\u0001\u001b\u0001\u0002\u0002\u0013\u0005\u0011.\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u0005)l\u0007CA\tl\u0013\ta'CA\u0002B]fDqA\\4\u0002\u0002\u0003\u0007A-A\u0002yIEBq\u0001\u001d\u0001\u0002\u0002\u0013\u0005\u0013/A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u0005\u0011\bcA:wU6\tAO\u0003\u0002v%\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005]$(\u0001C%uKJ\fGo\u001c:\t\u000fe\u0004\u0011\u0011!C\u0001u\u0006A1-\u00198FcV\fG\u000e\u0006\u0002|}B\u0011\u0011\u0003`\u0005\u0003{J\u0011qAQ8pY\u0016\fg\u000eC\u0004oq\u0006\u0005\t\u0019\u00016\t\u0013\u0005\u0005\u0001!!A\u0005B\u0005\r\u0011\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003\u0011D\u0011\"a\u0002\u0001\u0003\u0003%\t%!\u0003\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012!\u0017\u0005\n\u0003\u001b\u0001\u0011\u0011!C!\u0003\u001f\ta!Z9vC2\u001cHcA>\u0002\u0012!Aa.a\u0003\u0002\u0002\u0003\u0007!nB\u0005\u0002\u0016\t\t\t\u0011#\u0001\u0002\u0018\u0005i!k]\"p]\u0012LG/[8oC2\u00042!DA\r\r!\t!!!A\t\u0002\u0005m1#BA\r\u0003;1\u0002\u0003CA\u0010\u0003KaB\u0005J\u001d\u000e\u0005\u0005\u0005\"bAA\u0012%\u00059!/\u001e8uS6,\u0017\u0002BA\u0014\u0003C\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c84\u0011\u001d9\u0014\u0011\u0004C\u0001\u0003W!\"!a\u0006\t\u0015\u0005\u001d\u0011\u0011DA\u0001\n\u000b\nI\u0001\u0003\u0006\u00022\u0005e\u0011\u0011!CA\u0003g\tQ!\u00199qYf$r!OA\u001b\u0003o\tI\u0004\u0003\u0004\u001b\u0003_\u0001\r\u0001\b\u0005\u0007E\u0005=\u0002\u0019\u0001\u0013\t\rM\ny\u00031\u0001%\u0011)\ti$!\u0007\u0002\u0002\u0013\u0005\u0015qH\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\t\t%!\u0014\u0011\u000bE\t\u0019%a\u0012\n\u0007\u0005\u0015#C\u0001\u0004PaRLwN\u001c\t\u0007#\u0005%C\u0004\n\u0013\n\u0007\u0005-#C\u0001\u0004UkBdWm\r\u0005\n\u0003\u001f\nY$!AA\u0002e\n1\u0001\u001f\u00131\u0011)\t\u0019&!\u0007\u0002\u0002\u0013%\u0011QK\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002XA\u0019!,!\u0017\n\u0007\u0005m3L\u0001\u0004PE*,7\r\u001e")
public class RsConditional extends RecipeStatement implements Product, Serializable
{
    private final Condition cond;
    private final List<RecipeStatement> thn;
    private final List<RecipeStatement> els;
    
    public static Option<Tuple3<Condition, List<RecipeStatement>, List<RecipeStatement>>> unapply(final RsConditional x$0) {
        return RsConditional$.MODULE$.unapply(x$0);
    }
    
    public static RsConditional apply(final Condition cond, final List<RecipeStatement> thn, final List<RecipeStatement> els) {
        return RsConditional$.MODULE$.apply(cond, thn, els);
    }
    
    public static Function1<Tuple3<Condition, List<RecipeStatement>, List<RecipeStatement>>, RsConditional> tupled() {
        return (Function1<Tuple3<Condition, List<RecipeStatement>, List<RecipeStatement>>, RsConditional>)RsConditional$.MODULE$.tupled();
    }
    
    public static Function1<Condition, Function1<List<RecipeStatement>, Function1<List<RecipeStatement>, RsConditional>>> curried() {
        return (Function1<Condition, Function1<List<RecipeStatement>, Function1<List<RecipeStatement>, RsConditional>>>)RsConditional$.MODULE$.curried();
    }
    
    public Condition cond() {
        return this.cond;
    }
    
    public List<RecipeStatement> thn() {
        return this.thn;
    }
    
    public List<RecipeStatement> els() {
        return this.els;
    }
    
    public RsConditional copy(final Condition cond, final List<RecipeStatement> thn, final List<RecipeStatement> els) {
        return new RsConditional(cond, thn, els);
    }
    
    public Condition copy$default$1() {
        return this.cond();
    }
    
    public List<RecipeStatement> copy$default$2() {
        return this.thn();
    }
    
    public List<RecipeStatement> copy$default$3() {
        return this.els();
    }
    
    public String productPrefix() {
        return "RsConditional";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> this.els();
            case 1 -> this.thn();
            case 0 -> this.cond();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsConditional;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsConditional) {
                final RsConditional rsConditional = (RsConditional)x$1;
                final Condition cond = this.cond();
                final Condition cond2 = rsConditional.cond();
                boolean b = false;
                Label_0141: {
                    Label_0140: {
                        if (cond == null) {
                            if (cond2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!cond.equals(cond2)) {
                            break Label_0140;
                        }
                        final List<RecipeStatement> thn = this.thn();
                        final List<RecipeStatement> thn2 = rsConditional.thn();
                        if (thn == null) {
                            if (thn2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!thn.equals(thn2)) {
                            break Label_0140;
                        }
                        final List<RecipeStatement> els = this.els();
                        final List<RecipeStatement> els2 = rsConditional.els();
                        if (els == null) {
                            if (els2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!els.equals(els2)) {
                            break Label_0140;
                        }
                        if (rsConditional.canEqual(this)) {
                            b = true;
                            break Label_0141;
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
    
    public RsConditional(final Condition cond, final List<RecipeStatement> thn, final List<RecipeStatement> els) {
        this.cond = cond;
        this.thn = thn;
        this.els = els;
        Product$class.$init$((Product)this);
    }
}
