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
import scala.Tuple5;
import scala.Option;
import net.bdew.lib.recipes.StackRef;
import scala.Tuple2;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.recipes.CraftingStatement;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ef\u0001B\u0001\u0003\u00016\u0011!BU:BgN,WN\u00197z\u0015\t\u0019A!\u0001\u0004m_\u0006$WM\u001d\u0006\u0003\u000b\u0019\taaY8oM&<'BA\u0004\t\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\u000f-q\u0001\"a\u0004\u000b\u000e\u0003AQ!!\u0005\n\u0002\u000fI,7-\u001b9fg*\u00111\u0003C\u0001\u0004Y&\u0014\u0017BA\u000b\u0011\u0005E\u0019%/\u00194uS:<7\u000b^1uK6,g\u000e\u001e\t\u0003/ii\u0011\u0001\u0007\u0006\u00023\u0005)1oY1mC&\u00111\u0004\u0007\u0002\b!J|G-^2u!\t9R$\u0003\u0002\u001f1\ta1+\u001a:jC2L'0\u00192mK\"A\u0001\u0005\u0001BK\u0002\u0013\u0005\u0011%A\u0002sK\u000e,\u0012A\t\t\u0004G-rcB\u0001\u0013*\u001d\t)\u0003&D\u0001'\u0015\t9C\"\u0001\u0004=e>|GOP\u0005\u00023%\u0011!\u0006G\u0001\ba\u0006\u001c7.Y4f\u0013\taSF\u0001\u0003MSN$(B\u0001\u0016\u0019!\u00119r&\r\u001b\n\u0005AB\"A\u0002+va2,'\u0007\u0005\u0002\u0018e%\u00111\u0007\u0007\u0002\u0005\u0007\"\f'\u000f\u0005\u0002\u0018k%\u0011a\u0007\u0007\u0002\u0004\u0013:$\b\u0002\u0003\u001d\u0001\u0005#\u0005\u000b\u0011\u0002\u0012\u0002\tI,7\r\t\u0005\tu\u0001\u0011)\u001a!C\u0001w\u0005\u0011\u0011\u000eZ\u000b\u0002yA\u0011Q\b\u0011\b\u0003/yJ!a\u0010\r\u0002\rA\u0013X\rZ3g\u0013\t\t%I\u0001\u0004TiJLgn\u001a\u0006\u0003\u007faA\u0001\u0002\u0012\u0001\u0003\u0012\u0003\u0006I\u0001P\u0001\u0004S\u0012\u0004\u0003\u0002\u0003$\u0001\u0005+\u0007I\u0011A$\u0002\u000bA|w/\u001a:\u0016\u0003QB\u0001\"\u0013\u0001\u0003\u0012\u0003\u0006I\u0001N\u0001\u0007a><XM\u001d\u0011\t\u0011-\u0003!Q3A\u0005\u00021\u000baA]3tk2$X#A'\u0011\u0005=q\u0015BA(\u0011\u0005!\u0019F/Y2l%\u00164\u0007\u0002C)\u0001\u0005#\u0005\u000b\u0011B'\u0002\u000fI,7/\u001e7uA!A1\u000b\u0001BK\u0002\u0013\u0005q)A\u0002d]RD\u0001\"\u0016\u0001\u0003\u0012\u0003\u0006I\u0001N\u0001\u0005G:$\b\u0005C\u0003X\u0001\u0011\u0005\u0001,\u0001\u0004=S:LGO\u0010\u000b\u00073ncVLX0\u0011\u0005i\u0003Q\"\u0001\u0002\t\u000b\u00012\u0006\u0019\u0001\u0012\t\u000bi2\u0006\u0019\u0001\u001f\t\u000b\u00193\u0006\u0019\u0001\u001b\t\u000b-3\u0006\u0019A'\t\u000bM3\u0006\u0019\u0001\u001b\t\u000f\u0005\u0004\u0011\u0011!C\u0001E\u0006!1m\u001c9z)\u0019I6\rZ3gO\"9\u0001\u0005\u0019I\u0001\u0002\u0004\u0011\u0003b\u0002\u001ea!\u0003\u0005\r\u0001\u0010\u0005\b\r\u0002\u0004\n\u00111\u00015\u0011\u001dY\u0005\r%AA\u00025Cqa\u00151\u0011\u0002\u0003\u0007A\u0007C\u0004j\u0001E\u0005I\u0011\u00016\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\t1N\u000b\u0002#Y.\nQ\u000e\u0005\u0002og6\tqN\u0003\u0002qc\u0006IQO\\2iK\u000e\\W\r\u001a\u0006\u0003eb\t!\"\u00198o_R\fG/[8o\u0013\t!xNA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016DqA\u001e\u0001\u0012\u0002\u0013\u0005q/\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001a\u0016\u0003aT#\u0001\u00107\t\u000fi\u0004\u0011\u0013!C\u0001w\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\u001aT#\u0001?+\u0005Qb\u0007b\u0002@\u0001#\u0003%\ta`\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00135+\t\t\tA\u000b\u0002NY\"A\u0011Q\u0001\u0001\u0012\u0002\u0013\u000510\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u001b\t\u0013\u0005%\u0001!!A\u0005B\u0005-\u0011!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070\u0006\u0002\u0002\u000eA!\u0011qBA\r\u001b\t\t\tB\u0003\u0003\u0002\u0014\u0005U\u0011\u0001\u00027b]\u001eT!!a\u0006\u0002\t)\fg/Y\u0005\u0004\u0003\u0006E\u0001\u0002CA\u000f\u0001\u0005\u0005I\u0011A$\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\t\u0013\u0005\u0005\u0002!!A\u0005\u0002\u0005\r\u0012A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0005\u0003K\tY\u0003E\u0002\u0018\u0003OI1!!\u000b\u0019\u0005\r\te.\u001f\u0005\n\u0003[\ty\"!AA\u0002Q\n1\u0001\u001f\u00132\u0011%\t\t\u0004AA\u0001\n\u0003\n\u0019$A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\t\t)\u0004\u0005\u0004\u00028\u0005u\u0012QE\u0007\u0003\u0003sQ1!a\u000f\u0019\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0005\u0003\u007f\tID\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011%\t\u0019\u0005AA\u0001\n\u0003\t)%\u0001\u0005dC:,\u0015/^1m)\u0011\t9%!\u0014\u0011\u0007]\tI%C\u0002\u0002La\u0011qAQ8pY\u0016\fg\u000e\u0003\u0006\u0002.\u0005\u0005\u0013\u0011!a\u0001\u0003KA\u0011\"!\u0015\u0001\u0003\u0003%\t%a\u0015\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012\u0001\u000e\u0005\n\u0003/\u0002\u0011\u0011!C!\u00033\n\u0001\u0002^8TiJLgn\u001a\u000b\u0003\u0003\u001bA\u0011\"!\u0018\u0001\u0003\u0003%\t%a\u0018\u0002\r\u0015\fX/\u00197t)\u0011\t9%!\u0019\t\u0015\u00055\u00121LA\u0001\u0002\u0004\t)cB\u0005\u0002f\t\t\t\u0011#\u0001\u0002h\u0005Q!k]!tg\u0016l'\r\\=\u0011\u0007i\u000bIG\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA6'\u0015\tI'!\u001c\u001d!)\ty'!\u001e#yQjE'W\u0007\u0003\u0003cR1!a\u001d\u0019\u0003\u001d\u0011XO\u001c;j[\u0016LA!a\u001e\u0002r\t\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u001b\t\u000f]\u000bI\u0007\"\u0001\u0002|Q\u0011\u0011q\r\u0005\u000b\u0003/\nI'!A\u0005F\u0005e\u0003BCAA\u0003S\n\t\u0011\"!\u0002\u0004\u0006)\u0011\r\u001d9msRY\u0011,!\"\u0002\b\u0006%\u00151RAG\u0011\u0019\u0001\u0013q\u0010a\u0001E!1!(a A\u0002qBaARA@\u0001\u0004!\u0004BB&\u0002\u0000\u0001\u0007Q\n\u0003\u0004T\u0003\u007f\u0002\r\u0001\u000e\u0005\u000b\u0003#\u000bI'!A\u0005\u0002\u0006M\u0015aB;oCB\u0004H.\u001f\u000b\u0005\u0003+\u000b\t\u000bE\u0003\u0018\u0003/\u000bY*C\u0002\u0002\u001ab\u0011aa\u00149uS>t\u0007\u0003C\f\u0002\u001e\nbD'\u0014\u001b\n\u0007\u0005}\u0005D\u0001\u0004UkBdW-\u000e\u0005\n\u0003G\u000by)!AA\u0002e\u000b1\u0001\u001f\u00131\u0011)\t9+!\u001b\u0002\u0002\u0013%\u0011\u0011V\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002,B!\u0011qBAW\u0013\u0011\ty+!\u0005\u0003\r=\u0013'.Z2u\u0001")
public class RsAssembly extends CraftingStatement implements Product, Serializable
{
    private final List<Tuple2<Object, Object>> rec;
    private final String id;
    private final int power;
    private final StackRef result;
    private final int cnt;
    
