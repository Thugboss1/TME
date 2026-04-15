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

@ScalaSignature(bytes = "\u0006\u0001\u0005\u001db\u0001B\u0001\u0003\u0001.\u0011\u0011BU:SK\u000eL\u0007/Z:\u000b\u0005\r!\u0011a\u0002:fG&\u0004Xm\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\t\u0001a\u0001C\u0006\t\u0003\u001b9i\u0011AA\u0005\u0003\u001f\t\u0011qBU3dSB,7\u000b^1uK6,g\u000e\u001e\t\u0003#Qi\u0011A\u0005\u0006\u0002'\u0005)1oY1mC&\u0011QC\u0005\u0002\b!J|G-^2u!\t\tr#\u0003\u0002\u0019%\ta1+\u001a:jC2L'0\u00192mK\"A!\u0004\u0001BK\u0002\u0013\u00051$\u0001\u0003mSN$X#\u0001\u000f\u0011\u0007u)CB\u0004\u0002\u001fG9\u0011qDI\u0007\u0002A)\u0011\u0011EC\u0001\u0007yI|w\u000e\u001e \n\u0003MI!\u0001\n\n\u0002\u000fA\f7m[1hK&\u0011ae\n\u0002\u0005\u0019&\u001cHO\u0003\u0002%%!A\u0011\u0006\u0001B\tB\u0003%A$A\u0003mSN$\b\u0005C\u0003,\u0001\u0011\u0005A&\u0001\u0004=S:LGO\u0010\u000b\u0003[9\u0002\"!\u0004\u0001\t\u000biQ\u0003\u0019\u0001\u000f\t\u000fA\u0002\u0011\u0011!C\u0001c\u0005!1m\u001c9z)\ti#\u0007C\u0004\u001b_A\u0005\t\u0019\u0001\u000f\t\u000fQ\u0002\u0011\u0013!C\u0001k\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#\u0001\u001c+\u0005q94&\u0001\u001d\u0011\u0005erT\"\u0001\u001e\u000b\u0005mb\u0014!C;oG\",7m[3e\u0015\ti$#\u0001\u0006b]:|G/\u0019;j_:L!a\u0010\u001e\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004B\u0001\u0005\u0005I\u0011\t\"\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005\u0019\u0005C\u0001#J\u001b\u0005)%B\u0001$H\u0003\u0011a\u0017M\\4\u000b\u0003!\u000bAA[1wC&\u0011!*\u0012\u0002\u0007'R\u0014\u0018N\\4\t\u000f1\u0003\u0011\u0011!C\u0001\u001b\u0006a\u0001O]8ek\u000e$\u0018I]5usV\ta\n\u0005\u0002\u0012\u001f&\u0011\u0001K\u0005\u0002\u0004\u0013:$\bb\u0002*\u0001\u0003\u0003%\taU\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\t!v\u000b\u0005\u0002\u0012+&\u0011aK\u0005\u0002\u0004\u0003:L\bb\u0002-R\u0003\u0003\u0005\rAT\u0001\u0004q\u0012\n\u0004b\u0002.\u0001\u0003\u0003%\teW\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\tA\fE\u0002^ARk\u0011A\u0018\u0006\u0003?J\t!bY8mY\u0016\u001cG/[8o\u0013\t\tgL\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001d\u0019\u0007!!A\u0005\u0002\u0011\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003K\"\u0004\"!\u00054\n\u0005\u001d\u0014\"a\u0002\"p_2,\u0017M\u001c\u0005\b1\n\f\t\u00111\u0001U\u0011\u001dQ\u0007!!A\u0005B-\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002\u001d\"9Q\u000eAA\u0001\n\u0003r\u0017\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003\rCq\u0001\u001d\u0001\u0002\u0002\u0013\u0005\u0013/\u0001\u0004fcV\fGn\u001d\u000b\u0003KJDq\u0001W8\u0002\u0002\u0003\u0007AkB\u0004u\u0005\u0005\u0005\t\u0012A;\u0002\u0013I\u001b(+Z2ja\u0016\u001c\bCA\u0007w\r\u001d\t!!!A\t\u0002]\u001c2A\u001e=\u0017!\u0011IH\u0010H\u0017\u000e\u0003iT!a\u001f\n\u0002\u000fI,h\u000e^5nK&\u0011QP\u001f\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\f\u0004\"B\u0016w\t\u0003yH#A;\t\u000f54\u0018\u0011!C#]\"I\u0011Q\u0001<\u0002\u0002\u0013\u0005\u0015qA\u0001\u0006CB\u0004H.\u001f\u000b\u0004[\u0005%\u0001B\u0002\u000e\u0002\u0004\u0001\u0007A\u0004C\u0005\u0002\u000eY\f\t\u0011\"!\u0002\u0010\u00059QO\\1qa2LH\u0003BA\t\u0003/\u0001B!EA\n9%\u0019\u0011Q\u0003\n\u0003\r=\u0003H/[8o\u0011%\tI\"a\u0003\u0002\u0002\u0003\u0007Q&A\u0002yIAB\u0011\"!\bw\u0003\u0003%I!a\b\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003C\u00012\u0001RA\u0012\u0013\r\t)#\u0012\u0002\u0007\u001f\nTWm\u0019;")
public class RsRecipes extends RecipeStatement implements Product, Serializable
{
    private final List<RecipeStatement> list;
    
    public static Option<List<RecipeStatement>> unapply(final RsRecipes x$0) {
        return RsRecipes$.MODULE$.unapply(x$0);
    }
    
    public static RsRecipes apply(final List<RecipeStatement> list) {
        return RsRecipes$.MODULE$.apply(list);
    }
    
    public static <A> Function1<List<RecipeStatement>, A> andThen(final Function1<RsRecipes, A> function1) {
        return (Function1<List<RecipeStatement>, A>)RsRecipes$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, RsRecipes> compose(final Function1<A, List<RecipeStatement>> function1) {
        return (Function1<A, RsRecipes>)RsRecipes$.MODULE$.compose((Function1)function1);
    }
    
    public List<RecipeStatement> list() {
        return this.list;
    }
    
    public RsRecipes copy(final List<RecipeStatement> list) {
        return new RsRecipes(list);
    }
    
    public List<RecipeStatement> copy$default$1() {
        return this.list();
    }
    
    public String productPrefix() {
        return "RsRecipes";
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
        return x$1 instanceof RsRecipes;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsRecipes) {
                final RsRecipes rsRecipes = (RsRecipes)x$1;
                final List<RecipeStatement> list = this.list();
                final List<RecipeStatement> list2 = rsRecipes.list();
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
                        if (rsRecipes.canEqual(this)) {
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
    
    public RsRecipes(final List<RecipeStatement> list) {
        this.list = list;
        Product$class.$init$((Product)this);
    }
}
