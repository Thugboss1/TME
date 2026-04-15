// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import scala.collection.immutable.IndexedSeq$;
import scala.runtime.RichInt$;
import scala.collection.immutable.IndexedSeq;
import scala.Function1;
import scala.Tuple2;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Predef$;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.minecraft.util.math.BlockPos;

public final class RichBlockPos$
{
    public static final RichBlockPos$ MODULE$;
    
    static {
        new RichBlockPos$();
    }
    
    public final Map<EnumFacing, BlockPos> neighbours$extension(final BlockPos $this) {
        return (Map<EnumFacing, BlockPos>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).map((Function1)new RichBlockPos$$anonfun$neighbours$extension.RichBlockPos$$anonfun$neighbours$extension$1($this), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms());
    }
    
    public final IndexedSeq<BlockPos> to$extension(final BlockPos $this, final BlockPos that) {
        return (IndexedSeq<BlockPos>)RichInt$.MODULE$.to$extension0(Predef$.MODULE$.intWrapper($this.func_177958_n()), that.func_177958_n()).by(($this.func_177958_n() <= that.func_177958_n()) ? 1 : -1).flatMap((Function1)new RichBlockPos$$anonfun$to$extension.RichBlockPos$$anonfun$to$extension$1(that, $this), IndexedSeq$.MODULE$.canBuildFrom());
    }
    
    public final IndexedSeq<BlockPos> until$extension(final BlockPos $this, final BlockPos that) {
        return (IndexedSeq<BlockPos>)RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper($this.func_177958_n()), that.func_177958_n()).by(($this.func_177958_n() <= that.func_177958_n()) ? 1 : -1).flatMap((Function1)new RichBlockPos$$anonfun$until$extension.RichBlockPos$$anonfun$until$extension$1(that, $this), IndexedSeq$.MODULE$.canBuildFrom());
    }
    
    public final BlockPos copy$extension(final BlockPos $this, final int x, final int y, final int z) {
        return new BlockPos(x, y, z);
    }
    
    public final int copy$default$1$extension(final BlockPos $this) {
        return $this.func_177958_n();
    }
    
    public final int copy$default$2$extension(final BlockPos $this) {
        return $this.func_177956_o();
    }
    
    public final int copy$default$3$extension(final BlockPos $this) {
        return $this.func_177952_p();
    }
    
    public final int hashCode$extension(final BlockPos $this) {
        return $this.hashCode();
    }
    
    public final boolean equals$extension(final BlockPos $this, final Object x$1) {
        if (x$1 instanceof RichBlockPos) {
            final BlockPos blockPos = (x$1 == null) ? null : ((RichBlockPos)x$1).v();
            boolean b = false;
            Label_0071: {
                Label_0070: {
                    if ($this == null) {
                        if (blockPos != null) {
                            break Label_0070;
                        }
                    }
                    else if (!$this.equals(blockPos)) {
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
    
    private RichBlockPos$() {
        MODULE$ = this;
    }
}
