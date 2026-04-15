// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire;

import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.potion.VampireNightVisionEffect;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampireVision;

public class NightVision implements IVampireVision
{
    @Override
    public String getUnlocName() {
        return "text.vampirism.skill.night_vision";
    }
    
    @Override
    public void onActivated(final IVampirePlayer player) {
        if (player.isRemote()) {
            player.getRepresentingPlayer().func_70690_d((PotionEffect)new VampireNightVisionEffect());
        }
    }
    
    @Override
    public void onDeactivated(final IVampirePlayer player) {
        final PotionEffect nightVision = player.getRepresentingPlayer().func_70660_b(MobEffects.field_76439_r);
        if (nightVision instanceof VampireNightVisionEffect) {
            player.getRepresentingPlayer().func_184589_d(nightVision.func_188419_a());
        }
    }
    
    @Override
    public void onUpdate(final IVampirePlayer player) {
        if (player.getRepresentingPlayer().field_70173_aa % 50 == 8) {
            PotionEffect effect = player.getRepresentingPlayer().func_70660_b(MobEffects.field_76439_r);
            if (!(effect instanceof VampireNightVisionEffect)) {
                player.getRepresentingPlayer().func_184596_c(MobEffects.field_76439_r);
                effect = null;
            }
            if (effect == null) {
                player.getRepresentingPlayer().func_70690_d((PotionEffect)new VampireNightVisionEffect());
            }
        }
    }
}
