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
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.recipes.RecipeStatement;

@ScalaSignature(bytes = "\u0006\u0001\u0005}f\u0001B\u0001\u0003\u00016\u0011!BU:NkR\fG/[8o\u0015\t\u0019A!\u0001\u0004m_\u0006$WM\u001d\u0006\u0003\u000b\u0019\taaY8oM&<'BA\u0004\t\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\u000f-q\u0001\"a\u0004\u000b\u000e\u0003AQ!!\u0005\n\u0002\u000fI,7-\u001b9fg*\u00111\u0003C\u0001\u0004Y&\u0014\u0017BA\u000b\u0011\u0005=\u0011VmY5qKN#\u0018\r^3nK:$\bCA\f\u001b\u001b\u0005A\"\"A\r\u0002\u000bM\u001c\u0017\r\\1\n\u0005mA\"a\u0002)s_\u0012,8\r\u001e\t\u0003/uI!A\b\r\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011\u0001\u0002!Q3A\u0005\u0002\u0005\nq\u0001]1sK:$\u0018'F\u0001#!\t\u0019cE\u0004\u0002\u0018I%\u0011Q\u0005G\u0001\u0007!J,G-\u001a4\n\u0005\u001dB#AB*ue&twM\u0003\u0002&1!A!\u0006\u0001B\tB\u0003%!%\u0001\u0005qCJ,g\u000e^\u0019!\u0011!a\u0003A!f\u0001\n\u0003\t\u0013a\u00029be\u0016tGO\r\u0005\t]\u0001\u0011\t\u0012)A\u0005E\u0005A\u0001/\u0019:f]R\u0014\u0004\u0005\u0003\u00051\u0001\tU\r\u0011\"\u0001\"\u0003\u0019\u0011Xm];mi\"A!\u0007\u0001B\tB\u0003%!%A\u0004sKN,H\u000e\u001e\u0011\t\u0011Q\u0002!Q3A\u0005\u0002U\naa\u00195b]\u000e,W#\u0001\u001c\u0011\u0005]9\u0014B\u0001\u001d\u0019\u0005\u00151En\\1u\u0011!Q\u0004A!E!\u0002\u00131\u0014aB2iC:\u001cW\r\t\u0005\ty\u0001\u0011)\u001a!C\u0001{\u000511/Z2sKR,\u0012A\u0010\t\u0003/}J!\u0001\u0011\r\u0003\u000f\t{w\u000e\\3b]\"A!\t\u0001B\tB\u0003%a(A\u0004tK\u000e\u0014X\r\u001e\u0011\t\u0011\u0011\u0003!Q3A\u0005\u0002\u0015\u000bAB]3rk&\u0014X-\\3oiN,\u0012A\u0012\t\u0004\u000f>\u0013fB\u0001%N\u001d\tIE*D\u0001K\u0015\tYE\"\u0001\u0004=e>|GOP\u0005\u00023%\u0011a\nG\u0001\ba\u0006\u001c7.Y4f\u0013\t\u0001\u0016K\u0001\u0003MSN$(B\u0001(\u0019!\t\u0019F+D\u0001\u0003\u0013\t)&AA\nNkR\fG/[8o%\u0016\fX/\u001b:f[\u0016tG\u000f\u0003\u0005X\u0001\tE\t\u0015!\u0003G\u00035\u0011X-];je\u0016lWM\u001c;tA!)\u0011\f\u0001C\u00015\u00061A(\u001b8jiz\"ra\u0017/^=~\u0003\u0017\r\u0005\u0002T\u0001!)\u0001\u0005\u0017a\u0001E!)A\u0006\u0017a\u0001E!)\u0001\u0007\u0017a\u0001E!)A\u0007\u0017a\u0001m!)A\b\u0017a\u0001}!)A\t\u0017a\u0001\r\"91\rAA\u0001\n\u0003!\u0017\u0001B2paf$raW3gO\"L'\u000eC\u0004!EB\u0005\t\u0019\u0001\u0012\t\u000f1\u0012\u0007\u0013!a\u0001E!9\u0001G\u0019I\u0001\u0002\u0004\u0011\u0003b\u0002\u001bc!\u0003\u0005\rA\u000e\u0005\by\t\u0004\n\u00111\u0001?\u0011\u001d!%\r%AA\u0002\u0019Cq\u0001\u001c\u0001\u0012\u0002\u0013\u0005Q.\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u00039T#AI8,\u0003A\u0004\"!\u001d<\u000e\u0003IT!a\u001d;\u0002\u0013Ut7\r[3dW\u0016$'BA;\u0019\u0003)\tgN\\8uCRLwN\\\u0005\u0003oJ\u0014\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001dI\b!%A\u0005\u00025\fabY8qs\u0012\"WMZ1vYR$#\u0007C\u0004|\u0001E\u0005I\u0011A7\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%g!9Q\u0010AI\u0001\n\u0003q\u0018AD2paf$C-\u001a4bk2$H\u0005N\u000b\u0002\u007f*\u0012ag\u001c\u0005\n\u0003\u0007\u0001\u0011\u0013!C\u0001\u0003\u000b\tabY8qs\u0012\"WMZ1vYR$S'\u0006\u0002\u0002\b)\u0012ah\u001c\u0005\n\u0003\u0017\u0001\u0011\u0013!C\u0001\u0003\u001b\tabY8qs\u0012\"WMZ1vYR$c'\u0006\u0002\u0002\u0010)\u0012ai\u001c\u0005\n\u0003'\u0001\u0011\u0011!C!\u0003+\tQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DXCAA\f!\u0011\tI\"a\t\u000e\u0005\u0005m!\u0002BA\u000f\u0003?\tA\u0001\\1oO*\u0011\u0011\u0011E\u0001\u0005U\u00064\u0018-C\u0002(\u00037A\u0011\"a\n\u0001\u0003\u0003%\t!!\u000b\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0005\u0005-\u0002cA\f\u0002.%\u0019\u0011q\u0006\r\u0003\u0007%sG\u000fC\u0005\u00024\u0001\t\t\u0011\"\u0001\u00026\u0005q\u0001O]8ek\u000e$X\t\\3nK:$H\u0003BA\u001c\u0003{\u00012aFA\u001d\u0013\r\tY\u0004\u0007\u0002\u0004\u0003:L\bBCA \u0003c\t\t\u00111\u0001\u0002,\u0005\u0019\u0001\u0010J\u0019\t\u0013\u0005\r\u0003!!A\u0005B\u0005\u0015\u0013a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\u0005\u001d\u0003CBA%\u0003\u001f\n9$\u0004\u0002\u0002L)\u0019\u0011Q\n\r\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u0002R\u0005-#\u0001C%uKJ\fGo\u001c:\t\u0013\u0005U\u0003!!A\u0005\u0002\u0005]\u0013\u0001C2b]\u0016\u000bX/\u00197\u0015\u0007y\nI\u0006\u0003\u0006\u0002@\u0005M\u0013\u0011!a\u0001\u0003oA\u0011\"!\u0018\u0001\u0003\u0003%\t%a\u0018\u0002\u0011!\f7\u000f[\"pI\u0016$\"!a\u000b\t\u0013\u0005\r\u0004!!A\u0005B\u0005\u0015\u0014\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0005\u0005]\u0001\"CA5\u0001\u0005\u0005I\u0011IA6\u0003\u0019)\u0017/^1mgR\u0019a(!\u001c\t\u0015\u0005}\u0012qMA\u0001\u0002\u0004\t9dB\u0005\u0002r\t\t\t\u0011#\u0001\u0002t\u0005Q!k]'vi\u0006$\u0018n\u001c8\u0011\u0007M\u000b)H\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA<'\u0015\t)(!\u001f\u001d!-\tY(!!#E\t2dHR.\u000e\u0005\u0005u$bAA@1\u00059!/\u001e8uS6,\u0017\u0002BAB\u0003{\u0012\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c87\u0011\u001dI\u0016Q\u000fC\u0001\u0003\u000f#\"!a\u001d\t\u0015\u0005\r\u0014QOA\u0001\n\u000b\n)\u0007\u0003\u0006\u0002\u000e\u0006U\u0014\u0011!CA\u0003\u001f\u000bQ!\u00199qYf$RbWAI\u0003'\u000b)*a&\u0002\u001a\u0006m\u0005B\u0002\u0011\u0002\f\u0002\u0007!\u0005\u0003\u0004-\u0003\u0017\u0003\rA\t\u0005\u0007a\u0005-\u0005\u0019\u0001\u0012\t\rQ\nY\t1\u00017\u0011\u0019a\u00141\u0012a\u0001}!1A)a#A\u0002\u0019C!\"a(\u0002v\u0005\u0005I\u0011QAQ\u0003\u001d)h.\u00199qYf$B!a)\u00020B)q#!*\u0002*&\u0019\u0011q\u0015\r\u0003\r=\u0003H/[8o!%9\u00121\u0016\u0012#EYrd)C\u0002\u0002.b\u0011a\u0001V;qY\u00164\u0004\"CAY\u0003;\u000b\t\u00111\u0001\\\u0003\rAH\u0005\r\u0005\u000b\u0003k\u000b)(!A\u0005\n\u0005]\u0016a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!!/\u0011\t\u0005e\u00111X\u0005\u0005\u0003{\u000bYB\u0001\u0004PE*,7\r\u001e")
public class RsMutation extends RecipeStatement implements Product, Serializable
{
    private final String parent1;
    private final String parent2;
    private final String result;
    private final float chance;
    private final boolean secret;
    private final List<MutationRequirement> requirements;
    
