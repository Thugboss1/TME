// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import scala.MatchError;
import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.Map;
import scala.Tuple2;
import scala.Option;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ef\u0001B\u0001\u0003\u0001.\u0011\u0011B\u00117pG.4\u0015mY3\u000b\u0005\r!\u0011!\u00022m_\u000e\\'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001a\u0005\u0003\u0001\u0019I)\u0002CA\u0007\u0011\u001b\u0005q!\"A\b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Eq!AB!osJ+g\r\u0005\u0002\u000e'%\u0011AC\u0004\u0002\b!J|G-^2u!\tia#\u0003\u0002\u0018\u001d\ta1+\u001a:jC2L'0\u00192mK\"A\u0011\u0004\u0001BK\u0002\u0013\u0005!$A\u0002q_N,\u0012a\u0007\t\u00039\rj\u0011!\b\u0006\u0003=}\tA!\\1uQ*\u0011\u0001%I\u0001\u0005kRLGN\u0003\u0002#\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003Iu\u0011\u0001B\u00117pG.\u0004vn\u001d\u0005\tM\u0001\u0011\t\u0012)A\u00057\u0005!\u0001o\\:!\u0011!A\u0003A!f\u0001\n\u0003I\u0013\u0001\u00024bG\u0016,\u0012A\u000b\t\u0003W1j\u0011aH\u0005\u0003[}\u0011!\"\u00128v[\u001a\u000b7-\u001b8h\u0011!y\u0003A!E!\u0002\u0013Q\u0013!\u00024bG\u0016\u0004\u0003\"B\u0019\u0001\t\u0003\u0011\u0014A\u0002\u001fj]&$h\bF\u00024kY\u0002\"\u0001\u000e\u0001\u000e\u0003\tAQ!\u0007\u0019A\u0002mAQ\u0001\u000b\u0019A\u0002)BQ\u0001\u000f\u0001\u0005\u0002e\n\u0011\u0001_\u000b\u0002uA\u0011QbO\u0005\u0003y9\u00111!\u00138u\u0011\u0015q\u0004\u0001\"\u0001:\u0003\u0005I\b\"\u0002!\u0001\t\u0003I\u0014!\u0001>\t\u000b\t\u0003A\u0011\u0001\u000e\u0002\rQ\f'oZ3u\u0011\u0015!\u0005\u0001\"\u0001*\u0003!y\u0007\u000f]8tSR,\u0007\"\u0002$\u0001\t\u00039\u0015!\u00038fS\u001eD'm\\;s+\u0005A\u0005CA%g\u001d\t!$jB\u0003L\u0005!\u0005A*A\u0005CY>\u001c7NR1dKB\u0011A'\u0014\u0004\u0006\u0003\tA\tAT\n\u0004\u001b2)\u0002\"B\u0019N\t\u0003\u0001F#\u0001'\t\u000bIkE\u0011A*\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u000bM\"VKV,\t\u000ba\n\u0006\u0019\u0001\u001e\t\u000by\n\u0006\u0019\u0001\u001e\t\u000b\u0001\u000b\u0006\u0019\u0001\u001e\t\u000ba\u000b\u0006\u0019\u0001\u0016\u0002\u0003\u0019D\u0001BW'\t\u0006\u0004%\taW\u0001\u000f]\u0016Lw\r\u001b2pkJ4\u0015mY3t+\u0005a\u0006\u0003B/cU\u0011l\u0011A\u0018\u0006\u0003?\u0002\f\u0011\"[7nkR\f'\r\\3\u000b\u0005\u0005t\u0011AC2pY2,7\r^5p]&\u00111M\u0018\u0002\u0004\u001b\u0006\u0004\bCA3g\u001b\u0005ie\u0001B4N\u0001!\u0014aBT3jO\"\u0014w.\u001e:GC\u000e,7o\u0005\u0002g\u0019!A!N\u001aB\u0001B\u0003%!&A\u0001e\u0011\u0015\td\r\"\u0001m)\t!W\u000eC\u0003kW\u0002\u0007!\u0006C\u0004pM\n\u0007I\u0011A\u0015\u0002\u0007Q|\u0007\u000f\u0003\u0004rM\u0002\u0006IAK\u0001\u0005i>\u0004\b\u0005C\u0004tM\n\u0007I\u0011A\u0015\u0002\u000bILw\r\u001b;\t\rU4\u0007\u0015!\u0003+\u0003\u0019\u0011\u0018n\u001a5uA!9qO\u001ab\u0001\n\u0003I\u0013A\u00022piR|W\u000e\u0003\u0004zM\u0002\u0006IAK\u0001\bE>$Ho\\7!\u0011\u001dYhM1A\u0005\u0002%\nA\u0001\\3gi\"1QP\u001aQ\u0001\n)\nQ\u0001\\3gi\u0002B\u0001b`'\t\u0002\u0003\u0006K\u0001X\u0001\u0010]\u0016Lw\r\u001b2pkJ4\u0015mY3tA!A!+TA\u0001\n\u0003\u000b\u0019\u0001F\u00034\u0003\u000b\t9\u0001\u0003\u0004\u001a\u0003\u0003\u0001\ra\u0007\u0005\u0007Q\u0005\u0005\u0001\u0019\u0001\u0016\t\u0013\u0005-Q*!A\u0005\u0002\u00065\u0011aB;oCB\u0004H.\u001f\u000b\u0005\u0003\u001f\tY\u0002E\u0003\u000e\u0003#\t)\"C\u0002\u0002\u00149\u0011aa\u00149uS>t\u0007#B\u0007\u0002\u0018mQ\u0013bAA\r\u001d\t1A+\u001e9mKJB\u0011\"!\b\u0002\n\u0005\u0005\t\u0019A\u001a\u0002\u0007a$\u0003\u0007C\u0005\u0002\"5\u000b\t\u0011\"\u0003\u0002$\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t)\u0003\u0005\u0003\u0002(\u0005ERBAA\u0015\u0015\u0011\tY#!\f\u0002\t1\fgn\u001a\u0006\u0003\u0003_\tAA[1wC&!\u00111GA\u0015\u0005\u0019y%M[3di\"I\u0011q\u0007\u0001\u0002\u0002\u0013\u0005\u0011\u0011H\u0001\u0005G>\u0004\u0018\u0010F\u00034\u0003w\ti\u0004\u0003\u0005\u001a\u0003k\u0001\n\u00111\u0001\u001c\u0011!A\u0013Q\u0007I\u0001\u0002\u0004Q\u0003\"CA!\u0001E\u0005I\u0011AA\"\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\"!!\u0012+\u0007m\t9e\u000b\u0002\u0002JA!\u00111JA+\u001b\t\tiE\u0003\u0003\u0002P\u0005E\u0013!C;oG\",7m[3e\u0015\r\t\u0019FD\u0001\u000bC:tw\u000e^1uS>t\u0017\u0002BA,\u0003\u001b\u0012\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011%\tY\u0006AI\u0001\n\u0003\ti&\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001a\u0016\u0005\u0005}#f\u0001\u0016\u0002H!I\u00111\r\u0001\u0002\u0002\u0013\u0005\u0013QM\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0005\u0005\u001d\u0004\u0003BA\u0014\u0003SJA!a\u001b\u0002*\t11\u000b\u001e:j]\u001eD\u0001\"a\u001c\u0001\u0003\u0003%\t!O\u0001\raJ|G-^2u\u0003JLG/\u001f\u0005\n\u0003g\u0002\u0011\u0011!C\u0001\u0003k\na\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0003\u0002x\u0005u\u0004cA\u0007\u0002z%\u0019\u00111\u0010\b\u0003\u0007\u0005s\u0017\u0010C\u0005\u0002\u0000\u0005E\u0014\u0011!a\u0001u\u0005\u0019\u0001\u0010J\u0019\t\u0013\u0005\r\u0005!!A\u0005B\u0005\u0015\u0015a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\u0005\u001d\u0005CBAE\u0003\u0017\u000b9(D\u0001a\u0013\r\ti\t\u0019\u0002\t\u0013R,'/\u0019;pe\"I\u0011\u0011\u0013\u0001\u0002\u0002\u0013\u0005\u00111S\u0001\tG\u0006tW)];bYR!\u0011QSAN!\ri\u0011qS\u0005\u0004\u00033s!a\u0002\"p_2,\u0017M\u001c\u0005\u000b\u0003\u007f\ny)!AA\u0002\u0005]\u0004\"CAP\u0001\u0005\u0005I\u0011IAQ\u0003!A\u0017m\u001d5D_\u0012,G#\u0001\u001e\t\u0013\u0005\u0015\u0006!!A\u0005B\u0005\u001d\u0016\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0005\u0005\u001d\u0004\"CAV\u0001\u0005\u0005I\u0011IAW\u0003\u0019)\u0017/^1mgR!\u0011QSAX\u0011)\ty(!+\u0002\u0002\u0003\u0007\u0011q\u000f")
public class BlockFace implements Product, Serializable
{
    private final BlockPos pos;
    private final EnumFacing face;
    
