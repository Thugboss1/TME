// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.explosion;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import java.util.Random;
import net.minecraft.world.World;
import com.zeitheron.hammercore.api.IProcess;

public class CustomExplosion implements IProcess
{
    private World worldObj;
    private int xCoord;
    private int yCoord;
    private int zCoord;
    private float power;
    private Random random;
    private final DamageSource entityDamageSource;
    private double expansion;
    public boolean breaksUnbreakableBlocks;
    private boolean isDead;
    
    public CustomExplosion(final World world, final int x, final int y, final int z, final float power, final DamageSource entityDamageSource) {
        this.random = new Random();
        this.expansion = 0.0;
        this.breaksUnbreakableBlocks = false;
        this.isDead = false;
        this.entityDamageSource = entityDamageSource;
        this.worldObj = world;
        this.xCoord = x;
        this.yCoord = y;
        this.zCoord = z;
        this.power = power;
        this.isDead = world.field_72995_K;
    }
    
    public CustomExplosion setBreaksUnbreakableBlocks(final boolean breaksUnbreakableBlocks) {
        this.breaksUnbreakableBlocks = breaksUnbreakableBlocks;
        return this;
    }
    
    public static boolean doExplosionAt(final World world, final BlockPos pos, final float power, final DamageSource entityDamageSource) {
        if (world != null && world.func_175667_e(pos) && pos != null && !world.field_72995_K) {
            HammerCore.updatables.add(new CustomExplosion(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), power, entityDamageSource));
            return true;
        }
        return false;
    }
    
    public static boolean doExplosionAt(final World world, final BlockPos pos, final float power, final DamageSource entityDamageSource, final boolean breaksBedrock) {
        if (world != null && world.func_175667_e(pos) && pos != null && !world.field_72995_K) {
            HammerCore.updatables.add(new CustomExplosion(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), power, entityDamageSource).setBreaksUnbreakableBlocks(breaksBedrock));
            return true;
        }
        return false;
    }
    
    public static double getDistanceAtoB(final double x1, final double z1, final double x2, final double z2) {
        final double dx = x1 - x2;
        final double dz = z1 - z2;
        return Math.sqrt(dx * dx + dz * dz);
    }
    
    @Override
    public void update() {
        final int OD = (int)this.expansion;
        final int ID = OD - 1;
        for (int size = (int)this.expansion, x = this.xCoord - size; x < this.xCoord + size; ++x) {
            for (int z = this.zCoord - size; z < this.zCoord + size; ++z) {
                final double dist = getDistanceAtoB(x, z, this.xCoord, this.zCoord);
                if (dist < OD && dist >= ID) {
                    float tracePower = this.power - (float)(this.expansion / 10.0);
                    tracePower *= (float)(1.0 + (this.random.nextFloat() - 0.5f) * 0.2);
                    HammerCore.updatables.add(new CustomExplosionTrace(this.worldObj, x, this.yCoord, z, tracePower, this.random));
                }
            }
        }
        this.isDead = (this.expansion >= this.power * 10.0f);
        ++this.expansion;
    }
    
    @Override
    public boolean isAlive() {
        return !this.isDead;
    }
    
    public class CustomExplosionTrace implements IProcess
    {
        private World worldObj;
        private int xCoord;
        private int yCoord;
        private int zCoord;
        private float power;
        private Random random;
        private boolean isDead;
        
        public CustomExplosionTrace(final World world, final int x, final int y, final int z, final float power, final Random random) {
            this.isDead = false;
            this.worldObj = world;
            this.xCoord = x;
            this.yCoord = y;
            this.zCoord = z;
            this.power = power;
            this.random = random;
        }
        
        @Override
        public void update() {
            float energy = this.power * 10.0f;
            if (!this.worldObj.func_175667_e(new BlockPos(this.xCoord, 16, this.zCoord))) {
                this.worldObj.func_175726_f(new BlockPos(this.xCoord, 16, this.zCoord));
            }
            for (int y = this.yCoord; y >= 0 && energy > 0.0f; energy -= 0.5f + 0.1f * (this.yCoord - y), --y) {
                final List<Entity> entities = this.worldObj.func_72872_a((Class)Entity.class, new AxisAlignedBB((double)this.xCoord, (double)y, (double)this.zCoord, (double)(this.xCoord + 1), (double)(y + 1), (double)(this.zCoord + 1)));
                if (CustomExplosion.this.entityDamageSource != null) {
                    for (final Entity entity : entities) {
                        entity.func_70097_a(CustomExplosion.this.entityDamageSource, this.power * 100.0f);
                    }
                }
                if (energy >= 0.0f) {
                    this.worldObj.func_175698_g(new BlockPos(this.xCoord, y, this.zCoord));
                }
            }
            energy = this.power * 20.0f;
            ++this.yCoord;
            for (int y = this.yCoord; y < 255 && energy > 0.0f; energy -= 0.5f + 0.1f * (y - this.yCoord), ++y) {
                final List<Entity> entities = this.worldObj.func_72872_a((Class)Entity.class, new AxisAlignedBB((double)this.xCoord, (double)y, (double)this.zCoord, (double)(this.xCoord + 1), (double)(y + 1), (double)(this.zCoord + 1)));
                if (CustomExplosion.this.entityDamageSource != null) {
                    for (final Entity entity : entities) {
                        entity.func_70097_a(CustomExplosion.this.entityDamageSource, this.power * 100.0f);
                    }
                }
                if (energy >= 0.0f) {
                    final BlockPos pos = new BlockPos(this.xCoord, y, this.zCoord);
                    if (CustomExplosion.this.breaksUnbreakableBlocks || this.worldObj.func_180495_p(pos).func_185887_b(this.worldObj, pos) != -1.0f) {
                        this.worldObj.func_175698_g(pos);
                    }
                }
            }
            this.isDead = true;
        }
        
        @Override
        public boolean isAlive() {
            return !this.isDead;
        }
    }
}
