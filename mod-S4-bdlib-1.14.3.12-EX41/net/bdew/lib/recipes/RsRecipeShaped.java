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
import scala.Tuple3;
import scala.Option;
import scala.collection.Seq;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u00055d\u0001B\u0001\u0003\u0001.\u0011aBU:SK\u000eL\u0007/Z*iCB,GM\u0003\u0002\u0004\t\u00059!/Z2ja\u0016\u001c(BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001a\u0005\u0003\u0001\u0019A1\u0002CA\u0007\u000f\u001b\u0005\u0011\u0011BA\b\u0003\u0005E\u0019%/\u00194uS:<7\u000b^1uK6,g\u000e\u001e\t\u0003#Qi\u0011A\u0005\u0006\u0002'\u0005)1oY1mC&\u0011QC\u0005\u0002\b!J|G-^2u!\t\tr#\u0003\u0002\u0019%\ta1+\u001a:jC2L'0\u00192mK\"A!\u0004\u0001BK\u0002\u0013\u00051$A\u0002sK\u000e,\u0012\u0001\b\t\u0004;\u0015BcB\u0001\u0010$\u001d\ty\"%D\u0001!\u0015\t\t#\"\u0001\u0004=e>|GOP\u0005\u0002'%\u0011AEE\u0001\ba\u0006\u001c7.Y4f\u0013\t1sEA\u0002TKFT!\u0001\n\n\u0011\u0005%bcBA\t+\u0013\tY##\u0001\u0004Qe\u0016$WMZ\u0005\u0003[9\u0012aa\u0015;sS:<'BA\u0016\u0013\u0011!\u0001\u0004A!E!\u0002\u0013a\u0012\u0001\u0002:fG\u0002B\u0001B\r\u0001\u0003\u0016\u0004%\taM\u0001\u0007e\u0016\u001cX\u000f\u001c;\u0016\u0003Q\u0002\"!D\u001b\n\u0005Y\u0012!\u0001C*uC\u000e\\'+\u001a4\t\u0011a\u0002!\u0011#Q\u0001\nQ\nqA]3tk2$\b\u0005\u0003\u0005;\u0001\tU\r\u0011\"\u0001<\u0003\r\u0019g\u000e^\u000b\u0002yA\u0011\u0011#P\u0005\u0003}I\u00111!\u00138u\u0011!\u0001\u0005A!E!\u0002\u0013a\u0014\u0001B2oi\u0002BQA\u0011\u0001\u0005\u0002\r\u000ba\u0001P5oSRtD\u0003\u0002#F\r\u001e\u0003\"!\u0004\u0001\t\u000bi\t\u0005\u0019\u0001\u000f\t\u000bI\n\u0005\u0019\u0001\u001b\t\u000bi\n\u0005\u0019\u0001\u001f\t\u000f%\u0003\u0011\u0011!C\u0001\u0015\u0006!1m\u001c9z)\u0011!5\nT'\t\u000fiA\u0005\u0013!a\u00019!9!\u0007\u0013I\u0001\u0002\u0004!\u0004b\u0002\u001eI!\u0003\u0005\r\u0001\u0010\u0005\b\u001f\u0002\t\n\u0011\"\u0001Q\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012!\u0015\u0016\u00039I[\u0013a\u0015\t\u0003)fk\u0011!\u0016\u0006\u0003-^\u000b\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005a\u0013\u0012AC1o]>$\u0018\r^5p]&\u0011!,\u0016\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007b\u0002/\u0001#\u0003%\t!X\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00133+\u0005q&F\u0001\u001bS\u0011\u001d\u0001\u0007!%A\u0005\u0002\u0005\fabY8qs\u0012\"WMZ1vYR$3'F\u0001cU\ta$\u000bC\u0004e\u0001\u0005\u0005I\u0011I3\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u00051\u0007CA4m\u001b\u0005A'BA5k\u0003\u0011a\u0017M\\4\u000b\u0003-\fAA[1wC&\u0011Q\u0006\u001b\u0005\b]\u0002\t\t\u0011\"\u0001<\u00031\u0001(o\u001c3vGR\f%/\u001b;z\u0011\u001d\u0001\b!!A\u0005\u0002E\fa\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002skB\u0011\u0011c]\u0005\u0003iJ\u00111!\u00118z\u0011\u001d1x.!AA\u0002q\n1\u0001\u001f\u00132\u0011\u001dA\b!!A\u0005Be\fq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0002uB\u00191P :\u000e\u0003qT!! \n\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002\u0000y\nA\u0011\n^3sCR|'\u000fC\u0005\u0002\u0004\u0001\t\t\u0011\"\u0001\u0002\u0006\u0005A1-\u00198FcV\fG\u000e\u0006\u0003\u0002\b\u00055\u0001cA\t\u0002\n%\u0019\u00111\u0002\n\u0003\u000f\t{w\u000e\\3b]\"Aa/!\u0001\u0002\u0002\u0003\u0007!\u000fC\u0005\u0002\u0012\u0001\t\t\u0011\"\u0011\u0002\u0014\u0005A\u0001.Y:i\u0007>$W\rF\u0001=\u0011%\t9\u0002AA\u0001\n\u0003\nI\"\u0001\u0005u_N#(/\u001b8h)\u00051\u0007\"CA\u000f\u0001\u0005\u0005I\u0011IA\u0010\u0003\u0019)\u0017/^1mgR!\u0011qAA\u0011\u0011!1\u00181DA\u0001\u0002\u0004\u0011x!CA\u0013\u0005\u0005\u0005\t\u0012AA\u0014\u00039\u00116OU3dSB,7\u000b[1qK\u0012\u00042!DA\u0015\r!\t!!!A\t\u0002\u0005-2#BA\u0015\u0003[1\u0002\u0003CA\u0018\u0003kaB\u0007\u0010#\u000e\u0005\u0005E\"bAA\u001a%\u00059!/\u001e8uS6,\u0017\u0002BA\u001c\u0003c\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c84\u0011\u001d\u0011\u0015\u0011\u0006C\u0001\u0003w!\"!a\n\t\u0015\u0005]\u0011\u0011FA\u0001\n\u000b\nI\u0002\u0003\u0006\u0002B\u0005%\u0012\u0011!CA\u0003\u0007\nQ!\u00199qYf$r\u0001RA#\u0003\u000f\nI\u0005\u0003\u0004\u001b\u0003\u007f\u0001\r\u0001\b\u0005\u0007e\u0005}\u0002\u0019\u0001\u001b\t\ri\ny\u00041\u0001=\u0011)\ti%!\u000b\u0002\u0002\u0013\u0005\u0015qJ\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\t\t&!\u0018\u0011\u000bE\t\u0019&a\u0016\n\u0007\u0005U#C\u0001\u0004PaRLwN\u001c\t\u0007#\u0005eC\u0004\u000e\u001f\n\u0007\u0005m#C\u0001\u0004UkBdWm\r\u0005\n\u0003?\nY%!AA\u0002\u0011\u000b1\u0001\u001f\u00131\u0011)\t\u0019'!\u000b\u0002\u0002\u0013%\u0011QM\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002hA\u0019q-!\u001b\n\u0007\u0005-\u0004N\u0001\u0004PE*,7\r\u001e")
public class RsRecipeShaped extends CraftingStatement implements Product, Serializable
{
    private final Seq<String> rec;
    private final StackRef result;
    private final int cnt;
    
    public static Option<Tuple3<Seq<String>, StackRef, Object>> unapply(final RsRecipeShaped x$0) {
        return RsRecipeShaped$.MODULE$.unapply(x$0);
    }
    
    public static RsRecipeShaped apply(final Seq<String> rec, final StackRef result, final int cnt) {
        return RsRecipeShaped$.MODULE$.apply(rec, result, cnt);
    }
    
    public static Function1<Tuple3<Seq<String>, StackRef, Object>, RsRecipeShaped> tupled() {
        return (Function1<Tuple3<Seq<String>, StackRef, Object>, RsRecipeShaped>)RsRecipeShaped$.MODULE$.tupled();
    }
    
    public static Function1<Seq<String>, Function1<StackRef, Function1<Object, RsRecipeShaped>>> curried() {
        return (Function1<Seq<String>, Function1<StackRef, Function1<Object, RsRecipeShaped>>>)RsRecipeShaped$.MODULE$.curried();
    }
    
    public Seq<String> rec() {
        return this.rec;
    }
    
    @Override
    public StackRef result() {
        return this.result;
    }
    
    public int cnt() {
        return this.cnt;
    }
    
    public RsRecipeShaped copy(final Seq<String> rec, final StackRef result, final int cnt) {
        return new RsRecipeShaped(rec, result, cnt);
    }
    
    public Seq<String> copy$default$1() {
        return this.rec();
    }
    
    public StackRef copy$default$2() {
        return this.result();
    }
    
    public int copy$default$3() {
        return this.cnt();
    }
    
    public String productPrefix() {
        return "RsRecipeShaped";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToInteger(this.cnt());
            case 1 -> this.result();
            case 0 -> this.rec();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsRecipeShaped;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.rec())), Statics.anyHash((Object)this.result())), this.cnt()), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsRecipeShaped) {
                final RsRecipeShaped rsRecipeShaped = (RsRecipeShaped)x$1;
                final Seq<String> rec = this.rec();
                final Seq<String> rec2 = rsRecipeShaped.rec();
                boolean b = false;
                Label_0121: {
                    Label_0120: {
                        if (rec == null) {
                            if (rec2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!rec.equals(rec2)) {
                            break Label_0120;
                        }
                        final StackRef result = this.result();
                        final StackRef result2 = rsRecipeShaped.result();
                        if (result == null) {
                            if (result2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!result.equals(result2)) {
                            break Label_0120;
                        }
                        if (this.cnt() == rsRecipeShaped.cnt() && rsRecipeShaped.canEqual(this)) {
                            b = true;
                            break Label_0121;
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
    
    public RsRecipeShaped(final Seq<String> rec, final StackRef result, final int cnt) {
        this.rec = rec;
        this.result = result;
        this.cnt = cnt;
        Product$class.$init$((Product)this);
    }
}
