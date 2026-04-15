// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.client;

import net.minecraft.world.World;
import net.minecraft.client.particle.ParticleRedstone;

public class ParticleColoredDust extends ParticleRedstone
{
    public ParticleColoredDust(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final float red, final float green, final float blue, final float alpha) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, 0.0f, 0.0f, 0.0f);
        this.func_70538_b(red, green, blue);
        this.func_82338_g(alpha);
    }
}