    public static Option<Tuple6<String, String, String, Object, Object, List<MutationRequirement>>> unapply(final RsMutation x$0) {
        return RsMutation$.MODULE$.unapply(x$0);
    }
    
    public static RsMutation apply(final String parent1, final String parent2, final String result, final float chance, final boolean secret, final List<MutationRequirement> requirements) {
        return RsMutation$.MODULE$.apply(parent1, parent2, result, chance, secret, requirements);
    }
    
    public static Function1<Tuple6<String, String, String, Object, Object, List<MutationRequirement>>, RsMutation> tupled() {
        return (Function1<Tuple6<String, String, String, Object, Object, List<MutationRequirement>>, RsMutation>)RsMutation$.MODULE$.tupled();
    }
    
    public static Function1 curried() {
        return RsMutation$.MODULE$.curried();
    }
    
    public String parent1() {
        return this.parent1;
    }
    
    public String parent2() {
        return this.parent2;
    }
    
    public String result() {
        return this.result;
    }
    
    public float chance() {
        return this.chance;
    }
    
    public boolean secret() {
        return this.secret;
    }
    
    public List<MutationRequirement> requirements() {
        return this.requirements;
    }
    
    public RsMutation copy(final String parent1, final String parent2, final String result, final float chance, final boolean secret, final List<MutationRequirement> requirements) {
        return new RsMutation(parent1, parent2, result, chance, secret, requirements);
    }
    
