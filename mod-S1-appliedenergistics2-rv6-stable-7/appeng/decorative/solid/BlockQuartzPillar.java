// 
// Decompiled by Procyon v0.6.0
// 

package appeng.decorative.solid;

import appeng.helpers.MetaRotation;
import appeng.api.util.IOrientable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyEnum;
import appeng.api.util.IOrientableBlock;
import appeng.block.AEBaseBlock;

public class BlockQuartzPillar extends AEBaseBlock implements IOrientableBlock
{
    public static final PropertyEnum<EnumFacing.Axis> AXIS_ORIENTATION;
    
    public BlockQuartzPillar() {
        super(Material.field_151576_e);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockQuartzPillar.AXIS_ORIENTATION, (Comparable)EnumFacing.Axis.Y));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing.Axis)state.func_177229_b((IProperty)BlockQuartzPillar.AXIS_ORIENTATION)).ordinal();
    }
    
    public IBlockState func_176203_a(final int meta) {
        final EnumFacing.Axis axis = EnumFacing.Axis.values()[meta];
        return this.func_176223_P().func_177226_a((IProperty)BlockQuartzPillar.AXIS_ORIENTATION, (Comparable)axis);
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockQuartzPillar.AXIS_ORIENTATION };
    }
    
    @Override
    public boolean usesMetadata() {
        return true;
    }
    
    @Override
    public IOrientable getOrientable(final IBlockAccess w, final BlockPos pos) {
        return new MetaRotation(w, pos, null);
    }
    
    static {
        AXIS_ORIENTATION = PropertyEnum.func_177709_a("axis", (Class)EnumFacing.Axis.class);
    }
}