    public static Option<Tuple2<BlockPos, EnumFacing>> unapply(final BlockFace x$0) {
        return BlockFace$.MODULE$.unapply(x$0);
    }
    
    public static BlockFace apply(final BlockPos pos, final EnumFacing face) {
        return BlockFace$.MODULE$.apply(pos, face);
    }
    
    public static Map<EnumFacing, NeighbourFaces> neighbourFaces() {
        return BlockFace$.MODULE$.neighbourFaces();
    }
    
    public static BlockFace apply(final int x, final int y, final int z, final EnumFacing f) {
        return BlockFace$.MODULE$.apply(x, y, z, f);
    }
    
    public BlockPos pos() {
        return this.pos;
    }
    
    public EnumFacing face() {
        return this.face;
    }
    
    public int x() {
        return this.pos().func_177958_n();
    }
    
    public int y() {
        return this.pos().func_177956_o();
    }
    
    public int z() {
        return this.pos().func_177952_p();
    }
    
    public BlockPos target() {
        return this.pos().func_177971_a(this.face().func_176730_m());
    }
    
    public EnumFacing opposite() {
        return this.face().func_176734_d();
    }
    
    public NeighbourFaces neighbour() {
        return (NeighbourFaces)BlockFace$.MODULE$.neighbourFaces().apply((Object)this.face());
    }
    
