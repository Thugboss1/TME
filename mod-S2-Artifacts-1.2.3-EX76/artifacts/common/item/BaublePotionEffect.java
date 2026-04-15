// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import baubles.api.BaubleType;
import net.minecraft.potion.Potion;

public class BaublePotionEffect extends BaubleBase
{
    public final Potion effect;
    public final int effectAmplifier;
    public final int duration;
    
    public BaublePotionEffect(final String name, final BaubleType type, final Potion effect, final int effectamplifier, final int duration) {
        super(name, type);
        this.effect = effect;
        this.effectAmplifier = effectamplifier;
        this.duration = Math.max(duration, 40);
    }
    
    public BaublePotionEffect(final String name, final BaubleType type, final Potion effect, final int effectAmplifier) {
        this(name, type, effect, effectAmplifier, 0);
    }
    
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
        if (player.field_70173_aa % 39 == 0) {
            player.func_70690_d(new PotionEffect(this.effect, this.duration, this.effectAmplifier, true, false));
        }
    }
}
