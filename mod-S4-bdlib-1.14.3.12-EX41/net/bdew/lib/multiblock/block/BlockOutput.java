// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import net.bdew.lib.multiblock.tile.TileOutput;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015baB\u0001\u0003!\u0003\r\t!\u0004\u0002\f\u00052|7m[(viB,HO\u0003\u0002\u0004\t\u0005)!\r\\8dW*\u0011QAB\u0001\u000b[VdG/\u001b2m_\u000e\\'BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001!\u0006\u0002\u000f+M\u0011\u0001a\u0004\t\u0004!E\u0019R\"\u0001\u0002\n\u0005I\u0011!a\u0003\"m_\u000e\\Wj\u001c3vY\u0016\u0004\"\u0001F\u000b\r\u0001\u0011)a\u0003\u0001b\u0001/\t\tA+\u0005\u0002\u0019=A\u0011\u0011\u0004H\u0007\u00025)\t1$A\u0003tG\u0006d\u0017-\u0003\u0002\u001e5\t9aj\u001c;iS:<\u0007GA\u0010'!\r\u00013%J\u0007\u0002C)\u0011!\u0005B\u0001\u0005i&dW-\u0003\u0002%C\tQA+\u001b7f\u001fV$\b/\u001e;\u0011\u0005Q1C!C\u0014\u0016\u0003\u0003\u0005\tQ!\u0001)\u0005\ryF%M\t\u00031%\u0002\"!\u0007\u0016\n\u0005-R\"aA!os\")Q\u0006\u0001C\u0001]\u00051A%\u001b8ji\u0012\"\u0012a\f\t\u00033AJ!!\r\u000e\u0003\tUs\u0017\u000e\u001e\u0005\u0006g\u0001!\t\u0005N\u0001\u0016O\u0016$XK\u001c7jgR,G\r\u0015:pa\u0016\u0014H/[3t+\u0005)\u0004c\u0001\u001c<{5\tqG\u0003\u00029s\u0005I\u0011.\\7vi\u0006\u0014G.\u001a\u0006\u0003ui\t!bY8mY\u0016\u001cG/[8o\u0013\tatG\u0001\u0003MSN$\bG\u0001 J!\ryd\tS\u0007\u0002\u0001*\u0011\u0011IQ\u0001\taJ|\u0007/\u001a:us*\u00111\tR\u0001\u0007G>lWn\u001c8\u000b\u0005\u0015S\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0003\u000f\u0002\u0013\u0011#S+oY&\u001cH/\u001a3Qe>\u0004XM\u001d;z!\t!\u0012\nB\u0005(\u0001\u0005\u0005\t\u0011!B\u0001Q%\u00111gS\u0005\u0003\u00196\u0013aBQ1tK\ncwnY6NSbLgN\u0003\u0002\u0004\r!)q\n\u0001C!!\u00061r-\u001a;FqR,g\u000eZ3e'R\fG/\u001a$s_6$V\tF\u0003R)Z{\u0016\u000e\u0005\u0002@%&\u00111\u000b\u0011\u0002\u0014\u0013\u0016CH/\u001a8eK\u0012\u0014En\\2l'R\fG/\u001a\u0005\u0006+:\u0003\r!U\u0001\u0006gR\fG/\u001a\u0005\u0006/:\u0003\r\u0001W\u0001\u0006o>\u0014H\u000e\u001a\t\u00033vk\u0011A\u0017\u0006\u0003/nS!\u0001\u0018\u0006\u0002\u00135Lg.Z2sC\u001a$\u0018B\u00010[\u00051I%\t\\8dW\u0006\u001b7-Z:t\u0011\u0015\u0001g\n1\u0001b\u0003\r\u0001xn\u001d\t\u0003E\u001el\u0011a\u0019\u0006\u0003I\u0016\fA!\\1uQ*\u0011amW\u0001\u0005kRLG.\u0003\u0002iG\nA!\t\\8dWB{7\u000fC\u0003k\u001d\u0002\u00071#\u0001\u0002uK\")A\u000e\u0001C!]\u0005\u0011\"/Z4jgR,'/\u0013;f[6{G-\u001a7tQ\u0011YgN^<\u0011\u0005=$X\"\u00019\u000b\u0005E\u0014\u0018A\u0003:fY\u0006,hn\u00195fe*\u00111\u000fR\u0001\u0004M6d\u0017BA;q\u0005!\u0019\u0016\u000eZ3P]2L\u0018!\u0002<bYV,G%\u0001=\n\u0005eT\u0018AB\"M\u0013\u0016sEK\u0003\u0002|a\u0006!1+\u001b3f\u0011-i\b\u0001%A\u0002\u0002\u0003%I\u0001\u000e@\u00027M,\b/\u001a:%O\u0016$XK\u001c7jgR,G\r\u0015:pa\u0016\u0014H/[3t\u0013\t\u0019t0\u0003\u0003\u0002\u0002\u0005\r!!F\"p]:,7\r^3e)\u0016DH/\u001e:f\u00052|7m\u001b\u0006\u0005\u0003\u000b\t9!A\u0005d_:tWm\u0019;fI*\u0019\u0011\u0011\u0002\u0004\u0002\rI,g\u000eZ3s\u00119\ti\u0001\u0001I\u0001\u0004\u0003\u0005I\u0011BA\b\u00033\tAd];qKJ$s-\u001a;FqR,g\u000eZ3e'R\fG/\u001a$s_6$V\tF\u0005R\u0003#\t\u0019\"!\u0006\u0002\u0018!1Q+a\u0003A\u0002ECaaVA\u0006\u0001\u0004A\u0006B\u00021\u0002\f\u0001\u0007\u0011\r\u0003\u0004k\u0003\u0017\u0001\raE\u0005\u0004\u001f\u0006m\u0011bAA\u000f\u001b\n)\u0001*Y:U\u000b\"i\u0011\u0011\u0005\u0001\u0011\u0002\u0007\u0005\t\u0011\"\u0003/\u0003G\t\u0001d];qKJ$#/Z4jgR,'/\u0013;f[6{G-\u001a7t\u0013\ta7\n")
public interface BlockOutput<T extends TileOutput<?>>
{
    List<IUnlistedProperty<?>> getUnlistedProperties();
    
    IExtendedBlockState getExtendedStateFromTE(final IExtendedBlockState p0, final IBlockAccess p1, final BlockPos p2, final T p3);
    
    @SideOnly(Side.CLIENT)
    void registerItemModels();
}
