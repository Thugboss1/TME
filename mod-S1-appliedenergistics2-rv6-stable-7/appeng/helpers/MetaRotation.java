// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import appeng.decorative.solid.BlockQuartzPillar;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import appeng.api.util.IOrientable;

public class MetaRotation implements IOrientable
{
    private final IProperty<EnumFacing> facingProp;
    private final IBlockAccess w;
    private final BlockPos pos;
    
    public MetaRotation(final IBlockAccess world, final BlockPos pos, final IProperty<EnumFacing> facingProp) {
        this.w = world;
        this.pos = pos;
        this.facingProp = facingProp;
    }
    
    @Override
    public boolean canBeRotated() {
        return true;
    }
    
    @Override
    public EnumFacing getForward() {
        if (this.getUp().func_96559_d() == 0) {
            return EnumFacing.UP;
        }
        return EnumFacing.SOUTH;
    }
    
    @Override
    public EnumFacing getUp() {
        final IBlockState state = this.w.func_180495_p(this.pos);
        if (this.facingProp != null) {
            return (EnumFacing)state.func_177229_b((IProperty)this.facingProp);
        }
        EnumFacing.Axis a = (EnumFacing.Axis)state.func_177229_b((IProperty)BlockQuartzPillar.AXIS_ORIENTATION);
        if (a == null) {
            a = EnumFacing.Axis.Y;
        }
        switch (a) {
            case X: {
                return EnumFacing.EAST;
            }
            case Z: {
                return EnumFacing.SOUTH;
            }
            default: {
                return EnumFacing.UP;
            }
        }
    }
    
    @Override
    public void setOrientation(final EnumFacing forward, final EnumFacing up) {
        if (this.w instanceof World) {
            if (this.facingProp != null) {
                ((World)this.w).func_175656_a(this.pos, this.w.func_180495_p(this.pos).func_177226_a((IProperty)this.facingProp, (Comparable)up));
            }
            else {
                ((World)this.w).func_175656_a(this.pos, this.w.func_180495_p(this.pos).func_177226_a((IProperty)BlockQuartzPillar.AXIS_ORIENTATION, (Comparable)up.func_176740_k()));
            }
            return;
        }
        throw new IllegalStateException(this.w.getClass().getName() + " received, expected World");
    }
}