    public static Option<Tuple5<List<Tuple2<Object, Object>>, String, Object, StackRef, Object>> unapply(final RsAssembly x$0) {
        return RsAssembly$.MODULE$.unapply(x$0);
    }
    
    public static RsAssembly apply(final List<Tuple2<Object, Object>> rec, final String id, final int power, final StackRef result, final int cnt) {
        return RsAssembly$.MODULE$.apply(rec, id, power, result, cnt);
    }
    
    public static Function1<Tuple5<List<Tuple2<Object, Object>>, String, Object, StackRef, Object>, RsAssembly> tupled() {
        return (Function1<Tuple5<List<Tuple2<Object, Object>>, String, Object, StackRef, Object>, RsAssembly>)RsAssembly$.MODULE$.tupled();
    }
    
    public static Function1<List<Tuple2<Object, Object>>, Function1<String, Function1<Object, Function1<StackRef, Function1<Object, RsAssembly>>>>> curried() {
        return (Function1<List<Tuple2<Object, Object>>, Function1<String, Function1<Object, Function1<StackRef, Function1<Object, RsAssembly>>>>>)RsAssembly$.MODULE$.curried();
    }
    
    public List<Tuple2<Object, Object>> rec() {
        return this.rec;
    }
    
    public String id() {
        return this.id;
    }
    
