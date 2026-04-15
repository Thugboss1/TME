// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.fluids.blocks;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.material.MapColor;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockBloodFluid extends BlockFluidClassic
{
    public BlockBloodFluid(final Fluid fluid) {
        super(fluid, Material.field_151586_h);
        this.func_149713_g(3);
        this.func_149711_c(100.0f);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockBloodFluid.field_185505_j;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockBloodFluid.field_185506_k;
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(worldIn, pos, state);
        this.checkForMixing(worldIn, pos, state);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos neighborPos) {
        super.func_189540_a(state, worldIn, pos, blockIn, neighborPos);
        this.checkForMixing(worldIn, pos, state);
    }
    
    public boolean checkForMixing(final World worldIn, final BlockPos pos, final IBlockState state) {
        boolean flag = false;
        for (final EnumFacing enumfacing : EnumFacing.values()) {
            if (enumfacing != EnumFacing.DOWN && worldIn.func_180495_p(pos.func_177972_a(enumfacing)).func_185904_a().func_76224_d() && worldIn.func_180495_p(pos.func_177972_a(enumfacing)).func_177230_c() != this.func_176194_O().func_177622_c()) {
                flag = true;
                break;
            }
        }
        if (flag) {
            final Integer integer = (Integer)state.func_177229_b((IProperty)BlockBloodFluid.LEVEL);
            if (integer == 0) {
                worldIn.func_175656_a(pos, BOPBlocks.flesh.func_176223_P());
                return true;
            }
            if (integer <= 4) {
                worldIn.func_175656_a(pos, BOPBlocks.flesh.func_176223_P());
                return true;
            }
        }
        return false;
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return MapColor.field_151645_D;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing facing) {
        return BlockFaceShape.UNDEFINED;
    }
}
