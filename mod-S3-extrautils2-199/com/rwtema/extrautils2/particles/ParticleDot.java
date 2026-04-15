// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.particles;

import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public class ParticleDot extends Particle
{
    public ParticleDot(final World worldIn, final double posXIn, final double posYIn, final double posZIn, final float r, final float g, final float b) {
        super(worldIn, posXIn, posYIn, posZIn, 0.0, 0.0, 0.0);
        this.field_187129_i *= 0.05000000074505806;
        this.field_187130_j *= 0.05000000074505806;
        this.field_187131_k *= 0.05000000074505806;
        this.field_70552_h = r;
        this.field_70553_i = g;
        this.field_70551_j = b;
        this.field_70544_f = 2.0f;
        this.func_70536_a(0);
    }
    
    public void func_189213_a() {
        super.func_189213_a();
    }
}
