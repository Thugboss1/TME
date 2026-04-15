// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.runnable;

import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import thaumcraft.client.fx.particles.FXVisSparkle;
import thaumcraft.client.fx.FXDispatcher;

public class VisSparkleRunnable implements Runnable
{
    float x;
    float y;
    float z;
    float x2;
    float y2;
    float z2;
    int color;
    
    public VisSparkleRunnable(final double x, final double y, final double z, final double x2, final double y2, final double z2, final int color) {
        this.x = (float)x;
        this.y = (float)y;
        this.z = (float)z;
        this.x2 = (float)x2;
        this.y2 = (float)y2;
        this.z2 = (float)z2;
        this.color = color;
    }
    
    @Override
    public void run() {
        final FXVisSparkle fb = new FXVisSparkle(FXDispatcher.INSTANCE.getWorld(), (double)this.x, (double)this.y, (double)this.z, (double)this.x2, (double)this.y2, (double)this.z2);
        fb.func_70538_b(ColorHelper.getRed(this.color), ColorHelper.getGreen(this.color), ColorHelper.getBlue(this.color));
        ParticleEngine.addEffect(FXDispatcher.INSTANCE.getWorld(), (Particle)fb);
    }
}
