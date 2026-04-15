// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.recipes.ConfigStatement;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015d\u0001B\u0001\u0003\u00016\u0011abQ*GY><XM]!mY\u0016dWM\u0003\u0002\u0004\t\u00051An\\1eKJT!!\u0002\u0004\u0002\r\r|gNZ5h\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0011\u0001aB\u0006\u000f\u0011\u0005=!R\"\u0001\t\u000b\u0005E\u0011\u0012a\u0002:fG&\u0004Xm\u001d\u0006\u0003'!\t1\u0001\\5c\u0013\t)\u0002CA\bD_:4\u0017nZ*uCR,W.\u001a8u!\t9\"$D\u0001\u0019\u0015\u0005I\u0012!B:dC2\f\u0017BA\u000e\u0019\u0005\u001d\u0001&o\u001c3vGR\u0004\"aF\u000f\n\u0005yA\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u0011\u0001\u0005+\u0007I\u0011A\u0011\u0002\u0005%$W#\u0001\u0012\u0011\u0005\r2cBA\f%\u0013\t)\u0003$\u0001\u0004Qe\u0016$WMZ\u0005\u0003O!\u0012aa\u0015;sS:<'BA\u0013\u0019\u0011!Q\u0003A!E!\u0002\u0013\u0011\u0013aA5eA!AA\u0006\u0001BK\u0002\u0013\u0005Q&\u0001\u0006eK\u001aLg.\u001b;j_:,\u0012A\f\t\u0004_]RdB\u0001\u00196\u001d\t\tD'D\u00013\u0015\t\u0019D\"\u0001\u0004=e>|GOP\u0005\u00023%\u0011a\u0007G\u0001\ba\u0006\u001c7.Y4f\u0013\tA\u0014H\u0001\u0003MSN$(B\u0001\u001c\u0019!\tYD(D\u0001\u0003\u0013\ti$A\u0001\rGY><XM]!mY\u0016dW\rR3g'R\fG/Z7f]RD\u0001b\u0010\u0001\u0003\u0012\u0003\u0006IAL\u0001\fI\u00164\u0017N\\5uS>t\u0007\u0005C\u0003B\u0001\u0011\u0005!)\u0001\u0004=S:LGO\u0010\u000b\u0004\u0007\u0012+\u0005CA\u001e\u0001\u0011\u0015\u0001\u0003\t1\u0001#\u0011\u0015a\u0003\t1\u0001/\u0011\u001d9\u0005!!A\u0005\u0002!\u000bAaY8qsR\u00191)\u0013&\t\u000f\u00012\u0005\u0013!a\u0001E!9AF\u0012I\u0001\u0002\u0004q\u0003b\u0002'\u0001#\u0003%\t!T\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005q%F\u0001\u0012PW\u0005\u0001\u0006CA)W\u001b\u0005\u0011&BA*U\u0003%)hn\u00195fG.,GM\u0003\u0002V1\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005]\u0013&!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9\u0011\fAI\u0001\n\u0003Q\u0016AD2paf$C-\u001a4bk2$HEM\u000b\u00027*\u0012af\u0014\u0005\b;\u0002\t\t\u0011\"\u0011_\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\tq\f\u0005\u0002aK6\t\u0011M\u0003\u0002cG\u0006!A.\u00198h\u0015\u0005!\u0017\u0001\u00026bm\u0006L!aJ1\t\u000f\u001d\u0004\u0011\u0011!C\u0001Q\u0006a\u0001O]8ek\u000e$\u0018I]5usV\t\u0011\u000e\u0005\u0002\u0018U&\u00111\u000e\u0007\u0002\u0004\u0013:$\bbB7\u0001\u0003\u0003%\tA\\\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\ty'\u000f\u0005\u0002\u0018a&\u0011\u0011\u000f\u0007\u0002\u0004\u0003:L\bbB:m\u0003\u0003\u0005\r![\u0001\u0004q\u0012\n\u0004bB;\u0001\u0003\u0003%\tE^\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\tq\u000fE\u0002yw>l\u0011!\u001f\u0006\u0003ub\t!bY8mY\u0016\u001cG/[8o\u0013\ta\u0018P\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001dq\b!!A\u0005\u0002}\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0005\u0003\u0003\t9\u0001E\u0002\u0018\u0003\u0007I1!!\u0002\u0019\u0005\u001d\u0011un\u001c7fC:Dqa]?\u0002\u0002\u0003\u0007q\u000eC\u0005\u0002\f\u0001\t\t\u0011\"\u0011\u0002\u000e\u0005A\u0001.Y:i\u0007>$W\rF\u0001j\u0011%\t\t\u0002AA\u0001\n\u0003\n\u0019\"\u0001\u0005u_N#(/\u001b8h)\u0005y\u0006\"CA\f\u0001\u0005\u0005I\u0011IA\r\u0003\u0019)\u0017/^1mgR!\u0011\u0011AA\u000e\u0011!\u0019\u0018QCA\u0001\u0002\u0004yw!CA\u0010\u0005\u0005\u0005\t\u0012AA\u0011\u00039\u00195K\u00127po\u0016\u0014\u0018\t\u001c7fY\u0016\u00042aOA\u0012\r!\t!!!A\t\u0002\u0005\u00152#BA\u0012\u0003Oa\u0002cBA\u0015\u0003_\u0011cfQ\u0007\u0003\u0003WQ1!!\f\u0019\u0003\u001d\u0011XO\u001c;j[\u0016LA!!\r\u0002,\t\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\u001c\u001a\t\u000f\u0005\u000b\u0019\u0003\"\u0001\u00026Q\u0011\u0011\u0011\u0005\u0005\u000b\u0003#\t\u0019#!A\u0005F\u0005M\u0001BCA\u001e\u0003G\t\t\u0011\"!\u0002>\u0005)\u0011\r\u001d9msR)1)a\u0010\u0002B!1\u0001%!\u000fA\u0002\tBa\u0001LA\u001d\u0001\u0004q\u0003BCA#\u0003G\t\t\u0011\"!\u0002H\u00059QO\\1qa2LH\u0003BA%\u0003+\u0002RaFA&\u0003\u001fJ1!!\u0014\u0019\u0005\u0019y\u0005\u000f^5p]B)q#!\u0015#]%\u0019\u00111\u000b\r\u0003\rQ+\b\u000f\\33\u0011%\t9&a\u0011\u0002\u0002\u0003\u00071)A\u0002yIAB!\"a\u0017\u0002$\u0005\u0005I\u0011BA/\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005}\u0003c\u00011\u0002b%\u0019\u00111M1\u0003\r=\u0013'.Z2u\u0001")
public class CSFlowerAllele extends ConfigStatement implements Product, Serializable
{
    private final String id;
    private final List<FlowerAlleleDefStatement> definition;
    
