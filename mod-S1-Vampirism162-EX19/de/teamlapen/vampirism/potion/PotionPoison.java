// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion;

import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;

public class PotionPoison extends VampirismPotion
{
    public PotionPoison(final String name, final boolean badEffect, final int potionColor) {
        super(name, badEffect, potionColor);
        this.setIconIndex(7, 0);
    }
    
    public void func_76394_a(final EntityLivingBase entityLivingBaseIn, final int amplifier) {
        if (entityLivingBaseIn.func_110143_aJ() > 1.0f) {
            entityLivingBaseIn.func_70097_a(DamageSource.field_76376_m, 1.0f);
        }
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        final int j = 25 >> amplifier;
        return j <= 0 || duration % j == 0;
    }
}
