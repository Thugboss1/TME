// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import net.minecraft.block.state.IBlockState;
import scala.Function1;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class RichWorld$
{
    public static final RichWorld$ MODULE$;
    
    static {
        new RichWorld$();
    }
    
    public final void changeBlockState$extension(final World $this, final BlockPos pos, final int flags, final Function1<IBlockState, IBlockState> f) {
        $this.func_180501_a(pos, (IBlockState)f.apply((Object)$this.func_180495_p(pos)), flags);
    }
    
    public final int hashCode$extension(final World $this) {
        return $this.hashCode();
    }
    
    public final boolean equals$extension(final World $this, final Object x$1) {
        if (x$1 instanceof RichWorld) {
            final World world = (x$1 == null) ? null : ((RichWorld)x$1).v();
            boolean b = false;
            Label_0071: {
                Label_0070: {
                    if ($this == null) {
                        if (world != null) {
                            break Label_0070;
                        }
                    }
                    else if (!$this.equals(world)) {
                        break Label_0070;
                    }
                    b = true;
                    break Label_0071;
                }
                b = false;
            }
            if (b) {
                return true;
            }
        }
        return false;
    }
    
    private RichWorld$() {
        MODULE$ = this;
    }
}
