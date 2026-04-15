// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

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

@ScalaSignature(bytes = "\u0006\u0001\u0005Uc\u0001B\u0001\u0003\u00016\u0011!b\u00114h'\u0016\u001cG/[8o\u0015\t\u0019A!\u0001\u0004hK:\u001cgm\u001a\u0006\u0003\u000b\u0019\tqA]3dSB,7O\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0005\u00019\u0011\u0002\u0004\u0005\u0002\u0010!5\t!!\u0003\u0002\u0012\u0005\tA1IZ4F]R\u0014\u0018\u0010\u0005\u0002\u0014-5\tACC\u0001\u0016\u0003\u0015\u00198-\u00197b\u0013\t9BCA\u0004Qe>$Wo\u0019;\u0011\u0005MI\u0012B\u0001\u000e\u0015\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!a\u0002A!f\u0001\n\u0003i\u0012AA5e+\u0005q\u0002CA\u0010#\u001d\t\u0019\u0002%\u0003\u0002\")\u00051\u0001K]3eK\u001aL!a\t\u0013\u0003\rM#(/\u001b8h\u0015\t\tC\u0003\u0003\u0005'\u0001\tE\t\u0015!\u0003\u001f\u0003\rIG\r\t\u0005\tQ\u0001\u0011)\u001a!C\u0001S\u0005!a/\u00197t+\u0005Q\u0003cA\u00164\u001d9\u0011A&\r\b\u0003[Aj\u0011A\f\u0006\u0003_1\ta\u0001\u0010:p_Rt\u0014\"A\u000b\n\u0005I\"\u0012a\u00029bG.\fw-Z\u0005\u0003iU\u0012A\u0001T5ti*\u0011!\u0007\u0006\u0005\to\u0001\u0011\t\u0012)A\u0005U\u0005)a/\u00197tA!)\u0011\b\u0001C\u0001u\u00051A(\u001b8jiz\"2a\u000f\u001f>!\ty\u0001\u0001C\u0003\u001dq\u0001\u0007a\u0004C\u0003)q\u0001\u0007!\u0006C\u0004@\u0001\u0005\u0005I\u0011\u0001!\u0002\t\r|\u0007/\u001f\u000b\u0004w\u0005\u0013\u0005b\u0002\u000f?!\u0003\u0005\rA\b\u0005\bQy\u0002\n\u00111\u0001+\u0011\u001d!\u0005!%A\u0005\u0002\u0015\u000babY8qs\u0012\"WMZ1vYR$\u0013'F\u0001GU\tqriK\u0001I!\tIe*D\u0001K\u0015\tYE*A\u0005v]\u000eDWmY6fI*\u0011Q\nF\u0001\u000bC:tw\u000e^1uS>t\u0017BA(K\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b#\u0002\t\n\u0011\"\u0001S\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uII*\u0012a\u0015\u0016\u0003U\u001dCq!\u0016\u0001\u0002\u0002\u0013\u0005c+A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002/B\u0011\u0001,X\u0007\u00023*\u0011!lW\u0001\u0005Y\u0006twMC\u0001]\u0003\u0011Q\u0017M^1\n\u0005\rJ\u0006bB0\u0001\u0003\u0003%\t\u0001Y\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002CB\u00111CY\u0005\u0003GR\u00111!\u00138u\u0011\u001d)\u0007!!A\u0005\u0002\u0019\fa\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002hUB\u00111\u0003[\u0005\u0003SR\u00111!\u00118z\u0011\u001dYG-!AA\u0002\u0005\f1\u0001\u001f\u00132\u0011\u001di\u0007!!A\u0005B9\fq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0002_B\u0019\u0001o]4\u000e\u0003ET!A\u001d\u000b\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002uc\nA\u0011\n^3sCR|'\u000fC\u0004w\u0001\u0005\u0005I\u0011A<\u0002\u0011\r\fg.R9vC2$\"\u0001_>\u0011\u0005MI\u0018B\u0001>\u0015\u0005\u001d\u0011un\u001c7fC:Dqa[;\u0002\u0002\u0003\u0007q\rC\u0004~\u0001\u0005\u0005I\u0011\t@\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012!\u0019\u0005\n\u0003\u0003\u0001\u0011\u0011!C!\u0003\u0007\t\u0001\u0002^8TiJLgn\u001a\u000b\u0002/\"I\u0011q\u0001\u0001\u0002\u0002\u0013\u0005\u0013\u0011B\u0001\u0007KF,\u0018\r\\:\u0015\u0007a\fY\u0001\u0003\u0005l\u0003\u000b\t\t\u00111\u0001h\u000f%\tyAAA\u0001\u0012\u0003\t\t\"\u0001\u0006DM\u001e\u001cVm\u0019;j_:\u00042aDA\n\r!\t!!!A\t\u0002\u0005U1#BA\n\u0003/A\u0002cBA\r\u0003?q\"fO\u0007\u0003\u00037Q1!!\b\u0015\u0003\u001d\u0011XO\u001c;j[\u0016LA!!\t\u0002\u001c\t\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\u001c\u001a\t\u000fe\n\u0019\u0002\"\u0001\u0002&Q\u0011\u0011\u0011\u0003\u0005\u000b\u0003\u0003\t\u0019\"!A\u0005F\u0005\r\u0001BCA\u0016\u0003'\t\t\u0011\"!\u0002.\u0005)\u0011\r\u001d9msR)1(a\f\u00022!1A$!\u000bA\u0002yAa\u0001KA\u0015\u0001\u0004Q\u0003BCA\u001b\u0003'\t\t\u0011\"!\u00028\u00059QO\\1qa2LH\u0003BA\u001d\u0003\u000b\u0002RaEA\u001e\u0003\u007fI1!!\u0010\u0015\u0005\u0019y\u0005\u000f^5p]B)1#!\u0011\u001fU%\u0019\u00111\t\u000b\u0003\rQ+\b\u000f\\33\u0011%\t9%a\r\u0002\u0002\u0003\u00071(A\u0002yIAB!\"a\u0013\u0002\u0014\u0005\u0005I\u0011BA'\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005=\u0003c\u0001-\u0002R%\u0019\u00111K-\u0003\r=\u0013'.Z2u\u0001")
public class CfgSection extends CfgEntry implements Product, Serializable
{
    private final String id;
    private final List<CfgEntry> vals;
    
