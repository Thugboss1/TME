// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.particle;

import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;

public interface IBCParticleFactory
{
    Particle getEntityFX(final int p0, final World p1, final Vec3D p2, final Vec3D p3, final int... p4);
}
