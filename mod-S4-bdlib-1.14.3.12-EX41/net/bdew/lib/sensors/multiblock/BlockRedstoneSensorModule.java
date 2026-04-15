// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors.multiblock;

import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.GuiProvider;
import net.bdew.lib.rotate.BlockFacingSignalMeta;

@ScalaSignature(bytes = "\u0006\u0001\u0005=caB\u0001\u0003!\u0003\r\t!\u0004\u0002\u001a\u00052|7m\u001b*fIN$xN\\3TK:\u001cxN]'pIVdWM\u0003\u0002\u0004\t\u0005QQ.\u001e7uS\ndwnY6\u000b\u0005\u00151\u0011aB:f]N|'o\u001d\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0016\u00059A2\u0003\u0002\u0001\u0010K-\u00022\u0001\u0005\u000b\u0017\u001b\u0005\t\"B\u0001\n\u0014\u0003\u0015\u0011Gn\\2l\u0015\t\u0019a!\u0003\u0002\u0016#\tY!\t\\8dW6{G-\u001e7f!\t9\u0002\u0004\u0004\u0001\u0005\u000be\u0001!\u0019\u0001\u000e\u0003\u0003Q\u000b\"aG\u0011\u0011\u0005qyR\"A\u000f\u000b\u0003y\tQa]2bY\u0006L!\u0001I\u000f\u0003\u000f9{G\u000f[5oOB\u0011!eI\u0007\u0002\u0005%\u0011AE\u0001\u0002\u0019)&dWMU3egR|g.Z*f]N|'/T8ek2,\u0007C\u0001\u0014*\u001b\u00059#B\u0001\u0015\u0007\u0003\u0019\u0011x\u000e^1uK&\u0011!f\n\u0002\u0016\u00052|7m\u001b$bG&twmU5h]\u0006dW*\u001a;b!\tas&D\u0001.\u0015\tqc!A\u0002hk&L!\u0001M\u0017\u0003\u0017\u001d+\u0018\u000e\u0015:pm&$WM\u001d\u0005\u0006e\u0001!\taM\u0001\u0007I%t\u0017\u000e\u001e\u0013\u0015\u0003Q\u0002\"\u0001H\u001b\n\u0005Yj\"\u0001B+oSRDQ\u0001\u000f\u0001\u0005Be\n\u0001c\u001c8CY>\u001c7.Q2uSZ\fG/\u001a3\u0015\u0015ijd\t\u0015-bO2\f8\u000f\u0005\u0002\u001dw%\u0011A(\b\u0002\b\u0005>|G.Z1o\u0011\u0015qt\u00071\u0001@\u0003\u00159xN\u001d7e!\t\u0001E)D\u0001B\u0015\tq$I\u0003\u0002D\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003\u000b\u0006\u0013QaV8sY\u0012DQaR\u001cA\u0002!\u000b1\u0001]8t!\tIe*D\u0001K\u0015\tYE*\u0001\u0003nCRD'BA'C\u0003\u0011)H/\u001b7\n\u0005=S%\u0001\u0003\"m_\u000e\\\u0007k\\:\t\u000bE;\u0004\u0019\u0001*\u0002\u000bM$\u0018\r^3\u0011\u0005M3V\"\u0001+\u000b\u0005E+&B\u0001\nC\u0013\t9FKA\u0006J\u00052|7m[*uCR,\u0007\"B-8\u0001\u0004Q\u0016A\u00029mCf,'\u000f\u0005\u0002\\?6\tAL\u0003\u0002Z;*\u0011aLQ\u0001\u0007K:$\u0018\u000e^=\n\u0005\u0001d&\u0001D#oi&$\u0018\u0010\u00157bs\u0016\u0014\b\"\u000228\u0001\u0004\u0019\u0017\u0001\u00025b]\u0012\u0004\"\u0001Z3\u000e\u00031K!A\u001a'\u0003\u0011\u0015sW/\u001c%b]\u0012DQ\u0001[\u001cA\u0002%\fAa]5eKB\u0011AM[\u0005\u0003W2\u0013!\"\u00128v[\u001a\u000b7-\u001b8h\u0011\u0015iw\u00071\u0001o\u0003\u0011A\u0017\u000e\u001e-\u0011\u0005qy\u0017B\u00019\u001e\u0005\u00151En\\1u\u0011\u0015\u0011x\u00071\u0001o\u0003\u0011A\u0017\u000e^-\t\u000bQ<\u0004\u0019\u00018\u0002\t!LGO\u0017\u0005\u0006m\u00021\ta^\u0001\nI>|\u0005/\u001a8Hk&$B\u0001\u000e=zu\")a(\u001ea\u0001\u007f!)q)\u001ea\u0001\u0011\")\u0011,\u001ea\u00015\")A\u0010\u0001C\u0001{\u0006aan\u001c;jMf$\u0016M]4fiR!AG`A\u0001\u0011\u0015y8\u00101\u0001@\u0003\u00059\b\"B$|\u0001\u0004A\u0005bBA\u0003\u0001\u0011\u0005\u0013qA\u0001\ng\u0016$8+[4oC2$r\u0001NA\u0005\u0003\u0017\ti\u0001\u0003\u0004?\u0003\u0007\u0001\ra\u0010\u0005\u0007\u000f\u0006\r\u0001\u0019\u0001%\t\u000f\u0005=\u00111\u0001a\u0001u\u000511/[4oC2Dq!a\u0005\u0001\t\u0003\n)\"A\bdC:\u0004&o\u001c<jI\u0016\u0004vn^3s)\rQ\u0014q\u0003\u0005\u0007#\u0006E\u0001\u0019\u0001*\t\u000f\u0005m\u0001\u0001\"\u0011\u0002\u001e\u0005Y\u0011n]*jI\u0016\u001cv\u000e\\5e)%Q\u0014qDA\u0011\u0003S\tY\u0003\u0003\u0004R\u00033\u0001\rA\u0015\u0005\b}\u0005e\u0001\u0019AA\u0012!\r\u0001\u0015QE\u0005\u0004\u0003O\t%\u0001D%CY>\u001c7.Q2dKN\u001c\bBB$\u0002\u001a\u0001\u0007\u0001\n\u0003\u0004i\u00033\u0001\r!\u001b\u0005\b\u0003_\u0001A\u0011IA\u0019\u000319W\r^,fC.\u0004vn^3s))\t\u0019$!\u000f\u0002<\u0005u\u0012q\b\t\u00049\u0005U\u0012bAA\u001c;\t\u0019\u0011J\u001c;\t\rE\u000bi\u00031\u0001S\u0011\u001dq\u0014Q\u0006a\u0001\u0003GAaaRA\u0017\u0001\u0004A\u0005B\u00025\u0002.\u0001\u0007\u0011\u000e\u0003\b\u0002D\u0001\u0001\n1!A\u0001\n\u0013\t)%!\u0014\u0002\u001fM,\b/\u001a:%g\u0016$8+[4oC2$r\u0001NA$\u0003\u0013\nY\u0005\u0003\u0004?\u0003\u0003\u0002\ra\u0010\u0005\u0007\u000f\u0006\u0005\u0003\u0019\u0001%\t\u000f\u0005=\u0011\u0011\ta\u0001u%\u0019\u0011QA\u0015")
public interface BlockRedstoneSensorModule<T extends TileRedstoneSensorModule> extends BlockFacingSignalMeta, GuiProvider
{
    boolean onBlockActivated(final World p0, final BlockPos p1, final IBlockState p2, final EntityPlayer p3, final EnumHand p4, final EnumFacing p5, final float p6, final float p7, final float p8);
    
    void doOpenGui(final World p0, final BlockPos p1, final EntityPlayer p2);
    
    void notifyTarget(final World p0, final BlockPos p1);
    
    void setSignal(final World p0, final BlockPos p1, final boolean p2);
    
    boolean canProvidePower(final IBlockState p0);
    
    boolean isSideSolid(final IBlockState p0, final IBlockAccess p1, final BlockPos p2, final EnumFacing p3);
    
    int getWeakPower(final IBlockState p0, final IBlockAccess p1, final BlockPos p2, final EnumFacing p3);
}
