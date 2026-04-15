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
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u00055b\u0001B\u0001\u0003\u0001.\u0011QbQ:SK\u000eL\u0007/\u001a\"m_\u000e\\'BA\u0002\u0005\u0003\u001d\u0011XmY5qKNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\r!Y\u0001\"!\u0004\b\u000e\u0003\tI!a\u0004\u0002\u0003\u001f\r{gNZ5h'R\fG/Z7f]R\u0004\"!\u0005\u000b\u000e\u0003IQ\u0011aE\u0001\u0006g\u000e\fG.Y\u0005\u0003+I\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u0012/%\u0011\u0001D\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t5\u0001\u0011)\u001a!C\u00017\u0005!A.[:u+\u0005a\u0002cA\u000f&Q9\u0011ad\t\b\u0003?\tj\u0011\u0001\t\u0006\u0003C)\ta\u0001\u0010:p_Rt\u0014\"A\n\n\u0005\u0011\u0012\u0012a\u00029bG.\fw-Z\u0005\u0003M\u001d\u0012A\u0001T5ti*\u0011AE\u0005\t\u0003\u001b%J!A\u000b\u0002\u0003\u001fI+7-\u001b9f'R\fG/Z7f]RD\u0001\u0002\f\u0001\u0003\u0012\u0003\u0006I\u0001H\u0001\u0006Y&\u001cH\u000f\t\u0005\u0006]\u0001!\taL\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0005A\n\u0004CA\u0007\u0001\u0011\u0015QR\u00061\u0001\u001d\u0011\u001d\u0019\u0004!!A\u0005\u0002Q\nAaY8qsR\u0011\u0001'\u000e\u0005\b5I\u0002\n\u00111\u0001\u001d\u0011\u001d9\u0004!%A\u0005\u0002a\nabY8qs\u0012\"WMZ1vYR$\u0013'F\u0001:U\ta\"hK\u0001<!\ta\u0014)D\u0001>\u0015\tqt(A\u0005v]\u000eDWmY6fI*\u0011\u0001IE\u0001\u000bC:tw\u000e^1uS>t\u0017B\u0001\">\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b\t\u0002\t\t\u0011\"\u0011F\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\ta\t\u0005\u0002H\u00196\t\u0001J\u0003\u0002J\u0015\u0006!A.\u00198h\u0015\u0005Y\u0015\u0001\u00026bm\u0006L!!\u0014%\u0003\rM#(/\u001b8h\u0011\u001dy\u0005!!A\u0005\u0002A\u000bA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012!\u0015\t\u0003#IK!a\u0015\n\u0003\u0007%sG\u000fC\u0004V\u0001\u0005\u0005I\u0011\u0001,\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0011qK\u0017\t\u0003#aK!!\u0017\n\u0003\u0007\u0005s\u0017\u0010C\u0004\\)\u0006\u0005\t\u0019A)\u0002\u0007a$\u0013\u0007C\u0004^\u0001\u0005\u0005I\u0011\t0\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\u0012a\u0018\t\u0004A\u000e<V\"A1\u000b\u0005\t\u0014\u0012AC2pY2,7\r^5p]&\u0011A-\u0019\u0002\t\u0013R,'/\u0019;pe\"9a\rAA\u0001\n\u00039\u0017\u0001C2b]\u0016\u000bX/\u00197\u0015\u0005!\\\u0007CA\tj\u0013\tQ'CA\u0004C_>dW-\u00198\t\u000fm+\u0017\u0011!a\u0001/\"9Q\u000eAA\u0001\n\u0003r\u0017\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003ECq\u0001\u001d\u0001\u0002\u0002\u0013\u0005\u0013/\u0001\u0005u_N#(/\u001b8h)\u00051\u0005bB:\u0001\u0003\u0003%\t\u0005^\u0001\u0007KF,\u0018\r\\:\u0015\u0005!,\bbB.s\u0003\u0003\u0005\raV\u0004\bo\n\t\t\u0011#\u0001y\u00035\u00195OU3dSB,'\t\\8dWB\u0011Q\"\u001f\u0004\b\u0003\t\t\t\u0011#\u0001{'\rI8P\u0006\t\u0005y~d\u0002'D\u0001~\u0015\tq(#A\u0004sk:$\u0018.\\3\n\u0007\u0005\u0005QPA\tBEN$(/Y2u\rVt7\r^5p]FBaAL=\u0005\u0002\u0005\u0015A#\u0001=\t\u000fAL\u0018\u0011!C#c\"I\u00111B=\u0002\u0002\u0013\u0005\u0015QB\u0001\u0006CB\u0004H.\u001f\u000b\u0004a\u0005=\u0001B\u0002\u000e\u0002\n\u0001\u0007A\u0004C\u0005\u0002\u0014e\f\t\u0011\"!\u0002\u0016\u00059QO\\1qa2LH\u0003BA\f\u0003;\u0001B!EA\r9%\u0019\u00111\u0004\n\u0003\r=\u0003H/[8o\u0011%\ty\"!\u0005\u0002\u0002\u0003\u0007\u0001'A\u0002yIAB\u0011\"a\tz\u0003\u0003%I!!\n\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003O\u00012aRA\u0015\u0013\r\tY\u0003\u0013\u0002\u0007\u001f\nTWm\u0019;")
public class CsRecipeBlock extends ConfigStatement implements Product, Serializable
{
    private final List<RecipeStatement> list;
    
    public static Option<List<RecipeStatement>> unapply(final CsRecipeBlock x$0) {
        return CsRecipeBlock$.MODULE$.unapply(x$0);
    }
    
    public static CsRecipeBlock apply(final List<RecipeStatement> list) {
        return CsRecipeBlock$.MODULE$.apply(list);
    }
    
    public static <A> Function1<List<RecipeStatement>, A> andThen(final Function1<CsRecipeBlock, A> function1) {
        return (Function1<List<RecipeStatement>, A>)CsRecipeBlock$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, CsRecipeBlock> compose(final Function1<A, List<RecipeStatement>> function1) {
        return (Function1<A, CsRecipeBlock>)CsRecipeBlock$.MODULE$.compose((Function1)function1);
    }
    
    public List<RecipeStatement> list() {
        return this.list;
    }
    
    public CsRecipeBlock copy(final List<RecipeStatement> list) {
        return new CsRecipeBlock(list);
    }
    
    public List<RecipeStatement> copy$default$1() {
        return this.list();
    }
    
    public String productPrefix() {
        return "CsRecipeBlock";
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
                return this.list();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CsRecipeBlock;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CsRecipeBlock) {
                final CsRecipeBlock csRecipeBlock = (CsRecipeBlock)x$1;
                final List<RecipeStatement> list = this.list();
                final List<RecipeStatement> list2 = csRecipeBlock.list();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (list == null) {
                            if (list2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!list.equals(list2)) {
                            break Label_0076;
                        }
                        if (csRecipeBlock.canEqual(this)) {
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
    
    public CsRecipeBlock(final List<RecipeStatement> list) {
        this.list = list;
        Product$class.$init$((Product)this);
    }
}
