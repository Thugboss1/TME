// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.fluids.blocks;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.material.MapColor;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockHotSpringWaterFluid extends BlockFluidClassic
{
    public BlockHotSpringWaterFluid(final Fluid fluid) {
        super(fluid, Material.field_151586_h);
        this.func_149713_g(3);
        this.func_149711_c(100.0f);
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (entity instanceof EntityLivingBase) {
            ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_76428_l, 100));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        super.func_180655_c(state, world, pos, rand);
        if (rand.nextInt(25) == 0) {
            world.func_175688_a(EnumParticleTypes.CLOUD, (double)(pos.func_177958_n() + rand.nextFloat()), (double)(pos.func_177956_o() + 1.0f), (double)(pos.func_177952_p() + rand.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockHotSpringWaterFluid.field_185505_j;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockHotSpringWaterFluid.field_185506_k;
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
            final Integer integer = (Integer)state.func_177229_b((IProperty)BlockHotSpringWaterFluid.LEVEL);
            if (integer == 0) {
                worldIn.func_175656_a(pos, Blocks.field_150348_b.func_176223_P());
                return true;
            }
            if (integer <= 4) {
                worldIn.func_175656_a(pos, Blocks.field_150348_b.func_176223_P());
                return true;
            }
        }
        return false;
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return MapColor.field_151674_s;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing facing) {
        return BlockFaceShape.UNDEFINED;
    }
}
