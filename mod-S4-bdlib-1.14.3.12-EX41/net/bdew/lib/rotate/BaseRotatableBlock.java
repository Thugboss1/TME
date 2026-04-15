// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005]aaB\u0001\u0003!\u0003\r\ta\u0003\u0002\u0013\u0005\u0006\u001cXMU8uCR\f'\r\\3CY>\u001c7N\u0003\u0002\u0004\t\u00051!o\u001c;bi\u0016T!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011C\u0001\u0001\r!\ti\u0001#D\u0001\u000f\u0015\tyA!A\u0003cY>\u001c7.\u0003\u0002\u0012\u001d\tI!)Y:f\u00052|7m\u001b\u0005\u0006'\u0001!\t\u0001F\u0001\u0007I%t\u0017\u000e\u001e\u0013\u0015\u0003U\u0001\"AF\r\u000e\u0003]Q\u0011\u0001G\u0001\u0006g\u000e\fG.Y\u0005\u00035]\u0011A!\u00168ji\")A\u0004\u0001C\u0001;\u0005yq-\u001a;WC2LGMR1dS:<7/F\u0001\u001f!\ryBEJ\u0007\u0002A)\u0011\u0011EI\u0001\u0005kRLGNC\u0001$\u0003\u0011Q\u0017M^1\n\u0005\u0015\u0002#aB#ok6\u001cV\r\u001e\t\u0003O-j\u0011\u0001\u000b\u0006\u0003C%R!A\u000b\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018B\u0001\u0017)\u0005))e.^7GC\u000eLgn\u001a\u0005\u0006]\u0001!\taL\u0001\u0011O\u0016$H)\u001a4bk2$h)Y2j]\u001e,\u0012A\n\u0005\u0006c\u00011\tAM\u0001\ng\u0016$h)Y2j]\u001e$B!F\u001a;\u0005\")A\u0007\ra\u0001k\u0005)qo\u001c:mIB\u0011a\u0007O\u0007\u0002o)\u0011A'K\u0005\u0003s]\u0012QaV8sY\u0012DQa\u000f\u0019A\u0002q\n1\u0001]8t!\ti\u0004)D\u0001?\u0015\ty\u0004&\u0001\u0003nCRD\u0017BA!?\u0005!\u0011En\\2l!>\u001c\b\"B\"1\u0001\u00041\u0013A\u00024bG&tw\rC\u0003F\u0001\u0019\u0005a)A\u0005hKR4\u0015mY5oOR\u0019aeR&\t\u000bQ\"\u0005\u0019\u0001%\u0011\u0005YJ\u0015B\u0001&8\u00051I%\t\\8dW\u0006\u001b7-Z:t\u0011\u0015YD\t1\u0001=\u0011\u0015i\u0005\u0001\"\u0011O\u0003-\u0011x\u000e^1uK\ncwnY6\u0015\t=\u00136\u000b\u0016\t\u0003-AK!!U\f\u0003\u000f\t{w\u000e\\3b]\")A\u0007\u0014a\u0001k!)1\b\u0014a\u0001y!)Q\u000b\u0014a\u0001M\u0005!\u0011\r_5t\u0011\u00159\u0006\u0001\"\u0011Y\u0003E9W\r\u001e,bY&$'k\u001c;bi&|gn\u001d\u000b\u00043rk\u0006c\u0001\f[M%\u00111l\u0006\u0002\u0006\u0003J\u0014\u0018-\u001f\u0005\u0006iY\u0003\r!\u000e\u0005\u0006wY\u0003\r\u0001\u0010\u0005\u0006?\u0002!\t\u0005Y\u0001\u0010_:\u0014En\\2l!2\f7-\u001a3CsR1Q#\u00192dWNDQ\u0001\u000e0A\u0002UBQa\u000f0A\u0002qBQ\u0001\u001a0A\u0002\u0015\fQa\u001d;bi\u0016\u0004\"AZ5\u000e\u0003\u001dT!\u0001\u001a5\u000b\u0005=I\u0013B\u00016h\u0005-I%\t\\8dWN#\u0018\r^3\t\u000b1t\u0006\u0019A7\u0002\rAd\u0017mY3s!\tq\u0017/D\u0001p\u0015\t\u0001\u0018&\u0001\u0004f]RLG/_\u0005\u0003e>\u0014\u0001#\u00128uSRLH*\u001b<j]\u001e\u0014\u0015m]3\t\u000bQt\u0006\u0019A;\u0002\u000bM$\u0018mY6\u0011\u0005YLX\"A<\u000b\u0005aL\u0013\u0001B5uK6L!A_<\u0003\u0013%#X-\\*uC\u000e\\\u0007\u0002\u0004?\u0001!\u0003\r\t\u0011!C\u0005{\u0006E\u0011!F:va\u0016\u0014He\u001c8CY>\u001c7\u000e\u00157bG\u0016$')\u001f\u000b\u000b+y\f\t!!\u0002\u0002\n\u00055\u0001bB@|\u0003\u0003\u0005\r!N\u0001\u0004q\u0012\n\u0004\u0002CA\u0002w\u0006\u0005\t\u0019\u0001\u001f\u0002\u0007a$#\u0007\u0003\u0005\u0002\bm\f\t\u00111\u0001f\u0003\rAHe\r\u0005\t\u0003\u0017Y\u0018\u0011!a\u0001[\u0006\u0019\u0001\u0010\n\u001b\t\u0011\u0005=10!AA\u0002U\f1\u0001\u001f\u00136\u0013\ry\u00161C\u0005\u0004\u0003+A'!\u0002\"m_\u000e\\\u0007")
public interface BaseRotatableBlock
{
    EnumSet<EnumFacing> getValidFacings();
    
    EnumFacing getDefaultFacing();
    
    void setFacing(final World p0, final BlockPos p1, final EnumFacing p2);
    
    EnumFacing getFacing(final IBlockAccess p0, final BlockPos p1);
    
    boolean rotateBlock(final World p0, final BlockPos p1, final EnumFacing p2);
    
    EnumFacing[] getValidRotations(final World p0, final BlockPos p1);
    
    void onBlockPlacedBy(final World p0, final BlockPos p1, final IBlockState p2, final EntityLivingBase p3, final ItemStack p4);
}
