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

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015baB\u0001\u0003!\u0003\r\ta\u0003\u0002\u0016\u00052|7m\u001b$bG&twmU5h]\u0006dW*\u001a;b\u0015\t\u0019A!\u0001\u0004s_R\fG/\u001a\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001a!\u0003\u0005\u0002\u000e!5\taB\u0003\u0002\u0010\t\u0005)!\r\\8dW&\u0011\u0011C\u0004\u0002\n\u0005\u0006\u001cXM\u00117pG.\u0004\"a\u0005\u000b\u000e\u0003\tI!!\u0006\u0002\u0003%\t\u000b7/\u001a*pi\u0006$\u0018M\u00197f\u00052|7m\u001b\u0005\u0006/\u0001!\t\u0001G\u0001\u0007I%t\u0017\u000e\u001e\u0013\u0015\u0003e\u0001\"AG\u000f\u000e\u0003mQ\u0011\u0001H\u0001\u0006g\u000e\fG.Y\u0005\u0003=m\u0011A!\u00168ji\")\u0001\u0005\u0001C!C\u0005iq-\u001a;Qe>\u0004XM\u001d;jKN,\u0012A\t\t\u0004G!RS\"\u0001\u0013\u000b\u0005\u00152\u0013!C5n[V$\u0018M\u00197f\u0015\t93$\u0001\u0006d_2dWm\u0019;j_:L!!\u000b\u0013\u0003\t1K7\u000f\u001e\u0019\u0003WY\u00022\u0001\f\u001a5\u001b\u0005i#B\u0001\u00180\u0003)\u0001(o\u001c9feRLWm\u001d\u0006\u0003\u001fAR!!\r\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u001a.\u0005%I\u0005K]8qKJ$\u0018\u0010\u0005\u00026m1\u0001A!C\u001c\u0001\u0003\u0003\u0005\tQ!\u0001<\u0005\u0005!\u0016B\u0001\u0011:\u0013\tQdB\u0001\bCCN,'\t\\8dW6K\u00070\u001b8\u0012\u0005qz\u0004C\u0001\u000e>\u0013\tq4DA\u0004O_RD\u0017N\\4\u0011\u0007\u0001+E'D\u0001B\u0015\t\u00115)\u0001\u0003mC:<'\"\u0001#\u0002\t)\fg/Y\u0005\u0003\r\u0006\u0013!bQ8na\u0006\u0014\u0018M\u00197f\u0011\u0015A\u0005\u0001\"\u0011J\u0003%\u0019X\r\u001e$bG&tw\r\u0006\u0003\u001a\u0015F[\u0006\"B&H\u0001\u0004a\u0015!B<pe2$\u0007CA'P\u001b\u0005q%BA&1\u0013\t\u0001fJA\u0003X_JdG\rC\u0003S\u000f\u0002\u00071+A\u0002q_N\u0004\"\u0001V-\u000e\u0003US!AV,\u0002\t5\fG\u000f\u001b\u0006\u00031B\nA!\u001e;jY&\u0011!,\u0016\u0002\t\u00052|7m\u001b)pg\")Al\u0012a\u0001;\u00061a-Y2j]\u001e\u0004\"AX0\u000e\u0003]K!\u0001Y,\u0003\u0015\u0015sW/\u001c$bG&tw\rC\u0003c\u0001\u0011\u00051-A\u0005hKR4\u0015mY5oOR\u0011Q\f\u001a\u0005\u0006K\u0006\u0004\rAZ\u0001\u0006gR\fG/\u001a\t\u0003O&l\u0011\u0001\u001b\u0006\u0003K>J!A\u001b5\u0003\u0017%\u0013En\\2l'R\fG/\u001a\u0005\u0006E\u0002!\t\u0005\u001c\u000b\u0004;6\f\b\"B&l\u0001\u0004q\u0007CA'p\u0013\t\u0001hJ\u0001\u0007J\u00052|7m[!dG\u0016\u001c8\u000fC\u0003SW\u0002\u00071\u000bC\u0003t\u0001\u0011\u0005A/A\u0005hKR\u001c\u0016n\u001a8bYR\u0011Q\u000f\u001f\t\u00035YL!a^\u000e\u0003\u000f\t{w\u000e\\3b]\")QM\u001da\u0001M\")1\u000f\u0001C\u0001uR\u0019Qo\u001f?\t\u000b-K\b\u0019\u00018\t\u000bIK\b\u0019A*\t\u000by\u0004A\u0011A@\u0002\u0013M,GoU5h]\u0006dGcB\r\u0002\u0002\u0005\r\u0011Q\u0001\u0005\u0006\u0017v\u0004\r\u0001\u0014\u0005\u0006%v\u0004\ra\u0015\u0005\u0007\u0003\u000fi\b\u0019A;\u0002\rMLwM\\1m\u0011\u001d\tY\u0001\u0001C!\u0003\u001b\t\u0001cZ3u'R\fG/\u001a$s_6lU\r^1\u0015\u0007\u0019\fy\u0001\u0003\u0005\u0002\u0012\u0005%\u0001\u0019AA\n\u0003\u0011iW\r^1\u0011\u0007i\t)\"C\u0002\u0002\u0018m\u00111!\u00138u\u0011\u001d\tY\u0002\u0001C!\u0003;\t\u0001cZ3u\u001b\u0016$\u0018M\u0012:p[N#\u0018\r^3\u0015\t\u0005M\u0011q\u0004\u0005\u0007K\u0006e\u0001\u0019\u00014\t\u0019\u0005\r\u0002\u0001%A\u0002\u0002\u0003%I!\t\u001d\u0002'M,\b/\u001a:%O\u0016$\bK]8qKJ$\u0018.Z:")
public interface BlockFacingSignalMeta extends BaseRotatableBlock
{
    List<IProperty<? extends Comparable<Comparable>>> getProperties();
    
    void setFacing(final World p0, final BlockPos p1, final EnumFacing p2);
    
    EnumFacing getFacing(final IBlockState p0);
    
    EnumFacing getFacing(final IBlockAccess p0, final BlockPos p1);
    
    boolean getSignal(final IBlockState p0);
    
    boolean getSignal(final IBlockAccess p0, final BlockPos p1);
    
    void setSignal(final World p0, final BlockPos p1, final boolean p2);
    
    IBlockState getStateFromMeta(final int p0);
    
    int getMetaFromState(final IBlockState p0);
}
