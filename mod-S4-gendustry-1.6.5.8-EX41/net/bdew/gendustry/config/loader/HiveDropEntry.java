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
import scala.Tuple4;
import scala.Option;
import net.bdew.lib.recipes.StackRef;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005ee\u0001B\u0001\u0003\u00016\u0011Q\u0002S5wK\u0012\u0013x\u000e]#oiJL(BA\u0002\u0005\u0003\u0019aw.\u00193fe*\u0011QAB\u0001\u0007G>tg-[4\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\t\u0001qAc\u0006\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0002#\u0005)1oY1mC&\u00111\u0003\u0005\u0002\u0007\u0003:L(+\u001a4\u0011\u0005=)\u0012B\u0001\f\u0011\u0005\u001d\u0001&o\u001c3vGR\u0004\"a\u0004\r\n\u0005e\u0001\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002C\u000e\u0001\u0005+\u0007I\u0011\u0001\u000f\u0002\r\rD\u0017M\\2f+\u0005i\u0002CA\b\u001f\u0013\ty\u0002CA\u0002J]RD\u0001\"\t\u0001\u0003\u0012\u0003\u0006I!H\u0001\bG\"\fgnY3!\u0011!\u0019\u0003A!f\u0001\n\u0003!\u0013aA;jIV\tQ\u0005\u0005\u0002'S9\u0011qbJ\u0005\u0003QA\ta\u0001\u0015:fI\u00164\u0017B\u0001\u0016,\u0005\u0019\u0019FO]5oO*\u0011\u0001\u0006\u0005\u0005\t[\u0001\u0011\t\u0012)A\u0005K\u0005!Q/\u001b3!\u0011!y\u0003A!f\u0001\n\u0003\u0001\u0014\u0001D5h]>\u0014G.Z*iCJ,W#A\u0019\u0011\u0005=\u0011\u0014BA\u001a\u0011\u0005\u00151En\\1u\u0011!)\u0004A!E!\u0002\u0013\t\u0014!D5h]>\u0014G.Z*iCJ,\u0007\u0005\u0003\u00058\u0001\tU\r\u0011\"\u00019\u0003)\tG\rZ5uS>t\u0017\r\\\u000b\u0002sA\u0019!HQ#\u000f\u0005m\u0002eB\u0001\u001f@\u001b\u0005i$B\u0001 \r\u0003\u0019a$o\\8u}%\t\u0011#\u0003\u0002B!\u00059\u0001/Y2lC\u001e,\u0017BA\"E\u0005\u0011a\u0015n\u001d;\u000b\u0005\u0005\u0003\u0002C\u0001$L\u001b\u00059%B\u0001%J\u0003\u001d\u0011XmY5qKNT!A\u0013\u0005\u0002\u00071L'-\u0003\u0002M\u000f\nA1\u000b^1dWJ+g\r\u0003\u0005O\u0001\tE\t\u0015!\u0003:\u0003-\tG\rZ5uS>t\u0017\r\u001c\u0011\t\u000bA\u0003A\u0011A)\u0002\rqJg.\u001b;?)\u0015\u0011F+\u0016,X!\t\u0019\u0006!D\u0001\u0003\u0011\u0015Yr\n1\u0001\u001e\u0011\u0015\u0019s\n1\u0001&\u0011\u0015ys\n1\u00012\u0011\u00159t\n1\u0001:\u0011\u001dI\u0006!!A\u0005\u0002i\u000bAaY8qsR)!k\u0017/^=\"91\u0004\u0017I\u0001\u0002\u0004i\u0002bB\u0012Y!\u0003\u0005\r!\n\u0005\b_a\u0003\n\u00111\u00012\u0011\u001d9\u0004\f%AA\u0002eBq\u0001\u0019\u0001\u0012\u0002\u0013\u0005\u0011-\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003\tT#!H2,\u0003\u0011\u0004\"!\u001a6\u000e\u0003\u0019T!a\u001a5\u0002\u0013Ut7\r[3dW\u0016$'BA5\u0011\u0003)\tgN\\8uCRLwN\\\u0005\u0003W\u001a\u0014\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001di\u0007!%A\u0005\u00029\fabY8qs\u0012\"WMZ1vYR$#'F\u0001pU\t)3\rC\u0004r\u0001E\u0005I\u0011\u0001:\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%gU\t1O\u000b\u00022G\"9Q\u000fAI\u0001\n\u00031\u0018AD2paf$C-\u001a4bk2$H\u0005N\u000b\u0002o*\u0012\u0011h\u0019\u0005\bs\u0002\t\t\u0011\"\u0011{\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\t1\u0010E\u0002}\u0003\u0007i\u0011! \u0006\u0003}~\fA\u0001\\1oO*\u0011\u0011\u0011A\u0001\u0005U\u00064\u0018-\u0003\u0002+{\"A\u0011q\u0001\u0001\u0002\u0002\u0013\u0005A$\u0001\u0007qe>$Wo\u0019;Be&$\u0018\u0010C\u0005\u0002\f\u0001\t\t\u0011\"\u0001\u0002\u000e\u0005q\u0001O]8ek\u000e$X\t\\3nK:$H\u0003BA\b\u0003+\u00012aDA\t\u0013\r\t\u0019\u0002\u0005\u0002\u0004\u0003:L\b\"CA\f\u0003\u0013\t\t\u00111\u0001\u001e\u0003\rAH%\r\u0005\n\u00037\u0001\u0011\u0011!C!\u0003;\tq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0003\u0003?\u0001b!!\t\u0002(\u0005=QBAA\u0012\u0015\r\t)\u0003E\u0001\u000bG>dG.Z2uS>t\u0017\u0002BA\u0015\u0003G\u0011\u0001\"\u0013;fe\u0006$xN\u001d\u0005\n\u0003[\u0001\u0011\u0011!C\u0001\u0003_\t\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0005\u0003c\t9\u0004E\u0002\u0010\u0003gI1!!\u000e\u0011\u0005\u001d\u0011un\u001c7fC:D!\"a\u0006\u0002,\u0005\u0005\t\u0019AA\b\u0011%\tY\u0004AA\u0001\n\u0003\ni$\u0001\u0005iCND7i\u001c3f)\u0005i\u0002\"CA!\u0001\u0005\u0005I\u0011IA\"\u0003!!xn\u0015;sS:<G#A>\t\u0013\u0005\u001d\u0003!!A\u0005B\u0005%\u0013AB3rk\u0006d7\u000f\u0006\u0003\u00022\u0005-\u0003BCA\f\u0003\u000b\n\t\u00111\u0001\u0002\u0010\u001dI\u0011q\n\u0002\u0002\u0002#\u0005\u0011\u0011K\u0001\u000e\u0011&4X\r\u0012:pa\u0016sGO]=\u0011\u0007M\u000b\u0019F\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA+'\u0015\t\u0019&a\u0016\u0018!%\tI&a\u0018\u001eKEJ$+\u0004\u0002\u0002\\)\u0019\u0011Q\f\t\u0002\u000fI,h\u000e^5nK&!\u0011\u0011MA.\u0005E\t%m\u001d;sC\u000e$h)\u001e8di&|g\u000e\u000e\u0005\b!\u0006MC\u0011AA3)\t\t\t\u0006\u0003\u0006\u0002B\u0005M\u0013\u0011!C#\u0003\u0007B!\"a\u001b\u0002T\u0005\u0005I\u0011QA7\u0003\u0015\t\u0007\u000f\u001d7z)%\u0011\u0016qNA9\u0003g\n)\b\u0003\u0004\u001c\u0003S\u0002\r!\b\u0005\u0007G\u0005%\u0004\u0019A\u0013\t\r=\nI\u00071\u00012\u0011\u00199\u0014\u0011\u000ea\u0001s!Q\u0011\u0011PA*\u0003\u0003%\t)a\u001f\u0002\u000fUt\u0017\r\u001d9msR!\u0011QPAE!\u0015y\u0011qPAB\u0013\r\t\t\t\u0005\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u000f=\t))H\u00132s%\u0019\u0011q\u0011\t\u0003\rQ+\b\u000f\\35\u0011%\tY)a\u001e\u0002\u0002\u0003\u0007!+A\u0002yIAB!\"a$\u0002T\u0005\u0005I\u0011BAI\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005M\u0005c\u0001?\u0002\u0016&\u0019\u0011qS?\u0003\r=\u0013'.Z2u\u0001")
public class HiveDropEntry implements Product, Serializable
{
    private final int chance;
    private final String uid;
    private final float ignobleShare;
    private final List<StackRef> additional;
    