    public BlockFace copy(final BlockPos pos, final EnumFacing face) {
        return new BlockFace(pos, face);
    }
    
    public BlockPos copy$default$1() {
        return this.pos();
    }
    
    public EnumFacing copy$default$2() {
        return this.face();
    }
    
    public String productPrefix() {
        return "BlockFace";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.face();
            case 0 -> this.pos();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof BlockFace;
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
            if (x$1 instanceof BlockFace) {
                final BlockFace blockFace = (BlockFace)x$1;
                final BlockPos pos = this.pos();
                final BlockPos pos2 = blockFace.pos();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (pos == null) {
                            if (pos2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!pos.equals(pos2)) {
                            break Label_0108;
                        }
                        final EnumFacing face = this.face();
                        final EnumFacing face2 = blockFace.face();
                        if (face == null) {
                            if (face2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!face.equals(face2)) {
                            break Label_0108;
                        }
                        if (blockFace.canEqual(this)) {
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
    
    public BlockFace(final BlockPos pos, final EnumFacing face) {
        this.pos = pos;
        this.face = face;
        Product$class.$init$((Product)this);
    }
    
    public static class NeighbourFaces
    {
        private final EnumFacing top;
        private final EnumFacing right;
        private final EnumFacing bottom;
        private final EnumFacing left;
        
        public EnumFacing top() {
            return this.top;
        }
        
        public EnumFacing right() {
            return this.right;
        }
        
        public EnumFacing bottom() {
            return this.bottom;
        }
        
        public EnumFacing left() {
            return this.left;
        }
        
        public NeighbourFaces(final EnumFacing d) {
            EnumFacing top;
            if (EnumFacing.UP.equals(d)) {
                top = EnumFacing.NORTH;
            }
            else if (EnumFacing.DOWN.equals(d)) {
                top = EnumFacing.SOUTH;
            }
            else {
                top = EnumFacing.UP;
            }
            this.top = top;
            EnumFacing right;
            if (EnumFacing.UP.equals(d)) {
                right = EnumFacing.EAST;
            }
            else if (EnumFacing.DOWN.equals(d)) {
                right = EnumFacing.EAST;
            }
            else if (EnumFacing.NORTH.equals(d)) {
                right = EnumFacing.WEST;
            }
            else if (EnumFacing.WEST.equals(d)) {
                right = EnumFacing.SOUTH;
            }
            else if (EnumFacing.SOUTH.equals(d)) {
                right = EnumFacing.EAST;
            }
            else {
                if (!EnumFacing.EAST.equals(d)) {
                    throw new MatchError((Object)d);
                }
                right = EnumFacing.NORTH;
            }
            this.right = right;
            this.bottom = this.top().func_176734_d();
            this.left = this.right().func_176734_d();
        }
    }
}
