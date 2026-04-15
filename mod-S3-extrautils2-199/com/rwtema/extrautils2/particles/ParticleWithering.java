// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.particles;

import net.minecraft.world.World;

public class ParticleWithering extends ParticleDot
{
    public ParticleWithering(final World worldIn, final double posXIn, final double posYIn, final double posZIn) {
        super(worldIn, posXIn, posYIn, posZIn, 0.0f, 0.0f, 0.0f);
        this.field_70547_e = (int)(8.0 / (Math.random() * 0.8 + 0.2));
        final float brightness = this.field_187136_p.nextFloat() * 0.2f;
        this.field_70552_h = brightness;
        this.field_70553_i = brightness;
        this.field_70551_j = brightness;
    }
}