    public int power() {
        return this.power;
    }
    
    public StackRef result() {
        return this.result;
    }
    
    public int cnt() {
        return this.cnt;
    }
    
    public RsAssembly copy(final List<Tuple2<Object, Object>> rec, final String id, final int power, final StackRef result, final int cnt) {
        return new RsAssembly(rec, id, power, result, cnt);
    }
    
    public List<Tuple2<Object, Object>> copy$default$1() {
        return this.rec();
    }
    
    public String copy$default$2() {
        return this.id();
    }
    
    public int copy$default$3() {
        return this.power();
    }
    
    public StackRef copy$default$4() {
        return this.result();
    }
    
    public int copy$default$5() {
        return this.cnt();
    }
    
    public String productPrefix() {
        return "RsAssembly";
    }
    
    public int productArity() {
        return 5;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 4 -> BoxesRunTime.boxToInteger(this.cnt());
            case 3 -> this.result();
            case 2 -> BoxesRunTime.boxToInteger(this.power());
            case 1 -> this.id();
            case 0 -> this.rec();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RsAssembly;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.rec())), Statics.anyHash((Object)this.id())), this.power()), Statics.anyHash((Object)this.result())), this.cnt()), 5);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof RsAssembly) {
                final RsAssembly rsAssembly = (RsAssembly)x$1;
                final List<Tuple2<Object, Object>> rec = this.rec();
                final List<Tuple2<Object, Object>> rec2 = rsAssembly.rec();
                boolean b = false;
                Label_0165: {
                    Label_0164: {
                        if (rec == null) {
                            if (rec2 != null) {
                                break Label_0164;
                            }
                        }
                        else if (!rec.equals(rec2)) {
                            break Label_0164;
                        }
                        final String id = this.id();
                        final String id2 = rsAssembly.id();
                        if (id == null) {
                            if (id2 != null) {
                                break Label_0164;
                            }
                        }
                        else if (!id.equals(id2)) {
                            break Label_0164;
                        }
                        if (this.power() == rsAssembly.power()) {
                            final StackRef result = this.result();
                            final StackRef result2 = rsAssembly.result();
                            if (result == null) {
                                if (result2 != null) {
                                    break Label_0164;
                                }
                            }
                            else if (!result.equals(result2)) {
                                break Label_0164;
                            }
                            if (this.cnt() == rsAssembly.cnt() && rsAssembly.canEqual(this)) {
                                b = true;
                                break Label_0165;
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
    
    public RsAssembly(final List<Tuple2<Object, Object>> rec, final String id, final int power, final StackRef result, final int cnt) {
        this.rec = rec;
        this.id = id;
        this.power = power;
        this.result = result;
        this.cnt = cnt;
        Product$class.$init$((Product)this);
    }
}
