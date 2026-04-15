// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.potion;

import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;

public class PotionNapalm extends XUPotion
{
    public PotionNapalm() {
        super("Greek Fire", true, 16732160);
    }
    
    public boolean func_76397_a(final int p_76397_1_, final int p_76397_2_) {
        return p_76397_1_ % 20 == 0;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase entity, final int p_76394_2_) {
        if (!entity.func_70045_F()) {
            entity.func_70015_d(15);
        }
    }
}
