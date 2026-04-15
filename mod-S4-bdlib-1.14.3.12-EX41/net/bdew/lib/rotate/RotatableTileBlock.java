// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;
import net.minecraft.block.ITileEntityProvider;

@ScalaSignature(bytes = "\u0006\u0001u3\u0001\"\u0001\u0002\u0011\u0002\u0007\u00051\u0002\u0013\u0002\u0013%>$\u0018\r^1cY\u0016$\u0016\u000e\\3CY>\u001c7N\u0003\u0002\u0004\t\u00051!o\u001c;bi\u0016T!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\r%Y\u0001\"!\u0004\t\u000e\u00039Q!a\u0004\u0003\u0002\u000b\tdwnY6\n\u0005Eq!!\u0003\"bg\u0016\u0014En\\2l!\t\u0019B#D\u0001\u0003\u0013\t)\"A\u0001\nCCN,'k\u001c;bi\u0006\u0014G.\u001a\"m_\u000e\\\u0007CA\f\u001c\u001b\u0005A\"BA\b\u001a\u0015\tQ\u0002\"A\u0005nS:,7M]1gi&\u0011A\u0004\u0007\u0002\u0014\u0013RKG.Z#oi&$\u0018\u0010\u0015:pm&$WM\u001d\u0005\u0006=\u0001!\taH\u0001\u0007I%t\u0017\u000e\u001e\u0013\u0015\u0003\u0001\u0002\"!\t\u0013\u000e\u0003\tR\u0011aI\u0001\u0006g\u000e\fG.Y\u0005\u0003K\t\u0012A!\u00168ji\")q\u0005\u0001C!Q\u0005I1/\u001a;GC\u000eLgn\u001a\u000b\u0005A%\u0002$\bC\u0003+M\u0001\u00071&A\u0003x_JdG\r\u0005\u0002-]5\tQF\u0003\u0002+3%\u0011q&\f\u0002\u0006/>\u0014H\u000e\u001a\u0005\u0006c\u0019\u0002\rAM\u0001\u0004a>\u001c\bCA\u001a9\u001b\u0005!$BA\u001b7\u0003\u0011i\u0017\r\u001e5\u000b\u0005]J\u0012\u0001B;uS2L!!\u000f\u001b\u0003\u0011\tcwnY6Q_NDQa\u000f\u0014A\u0002q\naAZ1dS:<\u0007CA\u001f?\u001b\u00051\u0014BA 7\u0005))e.^7GC\u000eLgn\u001a\u0005\u0006\u0003\u0002!\tEQ\u0001\nO\u0016$h)Y2j]\u001e$2\u0001P\"H\u0011\u0015Q\u0003\t1\u0001E!\taS)\u0003\u0002G[\ta\u0011J\u00117pG.\f5mY3tg\")\u0011\u0007\u0011a\u0001eI\u0019\u0011*\u0014(\u0007\t)\u0003\u0001\u0001\u0013\u0002\ryI,g-\u001b8f[\u0016tGO\u0010\u0006\u0003\u0019*\ta\u0001\u0010:p_Rt\u0004CA\n\u0001a\tyE\u000bE\u0002\u000e!JK!!\u0015\b\u0003\u000b!\u000b7\u000fV#\u0011\u0005M#F\u0002\u0001\u0003\n+\u0002\t\t\u0011!A\u0003\u0002Y\u00131a\u0018\u00132#\t9&\f\u0005\u0002\"1&\u0011\u0011L\t\u0002\b\u001d>$\b.\u001b8h!\t\u00192,\u0003\u0002]\u0005\ti!k\u001c;bi\u0006\u0014G.\u001a+jY\u0016\u0004")
public interface RotatableTileBlock extends BaseRotatableBlock, ITileEntityProvider
{
    void setFacing(final World p0, final BlockPos p1, final EnumFacing p2);
    
    EnumFacing getFacing(final IBlockAccess p0, final BlockPos p1);
}
