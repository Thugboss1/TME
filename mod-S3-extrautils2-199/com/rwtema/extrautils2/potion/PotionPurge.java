// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.potion;

import net.minecraft.util.FoodStats;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;

public class PotionPurge extends XUPotion
{
    public PotionPurge() {
        super("Purging", true, 16738816);
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase entityLivingBaseIn, final int amplifier) {
    }
    
    public void func_180793_a(@Nullable final Entity source, @Nullable final Entity indirectSource, @Nonnull final EntityLivingBase entityLivingBaseIn, final int amplifier, final double health) {
        entityLivingBaseIn.func_70674_bp();
        if (entityLivingBaseIn instanceof EntityPlayer) {
            final FoodStats foodStats = ((EntityPlayer)entityLivingBaseIn).func_71024_bL();
            final NBTTagCompound compound = new NBTTagCompound();
            foodStats.func_75117_b(compound);
            if (entityLivingBaseIn == source) {
                compound.func_74768_a("foodLevel", 0);
                compound.func_74776_a("foodSaturationLevel", 0.0f);
            }
            else {
                compound.func_74768_a("foodLevel", Math.max(0, (compound.func_74762_e("foodLevel") + 1) / 2));
                compound.func_74776_a("foodSaturationLevel", 0.0f);
            }
            foodStats.func_75112_a(compound);
        }
    }
    
    public boolean func_76403_b() {
        return true;
    }
}
