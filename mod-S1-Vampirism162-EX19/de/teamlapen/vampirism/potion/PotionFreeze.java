// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion;

import net.minecraft.entity.EntityLivingBase;

public class PotionFreeze extends VampirismPotion
{
    public PotionFreeze(final String name) {
        super(name, true, 16777215);
        this.setIconIndex(0, 1);
        this.func_76390_b("action.vampirism.vampire.freeze");
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        return true;
    }
    
    public void func_76394_a(final EntityLivingBase entityLivingBaseIn, final int amplifier) {
        entityLivingBaseIn.field_70159_w = 0.0;
        entityLivingBaseIn.field_70181_x = 0.0;
        entityLivingBaseIn.field_70179_y = 0.0;
    }
}
