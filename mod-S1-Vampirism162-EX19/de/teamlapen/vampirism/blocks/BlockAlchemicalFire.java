// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;

public class BlockAlchemicalFire extends VampirismBlock
{
    public static final PropertyInteger AGE;
    private static final String name = "alchemical_fire";
    
    public BlockAlchemicalFire() {
        super("alchemical_fire", Material.field_151581_o);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockAlchemicalFire.AGE, (Comparable)0));
        this.func_149675_a(true);
        this.func_149647_a((CreativeTabs)null);
        this.func_149711_c(0.0f);
        this.func_149715_a(1.0f);
        this.func_149672_a(SoundType.field_185854_g);
        this.func_149649_H();
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return worldIn.func_180495_p(pos.func_177977_b()).isSideSolid((IBlockAccess)worldIn, pos, EnumFacing.UP);
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockAlchemicalFire.field_185506_k;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public MapColor getMapColor(final IBlockState state) {
        return MapColor.field_151656_f;
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockAlchemicalFire.AGE);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockAlchemicalFire.AGE, (Comparable)meta);
    }
    
    public boolean isBurning(final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public boolean func_149703_v() {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (!this.func_176196_c(worldIn, pos)) {
            worldIn.func_175698_g(pos);
        }
    }
    
    public int func_149745_a(final Random random) {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        if (rand.nextInt(24) == 0) {
            worldIn.func_184134_a((double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f), SoundEvents.field_187643_bs, SoundCategory.BLOCKS, 1.0f + rand.nextFloat(), rand.nextFloat() * 0.7f + 0.3f, false);
        }
        for (int i = 0; i < 3; ++i) {
            final double d0 = pos.func_177958_n() + rand.nextDouble();
            final double d2 = pos.func_177956_o() + rand.nextDouble() * 0.5 + 0.5;
            final double d3 = pos.func_177952_p() + rand.nextDouble();
            final EnumParticleTypes type = (i == 0) ? EnumParticleTypes.SMOKE_LARGE : ((i == 1) ? EnumParticleTypes.SPELL_WITCH : ((rand.nextInt(10) == 0) ? EnumParticleTypes.FIREWORKS_SPARK : EnumParticleTypes.REDSTONE));
            worldIn.func_175688_a(type, d0, d2, d3, 0.0, (i == 2) ? 0.1 : 0.0, 0.0, new int[0]);
        }
    }
    
    public boolean func_149698_L() {
        return false;
    }
    
    public void setBurningInfinite(final World worldIn, final BlockPos pos, final IBlockState state) {
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockAlchemicalFire.AGE, (Comparable)15), 4);
    }
    
    public int func_149738_a(final World worldIn) {
        return 30;
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, IBlockState state, final Random rand) {
        if (!this.func_176196_c(worldIn, pos)) {
            worldIn.func_175698_g(pos);
        }
        final int age = (int)state.func_177229_b((IProperty)BlockAlchemicalFire.AGE);
        if (age < 14) {
            state = state.func_177226_a((IProperty)BlockAlchemicalFire.AGE, (Comparable)(age + 1));
            worldIn.func_180501_a(pos, state, 4);
        }
        else if (age == 14) {
            worldIn.func_175698_g(pos);
        }
        worldIn.func_175684_a(pos, (Block)this, this.func_149738_a(worldIn) + rand.nextInt(10));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockAlchemicalFire.AGE });
    }
    
    static {
        AGE = PropertyInteger.func_177719_a("age", 0, 15);
    }
}
