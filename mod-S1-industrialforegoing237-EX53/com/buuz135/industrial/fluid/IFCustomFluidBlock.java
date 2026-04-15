// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.fluid;

import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.Block;
import net.minecraftforge.registries.IForgeRegistry;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import java.util.function.Consumer;
import net.minecraftforge.fluids.BlockFluidClassic;

public class IFCustomFluidBlock extends BlockFluidClassic
{
    private Consumer<EntityLivingBase> consumer;
    
    public IFCustomFluidBlock(final IFCustomFluid fluid, final Material material, final Consumer<EntityLivingBase> consumer) {
        super((Fluid)fluid, material);
        this.setRegistryName(new ResourceLocation("industrialforegoing", fluid.getName()));
        this.func_149663_c(this.fluidName);
        this.func_149647_a(IndustrialForegoing.creativeTab);
        this.consumer = consumer;
    }
    
    public void register(final IForgeRegistry<Block> block) {
        block.register((IForgeRegistryEntry)this);
    }
    
    public String getName() {
        return this.fluidName;
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        super.func_180634_a(worldIn, pos, state, entityIn);
        if (worldIn.field_72995_K) {
            return;
        }
        if (entityIn instanceof EntityLivingBase) {
            this.consumer.accept((EntityLivingBase)entityIn);
        }
    }
}
