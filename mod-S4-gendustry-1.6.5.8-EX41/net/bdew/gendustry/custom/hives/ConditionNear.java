// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Product$class;
import scala.collection.immutable.List;
import net.minecraft.util.EnumFacing;
import scala.Predef$;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005ea\u0001B\u0001\u0003\u00016\u0011QbQ8oI&$\u0018n\u001c8OK\u0006\u0014(BA\u0002\u0005\u0003\u0015A\u0017N^3t\u0015\t)a!\u0001\u0004dkN$x.\u001c\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0005\u00019\u0011\u0002\u0004\u0005\u0002\u0010!5\t!!\u0003\u0002\u0012\u0005\t\u00112i\u001c8eSRLwN\u001c(fS\u001eD'm\\;s!\t\u0019b#D\u0001\u0015\u0015\u0005)\u0012!B:dC2\f\u0017BA\f\u0015\u0005\u001d\u0001&o\u001c3vGR\u0004\"aE\r\n\u0005i!\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u000f\u0001\u0005+\u0007I\u0011A\u000f\u0002\r\tdwnY6t+\u0005q\u0002CA\b \u0013\t\u0001#AA\u0006CY>\u001c7NR5mi\u0016\u0014\b\u0002\u0003\u0012\u0001\u0005#\u0005\u000b\u0011\u0002\u0010\u0002\u000f\tdwnY6tA!)A\u0005\u0001C\u0001K\u00051A(\u001b8jiz\"\"AJ\u0014\u0011\u0005=\u0001\u0001\"\u0002\u000f$\u0001\u0004q\u0002bB\u0015\u0001\u0003\u0003%\tAK\u0001\u0005G>\u0004\u0018\u0010\u0006\u0002'W!9A\u0004\u000bI\u0001\u0002\u0004q\u0002bB\u0017\u0001#\u0003%\tAL\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005y#F\u0001\u00101W\u0005\t\u0004C\u0001\u001a8\u001b\u0005\u0019$B\u0001\u001b6\u0003%)hn\u00195fG.,GM\u0003\u00027)\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005a\u001a$!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9!\bAA\u0001\n\u0003Z\u0014!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001=!\ti$)D\u0001?\u0015\ty\u0004)\u0001\u0003mC:<'\"A!\u0002\t)\fg/Y\u0005\u0003\u0007z\u0012aa\u0015;sS:<\u0007bB#\u0001\u0003\u0003%\tAR\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002\u000fB\u00111\u0003S\u0005\u0003\u0013R\u00111!\u00138u\u0011\u001dY\u0005!!A\u0005\u00021\u000ba\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002N!B\u00111CT\u0005\u0003\u001fR\u00111!\u00118z\u0011\u001d\t&*!AA\u0002\u001d\u000b1\u0001\u001f\u00132\u0011\u001d\u0019\u0006!!A\u0005BQ\u000bq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0002+B\u0019a+W'\u000e\u0003]S!\u0001\u0017\u000b\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002[/\nA\u0011\n^3sCR|'\u000fC\u0004]\u0001\u0005\u0005I\u0011A/\u0002\u0011\r\fg.R9vC2$\"AX1\u0011\u0005My\u0016B\u00011\u0015\u0005\u001d\u0011un\u001c7fC:Dq!U.\u0002\u0002\u0003\u0007Q\nC\u0004d\u0001\u0005\u0005I\u0011\t3\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012a\u0012\u0005\bM\u0002\t\t\u0011\"\u0011h\u0003!!xn\u0015;sS:<G#\u0001\u001f\t\u000f%\u0004\u0011\u0011!C!U\u00061Q-];bYN$\"AX6\t\u000fEC\u0017\u0011!a\u0001\u001b\u001e9QNAA\u0001\u0012\u0003q\u0017!D\"p]\u0012LG/[8o\u001d\u0016\f'\u000f\u0005\u0002\u0010_\u001a9\u0011AAA\u0001\u0012\u0003\u00018cA8r1A!!/\u001e\u0010'\u001b\u0005\u0019(B\u0001;\u0015\u0003\u001d\u0011XO\u001c;j[\u0016L!A^:\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t\u0017\u0007C\u0003%_\u0012\u0005\u0001\u0010F\u0001o\u0011\u001d1w.!A\u0005F\u001dDqa_8\u0002\u0002\u0013\u0005E0A\u0003baBd\u0017\u0010\u0006\u0002'{\")AD\u001fa\u0001=!Aqp\\A\u0001\n\u0003\u000b\t!A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005\r\u0011\u0011\u0002\t\u0005'\u0005\u0015a$C\u0002\u0002\bQ\u0011aa\u00149uS>t\u0007\u0002CA\u0006}\u0006\u0005\t\u0019\u0001\u0014\u0002\u0007a$\u0003\u0007C\u0005\u0002\u0010=\f\t\u0011\"\u0003\u0002\u0012\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t\u0019\u0002E\u0002>\u0003+I1!a\u0006?\u0005\u0019y%M[3di\u0002")
public class ConditionNear extends ConditionNeighbour implements Product, Serializable
{
    private final BlockFilter blocks;
    
    public static Option<BlockFilter> unapply(final ConditionNear x$0) {
        return ConditionNear$.MODULE$.unapply(x$0);
    }
    
    public static ConditionNear apply(final BlockFilter blocks) {
        return ConditionNear$.MODULE$.apply(blocks);
    }
    
    public static <A> Function1<BlockFilter, A> andThen(final Function1<ConditionNear, A> function1) {
        return (Function1<BlockFilter, A>)ConditionNear$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, ConditionNear> compose(final Function1<A, BlockFilter> function1) {
        return (Function1<A, ConditionNear>)ConditionNear$.MODULE$.compose((Function1)function1);
    }
    
    public BlockFilter blocks() {
        return this.blocks;
    }
    
    public ConditionNear copy(final BlockFilter blocks) {
        return new ConditionNear(blocks);
    }
    
    public BlockFilter copy$default$1() {
        return this.blocks();
    }
    
    public String productPrefix() {
        return "ConditionNear";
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
        return x$1 instanceof ConditionNear;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof ConditionNear) {
                final ConditionNear conditionNear = (ConditionNear)x$1;
                final BlockFilter blocks = this.blocks();
                final BlockFilter blocks2 = conditionNear.blocks();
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
                        if (conditionNear.canEqual(this)) {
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
    
    public ConditionNear(final BlockFilter blocks) {
        super(this.blocks = blocks, "Near", (List<EnumFacing>)Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).toList());
        Product$class.$init$((Product)this);
    }
}
