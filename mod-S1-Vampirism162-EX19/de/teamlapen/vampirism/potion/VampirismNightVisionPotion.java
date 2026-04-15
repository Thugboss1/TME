// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion;

import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.potion.Potion;

public class VampirismNightVisionPotion extends Potion
{
    public VampirismNightVisionPotion() {
        super(false, 2039713);
        this.func_76399_b(4, 1);
        this.func_76390_b("effect.nightVision");
        VampirismMod.log.w("NightVision", "-------Please ignore the following error!------", new Object[0]);
        this.setRegistryName("minecraft", "night_vision");
        VampirismMod.log.w("NightVision", "-----------------------------------------------", new Object[0]);
    }
    
    public boolean shouldRender(final PotionEffect effect) {
        return !(effect instanceof VampireNightVisionEffect) && super.shouldRender(effect);
    }
}
