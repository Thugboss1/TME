// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.Function1;
import scala.Option;
import net.minecraft.block.Block;
import scala.Tuple2;
import scala.collection.immutable.Set;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005=d\u0001B\u0001\u0003\u00016\u0011qB\u00117pG.4\u0015\u000e\u001c;fe2K7\u000f\u001e\u0006\u0003\u0007\u0011\tQ\u0001[5wKNT!!\u0002\u0004\u0002\r\r,8\u000f^8n\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0015\u0001a\u0002\u0006\r\u001c!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fMB\u0011QCF\u0007\u0002\u0005%\u0011qC\u0001\u0002\f\u00052|7m\u001b$jYR,'\u000f\u0005\u0002\u00103%\u0011!\u0004\u0005\u0002\b!J|G-^2u!\tyA$\u0003\u0002\u001e!\ta1+\u001a:jC2L'0\u00192mK\"Aq\u0004\u0001BK\u0002\u0013\u0005\u0001%A\u0003wC2LG-F\u0001\"!\r\u0011S\u0005\u000b\b\u0003\u001f\rJ!\u0001\n\t\u0002\rA\u0013X\rZ3g\u0013\t1sEA\u0002TKRT!\u0001\n\t\u0011\t=I3fM\u0005\u0003UA\u0011a\u0001V;qY\u0016\u0014\u0004C\u0001\u00172\u001b\u0005i#B\u0001\u00180\u0003\u0015\u0011Gn\\2l\u0015\t\u0001$\"A\u0005nS:,7M]1gi&\u0011!'\f\u0002\u0006\u00052|7m\u001b\t\u0003\u001fQJ!!\u000e\t\u0003\u0007%sG\u000f\u0003\u00058\u0001\tE\t\u0015!\u0003\"\u0003\u00191\u0018\r\\5eA!)\u0011\b\u0001C\u0001u\u00051A(\u001b8jiz\"\"a\u000f\u001f\u0011\u0005U\u0001\u0001\"B\u00109\u0001\u0004\t\u0003\"\u0002 \u0001\t\u0003z\u0014aB7bi\u000eDWm\u001d\u000b\u0004\u0001\u000eS\u0005CA\bB\u0013\t\u0011\u0005CA\u0004C_>dW-\u00198\t\u000b\u0011k\u0004\u0019A#\u0002\u000b]|'\u000f\u001c3\u0011\u0005\u0019CU\"A$\u000b\u0005\u0011{\u0013BA%H\u0005\u00159vN\u001d7e\u0011\u0015YU\b1\u0001M\u0003\r\u0001xn\u001d\t\u0003\u001bJk\u0011A\u0014\u0006\u0003\u001fB\u000bA!\\1uQ*\u0011\u0011kL\u0001\u0005kRLG.\u0003\u0002T\u001d\nA!\t\\8dWB{7\u000fC\u0003V\u0001\u0011\u0005c+\u0001\bhKR$Um]2sSB$\u0018n\u001c8\u0016\u0003]\u0003\"A\t-\n\u0005e;#AB*ue&tw\rC\u0004\\\u0001\u0005\u0005I\u0011\u0001/\u0002\t\r|\u0007/\u001f\u000b\u0003wuCqa\b.\u0011\u0002\u0003\u0007\u0011\u0005C\u0004`\u0001E\u0005I\u0011\u00011\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\t\u0011M\u000b\u0002\"E.\n1\r\u0005\u0002eS6\tQM\u0003\u0002gO\u0006IQO\\2iK\u000e\\W\r\u001a\u0006\u0003QB\t!\"\u00198o_R\fG/[8o\u0013\tQWMA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016Dq\u0001\u001c\u0001\u0002\u0002\u0013\u0005S.A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002]B\u0011q\u000e^\u0007\u0002a*\u0011\u0011O]\u0001\u0005Y\u0006twMC\u0001t\u0003\u0011Q\u0017M^1\n\u0005e\u0003\bb\u0002<\u0001\u0003\u0003%\ta^\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002g!9\u0011\u0010AA\u0001\n\u0003Q\u0018A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003wz\u0004\"a\u0004?\n\u0005u\u0004\"aA!os\"9q\u0010_A\u0001\u0002\u0004\u0019\u0014a\u0001=%c!I\u00111\u0001\u0001\u0002\u0002\u0013\u0005\u0013QA\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\u0011\u0011q\u0001\t\u0006\u0003\u0013\tya_\u0007\u0003\u0003\u0017Q1!!\u0004\u0011\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0005\u0003#\tYA\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011%\t)\u0002AA\u0001\n\u0003\t9\"\u0001\u0005dC:,\u0015/^1m)\r\u0001\u0015\u0011\u0004\u0005\t\u007f\u0006M\u0011\u0011!a\u0001w\"I\u0011Q\u0004\u0001\u0002\u0002\u0013\u0005\u0013qD\u0001\tQ\u0006\u001c\bnQ8eKR\t1\u0007C\u0005\u0002$\u0001\t\t\u0011\"\u0011\u0002&\u0005AAo\\*ue&tw\rF\u0001o\u0011%\tI\u0003AA\u0001\n\u0003\nY#\u0001\u0004fcV\fGn\u001d\u000b\u0004\u0001\u00065\u0002\u0002C@\u0002(\u0005\u0005\t\u0019A>\b\u0013\u0005E\"!!A\t\u0002\u0005M\u0012a\u0004\"m_\u000e\\g)\u001b7uKJd\u0015n\u001d;\u0011\u0007U\t)D\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA\u001c'\u0015\t)$!\u000f\u001c!\u0019\tY$!\u0011\"w5\u0011\u0011Q\b\u0006\u0004\u0003\u007f\u0001\u0012a\u0002:v]RLW.Z\u0005\u0005\u0003\u0007\niDA\tBEN$(/Y2u\rVt7\r^5p]FBq!OA\u001b\t\u0003\t9\u0005\u0006\u0002\u00024!Q\u00111EA\u001b\u0003\u0003%)%!\n\t\u0015\u00055\u0013QGA\u0001\n\u0003\u000by%A\u0003baBd\u0017\u0010F\u0002<\u0003#BaaHA&\u0001\u0004\t\u0003BCA+\u0003k\t\t\u0011\"!\u0002X\u00059QO\\1qa2LH\u0003BA-\u0003?\u0002BaDA.C%\u0019\u0011Q\f\t\u0003\r=\u0003H/[8o\u0011%\t\t'a\u0015\u0002\u0002\u0003\u00071(A\u0002yIAB!\"!\u001a\u00026\u0005\u0005I\u0011BA4\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005%\u0004cA8\u0002l%\u0019\u0011Q\u000e9\u0003\r=\u0013'.Z2u\u0001")
public class BlockFilterList implements BlockFilter, Product, Serializable
{
    private final Set<Tuple2<Block, Object>> valid;
    