    public String copy$default$1() {
        return this.parent1();
    }
    
    public String copy$default$2() {
        return this.parent2();
    }
    
    public String copy$default$3() {
        return this.result();
    }
    
    public float copy$default$4() {
        return this.chance();
    }
    
    public boolean copy$default$5() {
        return this.secret();
    }
    
    public List<MutationRequirement> copy$default$6() {
        return this.requirements();
    }
    
    public String productPrefix() {
        return "RsMutation";
    }
    
    public int productArity() {
        return 6;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 5 -> this.requirements();
            case 4 -> BoxesRunTime.boxToBoolean(this.secret());
            case 3 -> BoxesRunTime.boxToFloat(this.chance());
            case 2 -> this.result();
            case 1 -> this.parent2();
            case 0 -> this.parent1();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsMutation;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.parent1())), Statics.anyHash((Object)this.parent2())), Statics.anyHash((Object)this.result())), Statics.floatHash(this.chance())), this.secret() ? 1231 : 1237), Statics.anyHash((Object)this.requirements())), 6);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsMutation) {
                final RsMutation rsMutation = (RsMutation)x$1;
                final String parent1 = this.parent1();
                final String parent2 = rsMutation.parent1();
                boolean b = false;
                Label_0198: {
                    Label_0197: {
                        if (parent1 == null) {
                            if (parent2 != null) {
                                break Label_0197;
                            }
                        }
                        else if (!parent1.equals(parent2)) {
                            break Label_0197;
                        }
                        final String parent3 = this.parent2();
                        final String parent4 = rsMutation.parent2();
                        if (parent3 == null) {
                            if (parent4 != null) {
                                break Label_0197;
                            }
                        }
                        else if (!parent3.equals(parent4)) {
                            break Label_0197;
                        }
                        final String result = this.result();
                        final String result2 = rsMutation.result();
                        if (result == null) {
                            if (result2 != null) {
                                break Label_0197;
                            }
                        }
                        else if (!result.equals(result2)) {
                            break Label_0197;
                        }
                        if (this.chance() == rsMutation.chance() && this.secret() == rsMutation.secret()) {
                            final List<MutationRequirement> requirements = this.requirements();
                            final List<MutationRequirement> requirements2 = rsMutation.requirements();
                            if (requirements == null) {
                                if (requirements2 != null) {
                                    break Label_0197;
                                }
                            }
                            else if (!requirements.equals(requirements2)) {
                                break Label_0197;
                            }
                            if (rsMutation.canEqual(this)) {
                                b = true;
                                break Label_0198;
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
    
    public RsMutation(final String parent1, final String parent2, final String result, final float chance, final boolean secret, final List<MutationRequirement> requirements) {
        this.parent1 = parent1;
        this.parent2 = parent2;
        this.result = result;
        this.chance = chance;
        this.secret = secret;
        this.requirements = requirements;
        Product$class.$init$((Product)this);
    }
}
