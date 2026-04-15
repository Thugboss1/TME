// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.runnable;

import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.net.internal.thunder.Thunder;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ThunderRunnable implements Runnable
{
    World world;
    Vec3d start;
    Vec3d end;
    long seed;
    int age;
    float fractMod;
    Thunder.Layer core;
    Thunder.Layer aura;
    
    public ThunderRunnable(final World world, final Vec3d start, final Vec3d end, final long seed, final int age, final float fractMod, final Thunder.Layer core, final Thunder.Layer aura) {
        this.world = world;
        this.start = start;
        this.end = end;
        this.seed = seed;
        this.age = age;
        this.fractMod = fractMod;
        this.core = core;
        this.aura = aura;
    }
    
    @Override
    public void run() {
        HammerCore.particleProxy.spawnSimpleThunder(this.world, this.start, this.end, this.seed, this.age, this.fractMod, this.core, this.aura);
    }
}
