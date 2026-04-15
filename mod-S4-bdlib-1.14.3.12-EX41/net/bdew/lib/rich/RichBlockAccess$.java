// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import scala.Option$;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import scala.None$;
import scala.Some;
import scala.Predef$;
import scala.Option;
import scala.reflect.ClassTag;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public final class RichBlockAccess$
{
    public static final RichBlockAccess$ MODULE$;
    
    static {
        new RichBlockAccess$();
    }
    
    public final <T> Option<T> getTileSafe$extension(final IBlockAccess $this, final BlockPos p, final ClassTag<T> evidence$1) {
        final TileEntity tile = $this.func_175625_s(p);
        return (Option<T>)((tile != null && ((ClassTag)Predef$.MODULE$.implicitly((Object)evidence$1)).runtimeClass().isInstance(tile)) ? new Some((Object)tile) : None$.MODULE$);
    }
    
    public final <T> Option<T> getBlockSafe$extension(final IBlockAccess $this, final BlockPos p, final ClassTag<T> evidence$2) {
        final Block block = $this.func_180495_p(p).func_177230_c();
        return (Option<T>)((block != null && ((ClassTag)Predef$.MODULE$.implicitly((Object)evidence$2)).runtimeClass().isInstance(block)) ? new Some((Object)block) : None$.MODULE$);
    }
    
    public final <T> Option<T> getCapSafe$extension(final IBlockAccess $this, final BlockPos p, final EnumFacing side, final Capability<T> cap) {
        final TileEntity te = $this.func_175625_s(p);
        return (Option<T>)(($this == null) ? None$.MODULE$ : Option$.MODULE$.apply(te.getCapability((Capability)cap, side)));
    }
    
    public final int hashCode$extension(final IBlockAccess $this) {
        return $this.hashCode();
    }
    
    public final boolean equals$extension(final IBlockAccess $this, final Object x$1) {
        if (x$1 instanceof RichBlockAccess) {
            final IBlockAccess blockAccess = (x$1 == null) ? null : ((RichBlockAccess)x$1).v();
            boolean b = false;
            Label_0071: {
                Label_0070: {
                    if ($this == null) {
                        if (blockAccess != null) {
                            break Label_0070;
                        }
                    }
                    else if (!$this.equals(blockAccess)) {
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
    
    private RichBlockAccess$() {
        MODULE$ = this;
    }
}
