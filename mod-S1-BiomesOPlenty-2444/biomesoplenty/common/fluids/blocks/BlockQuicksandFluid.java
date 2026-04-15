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
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockQuicksandFluid extends BlockFluidClassic
{
    public BlockQuicksandFluid(final Fluid fluid) {
        super(fluid, Material.field_151586_h);
        this.quantaPerBlock = 3;
        this.func_149713_g(255);
        this.renderLayer = BlockRenderLayer.SOLID;
        this.func_149711_c(0.5f);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockQuicksandFluid.field_185505_j;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        entity.func_70110_aj();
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
            final Integer integer = (Integer)state.func_177229_b((IProperty)BlockQuicksandFluid.LEVEL);
            if (integer == 0) {
                worldIn.func_175656_a(pos, BOPBlocks.mud.func_176223_P());
                return true;
            }
            if (integer <= 4) {
                worldIn.func_175656_a(pos, BOPBlocks.mud.func_176223_P());
                return true;
            }
        }
        return false;
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return MapColor.field_151664_l;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing facing) {
        return BlockFaceShape.UNDEFINED;
    }
}
