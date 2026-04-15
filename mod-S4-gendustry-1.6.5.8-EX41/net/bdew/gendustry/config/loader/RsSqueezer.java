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
import scala.Tuple6;
import scala.Option;
import net.bdew.lib.recipes.StackRef;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.recipes.RecipeStatement;

@ScalaSignature(bytes = "\u0006\u0001\u0005}e\u0001B\u0001\u0003\u00016\u0011!BU:TcV,WM_3s\u0015\t\u0019A!\u0001\u0004m_\u0006$WM\u001d\u0006\u0003\u000b\u0019\taaY8oM&<'BA\u0004\t\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\u000f-q\u0001\"a\u0004\u000b\u000e\u0003AQ!!\u0005\n\u0002\u000fI,7-\u001b9fg*\u00111\u0003C\u0001\u0004Y&\u0014\u0017BA\u000b\u0011\u0005=\u0011VmY5qKN#\u0018\r^3nK:$\bCA\f\u001b\u001b\u0005A\"\"A\r\u0002\u000bM\u001c\u0017\r\\1\n\u0005mA\"a\u0002)s_\u0012,8\r\u001e\t\u0003/uI!A\b\r\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011\u0001\u0002!Q3A\u0005\u0002\u0005\n!a\u001d;\u0016\u0003\t\u0002\"aD\u0012\n\u0005\u0011\u0002\"\u0001C*uC\u000e\\'+\u001a4\t\u0011\u0019\u0002!\u0011#Q\u0001\n\t\n1a\u001d;!\u0011!A\u0003A!f\u0001\n\u0003I\u0013!\u00024mk&$W#\u0001\u0016\u0011\u0005-bS\"\u0001\u0002\n\u00055\u0012!!\u0003$mk&$7\u000b]3d\u0011!y\u0003A!E!\u0002\u0013Q\u0013A\u00024mk&$\u0007\u0005\u0003\u00052\u0001\tU\r\u0011\"\u00013\u0003\u0011!\u0018.\\3\u0016\u0003M\u0002\"a\u0006\u001b\n\u0005UB\"aA%oi\"Aq\u0007\u0001B\tB\u0003%1'A\u0003uS6,\u0007\u0005\u0003\u0005:\u0001\tU\r\u0011\"\u0001\"\u0003!\u0011X-\u001c8b]R\u001c\b\u0002C\u001e\u0001\u0005#\u0005\u000b\u0011\u0002\u0012\u0002\u0013I,WN\\1oiN\u0004\u0003\u0002C\u001f\u0001\u0005+\u0007I\u0011\u0001\u001a\u0002\r\rD\u0017M\\2f\u0011!y\u0004A!E!\u0002\u0013\u0019\u0014aB2iC:\u001cW\r\t\u0005\t\u0003\u0002\u0011)\u001a!C\u0001\u0005\u0006!Qn\u001c3f+\u0005\u0019\u0005CA\u0016E\u0013\t)%A\u0001\u0006SK\u000eL\u0007/Z'pI\u0016D\u0001b\u0012\u0001\u0003\u0012\u0003\u0006IaQ\u0001\u0006[>$W\r\t\u0005\u0006\u0013\u0002!\tAS\u0001\u0007y%t\u0017\u000e\u001e \u0015\u000f-cUJT(Q#B\u00111\u0006\u0001\u0005\u0006A!\u0003\rA\t\u0005\u0006Q!\u0003\rA\u000b\u0005\u0006c!\u0003\ra\r\u0005\u0006s!\u0003\rA\t\u0005\u0006{!\u0003\ra\r\u0005\u0006\u0003\"\u0003\ra\u0011\u0005\b'\u0002\t\t\u0011\"\u0001U\u0003\u0011\u0019w\u000e]=\u0015\u000f-+fk\u0016-Z5\"9\u0001E\u0015I\u0001\u0002\u0004\u0011\u0003b\u0002\u0015S!\u0003\u0005\rA\u000b\u0005\bcI\u0003\n\u00111\u00014\u0011\u001dI$\u000b%AA\u0002\tBq!\u0010*\u0011\u0002\u0003\u00071\u0007C\u0004B%B\u0005\t\u0019A\"\t\u000fq\u0003\u0011\u0013!C\u0001;\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#\u00010+\u0005\tz6&\u00011\u0011\u0005\u00054W\"\u00012\u000b\u0005\r$\u0017!C;oG\",7m[3e\u0015\t)\u0007$\u0001\u0006b]:|G/\u0019;j_:L!a\u001a2\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004j\u0001E\u0005I\u0011\u00016\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%eU\t1N\u000b\u0002+?\"9Q\u000eAI\u0001\n\u0003q\u0017AD2paf$C-\u001a4bk2$HeM\u000b\u0002_*\u00121g\u0018\u0005\bc\u0002\t\n\u0011\"\u0001^\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIQBqa\u001d\u0001\u0012\u0002\u0013\u0005a.\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u001b\t\u000fU\u0004\u0011\u0013!C\u0001m\u0006q1m\u001c9zI\u0011,g-Y;mi\u00122T#A<+\u0005\r{\u0006bB=\u0001\u0003\u0003%\tE_\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0003m\u00042\u0001`A\u0002\u001b\u0005i(B\u0001@\u0000\u0003\u0011a\u0017M\\4\u000b\u0005\u0005\u0005\u0011\u0001\u00026bm\u0006L1!!\u0002~\u0005\u0019\u0019FO]5oO\"A\u0011\u0011\u0002\u0001\u0002\u0002\u0013\u0005!'\u0001\u0007qe>$Wo\u0019;Be&$\u0018\u0010C\u0005\u0002\u000e\u0001\t\t\u0011\"\u0001\u0002\u0010\u0005q\u0001O]8ek\u000e$X\t\\3nK:$H\u0003BA\t\u0003/\u00012aFA\n\u0013\r\t)\u0002\u0007\u0002\u0004\u0003:L\b\"CA\r\u0003\u0017\t\t\u00111\u00014\u0003\rAH%\r\u0005\n\u0003;\u0001\u0011\u0011!C!\u0003?\tq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0003\u0003C\u0001b!a\t\u0002*\u0005EQBAA\u0013\u0015\r\t9\u0003G\u0001\u000bG>dG.Z2uS>t\u0017\u0002BA\u0016\u0003K\u0011\u0001\"\u0013;fe\u0006$xN\u001d\u0005\n\u0003_\u0001\u0011\u0011!C\u0001\u0003c\t\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0005\u0003g\tI\u0004E\u0002\u0018\u0003kI1!a\u000e\u0019\u0005\u001d\u0011un\u001c7fC:D!\"!\u0007\u0002.\u0005\u0005\t\u0019AA\t\u0011%\ti\u0004AA\u0001\n\u0003\ny$\u0001\u0005iCND7i\u001c3f)\u0005\u0019\u0004\"CA\"\u0001\u0005\u0005I\u0011IA#\u0003!!xn\u0015;sS:<G#A>\t\u0013\u0005%\u0003!!A\u0005B\u0005-\u0013AB3rk\u0006d7\u000f\u0006\u0003\u00024\u00055\u0003BCA\r\u0003\u000f\n\t\u00111\u0001\u0002\u0012\u001dI\u0011\u0011\u000b\u0002\u0002\u0002#\u0005\u00111K\u0001\u000b%N\u001c\u0016/^3fu\u0016\u0014\bcA\u0016\u0002V\u0019A\u0011AAA\u0001\u0012\u0003\t9fE\u0003\u0002V\u0005eC\u0004E\u0006\u0002\\\u0005\u0005$EK\u001a#g\r[UBAA/\u0015\r\ty\u0006G\u0001\beVtG/[7f\u0013\u0011\t\u0019'!\u0018\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>tg\u0007C\u0004J\u0003+\"\t!a\u001a\u0015\u0005\u0005M\u0003BCA\"\u0003+\n\t\u0011\"\u0012\u0002F!Q\u0011QNA+\u0003\u0003%\t)a\u001c\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u001b-\u000b\t(a\u001d\u0002v\u0005]\u0014\u0011PA>\u0011\u0019\u0001\u00131\u000ea\u0001E!1\u0001&a\u001bA\u0002)Ba!MA6\u0001\u0004\u0019\u0004BB\u001d\u0002l\u0001\u0007!\u0005\u0003\u0004>\u0003W\u0002\ra\r\u0005\u0007\u0003\u0006-\u0004\u0019A\"\t\u0015\u0005}\u0014QKA\u0001\n\u0003\u000b\t)A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005\r\u0015q\u0012\t\u0006/\u0005\u0015\u0015\u0011R\u0005\u0004\u0003\u000fC\"AB(qi&|g\u000eE\u0005\u0018\u0003\u0017\u0013#f\r\u00124\u0007&\u0019\u0011Q\u0012\r\u0003\rQ+\b\u000f\\37\u0011%\t\t*! \u0002\u0002\u0003\u00071*A\u0002yIAB!\"!&\u0002V\u0005\u0005I\u0011BAL\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005e\u0005c\u0001?\u0002\u001c&\u0019\u0011QT?\u0003\r=\u0013'.Z2u\u0001")
public class RsSqueezer extends RecipeStatement implements Product, Serializable
{
    private final StackRef st;
    private final FluidSpec fluid;
    private final int time;
    private final StackRef remnants;
    private final int chance;
    private final RecipeMode mode;
    
