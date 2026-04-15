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
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rc\u0001B\u0001\u0003\u00016\u0011aa\u00114h-\u0006d'BA\u0002\u0005\u0003\u00199WM\\2gO*\u0011QAB\u0001\be\u0016\u001c\u0017\u000e]3t\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M!\u0001A\u0004\n\u0019!\ty\u0001#D\u0001\u0003\u0013\t\t\"A\u0001\u0005DM\u001e,e\u000e\u001e:z!\t\u0019b#D\u0001\u0015\u0015\u0005)\u0012!B:dC2\f\u0017BA\f\u0015\u0005\u001d\u0001&o\u001c3vGR\u0004\"aE\r\n\u0005i!\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u000f\u0001\u0005+\u0007I\u0011A\u000f\u0002\u0005%$W#\u0001\u0010\u0011\u0005}\u0011cBA\n!\u0013\t\tC#\u0001\u0004Qe\u0016$WMZ\u0005\u0003G\u0011\u0012aa\u0015;sS:<'BA\u0011\u0015\u0011!1\u0003A!E!\u0002\u0013q\u0012aA5eA!A\u0001\u0006\u0001BK\u0002\u0013\u0005\u0011&A\u0003wC2,X-F\u0001+!\ty1&\u0003\u0002-\u0005\tY1i\u001c8gS\u001e,e\u000e\u001e:z\u0011!q\u0003A!E!\u0002\u0013Q\u0013A\u0002<bYV,\u0007\u0005C\u00031\u0001\u0011\u0005\u0011'\u0001\u0004=S:LGO\u0010\u000b\u0004eM\"\u0004CA\b\u0001\u0011\u0015ar\u00061\u0001\u001f\u0011\u0015As\u00061\u0001+\u0011\u001d1\u0004!!A\u0005\u0002]\nAaY8qsR\u0019!\u0007O\u001d\t\u000fq)\u0004\u0013!a\u0001=!9\u0001&\u000eI\u0001\u0002\u0004Q\u0003bB\u001e\u0001#\u0003%\t\u0001P\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005i$F\u0001\u0010?W\u0005y\u0004C\u0001!F\u001b\u0005\t%B\u0001\"D\u0003%)hn\u00195fG.,GM\u0003\u0002E)\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005\u0019\u000b%!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9\u0001\nAI\u0001\n\u0003I\u0015AD2paf$C-\u001a4bk2$HEM\u000b\u0002\u0015*\u0012!F\u0010\u0005\b\u0019\u0002\t\t\u0011\"\u0011N\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\ta\n\u0005\u0002P)6\t\u0001K\u0003\u0002R%\u0006!A.\u00198h\u0015\u0005\u0019\u0016\u0001\u00026bm\u0006L!a\t)\t\u000fY\u0003\u0011\u0011!C\u0001/\u0006a\u0001O]8ek\u000e$\u0018I]5usV\t\u0001\f\u0005\u0002\u00143&\u0011!\f\u0006\u0002\u0004\u0013:$\bb\u0002/\u0001\u0003\u0003%\t!X\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\tq\u0016\r\u0005\u0002\u0014?&\u0011\u0001\r\u0006\u0002\u0004\u0003:L\bb\u00022\\\u0003\u0003\u0005\r\u0001W\u0001\u0004q\u0012\n\u0004b\u00023\u0001\u0003\u0003%\t%Z\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\ta\rE\u0002hUzk\u0011\u0001\u001b\u0006\u0003SR\t!bY8mY\u0016\u001cG/[8o\u0013\tY\u0007N\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001di\u0007!!A\u0005\u00029\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003_J\u0004\"a\u00059\n\u0005E$\"a\u0002\"p_2,\u0017M\u001c\u0005\bE2\f\t\u00111\u0001_\u0011\u001d!\b!!A\u0005BU\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u00021\"9q\u000fAA\u0001\n\u0003B\u0018\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u00039CqA\u001f\u0001\u0002\u0002\u0013\u000530\u0001\u0004fcV\fGn\u001d\u000b\u0003_rDqAY=\u0002\u0002\u0003\u0007alB\u0004\u007f\u0005\u0005\u0005\t\u0012A@\u0002\r\r3wMV1m!\ry\u0011\u0011\u0001\u0004\t\u0003\t\t\t\u0011#\u0001\u0002\u0004M)\u0011\u0011AA\u00031A9\u0011qAA\u0007=)\u0012TBAA\u0005\u0015\r\tY\u0001F\u0001\beVtG/[7f\u0013\u0011\ty!!\u0003\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t'\u0007C\u00041\u0003\u0003!\t!a\u0005\u0015\u0003}D\u0001b^A\u0001\u0003\u0003%)\u0005\u001f\u0005\u000b\u00033\t\t!!A\u0005\u0002\u0006m\u0011!B1qa2LH#\u0002\u001a\u0002\u001e\u0005}\u0001B\u0002\u000f\u0002\u0018\u0001\u0007a\u0004\u0003\u0004)\u0003/\u0001\rA\u000b\u0005\u000b\u0003G\t\t!!A\u0005\u0002\u0006\u0015\u0012aB;oCB\u0004H.\u001f\u000b\u0005\u0003O\t\u0019\u0004E\u0003\u0014\u0003S\ti#C\u0002\u0002,Q\u0011aa\u00149uS>t\u0007#B\n\u00020yQ\u0013bAA\u0019)\t1A+\u001e9mKJB\u0011\"!\u000e\u0002\"\u0005\u0005\t\u0019\u0001\u001a\u0002\u0007a$\u0003\u0007\u0003\u0006\u0002:\u0005\u0005\u0011\u0011!C\u0005\u0003w\t1B]3bIJ+7o\u001c7wKR\u0011\u0011Q\b\t\u0004\u001f\u0006}\u0012bAA!!\n1qJ\u00196fGR\u0004")
public class CfgVal extends CfgEntry implements Product, Serializable
{
    private final String id;
    private final ConfigEntry value;
    
    public static Option<Tuple2<String, ConfigEntry>> unapply(final CfgVal x$0) {
        return CfgVal$.MODULE$.unapply(x$0);
    }
    
    public static CfgVal apply(final String id, final ConfigEntry value) {
        return CfgVal$.MODULE$.apply(id, value);
    }
    
    public static Function1<Tuple2<String, ConfigEntry>, CfgVal> tupled() {
        return (Function1<Tuple2<String, ConfigEntry>, CfgVal>)CfgVal$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<ConfigEntry, CfgVal>> curried() {
        return (Function1<String, Function1<ConfigEntry, CfgVal>>)CfgVal$.MODULE$.curried();
    }
    
    public String id() {
        return this.id;
    }
    
    public ConfigEntry value() {
        return this.value;
    }
    
    public CfgVal copy(final String id, final ConfigEntry value) {
        return new CfgVal(id, value);
    }
    
    public String copy$default$1() {
        return this.id();
    }
    
    public ConfigEntry copy$default$2() {
        return this.value();
    }
    
    public String productPrefix() {
        return "CfgVal";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.value();
            case 0 -> this.id();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CfgVal;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CfgVal) {
                final CfgVal cfgVal = (CfgVal)x$1;
                final String id = this.id();
                final String id2 = cfgVal.id();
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
                        final ConfigEntry value = this.value();
                        final ConfigEntry value2 = cfgVal.value();
                        if (value == null) {
                            if (value2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!value.equals(value2)) {
                            break Label_0108;
                        }
                        if (cfgVal.canEqual(this)) {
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
    
    public CfgVal(final String id, final ConfigEntry value) {
        this.id = id;
        this.value = value;
        Product$class.$init$((Product)this);
    }
}
