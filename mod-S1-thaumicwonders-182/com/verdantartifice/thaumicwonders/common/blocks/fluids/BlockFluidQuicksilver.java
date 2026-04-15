// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.fluids;

import net.minecraft.block.material.MaterialLiquid;
import net.minecraft.block.material.MapColor;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraftforge.fluids.Fluid;
import com.verdantartifice.thaumicwonders.common.fluids.FluidQuicksilver;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockFluidQuicksilver extends BlockFluidClassic
{
    public static final Material FLUID_QUICKSILVER_MATERIAL;
    
    public BlockFluidQuicksilver() {
        super((Fluid)FluidQuicksilver.INSTANCE, BlockFluidQuicksilver.FLUID_QUICKSILVER_MATERIAL);
        this.setRegistryName("thaumicwonders", "fluid_quicksilver");
        this.func_149663_c("thaumicwonders." + this.getRegistryName().func_110623_a());
        this.func_149647_a(ThaumicWonders.CREATIVE_TAB);
        this.setQuantaPerBlock(4);
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (entityIn instanceof EntityLivingBase) {
            ((EntityLivingBase)entityIn).func_70690_d(new PotionEffect(MobEffects.field_76436_u, 100));
        }
    }
    
    static {
        FLUID_QUICKSILVER_MATERIAL = (Material)new MaterialLiquid(MapColor.field_151680_x);
    }
}
