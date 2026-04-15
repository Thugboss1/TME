// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.particles;

import com.rwtema.extrautils2.compatibility.EntityCompat;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.monster.EntityMob;
import java.util.Random;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public class ParticleBlood extends Particle
{
    protected ParticleBlood(final World worldIn, final double posXIn, final double posYIn, final double posZIn, final double motion, final int color) {
        super(worldIn, posXIn, posYIn, posZIn);
        this.func_187115_a(0.01f, 0.01f);
        this.field_70545_g = 0.5f;
        this.field_187129_i = this.field_187136_p.nextGaussian() * motion;
        this.field_187130_j = this.field_187136_p.nextGaussian() * motion;
        this.field_187131_k = this.field_187136_p.nextGaussian() * motion;
        this.field_70552_h = ColorHelper.getRF(color) * (0.9f + 0.1f * this.field_187136_p.nextFloat());
        this.field_70553_i = ColorHelper.getGF(color) * (0.9f + 0.1f * this.field_187136_p.nextFloat());
        this.field_70551_j = ColorHelper.getBF(color) * (0.9f + 0.1f * this.field_187136_p.nextFloat());
        this.field_82339_as = ColorHelper.getAF(color);
        this.field_70544_f = 2.0f;
        this.field_70547_e = (int)(8.0f / (this.field_187136_p.nextFloat() * 0.9f + 0.1f));
        this.field_190017_n = true;
        this.func_70536_a(0);
    }
    
    public ParticleBlood(final EntityLivingBase entity) {
        this(entity.field_70170_p, MathHelper.func_82716_a(entity.field_70170_p.field_73012_v, entity.func_184177_bl().field_72340_a, entity.func_184177_bl().field_72336_d), MathHelper.func_82716_a(entity.field_70170_p.field_73012_v, entity.func_184177_bl().field_72338_b, entity.func_184177_bl().field_72337_e), MathHelper.func_82716_a(entity.field_70170_p.field_73012_v, entity.func_184177_bl().field_72339_c, entity.func_184177_bl().field_72334_f), 0.2, getColor(entity, entity.field_70170_p.field_73012_v));
    }
    
    private static int getColor(final EntityLivingBase entity, final Random rand) {
        final int i = rand.nextInt(3);
        if (entity instanceof EntityMob || i != 0) {
            final EntityList.EntityEggInfo entityEggInfo = EntityList.field_75627_a.get(EntityCompat.getKey(entity));
            if (entityEggInfo != null) {
                if (i == 1) {
                    return entityEggInfo.field_75611_b | 0xFF000000;
                }
                return entityEggInfo.field_75612_c | 0xFF000000;
            }
        }
        return -65536;
    }
}