    public static Option<Tuple6<StackRef, FluidSpec, Object, StackRef, Object, RecipeMode>> unapply(final RsSqueezer x$0) {
        return RsSqueezer$.MODULE$.unapply(x$0);
    }
    
    public static RsSqueezer apply(final StackRef st, final FluidSpec fluid, final int time, final StackRef remnants, final int chance, final RecipeMode mode) {
        return RsSqueezer$.MODULE$.apply(st, fluid, time, remnants, chance, mode);
    }
    
    public static Function1<Tuple6<StackRef, FluidSpec, Object, StackRef, Object, RecipeMode>, RsSqueezer> tupled() {
        return (Function1<Tuple6<StackRef, FluidSpec, Object, StackRef, Object, RecipeMode>, RsSqueezer>)RsSqueezer$.MODULE$.tupled();
    }
    
    public static Function1 curried() {
        return RsSqueezer$.MODULE$.curried();
    }
    
    public StackRef st() {
        return this.st;
    }
    
    public FluidSpec fluid() {
        return this.fluid;
    }
    
    public int time() {
        return this.time;
    }
    
    public StackRef remnants() {
        return this.remnants;
    }
    
    public int chance() {
        return this.chance;
    }
    
    public RecipeMode mode() {
        return this.mode;
    }
    
