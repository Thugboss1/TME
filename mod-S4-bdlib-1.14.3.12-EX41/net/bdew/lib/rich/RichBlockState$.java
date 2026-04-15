// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import scala.Function2;
import net.minecraft.block.properties.IProperty;
import scala.Tuple2;
import scala.collection.Traversable;
import net.minecraft.block.state.IBlockState;

public final class RichBlockState$
{
    public static final RichBlockState$ MODULE$;
    
    static {
        new RichBlockState$();
    }
    
    public final <T extends Comparable<T>> IBlockState withProperties$extension(final IBlockState $this, final Traversable<Tuple2<IProperty<T>, T>> vals) {
        return (IBlockState)vals.foldLeft((Object)$this, (Function2)new RichBlockState$$anonfun$withProperties$extension.RichBlockState$$anonfun$withProperties$extension$1());
    }
    
    public final int hashCode$extension(final IBlockState $this) {
        return $this.hashCode();
    }
    
    public final boolean equals$extension(final IBlockState $this, final Object x$1) {
        if (x$1 instanceof RichBlockState) {
            final IBlockState blockState = (x$1 == null) ? null : ((RichBlockState)x$1).v();
            boolean b = false;
            Label_0071: {
                Label_0070: {
                    if ($this == null) {
                        if (blockState != null) {
                            break Label_0070;
                        }
                    }
                    else if (!$this.equals(blockState)) {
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
    
    private RichBlockState$() {
        MODULE$ = this;
    }
}
