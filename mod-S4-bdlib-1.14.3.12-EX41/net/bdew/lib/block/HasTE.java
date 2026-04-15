// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.minecraftforge.common.property.IExtendedBlockState;
import scala.Option;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ScalaSignature;
import net.minecraft.block.ITileEntityProvider;

@ScalaSignature(bytes = "\u0006\u0001\u0005]aaB\u0001\u0003!\u0003\r\ta\u0003\u0002\u0006\u0011\u0006\u001cH+\u0012\u0006\u0003\u0007\u0011\tQA\u00197pG.T!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001QC\u0001\u0007A'\r\u0001Q\u0002\u0006\t\u0003\u001dIi\u0011a\u0004\u0006\u0003\u0007AQ!!\u0005\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA\n\u0010\u0005\u0015\u0011En\\2l!\tqQ#\u0003\u0002\u0017\u001f\t\u0019\u0012\nV5mK\u0016sG/\u001b;z!J|g/\u001b3fe\")\u0001\u0004\u0001C\u00013\u00051A%\u001b8ji\u0012\"\u0012A\u0007\t\u00037yi\u0011\u0001\b\u0006\u0002;\u0005)1oY1mC&\u0011q\u0004\b\u0002\u0005+:LG\u000fC\u0004\"\u0001\t\u0007i\u0011\u0001\u0012\u0002\u000fQ+5\t\\1tgV\t1\u0005\r\u0002%[A\u0019Q\u0005K\u0016\u000f\u0005m1\u0013BA\u0014\u001d\u0003\u0019\u0001&/\u001a3fM&\u0011\u0011F\u000b\u0002\u0006\u00072\f7o\u001d\u0006\u0003Oq\u0001\"\u0001L\u0017\r\u0001\u0011Ia\u0006IA\u0001\u0002\u0003\u0015\ta\f\u0002\u0004?\u0012\n\u0014C\u0001\u00194!\tY\u0012'\u0003\u000239\t9aj\u001c;iS:<\u0007C\u0001\u001b8\u001b\u0005)$B\u0001\u001c\u0011\u0003)!\u0018\u000e\\3f]RLG/_\u0005\u0003qU\u0012!\u0002V5mK\u0016sG/\u001b;z\u0011\u0015Q\u0004\u0001\"\u0003<\u0003%\u0019\u0007.Z2l\u0007\u0006\u001cH\u000f\u0006\u0002=\rB\u00191$P \n\u0005yb\"AB(qi&|g\u000e\u0005\u0002-\u0001\u0012)\u0011\t\u0001b\u0001\u0005\n\tA+\u0005\u00021\u0007B\u00111\u0004R\u0005\u0003\u000br\u00111!\u00118z\u0011\u00159\u0015\b1\u00014\u0003\u0005!\b\"B%\u0001\t\u0003R\u0015aE2sK\u0006$XMT3x)&dW-\u00128uSRLHcA\u001aL%\")A\n\u0013a\u0001\u001b\u0006)qo\u001c:mIB\u0011a\nU\u0007\u0002\u001f*\u0011A\nE\u0005\u0003#>\u0013QaV8sY\u0012DQa\u0015%A\u0002Q\u000bA!\\3uCB\u00111$V\u0005\u0003-r\u00111!\u00138u\u0011\u0015A\u0006\u0001\"\u0011Z\u0003A9W\r^#yi\u0016tG-\u001a3Ti\u0006$X\r\u0006\u0003[A\u0006,\u0007CA._\u001b\u0005a&BA/\u0010\u0003\u0015\u0019H/\u0019;f\u0013\tyFLA\u0006J\u00052|7m[*uCR,\u0007\"B/X\u0001\u0004Q\u0006\"\u0002'X\u0001\u0004\u0011\u0007C\u0001(d\u0013\t!wJ\u0001\u0007J\u00052|7m[!dG\u0016\u001c8\u000fC\u0003g/\u0002\u0007q-A\u0002q_N\u0004\"\u0001[7\u000e\u0003%T!A[6\u0002\t5\fG\u000f\u001b\u0006\u0003YB\tA!\u001e;jY&\u0011a.\u001b\u0002\t\u00052|7m\u001b)pg\")\u0001\u000f\u0001C\u0001c\u0006)q-\u001a;U\u000bR\u0019qH\u001d;\t\u000bM|\u0007\u0019A'\u0002\u0003]DQAZ8A\u0002\u001dDQ\u0001\u001d\u0001\u0005\u0002Y$2\u0001P<y\u0011\u0015\u0019X\u000f1\u0001c\u0011\u00151W\u000f1\u0001h\u0011\u0015Q\b\u0001\"\u0001|\u0003Y9W\r^#yi\u0016tG-\u001a3Ti\u0006$XM\u0012:p[R+E#\u0003?\u0002\u000e\u0005=\u0011\u0011CA\n!\ri\u0018\u0011B\u0007\u0002}*\u0019q0!\u0001\u0002\u0011A\u0014x\u000e]3sifTA!a\u0001\u0002\u0006\u000511m\\7n_:T1!a\u0002\t\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L1!a\u0003\u007f\u0005MIU\t\u001f;f]\u0012,GM\u00117pG.\u001cF/\u0019;f\u0011\u0015i\u0016\u00101\u0001}\u0011\u0015a\u0015\u00101\u0001c\u0011\u00151\u0017\u00101\u0001h\u0011\u0019\t)\"\u001fa\u0001\u007f\u0005\u0011A/\u001a")
public interface HasTE<T> extends ITileEntityProvider
{
    Class<? extends TileEntity> TEClass();
    
    TileEntity func_149915_a(final World p0, final int p1);
    
    IBlockState getExtendedState(final IBlockState p0, final IBlockAccess p1, final BlockPos p2);
    
    T getTE(final World p0, final BlockPos p1);
    
    Option<T> getTE(final IBlockAccess p0, final BlockPos p1);
    
    IExtendedBlockState getExtendedStateFromTE(final IExtendedBlockState p0, final IBlockAccess p1, final BlockPos p2, final T p3);
}