    public static Option<Tuple4<Object, String, Object, List<StackRef>>> unapply(final HiveDropEntry x$0) {
        return HiveDropEntry$.MODULE$.unapply(x$0);
    }
    
    public static HiveDropEntry apply(final int chance, final String uid, final float ignobleShare, final List<StackRef> additional) {
        return HiveDropEntry$.MODULE$.apply(chance, uid, ignobleShare, additional);
    }
    
    public static Function1<Tuple4<Object, String, Object, List<StackRef>>, HiveDropEntry> tupled() {
        return (Function1<Tuple4<Object, String, Object, List<StackRef>>, HiveDropEntry>)HiveDropEntry$.MODULE$.tupled();
    }
    
    public static Function1<Object, Function1<String, Function1<Object, Function1<List<StackRef>, HiveDropEntry>>>> curried() {
        return (Function1<Object, Function1<String, Function1<Object, Function1<List<StackRef>, HiveDropEntry>>>>)HiveDropEntry$.MODULE$.curried();
    }
    
    public int chance() {
        return this.chance;
    }
    
    public String uid() {
        return this.uid;
    }
    
    public float ignobleShare() {
        return this.ignobleShare;
    }
    
    public List<StackRef> additional() {
        return this.additional;
    }
    
    public HiveDropEntry copy(final int chance, final String uid, final float ignobleShare, final List<StackRef> additional) {
        return new HiveDropEntry(chance, uid, ignobleShare, additional);
    }
    
