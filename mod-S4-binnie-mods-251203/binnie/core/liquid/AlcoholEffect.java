// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.liquid;

import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;

public class AlcoholEffect
{
    public static void makeDrunk(final EntityPlayer player, final float strength) {
        final PotionEffect potionEffect = player.func_70660_b(MobEffects.field_76431_k);
        final int existingStrength = (potionEffect != null) ? potionEffect.func_76458_c() : 0;
        final int existingTime = (potionEffect != null) ? potionEffect.func_76459_b() : 0;
        int time = (int)(100.0 * Math.sqrt(strength)) + existingTime;
        final float intensity = 0.1f * strength + existingStrength + existingTime / 500;
        if (time < 5) {
            time = 5;
        }
        float slowIntense = (intensity - 10.0f) / 4.0f;
        if (slowIntense < 0.0f) {
            slowIntense = 0.0f;
        }
        float blindIntense = (intensity - 25.0f) / 2.0f;
        if (blindIntense < 0.0f) {
            blindIntense = 0.0f;
        }
        player.func_70690_d(new PotionEffect(MobEffects.field_76431_k, time, (int)intensity, false, true));
        if (slowIntense > 0.0f) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76431_k, time, (int)slowIntense, false, true));
        }
        if (blindIntense > 0.0f) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76440_q, time, (int)blindIntense, false, true));
        }
    }
}
