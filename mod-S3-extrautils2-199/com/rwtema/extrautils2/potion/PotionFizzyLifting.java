// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.potion;

import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;

public class PotionFizzyLifting extends XUPotion
{
    public PotionFizzyLifting() {
        super("Fizzy Lifting", true, 10547296);
    }
    
    public boolean func_76397_a(final int p_76397_1_, final int p_76397_2_) {
        return true;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase entity, final int p_76394_2_) {
        entity.field_70160_al = true;
        entity.field_70122_E = false;
        entity.field_70143_R = 0.0f;
        if (entity.field_70181_x < 0.0) {
            entity.field_70181_x *= 0.5;
        }
        if (entity.func_70093_af()) {
            entity.field_70181_x += 0.029999999329447746;
        }
        else {
            entity.field_70181_x += 0.05999999865889549;
        }
    }
}