    public static Option<Set<Tuple2<Block, Object>>> unapply(final BlockFilterList x$0) {
        return BlockFilterList$.MODULE$.unapply(x$0);
    }
    
    public static BlockFilterList apply(final Set<Tuple2<Block, Object>> valid) {
        return BlockFilterList$.MODULE$.apply(valid);
    }
    
    public static <A> Function1<Set<Tuple2<Block, Object>>, A> andThen(final Function1<BlockFilterList, A> function1) {
        return (Function1<Set<Tuple2<Block, Object>>, A>)BlockFilterList$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, BlockFilterList> compose(final Function1<A, Set<Tuple2<Block, Object>>> function1) {
        return (Function1<A, BlockFilterList>)BlockFilterList$.MODULE$.compose((Function1)function1);
    }
    
    public Set<Tuple2<Block, Object>> valid() {
        return this.valid;
    }
    
    @Override
    public boolean matches(final World world, final BlockPos pos) {
        return this.valid().exists((Function1)new BlockFilterList$$anonfun$matches.BlockFilterList$$anonfun$matches$1(this, world, pos));
    }
    
    @Override
    public String getDescription() {
        final List names = (List)this.valid().toList().withFilter((Function1)new BlockFilterList$$anonfun.BlockFilterList$$anonfun$1(this)).map((Function1)new BlockFilterList$$anonfun.BlockFilterList$$anonfun$2(this), List$.MODULE$.canBuildFrom());
        return names.mkString(" OR ");
    }
    
    public BlockFilterList copy(final Set<Tuple2<Block, Object>> valid) {
        return new BlockFilterList(valid);
    }
    
    public Set<Tuple2<Block, Object>> copy$default$1() {
        return this.valid();
    }
    
    public String productPrefix() {
        return "BlockFilterList";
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
                return this.valid();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof BlockFilterList;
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
            if (x$1 instanceof BlockFilterList) {
                final BlockFilterList list = (BlockFilterList)x$1;
                final Set<Tuple2<Block, Object>> valid = this.valid();
                final Set<Tuple2<Block, Object>> valid2 = list.valid();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (valid == null) {
                            if (valid2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!valid.equals(valid2)) {
                            break Label_0076;
                        }
                        if (list.canEqual(this)) {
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
    
    public BlockFilterList(final Set<Tuple2<Block, Object>> valid) {
        this.valid = valid;
        Product$class.$init$((Product)this);
    }
}
