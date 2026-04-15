// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion;

import de.teamlapen.vampirism.util.Helper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public class PotionSanguinareEffect extends PotionEffect
{
    public PotionSanguinareEffect(final Potion potion, final int effectDuration) {
        super(potion, effectDuration, 0, false, true);
    }
    
    public void func_76452_a(final PotionEffect other) {
    }
    
    public boolean func_76455_a(final EntityLivingBase entityIn) {
        return (this.func_76459_b() % 10 != 0 || !(entityIn instanceof EntityPlayer) || Helper.canBecomeVampire((EntityPlayer)entityIn)) && super.func_76455_a(entityIn);
    }
}
