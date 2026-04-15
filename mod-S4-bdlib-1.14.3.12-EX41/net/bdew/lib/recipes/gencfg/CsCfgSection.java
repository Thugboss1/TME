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
import net.bdew.lib.recipes.ConfigStatement;

@ScalaSignature(bytes = "\u0006\u0001\u0005uc\u0001B\u0001\u0003\u00016\u0011AbQ:DM\u001e\u001cVm\u0019;j_:T!a\u0001\u0003\u0002\r\u001d,gn\u00194h\u0015\t)a!A\u0004sK\u000eL\u0007/Z:\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0011\u0001aB\u0005\r\u0011\u0005=\u0001R\"\u0001\u0003\n\u0005E!!aD\"p]\u001aLwm\u0015;bi\u0016lWM\u001c;\u0011\u0005M1R\"\u0001\u000b\u000b\u0003U\tQa]2bY\u0006L!a\u0006\u000b\u0003\u000fA\u0013x\u000eZ;diB\u00111#G\u0005\u00035Q\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001\u0002\b\u0001\u0003\u0016\u0004%\t!H\u0001\u0003S\u0012,\u0012A\b\t\u0003?\tr!a\u0005\u0011\n\u0005\u0005\"\u0012A\u0002)sK\u0012,g-\u0003\u0002$I\t11\u000b\u001e:j]\u001eT!!\t\u000b\t\u0011\u0019\u0002!\u0011#Q\u0001\ny\t1!\u001b3!\u0011!A\u0003A!f\u0001\n\u0003I\u0013\u0001\u0002<bYN,\u0012A\u000b\t\u0004WM2dB\u0001\u00172\u001d\ti\u0003'D\u0001/\u0015\tyC\"\u0001\u0004=e>|GOP\u0005\u0002+%\u0011!\u0007F\u0001\ba\u0006\u001c7.Y4f\u0013\t!TG\u0001\u0003MSN$(B\u0001\u001a\u0015!\t9\u0004(D\u0001\u0003\u0013\tI$A\u0001\u0005DM\u001e,e\u000e\u001e:z\u0011!Y\u0004A!E!\u0002\u0013Q\u0013!\u0002<bYN\u0004\u0003\"B\u001f\u0001\t\u0003q\u0014A\u0002\u001fj]&$h\bF\u0002@\u0001\u0006\u0003\"a\u000e\u0001\t\u000bqa\u0004\u0019\u0001\u0010\t\u000b!b\u0004\u0019\u0001\u0016\t\u000f\r\u0003\u0011\u0011!C\u0001\t\u0006!1m\u001c9z)\ryTI\u0012\u0005\b9\t\u0003\n\u00111\u0001\u001f\u0011\u001dA#\t%AA\u0002)Bq\u0001\u0013\u0001\u0012\u0002\u0013\u0005\u0011*\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003)S#AH&,\u00031\u0003\"!\u0014*\u000e\u00039S!a\u0014)\u0002\u0013Ut7\r[3dW\u0016$'BA)\u0015\u0003)\tgN\\8uCRLwN\\\u0005\u0003':\u0013\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001d)\u0006!%A\u0005\u0002Y\u000babY8qs\u0012\"WMZ1vYR$#'F\u0001XU\tQ3\nC\u0004Z\u0001\u0005\u0005I\u0011\t.\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005Y\u0006C\u0001/b\u001b\u0005i&B\u00010`\u0003\u0011a\u0017M\\4\u000b\u0003\u0001\fAA[1wC&\u00111%\u0018\u0005\bG\u0002\t\t\u0011\"\u0001e\u00031\u0001(o\u001c3vGR\f%/\u001b;z+\u0005)\u0007CA\ng\u0013\t9GCA\u0002J]RDq!\u001b\u0001\u0002\u0002\u0013\u0005!.\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u0005-t\u0007CA\nm\u0013\tiGCA\u0002B]fDqa\u001c5\u0002\u0002\u0003\u0007Q-A\u0002yIEBq!\u001d\u0001\u0002\u0002\u0013\u0005#/A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u0005\u0019\bc\u0001;xW6\tQO\u0003\u0002w)\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005a,(\u0001C%uKJ\fGo\u001c:\t\u000fi\u0004\u0011\u0011!C\u0001w\u0006A1-\u00198FcV\fG\u000e\u0006\u0002}\u007fB\u00111#`\u0005\u0003}R\u0011qAQ8pY\u0016\fg\u000eC\u0004ps\u0006\u0005\t\u0019A6\t\u0013\u0005\r\u0001!!A\u0005B\u0005\u0015\u0011\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003\u0015D\u0011\"!\u0003\u0001\u0003\u0003%\t%a\u0003\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012a\u0017\u0005\n\u0003\u001f\u0001\u0011\u0011!C!\u0003#\ta!Z9vC2\u001cHc\u0001?\u0002\u0014!Aq.!\u0004\u0002\u0002\u0003\u00071nB\u0005\u0002\u0018\t\t\t\u0011#\u0001\u0002\u001a\u0005a1i]\"gON+7\r^5p]B\u0019q'a\u0007\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u0003;\u0019R!a\u0007\u0002 a\u0001r!!\t\u0002(yQs(\u0004\u0002\u0002$)\u0019\u0011Q\u0005\u000b\u0002\u000fI,h\u000e^5nK&!\u0011\u0011FA\u0012\u0005E\t%m\u001d;sC\u000e$h)\u001e8di&|gN\r\u0005\b{\u0005mA\u0011AA\u0017)\t\tI\u0002\u0003\u0006\u0002\n\u0005m\u0011\u0011!C#\u0003\u0017A!\"a\r\u0002\u001c\u0005\u0005I\u0011QA\u001b\u0003\u0015\t\u0007\u000f\u001d7z)\u0015y\u0014qGA\u001d\u0011\u0019a\u0012\u0011\u0007a\u0001=!1\u0001&!\rA\u0002)B!\"!\u0010\u0002\u001c\u0005\u0005I\u0011QA \u0003\u001d)h.\u00199qYf$B!!\u0011\u0002NA)1#a\u0011\u0002H%\u0019\u0011Q\t\u000b\u0003\r=\u0003H/[8o!\u0015\u0019\u0012\u0011\n\u0010+\u0013\r\tY\u0005\u0006\u0002\u0007)V\u0004H.\u001a\u001a\t\u0013\u0005=\u00131HA\u0001\u0002\u0004y\u0014a\u0001=%a!Q\u00111KA\u000e\u0003\u0003%I!!\u0016\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003/\u00022\u0001XA-\u0013\r\tY&\u0018\u0002\u0007\u001f\nTWm\u0019;")
public class CsCfgSection extends ConfigStatement implements Product, Serializable
{
    private final String id;
    private final List<CfgEntry> vals;
    
