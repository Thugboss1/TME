// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.block;

import com.google.common.base.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;

public abstract class BlockFacing extends BlockModContainer
{
    public static final PropertyDirection FACING;
    
    public BlockFacing(final String name, final Material materialIn, final String... variants) {
        super(name, materialIn, variants);
        this.func_180632_j(this.makeDefaultState());
    }
    
    public IBlockState makeDefaultState() {
        return this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockFacing.FACING, (Comparable)EnumFacing.NORTH);
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        this.setDefaultFacing(worldIn, pos, state);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockFacing.FACING, (Comparable)placer.func_174811_aO().func_176734_d()), 2);
    }
    
    private void setDefaultFacing(final World worldIn, final BlockPos pos, final IBlockState thisState) {
        if (!worldIn.field_72995_K) {
            final IBlockState state = worldIn.func_180495_p(pos.func_177978_c());
            final IBlockState state2 = worldIn.func_180495_p(pos.func_177968_d());
            final IBlockState state3 = worldIn.func_180495_p(pos.func_177976_e());
            final IBlockState state4 = worldIn.func_180495_p(pos.func_177974_f());
            EnumFacing enumfacing = (EnumFacing)thisState.func_177229_b((IProperty)BlockFacing.FACING);
            if (enumfacing == EnumFacing.NORTH && state.func_185913_b() && !state2.func_185913_b()) {
                enumfacing = EnumFacing.SOUTH;
            }
            else if (enumfacing == EnumFacing.SOUTH && state2.func_185913_b() && !state.func_185913_b()) {
                enumfacing = EnumFacing.NORTH;
            }
            else if (enumfacing == EnumFacing.WEST && state3.func_185913_b() && !state4.func_185913_b()) {
                enumfacing = EnumFacing.EAST;
            }
            else if (enumfacing == EnumFacing.EAST && state4.func_185913_b() && !state3.func_185913_b()) {
                enumfacing = EnumFacing.WEST;
            }
            worldIn.func_180501_a(pos, thisState.func_177226_a((IProperty)BlockFacing.FACING, (Comparable)enumfacing), 2);
        }
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        EnumFacing enumfacing = EnumFacing.func_82600_a(meta);
        if (enumfacing.func_176740_k() == EnumFacing.Axis.Y) {
            enumfacing = EnumFacing.NORTH;
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockFacing.FACING, (Comparable)enumfacing);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockFacing.FACING)).func_176745_a();
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockFacing.FACING });
    }
    
    static {
        FACING = PropertyDirection.func_177712_a("facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
    }
}
