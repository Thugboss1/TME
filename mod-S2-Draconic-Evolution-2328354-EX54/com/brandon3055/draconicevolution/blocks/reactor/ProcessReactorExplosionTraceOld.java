// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.reactor;

import java.util.Random;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.handlers.IProcess;

public class ProcessReactorExplosionTraceOld implements IProcess
{
    private World world;
    private int xCoord;
    private int yCoord;
    private int zCoord;
    private float power;
    private Random random;
    private boolean isDead;
    
    public ProcessReactorExplosionTraceOld(final World world, final int x, final int y, final int z, final float power, final Random random) {
        this.isDead = false;
        this.world = world;
        this.xCoord = x;
        this.yCoord = y;
        this.zCoord = z;
        this.power = power;
        this.random = random;
    }
    
    public void updateProcess() {
        this.isDead = true;
    }
    
    public boolean isDead() {
        return this.isDead;
    }
}