    public static Option<Tuple2<String, List<CfgEntry>>> unapply(final CfgSection x$0) {
        return CfgSection$.MODULE$.unapply(x$0);
    }
    
    public static CfgSection apply(final String id, final List<CfgEntry> vals) {
        return CfgSection$.MODULE$.apply(id, vals);
    }
    
    public static Function1<Tuple2<String, List<CfgEntry>>, CfgSection> tupled() {
        return (Function1<Tuple2<String, List<CfgEntry>>, CfgSection>)CfgSection$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<List<CfgEntry>, CfgSection>> curried() {
        return (Function1<String, Function1<List<CfgEntry>, CfgSection>>)CfgSection$.MODULE$.curried();
    }
    
    public String id() {
        return this.id;
    }
    
    public List<CfgEntry> vals() {
        return this.vals;
    }
    
    public CfgSection copy(final String id, final List<CfgEntry> vals) {
        return new CfgSection(id, vals);
    }
    
    public String copy$default$1() {
        return this.id();
    }
    
    public List<CfgEntry> copy$default$2() {
        return this.vals();
    }
    
    public String productPrefix() {
        return "CfgSection";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.vals();
            case 0 -> this.id();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CfgSection;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CfgSection) {
                final CfgSection cfgSection = (CfgSection)x$1;
                final String id = this.id();
                final String id2 = cfgSection.id();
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
                        final List<CfgEntry> vals = this.vals();
                        final List<CfgEntry> vals2 = cfgSection.vals();
                        if (vals == null) {
                            if (vals2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!vals.equals(vals2)) {
                            break Label_0108;
                        }
                        if (cfgSection.canEqual(this)) {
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
    
    public CfgSection(final String id, final List<CfgEntry> vals) {
        this.id = id;
        this.vals = vals;
        Product$class.$init$((Product)this);
    }
}
