// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import scala.Function0;
import scala.Function1;
import net.minecraft.world.IBlockAccess;
import net.bdew.lib.block.HasTE;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public abstract class RotatableTileBlock$class
{
    public static void setFacing(final RotatableTileBlock $this, final World world, final BlockPos pos, final EnumFacing facing) {
        ((HasTE)$this).getTE(world, pos).rotation().$colon$eq(facing);
    }
    
    public static EnumFacing getFacing(final RotatableTileBlock $this, final IBlockAccess world, final BlockPos pos) {
        return (EnumFacing)((HasTE)$this).getTE(world, pos).map((Function1)new RotatableTileBlock$$anonfun$getFacing.RotatableTileBlock$$anonfun$getFacing$1($this)).getOrElse((Function0)new RotatableTileBlock$$anonfun$getFacing.RotatableTileBlock$$anonfun$getFacing$2($this));
    }
    
    public static void $init$(final RotatableTileBlock $this) {
    }
}
