// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.misc;

import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import com.verdantartifice.thaumicwonders.common.entities.EntityHexamitePrimed;
import net.minecraft.world.Explosion;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.block.BlockTNT;

public class BlockHexamite extends BlockTNT
{
    public BlockHexamite() {
        this.setRegistryName("thaumicwonders", "hexamite");
        this.func_149663_c("thaumicwonders." + this.getRegistryName().func_110623_a());
        this.func_149647_a(ThaumicWonders.CREATIVE_TAB);
    }
    
    public void func_180652_a(final World worldIn, final BlockPos pos, final Explosion explosionIn) {
        if (!worldIn.field_72995_K) {
            final EntityHexamitePrimed entityPrimed = new EntityHexamitePrimed(worldIn, pos.func_177958_n() + 0.5f, pos.func_177956_o(), pos.func_177952_p() + 0.5f, explosionIn.func_94613_c());
            entityPrimed.func_184534_a((int)(short)(worldIn.field_73012_v.nextInt(entityPrimed.func_184536_l() / 4) + entityPrimed.func_184536_l() / 8));
            worldIn.func_72838_d((Entity)entityPrimed);
        }
    }
    
    public void func_180692_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase igniter) {
        if (!worldIn.field_72995_K && (boolean)state.func_177229_b((IProperty)BlockHexamite.field_176246_a)) {
            final EntityHexamitePrimed entityPrimed = new EntityHexamitePrimed(worldIn, pos.func_177958_n() + 0.5f, pos.func_177956_o(), pos.func_177952_p() + 0.5f, igniter);
            worldIn.func_72838_d((Entity)entityPrimed);
            worldIn.func_184148_a((EntityPlayer)null, entityPrimed.field_70165_t, entityPrimed.field_70163_u, entityPrimed.field_70161_v, SoundEvents.field_187904_gd, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
    }
}
