// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import scala.reflect.ClassTag$;
import scala.Array$;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;

public abstract class BaseRotatableBlock$class
{
    public static EnumSet getValidFacings(final BaseRotatableBlock $this) {
        return EnumSet.allOf(EnumFacing.class);
    }
    
    public static EnumFacing getDefaultFacing(final BaseRotatableBlock $this) {
        return EnumFacing.UP;
    }
    
    public static boolean rotateBlock(final BaseRotatableBlock $this, final World world, final BlockPos pos, final EnumFacing axis) {
        if ($this.getValidFacings().contains(axis)) {
            $this.setFacing(world, pos, axis);
            return true;
        }
        return false;
    }
    
    public static EnumFacing[] getValidRotations(final BaseRotatableBlock $this, final World world, final BlockPos pos) {
        return $this.getValidFacings().toArray((EnumFacing[])Array$.MODULE$.empty(ClassTag$.MODULE$.apply((Class)EnumFacing.class)));
    }
    
    public static void onBlockPlacedBy(final BaseRotatableBlock $this, final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final EnumFacing dir = RotatedHelper$.MODULE$.getFacingFromEntity(placer, $this.getValidFacings(), $this.getDefaultFacing());
        $this.setFacing(world, pos, dir);
        $this.net$bdew$lib$rotate$BaseRotatableBlock$$super$onBlockPlacedBy(world, pos, state, placer, stack);
    }
    
    public static void $init$(final BaseRotatableBlock $this) {
    }
}
