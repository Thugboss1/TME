// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.potion;

import java.util.Random;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import java.util.HashMap;
import java.util.Collections;
import net.minecraft.world.WorldServer;
import javax.annotation.Nonnull;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import java.util.Map;
import net.minecraft.entity.EntityLivingBase;
import java.util.WeakHashMap;

public class PotionRelapse extends XUPotion
{
    WeakHashMap<EntityLivingBase, Map<Potion, PotionEffect>> effects;
    
    public PotionRelapse() {
        super("Relapse", false, 6312191);
        this.effects = new WeakHashMap<EntityLivingBase, Map<Potion, PotionEffect>>();
    }
    
    public boolean func_76397_a(final int p_76397_1_, final int p_76397_2_) {
        return true;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase entity, final int p_76394_2_) {
        if (entity.field_70170_p.field_72995_K) {
            return;
        }
        final WorldServer worldServer = (WorldServer)entity.field_70170_p;
        final Collection<PotionEffect> current = entity.func_70651_bq();
        Map<Potion, PotionEffect> curEffects;
        Map<Potion, PotionEffect> oldEffects;
        PotionEffect potionEffect = null;
        if (current.isEmpty()) {
            curEffects = Collections.emptyMap();
            oldEffects = this.effects.remove(entity);
        }
        else {
            curEffects = new HashMap<Potion, PotionEffect>();
            final Iterator<PotionEffect> iterator = current.iterator();
            while (iterator.hasNext()) {
                potionEffect = iterator.next();
                final Potion potion = potionEffect.func_188419_a();
                if (potion != this) {
                    if (!potion.func_76398_f()) {
                        continue;
                    }
                    curEffects.put(potion, new PotionEffect(potionEffect));
                }
                else {
                    potionEffect.setCurativeItems((List)Collections.emptyList());
                }
            }
            if (curEffects.isEmpty()) {
                oldEffects = this.effects.remove(entity);
            }
            else {
                oldEffects = this.effects.put(entity, curEffects);
            }
        }
        if (oldEffects == null) {
            return;
        }
        final Random rand = worldServer.field_73012_v;
        final Iterator<Potion> iterator2 = oldEffects.keySet().iterator();
        while (iterator2.hasNext()) {
            final Potion potion = iterator2.next();
            if (!curEffects.containsKey(potion)) {
                final PotionEffect effect = oldEffects.get(potion);
                int amplifier = effect.func_76458_c();
                if (amplifier == 0) {
                    if (rand.nextInt(6) == 0) {
                        continue;
                    }
                }
                else if (rand.nextInt(2) == 0) {
                    --amplifier;
                }
                int duration = effect.func_76459_b() >> 1;
                if (duration <= 0) {
                    continue;
                }
                duration += rand.nextInt(duration);
                final PotionEffect potionEffect2 = new PotionEffect(effect.func_188419_a(), duration, amplifier, effect.func_82720_e(), effect.func_188418_e());
                worldServer.func_152344_a(() -> entity.func_70690_d(potionEffect));
            }
        }
    }
}
