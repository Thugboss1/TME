// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import net.bdew.lib.recipes.StackRef;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u00055c\u0001B\u0001\u0003\u00016\u0011\u0011BR!E'B\u0014X-\u00193\u000b\u0005\r!\u0011A\u00027pC\u0012,'O\u0003\u0002\u0006\r\u000511m\u001c8gS\u001eT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019R\u0001\u0001\b\u00151m\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007CA\u000b\u0017\u001b\u0005\u0011\u0011BA\f\u0003\u0005a1En\\<fe\u0006cG.\u001a7f\t\u001647\u000b^1uK6,g\u000e\u001e\t\u0003\u001feI!A\u0007\t\u0003\u000fA\u0013x\u000eZ;diB\u0011q\u0002H\u0005\u0003;A\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001b\b\u0001\u0003\u0016\u0004%\t\u0001I\u0001\u0006E2|7m[\u000b\u0002CA\u0011!eJ\u0007\u0002G)\u0011A%J\u0001\be\u0016\u001c\u0017\u000e]3t\u0015\t1\u0003\"A\u0002mS\nL!\u0001K\u0012\u0003\u0011M#\u0018mY6SK\u001aD\u0001B\u000b\u0001\u0003\u0012\u0003\u0006I!I\u0001\u0007E2|7m\u001b\u0011\t\u00111\u0002!Q3A\u0005\u00025\naa^3jO\"$X#\u0001\u0018\u0011\u0005=y\u0013B\u0001\u0019\u0011\u0005\u0019!u.\u001e2mK\"A!\u0007\u0001B\tB\u0003%a&A\u0004xK&<\u0007\u000e\u001e\u0011\t\u000bQ\u0002A\u0011A\u001b\u0002\rqJg.\u001b;?)\r1t\u0007\u000f\t\u0003+\u0001AQaH\u001aA\u0002\u0005BQ\u0001L\u001aA\u00029BqA\u000f\u0001\u0002\u0002\u0013\u00051(\u0001\u0003d_BLHc\u0001\u001c={!9q$\u000fI\u0001\u0002\u0004\t\u0003b\u0002\u0017:!\u0003\u0005\rA\f\u0005\b\u007f\u0001\t\n\u0011\"\u0001A\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012!\u0011\u0016\u0003C\t[\u0013a\u0011\t\u0003\t&k\u0011!\u0012\u0006\u0003\r\u001e\u000b\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005!\u0003\u0012AC1o]>$\u0018\r^5p]&\u0011!*\u0012\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007b\u0002'\u0001#\u0003%\t!T\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00133+\u0005q%F\u0001\u0018C\u0011\u001d\u0001\u0006!!A\u0005BE\u000bQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#\u0001*\u0011\u0005MCV\"\u0001+\u000b\u0005U3\u0016\u0001\u00027b]\u001eT\u0011aV\u0001\u0005U\u00064\u0018-\u0003\u0002Z)\n11\u000b\u001e:j]\u001eDqa\u0017\u0001\u0002\u0002\u0013\u0005A,\u0001\u0007qe>$Wo\u0019;Be&$\u00180F\u0001^!\tya,\u0003\u0002`!\t\u0019\u0011J\u001c;\t\u000f\u0005\u0004\u0011\u0011!C\u0001E\u0006q\u0001O]8ek\u000e$X\t\\3nK:$HCA2g!\tyA-\u0003\u0002f!\t\u0019\u0011I\\=\t\u000f\u001d\u0004\u0017\u0011!a\u0001;\u0006\u0019\u0001\u0010J\u0019\t\u000f%\u0004\u0011\u0011!C!U\u0006y\u0001O]8ek\u000e$\u0018\n^3sCR|'/F\u0001l!\rawnY\u0007\u0002[*\u0011a\u000eE\u0001\u000bG>dG.Z2uS>t\u0017B\u00019n\u0005!IE/\u001a:bi>\u0014\bb\u0002:\u0001\u0003\u0003%\ta]\u0001\tG\u0006tW)];bYR\u0011Ao\u001e\t\u0003\u001fUL!A\u001e\t\u0003\u000f\t{w\u000e\\3b]\"9q-]A\u0001\u0002\u0004\u0019\u0007bB=\u0001\u0003\u0003%\tE_\u0001\tQ\u0006\u001c\bnQ8eKR\tQ\fC\u0004}\u0001\u0005\u0005I\u0011I?\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012A\u0015\u0005\t\u007f\u0002\t\t\u0011\"\u0011\u0002\u0002\u00051Q-];bYN$2\u0001^A\u0002\u0011\u001d9g0!AA\u0002\r<\u0011\"a\u0002\u0003\u0003\u0003E\t!!\u0003\u0002\u0013\u0019\u000bEi\u00159sK\u0006$\u0007cA\u000b\u0002\f\u0019A\u0011AAA\u0001\u0012\u0003\tiaE\u0003\u0002\f\u0005=1\u0004E\u0004\u0002\u0012\u0005]\u0011E\f\u001c\u000e\u0005\u0005M!bAA\u000b!\u00059!/\u001e8uS6,\u0017\u0002BA\r\u0003'\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c83\u0011\u001d!\u00141\u0002C\u0001\u0003;!\"!!\u0003\t\u0011q\fY!!A\u0005FuD!\"a\t\u0002\f\u0005\u0005I\u0011QA\u0013\u0003\u0015\t\u0007\u000f\u001d7z)\u00151\u0014qEA\u0015\u0011\u0019y\u0012\u0011\u0005a\u0001C!1A&!\tA\u00029B!\"!\f\u0002\f\u0005\u0005I\u0011QA\u0018\u0003\u001d)h.\u00199qYf$B!!\r\u0002>A)q\"a\r\u00028%\u0019\u0011Q\u0007\t\u0003\r=\u0003H/[8o!\u0015y\u0011\u0011H\u0011/\u0013\r\tY\u0004\u0005\u0002\u0007)V\u0004H.\u001a\u001a\t\u0013\u0005}\u00121FA\u0001\u0002\u00041\u0014a\u0001=%a!Q\u00111IA\u0006\u0003\u0003%I!!\u0012\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003\u000f\u00022aUA%\u0013\r\tY\u0005\u0016\u0002\u0007\u001f\nTWm\u0019;")
public class FADSpread implements FlowerAlleleDefStatement, Product, Serializable
{
    private final StackRef block;
    private final double weight;
    