    public RsSqueezer copy(final StackRef st, final FluidSpec fluid, final int time, final StackRef remnants, final int chance, final RecipeMode mode) {
        return new RsSqueezer(st, fluid, time, remnants, chance, mode);
    }
    
    public StackRef copy$default$1() {
        return this.st();
    }
    
    public FluidSpec copy$default$2() {
        return this.fluid();
    }
    
    public int copy$default$3() {
        return this.time();
    }
    
    public StackRef copy$default$4() {
        return this.remnants();
    }
    
    public int copy$default$5() {
        return this.chance();
    }
    
    public RecipeMode copy$default$6() {
        return this.mode();
    }
    
    public String productPrefix() {
        return "RsSqueezer";
    }
    
    public int productArity() {
        return 6;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 5 -> this.mode();
            case 4 -> BoxesRunTime.boxToInteger(this.chance());
            case 3 -> this.remnants();
            case 2 -> BoxesRunTime.boxToInteger(this.time());
            case 1 -> this.fluid();
            case 0 -> this.st();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsSqueezer;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.st())), Statics.anyHash((Object)this.fluid())), this.time()), Statics.anyHash((Object)this.remnants())), this.chance()), Statics.anyHash((Object)this.mode())), 6);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsSqueezer) {
                final RsSqueezer rsSqueezer = (RsSqueezer)x$1;
                final StackRef st = this.st();
                final StackRef st2 = rsSqueezer.st();
                boolean b = false;
                Label_0197: {
                    Label_0196: {
                        if (st == null) {
                            if (st2 != null) {
                                break Label_0196;
                            }
                        }
                        else if (!st.equals(st2)) {
                            break Label_0196;
                        }
                        final FluidSpec fluid = this.fluid();
                        final FluidSpec fluid2 = rsSqueezer.fluid();
                        if (fluid == null) {
                            if (fluid2 != null) {
                                break Label_0196;
                            }
                        }
                        else if (!fluid.equals(fluid2)) {
                            break Label_0196;
                        }
                        if (this.time() == rsSqueezer.time()) {
                            final StackRef remnants = this.remnants();
                            final StackRef remnants2 = rsSqueezer.remnants();
                            if (remnants == null) {
                                if (remnants2 != null) {
                                    break Label_0196;
                                }
                            }
                            else if (!remnants.equals(remnants2)) {
                                break Label_0196;
                            }
                            if (this.chance() == rsSqueezer.chance()) {
                                final RecipeMode mode = this.mode();
                                final RecipeMode mode2 = rsSqueezer.mode();
                                if (mode == null) {
                                    if (mode2 != null) {
                                        break Label_0196;
                                    }
                                }
                                else if (!mode.equals(mode2)) {
                                    break Label_0196;
                                }
                                if (rsSqueezer.canEqual(this)) {
                                    b = true;
                                    break Label_0197;
                                }
                            }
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
    
    public RsSqueezer(final StackRef st, final FluidSpec fluid, final int time, final StackRef remnants, final int chance, final RecipeMode mode) {
        this.st = st;
        this.fluid = fluid;
        this.time = time;
        this.remnants = remnants;
        this.chance = chance;
        this.mode = mode;
        Product$class.$init$((Product)this);
    }
}
