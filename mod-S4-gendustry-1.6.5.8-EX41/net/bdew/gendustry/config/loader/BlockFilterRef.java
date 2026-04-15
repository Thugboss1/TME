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
import net.bdew.lib.recipes.StackRef;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005c\u0001B\u0001\u0003\u00016\u0011aB\u00117pG.4\u0015\u000e\u001c;feJ+gM\u0003\u0002\u0004\t\u00051An\\1eKJT!!\u0002\u0004\u0002\r\r|gNZ5h\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0015\u0001a\u0002\u0006\r\u001c!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fMB\u0011QCF\u0007\u0002\u0005%\u0011qC\u0001\u0002\u000f\u00052|7m\u001b$jYR,'\u000fR3g!\ty\u0011$\u0003\u0002\u001b!\t9\u0001K]8ek\u000e$\bCA\b\u001d\u0013\ti\u0002C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005 \u0001\tU\r\u0011\"\u0001!\u0003\u0019\u0011Gn\\2lgV\t\u0011\u0005E\u0002#U5r!a\t\u0015\u000f\u0005\u0011:S\"A\u0013\u000b\u0005\u0019b\u0011A\u0002\u001fs_>$h(C\u0001\u0012\u0013\tI\u0003#A\u0004qC\u000e\\\u0017mZ3\n\u0005-b#\u0001\u0002'jgRT!!\u000b\t\u0011\u00059\u001aT\"A\u0018\u000b\u0005A\n\u0014a\u0002:fG&\u0004Xm\u001d\u0006\u0003e!\t1\u0001\\5c\u0013\t!tF\u0001\u0005Ti\u0006\u001c7NU3g\u0011!1\u0004A!E!\u0002\u0013\t\u0013a\u00022m_\u000e\\7\u000f\t\u0005\u0006q\u0001!\t!O\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0005iZ\u0004CA\u000b\u0001\u0011\u0015yr\u00071\u0001\"\u0011\u001di\u0004!!A\u0005\u0002y\nAaY8qsR\u0011!h\u0010\u0005\b?q\u0002\n\u00111\u0001\"\u0011\u001d\t\u0005!%A\u0005\u0002\t\u000babY8qs\u0012\"WMZ1vYR$\u0013'F\u0001DU\t\tCiK\u0001F!\t15*D\u0001H\u0015\tA\u0015*A\u0005v]\u000eDWmY6fI*\u0011!\nE\u0001\u000bC:tw\u000e^1uS>t\u0017B\u0001'H\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b\u001d\u0002\t\t\u0011\"\u0011P\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\t\u0001\u000b\u0005\u0002R-6\t!K\u0003\u0002T)\u0006!A.\u00198h\u0015\u0005)\u0016\u0001\u00026bm\u0006L!a\u0016*\u0003\rM#(/\u001b8h\u0011\u001dI\u0006!!A\u0005\u0002i\u000bA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012a\u0017\t\u0003\u001fqK!!\u0018\t\u0003\u0007%sG\u000fC\u0004`\u0001\u0005\u0005I\u0011\u00011\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0011\u0011\r\u001a\t\u0003\u001f\tL!a\u0019\t\u0003\u0007\u0005s\u0017\u0010C\u0004f=\u0006\u0005\t\u0019A.\u0002\u0007a$\u0013\u0007C\u0004h\u0001\u0005\u0005I\u0011\t5\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\u0012!\u001b\t\u0004U6\fW\"A6\u000b\u00051\u0004\u0012AC2pY2,7\r^5p]&\u0011an\u001b\u0002\t\u0013R,'/\u0019;pe\"9\u0001\u000fAA\u0001\n\u0003\t\u0018\u0001C2b]\u0016\u000bX/\u00197\u0015\u0005I,\bCA\bt\u0013\t!\bCA\u0004C_>dW-\u00198\t\u000f\u0015|\u0017\u0011!a\u0001C\"9q\u000fAA\u0001\n\u0003B\u0018\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003mCqA\u001f\u0001\u0002\u0002\u0013\u000530\u0001\u0005u_N#(/\u001b8h)\u0005\u0001\u0006bB?\u0001\u0003\u0003%\tE`\u0001\u0007KF,\u0018\r\\:\u0015\u0005I|\bbB3}\u0003\u0003\u0005\r!Y\u0004\n\u0003\u0007\u0011\u0011\u0011!E\u0001\u0003\u000b\taB\u00117pG.4\u0015\u000e\u001c;feJ+g\rE\u0002\u0016\u0003\u000f1\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011\u0011B\n\u0006\u0003\u000f\tYa\u0007\t\u0007\u0003\u001b\t\u0019\"\t\u001e\u000e\u0005\u0005=!bAA\t!\u00059!/\u001e8uS6,\u0017\u0002BA\u000b\u0003\u001f\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c82\u0011\u001dA\u0014q\u0001C\u0001\u00033!\"!!\u0002\t\u0011i\f9!!A\u0005FmD!\"a\b\u0002\b\u0005\u0005I\u0011QA\u0011\u0003\u0015\t\u0007\u000f\u001d7z)\rQ\u00141\u0005\u0005\u0007?\u0005u\u0001\u0019A\u0011\t\u0015\u0005\u001d\u0012qAA\u0001\n\u0003\u000bI#A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005-\u0012\u0011\u0007\t\u0005\u001f\u00055\u0012%C\u0002\u00020A\u0011aa\u00149uS>t\u0007\"CA\u001a\u0003K\t\t\u00111\u0001;\u0003\rAH\u0005\r\u0005\u000b\u0003o\t9!!A\u0005\n\u0005e\u0012a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a\u000f\u0011\u0007E\u000bi$C\u0002\u0002@I\u0013aa\u00142kK\u000e$\b")
public class BlockFilterRef implements BlockFilterDef, Product, Serializable
{
    private final List<StackRef> blocks;
    
    public static Option<List<StackRef>> unapply(final BlockFilterRef x$0) {
        return BlockFilterRef$.MODULE$.unapply(x$0);
    }
    
    public static BlockFilterRef apply(final List<StackRef> blocks) {
        return BlockFilterRef$.MODULE$.apply(blocks);
    }
    
    public static <A> Function1<List<StackRef>, A> andThen(final Function1<BlockFilterRef, A> function1) {
        return (Function1<List<StackRef>, A>)BlockFilterRef$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, BlockFilterRef> compose(final Function1<A, List<StackRef>> function1) {
        return (Function1<A, BlockFilterRef>)BlockFilterRef$.MODULE$.compose((Function1)function1);
    }
    
    public List<StackRef> blocks() {
        return this.blocks;
    }
    
    public BlockFilterRef copy(final List<StackRef> blocks) {
        return new BlockFilterRef(blocks);
    }
    
    public List<StackRef> copy$default$1() {
        return this.blocks();
    }
    
    public String productPrefix() {
        return "BlockFilterRef";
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
        return x$1 instanceof BlockFilterRef;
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
            if (x$1 instanceof BlockFilterRef) {
                final BlockFilterRef blockFilterRef = (BlockFilterRef)x$1;
                final List<StackRef> blocks = this.blocks();
                final List<StackRef> blocks2 = blockFilterRef.blocks();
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
                        if (blockFilterRef.canEqual(this)) {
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
    
    public BlockFilterRef(final List<StackRef> blocks) {
        this.blocks = blocks;
        Product$class.$init$((Product)this);
    }
}