    public static Option<Tuple2<String, List<FlowerAlleleDefStatement>>> unapply(final CSFlowerAllele x$0) {
        return CSFlowerAllele$.MODULE$.unapply(x$0);
    }
    
    public static CSFlowerAllele apply(final String id, final List<FlowerAlleleDefStatement> definition) {
        return CSFlowerAllele$.MODULE$.apply(id, definition);
    }
    
    public static Function1<Tuple2<String, List<FlowerAlleleDefStatement>>, CSFlowerAllele> tupled() {
        return (Function1<Tuple2<String, List<FlowerAlleleDefStatement>>, CSFlowerAllele>)CSFlowerAllele$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<List<FlowerAlleleDefStatement>, CSFlowerAllele>> curried() {
        return (Function1<String, Function1<List<FlowerAlleleDefStatement>, CSFlowerAllele>>)CSFlowerAllele$.MODULE$.curried();
    }
    
    public String id() {
        return this.id;
    }
    
    public List<FlowerAlleleDefStatement> definition() {
        return this.definition;
    }
    
    public CSFlowerAllele copy(final String id, final List<FlowerAlleleDefStatement> definition) {
        return new CSFlowerAllele(id, definition);
    }
    
    public String copy$default$1() {
        return this.id();
    }
    
    public List<FlowerAlleleDefStatement> copy$default$2() {
        return this.definition();
    }
    
    public String productPrefix() {
        return "CSFlowerAllele";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.definition();
            case 0 -> this.id();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CSFlowerAllele;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CSFlowerAllele) {
                final CSFlowerAllele csFlowerAllele = (CSFlowerAllele)x$1;
                final String id = this.id();
                final String id2 = csFlowerAllele.id();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (id == null) {
                            if (id2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!id.equals(id2)) {
                            break Label_0108;
                        }
                        final List<FlowerAlleleDefStatement> definition = this.definition();
                        final List<FlowerAlleleDefStatement> definition2 = csFlowerAllele.definition();
                        if (definition == null) {
                            if (definition2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!definition.equals(definition2)) {
                            break Label_0108;
                        }
                        if (csFlowerAllele.canEqual(this)) {
                            b = true;
                            break Label_0109;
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
    
    public CSFlowerAllele(final String id, final List<FlowerAlleleDefStatement> definition) {
        this.id = id;
        this.definition = definition;
        Product$class.$init$((Product)this);
    }
}
