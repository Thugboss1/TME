// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005}a\u0001B\u0001\u0003\u00016\u0011q\u0002\u0013#M_\u000e\fG/[8o\u0003\n|g/\u001a\u0006\u0003\u0007\u0011\ta\u0001\\8bI\u0016\u0014(BA\u0003\u0007\u0003\u0019\u0019wN\u001c4jO*\u0011q\u0001C\u0001\nO\u0016tG-^:uefT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M)\u0001A\u0004\u000b\u00197A\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001a\u0004\"!\u0006\f\u000e\u0003\tI!a\u0006\u0002\u0003!!Kg/\u001a#fM\u000e{g\u000eZ5uS>t\u0007CA\b\u001a\u0013\tQ\u0002CA\u0004Qe>$Wo\u0019;\u0011\u0005=a\u0012BA\u000f\u0011\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!y\u0002A!f\u0001\n\u0003\u0001\u0013A\u00022m_\u000e\\7/F\u0001\"!\t)\"%\u0003\u0002$\u0005\tq!\t\\8dW\u001aKG\u000e^3s\t\u00164\u0007\u0002C\u0013\u0001\u0005#\u0005\u000b\u0011B\u0011\u0002\u000f\tdwnY6tA!)q\u0005\u0001C\u0001Q\u00051A(\u001b8jiz\"\"!\u000b\u0016\u0011\u0005U\u0001\u0001\"B\u0010'\u0001\u0004\t\u0003b\u0002\u0017\u0001\u0003\u0003%\t!L\u0001\u0005G>\u0004\u0018\u0010\u0006\u0002*]!9qd\u000bI\u0001\u0002\u0004\t\u0003b\u0002\u0019\u0001#\u0003%\t!M\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005\u0011$FA\u00114W\u0005!\u0004CA\u001b;\u001b\u00051$BA\u001c9\u0003%)hn\u00195fG.,GM\u0003\u0002:!\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005m2$!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9Q\bAA\u0001\n\u0003r\u0014!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001@!\t\u0001U)D\u0001B\u0015\t\u00115)\u0001\u0003mC:<'\"\u0001#\u0002\t)\fg/Y\u0005\u0003\r\u0006\u0013aa\u0015;sS:<\u0007b\u0002%\u0001\u0003\u0003%\t!S\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002\u0015B\u0011qbS\u0005\u0003\u0019B\u00111!\u00138u\u0011\u001dq\u0005!!A\u0005\u0002=\u000ba\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002Q'B\u0011q\"U\u0005\u0003%B\u00111!\u00118z\u0011\u001d!V*!AA\u0002)\u000b1\u0001\u001f\u00132\u0011\u001d1\u0006!!A\u0005B]\u000bq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u00021B\u0019\u0011\f\u0018)\u000e\u0003iS!a\u0017\t\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002^5\nA\u0011\n^3sCR|'\u000fC\u0004`\u0001\u0005\u0005I\u0011\u00011\u0002\u0011\r\fg.R9vC2$\"!\u00193\u0011\u0005=\u0011\u0017BA2\u0011\u0005\u001d\u0011un\u001c7fC:Dq\u0001\u00160\u0002\u0002\u0003\u0007\u0001\u000bC\u0004g\u0001\u0005\u0005I\u0011I4\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012A\u0013\u0005\bS\u0002\t\t\u0011\"\u0011k\u0003!!xn\u0015;sS:<G#A \t\u000f1\u0004\u0011\u0011!C![\u00061Q-];bYN$\"!\u00198\t\u000fQ[\u0017\u0011!a\u0001!\u001e9\u0001OAA\u0001\u0012\u0003\t\u0018a\u0004%E\u0019>\u001c\u0017\r^5p]\u0006\u0013wN^3\u0011\u0005U\u0011haB\u0001\u0003\u0003\u0003E\ta]\n\u0004eR\\\u0002\u0003B;yC%j\u0011A\u001e\u0006\u0003oB\tqA];oi&lW-\u0003\u0002zm\n\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u0019\t\u000b\u001d\u0012H\u0011A>\u0015\u0003EDq!\u001b:\u0002\u0002\u0013\u0015#\u000eC\u0004\u007fe\u0006\u0005I\u0011Q@\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0007%\n\t\u0001C\u0003 {\u0002\u0007\u0011\u0005C\u0005\u0002\u0006I\f\t\u0011\"!\u0002\b\u00059QO\\1qa2LH\u0003BA\u0005\u0003\u001f\u0001BaDA\u0006C%\u0019\u0011Q\u0002\t\u0003\r=\u0003H/[8o\u0011%\t\t\"a\u0001\u0002\u0002\u0003\u0007\u0011&A\u0002yIAB\u0011\"!\u0006s\u0003\u0003%I!a\u0006\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u00033\u00012\u0001QA\u000e\u0013\r\ti\"\u0011\u0002\u0007\u001f\nTWm\u0019;")
public class HDLocationAbove implements HiveDefCondition, Product, Serializable
{
    private final BlockFilterDef blocks;
    
    public static Option<BlockFilterDef> unapply(final HDLocationAbove x$0) {
        return HDLocationAbove$.MODULE$.unapply(x$0);
    }
    
    public static HDLocationAbove apply(final BlockFilterDef blocks) {
        return HDLocationAbove$.MODULE$.apply(blocks);
    }
    
    public static <A> Function1<BlockFilterDef, A> andThen(final Function1<HDLocationAbove, A> function1) {
        return (Function1<BlockFilterDef, A>)HDLocationAbove$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDLocationAbove> compose(final Function1<A, BlockFilterDef> function1) {
        return (Function1<A, HDLocationAbove>)HDLocationAbove$.MODULE$.compose((Function1)function1);
    }
    
    public BlockFilterDef blocks() {
        return this.blocks;
    }
    
    public HDLocationAbove copy(final BlockFilterDef blocks) {
        return new HDLocationAbove(blocks);
    }
    
    public BlockFilterDef copy$default$1() {
        return this.blocks();
    }
    
    public String productPrefix() {
        return "HDLocationAbove";
    }
    
    public int productArity() {
        return 1;
    }
    
    public Object productElement(final int x$1) {
        switch (x$1) {
            default: {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            }
            case 0: {
                return this.blocks();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDLocationAbove;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof HDLocationAbove) {
                final HDLocationAbove hdLocationAbove = (HDLocationAbove)x$1;
                final BlockFilterDef blocks = this.blocks();
                final BlockFilterDef blocks2 = hdLocationAbove.blocks();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (blocks == null) {
                            if (blocks2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!blocks.equals(blocks2)) {
                            break Label_0076;
                        }
                        if (hdLocationAbove.canEqual(this)) {
                            b = true;
                            break Label_0077;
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
    
    public HDLocationAbove(final BlockFilterDef blocks) {
        this.blocks = blocks;
        Product$class.$init$((Product)this);
    }
}