    public int copy$default$1() {
        return this.chance();
    }
    
    public String copy$default$2() {
        return this.uid();
    }
    
    public float copy$default$3() {
        return this.ignobleShare();
    }
    
    public List<StackRef> copy$default$4() {
        return this.additional();
    }
    
    public String productPrefix() {
        return "HiveDropEntry";
    }
    
    public int productArity() {
        return 4;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 3 -> this.additional();
            case 2 -> BoxesRunTime.boxToFloat(this.ignobleShare());
            case 1 -> this.uid();
            case 0 -> BoxesRunTime.boxToInteger(this.chance());
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HiveDropEntry;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, this.chance()), Statics.anyHash((Object)this.uid())), Statics.floatHash(this.ignobleShare())), Statics.anyHash((Object)this.additional())), 4);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof HiveDropEntry) {
                final HiveDropEntry hiveDropEntry = (HiveDropEntry)x$1;
                boolean b = false;
                Label_0134: {
                    Label_0133: {
                        if (this.chance() == hiveDropEntry.chance()) {
                            final String uid = this.uid();
                            final String uid2 = hiveDropEntry.uid();
                            if (uid == null) {
                                if (uid2 != null) {
                                    break Label_0133;
                                }
                            }
                            else if (!uid.equals(uid2)) {
                                break Label_0133;
                            }
                            if (this.ignobleShare() == hiveDropEntry.ignobleShare()) {
                                final List<StackRef> additional = this.additional();
                                final List<StackRef> additional2 = hiveDropEntry.additional();
                                if (additional == null) {
                                    if (additional2 != null) {
                                        break Label_0133;
                                    }
                                }
                                else if (!additional.equals(additional2)) {
                                    break Label_0133;
                                }
                                if (hiveDropEntry.canEqual(this)) {
                                    b = true;
                                    break Label_0134;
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
    
    public HiveDropEntry(final int chance, final String uid, final float ignobleShare, final List<StackRef> additional) {
        this.chance = chance;
        this.uid = uid;
        this.ignobleShare = ignobleShare;
        this.additional = additional;
        Product$class.$init$((Product)this);
    }
}