    public static Option<Tuple2<String, List<CfgEntry>>> unapply(final CsCfgSection x$0) {
        return CsCfgSection$.MODULE$.unapply(x$0);
    }
    
    public static CsCfgSection apply(final String id, final List<CfgEntry> vals) {
        return CsCfgSection$.MODULE$.apply(id, vals);
    }
    
    public static Function1<Tuple2<String, List<CfgEntry>>, CsCfgSection> tupled() {
        return (Function1<Tuple2<String, List<CfgEntry>>, CsCfgSection>)CsCfgSection$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<List<CfgEntry>, CsCfgSection>> curried() {
        return (Function1<String, Function1<List<CfgEntry>, CsCfgSection>>)CsCfgSection$.MODULE$.curried();
    }
    
    public String id() {
        return this.id;
    }
    
    public List<CfgEntry> vals() {
        return this.vals;
    }
    
    public CsCfgSection copy(final String id, final List<CfgEntry> vals) {
        return new CsCfgSection(id, vals);
    }
    
    public String copy$default$1() {
        return this.id();
    }
    
    public List<CfgEntry> copy$default$2() {
        return this.vals();
    }
    
    public String productPrefix() {
        return "CsCfgSection";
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
        return x$1 instanceof CsCfgSection;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CsCfgSection) {
                final CsCfgSection csCfgSection = (CsCfgSection)x$1;
                final String id = this.id();
                final String id2 = csCfgSection.id();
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
                        final List<CfgEntry> vals2 = csCfgSection.vals();
                        if (vals == null) {
                            if (vals2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!vals.equals(vals2)) {
                            break Label_0108;
                        }
                        if (csCfgSection.canEqual(this)) {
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
    
    public CsCfgSection(final String id, final List<CfgEntry> vals) {
        this.id = id;
        this.vals = vals;
        Product$class.$init$((Product)this);
    }
}
