// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.potion;

import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.ITextComponent;
import com.rwtema.extrautils2.network.SpecialChat;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;

public class PotionDoom extends XUPotion
{
    public static final DamageSource DOOM;
    
    public PotionDoom() {
        super("Doom", true, 3149840);
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        return true;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase entityLivingBaseIn, final int p_76394_2_) {
        final PotionEffect activePotionEffect = entityLivingBaseIn.func_70660_b((Potion)this);
        if (activePotionEffect != null) {
            final int duration = activePotionEffect.func_76459_b();
            if (entityLivingBaseIn.field_70170_p.field_72995_K) {
                final int t = duration / 20;
                if (t <= 0) {
                    return;
                }
                if ((t <= 10 || t % 10 == 0) && duration % 20 == 0 && entityLivingBaseIn instanceof EntityPlayer) {
                    SpecialChat.sendChat((EntityPlayer)entityLivingBaseIn, (ITextComponent)Lang.chat("The Specter of Death will arrive in %s seconds.", t));
                }
            }
            else if (duration <= 4) {
                entityLivingBaseIn.func_70097_a(PotionDoom.DOOM, Float.MAX_VALUE);
            }
        }
    }
    
    static {
        DOOM = new DamageSource("doom").func_76348_h().func_76359_i();
        Lang.translate("death.attack.doom", "%1$s met his doom");
        Lang.translate("death.attack.doom.item", "%1$s met his doom");
    }
}
