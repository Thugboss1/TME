// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005aaB\u0001\u0003!\u0003\r\ta\u0003\u0002\u0010\u00052|7m\u001b$bG&tw-T3uC*\u00111\u0001B\u0001\u0007e>$\u0018\r^3\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\r\u0001AB\u0005\t\u0003\u001bAi\u0011A\u0004\u0006\u0003\u001f\u0011\tQA\u00197pG.L!!\u0005\b\u0003\u0013\t\u000b7/\u001a\"m_\u000e\\\u0007CA\n\u0015\u001b\u0005\u0011\u0011BA\u000b\u0003\u0005I\u0011\u0015m]3S_R\fG/\u00192mK\ncwnY6\t\u000b]\u0001A\u0011\u0001\r\u0002\r\u0011Jg.\u001b;%)\u0005I\u0002C\u0001\u000e\u001e\u001b\u0005Y\"\"\u0001\u000f\u0002\u000bM\u001c\u0017\r\\1\n\u0005yY\"\u0001B+oSRDQ\u0001\t\u0001\u0005B\u0005\nQbZ3u!J|\u0007/\u001a:uS\u0016\u001cX#\u0001\u0012\u0011\u0007\rB#&D\u0001%\u0015\t)c%A\u0005j[6,H/\u00192mK*\u0011qeG\u0001\u000bG>dG.Z2uS>t\u0017BA\u0015%\u0005\u0011a\u0015n\u001d;1\u0005-2\u0004c\u0001\u00173i5\tQF\u0003\u0002/_\u0005Q\u0001O]8qKJ$\u0018.Z:\u000b\u0005=\u0001$BA\u0019\t\u0003%i\u0017N\\3de\u00064G/\u0003\u00024[\tI\u0011\n\u0015:pa\u0016\u0014H/\u001f\t\u0003kYb\u0001\u0001B\u00058\u0001\u0005\u0005\t\u0011!B\u0001w\t\tA+\u0003\u0002!s%\u0011!H\u0004\u0002\u000f\u0005\u0006\u001cXM\u00117pG.l\u0015\u000e_5o#\tat\b\u0005\u0002\u001b{%\u0011ah\u0007\u0002\b\u001d>$\b.\u001b8h!\r\u0001U\tN\u0007\u0002\u0003*\u0011!iQ\u0001\u0005Y\u0006twMC\u0001E\u0003\u0011Q\u0017M^1\n\u0005\u0019\u000b%AC\"p[B\f'/\u00192mK\")\u0001\n\u0001C!\u0013\u0006I1/\u001a;GC\u000eLgn\u001a\u000b\u00053)\u000b6\fC\u0003L\u000f\u0002\u0007A*A\u0003x_JdG\r\u0005\u0002N\u001f6\taJ\u0003\u0002La%\u0011\u0001K\u0014\u0002\u0006/>\u0014H\u000e\u001a\u0005\u0006%\u001e\u0003\raU\u0001\u0004a>\u001c\bC\u0001+Z\u001b\u0005)&B\u0001,X\u0003\u0011i\u0017\r\u001e5\u000b\u0005a\u0003\u0014\u0001B;uS2L!AW+\u0003\u0011\tcwnY6Q_NDQ\u0001X$A\u0002u\u000baAZ1dS:<\u0007C\u00010`\u001b\u00059\u0016B\u00011X\u0005))e.^7GC\u000eLgn\u001a\u0005\u0006E\u0002!\taY\u0001\nO\u0016$h)Y2j]\u001e$\"!\u00183\t\u000b\u0015\f\u0007\u0019\u00014\u0002\u000bM$\u0018\r^3\u0011\u0005\u001dLW\"\u00015\u000b\u0005\u0015|\u0013B\u00016i\u0005-I%\t\\8dWN#\u0018\r^3\t\u000b\t\u0004A\u0011\t7\u0015\u0007uk\u0017\u000fC\u0003LW\u0002\u0007a\u000e\u0005\u0002N_&\u0011\u0001O\u0014\u0002\r\u0013\ncwnY6BG\u000e,7o\u001d\u0005\u0006%.\u0004\ra\u0015\u0005\u0006g\u0002!\t\u0005^\u0001\u0011O\u0016$8\u000b^1uK\u001a\u0013x.\\'fi\u0006$\"AZ;\t\u000bY\u0014\b\u0019A<\u0002\t5,G/\u0019\t\u00035aL!!_\u000e\u0003\u0007%sG\u000fC\u0003|\u0001\u0011\u0005C0\u0001\thKRlU\r^1Ge>l7\u000b^1uKR\u0011q/ \u0005\u0006Kj\u0004\rA\u001a\u0005\f\u007f\u0002\u0001\n1!A\u0001\n\u0013\t\u0003(A\ntkB,'\u000fJ4fiB\u0013x\u000e]3si&,7\u000f")
public interface BlockFacingMeta extends BaseRotatableBlock
{
    List<IProperty<? extends Comparable<Comparable>>> getProperties();
    
    void setFacing(final World p0, final BlockPos p1, final EnumFacing p2);
    
    EnumFacing getFacing(final IBlockState p0);
    
    EnumFacing getFacing(final IBlockAccess p0, final BlockPos p1);
    
    IBlockState getStateFromMeta(final int p0);
    
    int getMetaFromState(final IBlockState p0);
}
