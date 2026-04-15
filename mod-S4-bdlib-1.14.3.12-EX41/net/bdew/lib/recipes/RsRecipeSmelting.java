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
import scala.Tuple4;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005d\u0001B\u0001\u0003\u0001.\u0011\u0001CU:SK\u000eL\u0007/Z*nK2$\u0018N\\4\u000b\u0005\r!\u0011a\u0002:fG&\u0004Xm\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\t\u0001a\u0001C\u0006\t\u0003\u001b9i\u0011AA\u0005\u0003\u001f\t\u0011\u0011c\u0011:bMRLgnZ*uCR,W.\u001a8u!\t\tB#D\u0001\u0013\u0015\u0005\u0019\u0012!B:dC2\f\u0017BA\u000b\u0013\u0005\u001d\u0001&o\u001c3vGR\u0004\"!E\f\n\u0005a\u0011\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u000e\u0001\u0005+\u0007I\u0011A\u000e\u0002\u0005%tW#\u0001\u000f\u0011\u00055i\u0012B\u0001\u0010\u0003\u0005!\u0019F/Y2l%\u00164\u0007\u0002\u0003\u0011\u0001\u0005#\u0005\u000b\u0011\u0002\u000f\u0002\u0007%t\u0007\u0005\u0003\u0005#\u0001\tU\r\u0011\"\u0001\u001c\u0003\u0019\u0011Xm];mi\"AA\u0005\u0001B\tB\u0003%A$A\u0004sKN,H\u000e\u001e\u0011\t\u0011\u0019\u0002!Q3A\u0005\u0002\u001d\n1a\u00198u+\u0005A\u0003CA\t*\u0013\tQ#CA\u0002J]RD\u0001\u0002\f\u0001\u0003\u0012\u0003\u0006I\u0001K\u0001\u0005G:$\b\u0005\u0003\u0005/\u0001\tU\r\u0011\"\u00010\u0003\tA\b/F\u00011!\t\t\u0012'\u0003\u00023%\t)a\t\\8bi\"AA\u0007\u0001B\tB\u0003%\u0001'A\u0002ya\u0002BQA\u000e\u0001\u0005\u0002]\na\u0001P5oSRtD#\u0002\u001d:umb\u0004CA\u0007\u0001\u0011\u0015QR\u00071\u0001\u001d\u0011\u0015\u0011S\u00071\u0001\u001d\u0011\u00151S\u00071\u0001)\u0011\u0015qS\u00071\u00011\u0011\u001dq\u0004!!A\u0005\u0002}\nAaY8qsR)\u0001\bQ!C\u0007\"9!$\u0010I\u0001\u0002\u0004a\u0002b\u0002\u0012>!\u0003\u0005\r\u0001\b\u0005\bMu\u0002\n\u00111\u0001)\u0011\u001dqS\b%AA\u0002ABq!\u0012\u0001\u0012\u0002\u0013\u0005a)\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003\u001dS#\u0001\b%,\u0003%\u0003\"AS(\u000e\u0003-S!\u0001T'\u0002\u0013Ut7\r[3dW\u0016$'B\u0001(\u0013\u0003)\tgN\\8uCRLwN\\\u0005\u0003!.\u0013\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001d\u0011\u0006!%A\u0005\u0002\u0019\u000babY8qs\u0012\"WMZ1vYR$#\u0007C\u0004U\u0001E\u0005I\u0011A+\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%gU\taK\u000b\u0002)\u0011\"9\u0001\fAI\u0001\n\u0003I\u0016AD2paf$C-\u001a4bk2$H\u0005N\u000b\u00025*\u0012\u0001\u0007\u0013\u0005\b9\u0002\t\t\u0011\"\u0011^\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\ta\f\u0005\u0002`I6\t\u0001M\u0003\u0002bE\u0006!A.\u00198h\u0015\u0005\u0019\u0017\u0001\u00026bm\u0006L!!\u001a1\u0003\rM#(/\u001b8h\u0011\u001d9\u0007!!A\u0005\u0002\u001d\nA\u0002\u001d:pIV\u001cG/\u0011:jifDq!\u001b\u0001\u0002\u0002\u0013\u0005!.\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u0005-t\u0007CA\tm\u0013\ti'CA\u0002B]fDqa\u001c5\u0002\u0002\u0003\u0007\u0001&A\u0002yIEBq!\u001d\u0001\u0002\u0002\u0013\u0005#/A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u0005\u0019\bc\u0001;xW6\tQO\u0003\u0002w%\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005a,(\u0001C%uKJ\fGo\u001c:\t\u000fi\u0004\u0011\u0011!C\u0001w\u0006A1-\u00198FcV\fG\u000e\u0006\u0002}\u007fB\u0011\u0011#`\u0005\u0003}J\u0011qAQ8pY\u0016\fg\u000eC\u0004ps\u0006\u0005\t\u0019A6\t\u0013\u0005\r\u0001!!A\u0005B\u0005\u0015\u0011\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003!B\u0011\"!\u0003\u0001\u0003\u0003%\t%a\u0003\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012A\u0018\u0005\n\u0003\u001f\u0001\u0011\u0011!C!\u0003#\ta!Z9vC2\u001cHc\u0001?\u0002\u0014!Aq.!\u0004\u0002\u0002\u0003\u00071nB\u0005\u0002\u0018\t\t\t\u0011#\u0001\u0002\u001a\u0005\u0001\"k\u001d*fG&\u0004XmU7fYRLgn\u001a\t\u0004\u001b\u0005ma\u0001C\u0001\u0003\u0003\u0003E\t!!\b\u0014\u000b\u0005m\u0011q\u0004\f\u0011\u0013\u0005\u0005\u0012q\u0005\u000f\u001dQABTBAA\u0012\u0015\r\t)CE\u0001\beVtG/[7f\u0013\u0011\tI#a\t\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>tG\u0007C\u00047\u00037!\t!!\f\u0015\u0005\u0005e\u0001BCA\u0005\u00037\t\t\u0011\"\u0012\u0002\f!Q\u00111GA\u000e\u0003\u0003%\t)!\u000e\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0013a\n9$!\u000f\u0002<\u0005u\u0002B\u0002\u000e\u00022\u0001\u0007A\u0004\u0003\u0004#\u0003c\u0001\r\u0001\b\u0005\u0007M\u0005E\u0002\u0019\u0001\u0015\t\r9\n\t\u00041\u00011\u0011)\t\t%a\u0007\u0002\u0002\u0013\u0005\u00151I\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\t)%!\u0015\u0011\u000bE\t9%a\u0013\n\u0007\u0005%#C\u0001\u0004PaRLwN\u001c\t\b#\u00055C\u0004\b\u00151\u0013\r\tyE\u0005\u0002\u0007)V\u0004H.\u001a\u001b\t\u0013\u0005M\u0013qHA\u0001\u0002\u0004A\u0014a\u0001=%a!Q\u0011qKA\u000e\u0003\u0003%I!!\u0017\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u00037\u00022aXA/\u0013\r\ty\u0006\u0019\u0002\u0007\u001f\nTWm\u0019;")
public class RsRecipeSmelting extends CraftingStatement implements Product, Serializable
{
    private final StackRef in;
    private final StackRef result;
    private final int cnt;
    private final float xp;
    
