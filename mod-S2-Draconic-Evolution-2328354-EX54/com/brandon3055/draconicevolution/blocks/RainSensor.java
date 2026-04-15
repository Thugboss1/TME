// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.util.math.AxisAlignedBB;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class RainSensor extends BlockBCore
{
    protected static final AxisAlignedBB AABB;
    public static final PropertyBool ACTIVE;
    
    public RainSensor() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)RainSensor.ACTIVE, (Comparable)false));
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)RainSensor.ACTIVE, (Comparable)(meta == 1));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)RainSensor.ACTIVE)) ? 1 : 0;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)RainSensor.ACTIVE });
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return RainSensor.AABB;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        world.func_175684_a(pos, (Block)this, 10);
        return super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand);
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public int func_176211_b(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return blockState.func_177229_b((IProperty)RainSensor.ACTIVE) ? 15 : 0;
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return blockState.func_177229_b((IProperty)RainSensor.ACTIVE) ? 15 : 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        if (stateIn.func_177229_b((IProperty)RainSensor.ACTIVE)) {
            worldIn.func_175688_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 0.1875 + (rand.nextBoolean() ? 0.625 : 0.0), (double)pos.func_177956_o(), pos.func_177952_p() + 0.1875 + (rand.nextBoolean() ? 0.625 : 0.0), 0.0, 0.0625, 0.0, new int[0]);
        }
        super.func_180655_c(stateIn, worldIn, pos, rand);
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        worldIn.func_175684_a(pos, (Block)this, 20);
        final boolean raining = worldIn.func_72896_J() && worldIn.func_175678_i(pos);
        if ((boolean)state.func_177229_b((IProperty)RainSensor.ACTIVE) != raining) {
            worldIn.func_175656_a(pos, state.func_177226_a((IProperty)RainSensor.ACTIVE, (Comparable)raining));
        }
        super.func_180650_b(worldIn, pos, state, rand);
    }
    
    static {
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);
        ACTIVE = PropertyBool.func_177716_a("active");
    }
}