    public static Option<Tuple2<StackRef, Object>> unapply(final FADSpread x$0) {
        return FADSpread$.MODULE$.unapply(x$0);
    }
    
    public static FADSpread apply(final StackRef block, final double weight) {
        return FADSpread$.MODULE$.apply(block, weight);
    }
    
    public static Function1<Tuple2<StackRef, Object>, FADSpread> tupled() {
        return (Function1<Tuple2<StackRef, Object>, FADSpread>)FADSpread$.MODULE$.tupled();
    }
    
    public static Function1<StackRef, Function1<Object, FADSpread>> curried() {
        return (Function1<StackRef, Function1<Object, FADSpread>>)FADSpread$.MODULE$.curried();
    }
    
    public StackRef block() {
        return this.block;
    }
    
    public double weight() {
        return this.weight;
    }
    
    public FADSpread copy(final StackRef block, final double weight) {
        return new FADSpread(block, weight);
    }
    
    public StackRef copy$default$1() {
        return this.block();
    }
    
    public double copy$default$2() {
        return this.weight();
    }
    
    public String productPrefix() {
        return "FADSpread";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> BoxesRunTime.boxToDouble(this.weight());
            case 0 -> this.block();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof FADSpread;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.block())), Statics.doubleHash(this.weight())), 2);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof FADSpread) {
                final FADSpread fadSpread = (FADSpread)x$1;
                final StackRef block = this.block();
                final StackRef block2 = fadSpread.block();
                boolean b = false;
                Label_0090: {
                    Label_0089: {
                        if (block == null) {
                            if (block2 != null) {
                                break Label_0089;
                            }
                        }
                        else if (!block.equals(block2)) {
                            break Label_0089;
                        }
                        if (this.weight() == fadSpread.weight() && fadSpread.canEqual(this)) {
                            b = true;
                            break Label_0090;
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
    
    public FADSpread(final StackRef block, final double weight) {
        this.block = block;
        this.weight = weight;
        Product$class.$init$((Product)this);
    }
}
