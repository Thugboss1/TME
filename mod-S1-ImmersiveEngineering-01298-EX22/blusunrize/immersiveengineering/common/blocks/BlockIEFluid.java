// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockIEFluid extends BlockFluidClassic
{
    private int flammability;
    private int fireSpread;
    private PotionEffect[] potionEffects;
    
    public BlockIEFluid(final String name, final Fluid fluid, final Material material) {
        super(fluid, material);
        this.flammability = 0;
        this.fireSpread = 0;
        this.func_149663_c("immersiveengineering." + name);
        this.func_149647_a(ImmersiveEngineering.creativeTab);
        IEContent.registeredIEBlocks.add((Block)this);
    }
    
    public BlockIEFluid setFlammability(final int flammability, final int fireSpread) {
        this.flammability = flammability;
        this.fireSpread = fireSpread;
        return this;
    }
    
    public BlockIEFluid setPotionEffects(final PotionEffect... potionEffects) {
        this.potionEffects = potionEffects;
        return this;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return this.flammability;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return this.fireSpread;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return this.flammability > 0;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (this.potionEffects != null && entity instanceof EntityLivingBase) {
            for (final PotionEffect effect : this.potionEffects) {
                if (effect != null) {
                    ((EntityLivingBase)entity).func_70690_d(new PotionEffect(effect));
                }
            }
        }
    }
}
