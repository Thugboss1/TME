// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.fluids.blocks;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.material.MapColor;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.BlockFluidFinite;

public class BlockHoneyFluid extends BlockFluidFinite
{
    public BlockHoneyFluid(final Fluid fluid) {
        super(fluid, Material.field_151586_h);
        this.func_149713_g(1);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockHoneyFluid.LEVEL, (Comparable)(this.quantaPerBlock - 1)));
        this.func_149711_c(100.0f);
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (entity instanceof EntityLivingBase) {
            ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_76421_d, 200, 2));
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockHoneyFluid.field_185505_j;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockHoneyFluid.field_185506_k;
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
            final Integer integer = (Integer)state.func_177229_b((IProperty)BlockHoneyFluid.LEVEL);
            if (integer == 0) {
                worldIn.func_175656_a(pos, BOPBlocks.honey_block.func_176223_P());
                return true;
            }
            if (integer <= 4) {
                worldIn.func_175656_a(pos, BOPBlocks.honey_block.func_176223_P());
                return true;
            }
        }
        return false;
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return MapColor.field_151673_t;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing facing) {
        return BlockFaceShape.UNDEFINED;
    }
}