    public static Option<Tuple4<StackRef, StackRef, Object, Object>> unapply(final RsRecipeSmelting x$0) {
        return RsRecipeSmelting$.MODULE$.unapply(x$0);
    }
    
    public static RsRecipeSmelting apply(final StackRef in, final StackRef result, final int cnt, final float xp) {
        return RsRecipeSmelting$.MODULE$.apply(in, result, cnt, xp);
    }
    
    public static Function1<Tuple4<StackRef, StackRef, Object, Object>, RsRecipeSmelting> tupled() {
        return (Function1<Tuple4<StackRef, StackRef, Object, Object>, RsRecipeSmelting>)RsRecipeSmelting$.MODULE$.tupled();
    }
    
    public static Function1<StackRef, Function1<StackRef, Function1<Object, Function1<Object, RsRecipeSmelting>>>> curried() {
        return (Function1<StackRef, Function1<StackRef, Function1<Object, Function1<Object, RsRecipeSmelting>>>>)RsRecipeSmelting$.MODULE$.curried();
    }
    
    public StackRef in() {
        return this.in;
    }
    
    @Override
    public StackRef result() {
        return this.result;
    }
    
    public int cnt() {
        return this.cnt;
    }
    
    public float xp() {
        return this.xp;
    }
    
    public RsRecipeSmelting copy(final StackRef in, final StackRef result, final int cnt, final float xp) {
        return new RsRecipeSmelting(in, result, cnt, xp);
    }
    
    public StackRef copy$default$1() {
        return this.in();
    }
    
    public StackRef copy$default$2() {
        return this.result();
    }
    
    public int copy$default$3() {
        return this.cnt();
    }
    
    public float copy$default$4() {
        return this.xp();
    }
    
    public String productPrefix() {
        return "RsRecipeSmelting";
    }
    
    public int productArity() {
        return 4;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 3 -> BoxesRunTime.boxToFloat(this.xp());
            case 2 -> BoxesRunTime.boxToInteger(this.cnt());
            case 1 -> this.result();
            case 0 -> this.in();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsRecipeSmelting;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.in())), Statics.anyHash((Object)this.result())), this.cnt()), Statics.floatHash(this.xp())), 4);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsRecipeSmelting) {
                final RsRecipeSmelting rsRecipeSmelting = (RsRecipeSmelting)x$1;
                final StackRef in = this.in();
                final StackRef in2 = rsRecipeSmelting.in();
                boolean b = false;
                Label_0134: {
                    Label_0133: {
                        if (in == null) {
                            if (in2 != null) {
                                break Label_0133;
                            }
                        }
                        else if (!in.equals(in2)) {
                            break Label_0133;
                        }
                        final StackRef result = this.result();
                        final StackRef result2 = rsRecipeSmelting.result();
                        if (result == null) {
                            if (result2 != null) {
                                break Label_0133;
                            }
                        }
                        else if (!result.equals(result2)) {
                            break Label_0133;
                        }
                        if (this.cnt() == rsRecipeSmelting.cnt() && this.xp() == rsRecipeSmelting.xp() && rsRecipeSmelting.canEqual(this)) {
                            b = true;
                            break Label_0134;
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
    
    public RsRecipeSmelting(final StackRef in, final StackRef result, final int cnt, final float xp) {
        this.in = in;
        this.result = result;
        this.cnt = cnt;
        this.xp = xp;
        Product$class.$init$((Product)this);
    }
}
