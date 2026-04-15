// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import net.minecraft.block.properties.IProperty;
import scala.Function2;
import net.minecraftforge.common.property.IUnlistedProperty;
import scala.Tuple2;
import scala.collection.Traversable;
import net.minecraftforge.common.property.IExtendedBlockState;

public final class RichExtendedBlockState$
{
    public static final RichExtendedBlockState$ MODULE$;
    
    static {
        new RichExtendedBlockState$();
    }
    
    public final <T> IExtendedBlockState withPropertiesEx$extension(final IExtendedBlockState $this, final Traversable<Tuple2<IUnlistedProperty<T>, T>> vals) {
        return (IExtendedBlockState)vals.foldLeft((Object)$this, (Function2)new RichExtendedBlockState$$anonfun$withPropertiesEx$extension.RichExtendedBlockState$$anonfun$withPropertiesEx$extension$1());
    }
    
    public final <T extends Comparable<T>> IExtendedBlockState withProperties$extension(final IExtendedBlockState $this, final Traversable<Tuple2<IProperty<T>, T>> vals) {
        return (IExtendedBlockState)vals.foldLeft((Object)$this, (Function2)new RichExtendedBlockState$$anonfun$withProperties$extension.RichExtendedBlockState$$anonfun$withProperties$extension$1());
    }
    
    public final int hashCode$extension(final IExtendedBlockState $this) {
        return $this.hashCode();
    }
    
    public final boolean equals$extension(final IExtendedBlockState $this, final Object x$1) {
        if (x$1 instanceof RichExtendedBlockState) {
            final IExtendedBlockState extendedBlockState = (x$1 == null) ? null : ((RichExtendedBlockState)x$1).v();
            boolean b = false;
            Label_0071: {
                Label_0070: {
                    if ($this == null) {
                        if (extendedBlockState != null) {
                            break Label_0070;
                        }
                    }
                    else if (!$this.equals(extendedBlockState)) {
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
    
    private RichExtendedBlockState$() {
        MODULE$ = this;
    }
}
