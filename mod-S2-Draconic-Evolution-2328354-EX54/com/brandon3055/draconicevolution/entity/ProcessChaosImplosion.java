// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import java.util.Iterator;
import java.util.List;
import com.brandon3055.draconicevolution.lib.DEDamageSources;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import com.brandon3055.brandonscore.handlers.ProcessHandler;
import com.brandon3055.brandonscore.utils.Utils;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import com.brandon3055.brandonscore.handlers.IProcess;

public class ProcessChaosImplosion implements IProcess
{
    public static DamageSource chaosImplosion;
    private World world;
    private int xCoord;
    private int yCoord;
    private int zCoord;
    private float power;
    private Random random;
    private double expansion;
    private boolean isDead;
    
    public ProcessChaosImplosion(final World world, final int x, final int y, final int z) {
        this.random = new Random();
        this.expansion = 0.0;
        this.isDead = false;
        this.world = world;
        this.xCoord = x;
        this.yCoord = y;
        this.zCoord = z;
        this.power = 30.0f;
        this.isDead = world.field_72995_K;
    }
    
    public void updateProcess() {
        final int OD = (int)this.expansion;
        final int ID = OD - 1;
        for (int size = (int)this.expansion, x = this.xCoord - size; x < this.xCoord + size; ++x) {
            for (int z = this.zCoord - size; z < this.zCoord + size; ++z) {
                final double dist = Utils.getDistanceAtoB((double)x, (double)z, (double)this.xCoord, (double)this.zCoord);
                if (dist < OD && dist >= ID) {
                    float tracePower = this.power - (float)(this.expansion / 10.0);
                    tracePower *= (float)(1.0 + (this.random.nextFloat() - 0.5f) * 0.2);
                    ProcessHandler.addProcess((IProcess)new ChaosImplosionTrace(this.world, x, this.yCoord, z, tracePower, this.random));
                }
            }
        }
        this.isDead = (this.expansion >= this.power * 10.0f);
        ++this.expansion;
    }
    
    public boolean isDead() {
        return this.isDead;
    }
    
    static {
        ProcessChaosImplosion.chaosImplosion = new DamageSource("chaosImplosion").func_94540_d().func_76348_h().func_151518_m();
    }
    
    public class ChaosImplosionTrace implements IProcess
    {
        private World world;
        private int xCoord;
        private int yCoord;
        private int zCoord;
        private float power;
        private Random random;
        private boolean isDead;
        
        public ChaosImplosionTrace(final World world, final int x, final int y, final int z, final float power, final Random random) {
            this.isDead = false;
            this.world = world;
            this.xCoord = x;
            this.yCoord = y;
            this.zCoord = z;
            this.power = power;
            this.random = random;
        }
        
        public void updateProcess() {
            float energy = this.power * 10.0f;
            for (int y = this.yCoord; y >= 0 && energy > 0.0f; energy -= 0.5f + 0.1f * (this.yCoord - y), --y) {
                final List<Entity> entities = this.world.func_72872_a((Class)Entity.class, new AxisAlignedBB((double)this.xCoord, (double)y, (double)this.zCoord, (double)(this.xCoord + 1), (double)(y + 1), (double)(this.zCoord + 1)));
                for (final Entity entity : entities) {
                    entity.func_70097_a(ProcessChaosImplosion.chaosImplosion, this.power * 100.0f);
                }
                if (energy >= 0.0f) {
                    this.world.func_175698_g(new BlockPos(this.xCoord, y, this.zCoord));
                }
            }
            energy = this.power * 20.0f;
            ++this.yCoord;
            for (int y = this.yCoord; y < 255 && energy > 0.0f; energy -= 0.5f + 0.1f * (y - this.yCoord), ++y) {
                final List<Entity> entities = this.world.func_72872_a((Class)Entity.class, new AxisAlignedBB((double)this.xCoord, (double)y, (double)this.zCoord, (double)(this.xCoord + 1), (double)(y + 1), (double)(this.zCoord + 1)));
                for (final Entity entity : entities) {
                    entity.func_70097_a(DEDamageSources.CHAOS_ISLAND_IMPLOSION, this.power * 100.0f);
                }
                if (energy >= 0.0f) {
                    this.world.func_175698_g(new BlockPos(this.xCoord, y, this.zCoord));
                }
            }
            this.isDead = true;
        }
        
        public boolean isDead() {
            return this.isDead;
        }
    }
}
