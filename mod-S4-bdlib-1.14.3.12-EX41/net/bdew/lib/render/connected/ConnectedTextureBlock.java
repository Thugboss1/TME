// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.connected;

import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.Vec3i;
import scala.Tuple2;
import scala.collection.immutable.IndexedSeq;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u001dbaB\u0001\u0003!\u0003\r\t!\u0004\u0002\u0016\u0007>tg.Z2uK\u0012$V\r\u001f;ve\u0016\u0014En\\2l\u0015\t\u0019A!A\u0005d_:tWm\u0019;fI*\u0011QAB\u0001\u0007e\u0016tG-\u001a:\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\t\u0001a\u0002\u0005\u0002\u0010%5\t\u0001C\u0003\u0002\u0012\r\u0005)!\r\\8dW&\u00111\u0003\u0005\u0002\n\u0005\u0006\u001cXM\u00117pG.DQ!\u0006\u0001\u0005\u0002Y\ta\u0001J5oSR$C#A\f\u0011\u0005aYR\"A\r\u000b\u0003i\tQa]2bY\u0006L!\u0001H\r\u0003\tUs\u0017\u000e\u001e\u0005\u0006=\u0001!\teH\u0001\u0016O\u0016$XK\u001c7jgR,G\r\u0015:pa\u0016\u0014H/[3t+\u0005\u0001\u0003cA\u0011'Q5\t!E\u0003\u0002$I\u0005I\u0011.\\7vi\u0006\u0014G.\u001a\u0006\u0003Ke\t!bY8mY\u0016\u001cG/[8o\u0013\t9#E\u0001\u0003MSN$\bGA\u00156!\rQ\u0013gM\u0007\u0002W)\u0011A&L\u0001\taJ|\u0007/\u001a:us*\u0011afL\u0001\u0007G>lWn\u001c8\u000b\u0005AR\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0003e-\u0012\u0011#S+oY&\u001cH/\u001a3Qe>\u0004XM\u001d;z!\t!T\u0007\u0004\u0001\u0005\u0013Y\u0002\u0011\u0011!A\u0001\u0006\u0003Q$aA0%c%\u0011a\u0004O\u0005\u0003sA\u0011aBQ1tK\ncwnY6NSbLg.\u0005\u0002<}A\u0011\u0001\u0004P\u0005\u0003{e\u0011qAT8uQ&tw\r\u0005\u0002\u0019\u007f%\u0011\u0001)\u0007\u0002\u0004\u0003:L\b\"\u0002\"\u0001\t\u0003\u001a\u0015\u0001E4fi\u0016CH/\u001a8eK\u0012\u001cF/\u0019;f)\u0011!u)\u0015-\u0011\u0005)*\u0015B\u0001$,\u0005MIU\t\u001f;f]\u0012,GM\u00117pG.\u001cF/\u0019;f\u0011\u0015A\u0015\t1\u0001J\u0003\u0015\u0019H/\u0019;f!\tQu*D\u0001L\u0015\tAEJ\u0003\u0002\u0012\u001b*\u0011aJC\u0001\n[&tWm\u0019:bMRL!\u0001U&\u0003\u0017%\u0013En\\2l'R\fG/\u001a\u0005\u0006%\u0006\u0003\raU\u0001\u0006o>\u0014H\u000e\u001a\t\u0003)Zk\u0011!\u0016\u0006\u0003%6K!aV+\u0003\u0019%\u0013En\\2l\u0003\u000e\u001cWm]:\t\u000be\u000b\u0005\u0019\u0001.\u0002\u0007A|7\u000f\u0005\u0002\\A6\tAL\u0003\u0002^=\u0006!Q.\u0019;i\u0015\tyV*\u0001\u0003vi&d\u0017BA1]\u0005!\u0011En\\2l!>\u001c\b\"B2\u0001\t\u0003!\u0017AD4fi\u000e{gN\\3di&|gn\u001d\u000b\u0004KF\u0014\bcA\u0011gQ&\u0011qM\t\u0002\u000b\u0013:$W\r_3e'\u0016\f\b\u0003\u0002\rjW:L!A[\r\u0003\rQ+\b\u000f\\33!\tYF.\u0003\u0002n9\n)a+Z24SB\u0011\u0001d\\\u0005\u0003af\u0011qAQ8pY\u0016\fg\u000eC\u0003SE\u0002\u00071\u000bC\u0003ZE\u0002\u0007!\fC\u0003u\u0001\u0011\u0005S/\u0001\tdC:\u0014VM\u001c3fe&sG*Y=feR\u0019aN^<\t\u000b!\u001b\b\u0019A%\t\u000ba\u001c\b\u0019A=\u0002\u000b1\f\u00170\u001a:\u0011\u0005i\\X\"\u00010\n\u0005qt&\u0001\u0005\"m_\u000e\\'+\u001a8eKJd\u0015-_3s\u0011\u0015q\bA\"\u0001\u0000\u0003)\u0019\u0017M\\\"p]:,7\r\u001e\u000b\b]\u0006\u0005\u00111AA\u0004\u0011\u0015\u0011V\u00101\u0001T\u0011\u0019\t)! a\u00015\u00061qN]5hS:Da!!\u0003~\u0001\u0004Q\u0016A\u0002;be\u001e,G\u000f\u0003\u0007\u0002\u000e\u0001\u0001\n1!A\u0001\n\u0013yr'A\u000etkB,'\u000fJ4fiVsG.[:uK\u0012\u0004&o\u001c9feRLWm\u001d\u0005\u000f\u0003#\u0001\u0001\u0013aA\u0001\u0002\u0013%\u00111CA\u0011\u0003Y\u0019X\u000f]3sI\u001d,G/\u0012=uK:$W\rZ*uCR,GcB%\u0002\u0016\u0005e\u0011Q\u0004\u0005\n\u0003/\ty!!AA\u0002%\u000b1\u0001\u001f\u00132\u0011%\tY\"a\u0004\u0002\u0002\u0003\u00071+A\u0002yIIB\u0011\"a\b\u0002\u0010\u0005\u0005\t\u0019\u0001.\u0002\u0007a$3'C\u0002C\u0003GI1!!\nM\u0005\u0015\u0011En\\2l\u0001")
public interface ConnectedTextureBlock
{
    List<IUnlistedProperty<?>> getUnlistedProperties();
    
    IExtendedBlockState getExtendedState(final IBlockState p0, final IBlockAccess p1, final BlockPos p2);
    
    IndexedSeq<Tuple2<Vec3i, Object>> getConnections(final IBlockAccess p0, final BlockPos p1);
    
    boolean canRenderInLayer(final IBlockState p0, final BlockRenderLayer p1);
    
    boolean canConnect(final IBlockAccess p0, final BlockPos p1, final BlockPos p2);
}
