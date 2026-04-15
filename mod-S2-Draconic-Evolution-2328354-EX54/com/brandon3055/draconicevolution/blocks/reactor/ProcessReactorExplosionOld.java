// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.reactor;

import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import com.brandon3055.brandonscore.handlers.IProcess;

public class ProcessReactorExplosionOld implements IProcess
{
    public static DamageSource fusionExplosion;
    private World world;
    private int xCoord;
    private int yCoord;
    private int zCoord;
    private float power;
    private Random random;
    private double expansion;
    private boolean isDead;
    
    public ProcessReactorExplosionOld(final World world, final int x, final int y, final int z, final float power) {
        this.random = new Random();
        this.expansion = 0.0;
        this.isDead = false;
        this.world = world;
        this.xCoord = x;
        this.yCoord = y;
        this.zCoord = z;
        this.power = power;
        this.isDead = world.field_72995_K;
    }
    
    public void updateProcess() {
        final int OD = (int)this.expansion;
        final int ID = OD - 1;
        final int size = (int)this.expansion;
        this.isDead = (this.expansion >= this.power * 10.0f);
        ++this.expansion;
    }
    
    public boolean isDead() {
        return this.isDead;
    }
    
    static {
        ProcessReactorExplosionOld.fusionExplosion = new DamageSource("damage.de.fusionExplode").func_94540_d().func_76348_h().func_151518_m().func_76359_i();
    }
}
