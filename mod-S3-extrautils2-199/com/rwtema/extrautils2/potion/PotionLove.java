// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.potion;

import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.passive.EntityAnimal;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;

public class PotionLove extends XUPotion
{
    public PotionLove() {
        super("Love", false, 16761051);
    }
    
    public boolean func_76403_b() {
        return true;
    }
    
    public void func_180793_a(final Entity source, final Entity indirectSource, @Nonnull final EntityLivingBase entityLivingBaseIn, final int amplifier, final double health) {
        if (entityLivingBaseIn instanceof EntityAnimal) {
            this.fallInLove(indirectSource, (EntityAnimal)entityLivingBaseIn);
        }
    }
    
    private void fallInLove(final Entity indirectSource, final EntityAnimal animal) {
        final EntityPlayer player = (indirectSource instanceof EntityPlayer) ? indirectSource : null;
        if (animal.func_70874_b() == 0 && !animal.func_70880_s()) {
            animal.func_146082_f(player);
        }
    }
    
    public boolean func_76397_a(final int p_76397_1_, final int p_76397_2_) {
        return true;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase entityLivingBaseIn, final int p_76394_2_) {
        final World worldObj = entityLivingBaseIn.field_70170_p;
        if (!worldObj.field_72995_K) {
            if (entityLivingBaseIn instanceof EntityAnimal) {
                this.fallInLove(null, (EntityAnimal)entityLivingBaseIn);
            }
        }
        else {
            final Random rand = worldObj.field_73012_v;
            final double d0 = rand.nextGaussian() * 0.02;
            final double d2 = rand.nextGaussian() * 0.02;
            final double d3 = rand.nextGaussian() * 0.02;
            worldObj.func_175688_a(EnumParticleTypes.HEART, entityLivingBaseIn.field_70165_t + rand.nextFloat() * entityLivingBaseIn.field_70130_N * 2.0f - entityLivingBaseIn.field_70130_N, entityLivingBaseIn.field_70163_u + 0.5 + rand.nextFloat() * entityLivingBaseIn.field_70131_O, entityLivingBaseIn.field_70161_v + rand.nextFloat() * entityLivingBaseIn.field_70130_N * 2.0f - entityLivingBaseIn.field_70130_N, d0, d2, d3, new int[0]);
        }
    }
}
