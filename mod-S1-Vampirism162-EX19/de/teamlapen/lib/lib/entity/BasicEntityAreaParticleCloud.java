// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;

public class BasicEntityAreaParticleCloud extends Entity
{
    private static final DataParameter<Float> RADIUS;
    private static final DataParameter<Float> HEIGHT;
    private static final DataParameter<Integer> PARTICLE;
    private static final DataParameter<Float> SPAWN_RATE;
    private static final DataParameter<Integer> PARTICLE_ARGUMENT_ONE;
    private static final DataParameter<Integer> PARTICLE_ARGUMENT_TWO;
    private static final DataParameter<Integer> COLOR;
    private int duration;
    private int waitTime;
    private float radiusPerTick;
    
    public BasicEntityAreaParticleCloud(final World worldIn) {
        super(worldIn);
        this.duration = 60;
        this.waitTime = 0;
        this.radiusPerTick = 0.0f;
        this.field_70145_X = true;
        this.field_70178_ae = true;
        this.setRadius(3.0f);
    }
    
    public int getColor() {
        return (int)this.func_184212_Q().func_187225_a((DataParameter)BasicEntityAreaParticleCloud.COLOR);
    }
    
    public void setColor(final int colorIn) {
        this.func_184212_Q().func_187227_b((DataParameter)BasicEntityAreaParticleCloud.COLOR, (Object)colorIn);
    }
    
    public int getDuration() {
        return this.duration;
    }
    
    public void setDuration(final int duration) {
        this.duration = duration;
    }
    
    public float getHeight() {
        return (float)this.func_184212_Q().func_187225_a((DataParameter)BasicEntityAreaParticleCloud.HEIGHT);
    }
    
    public void setHeight(final float height) {
        final double d0 = this.field_70165_t;
        final double d2 = this.field_70163_u;
        final double d3 = this.field_70161_v;
        this.func_70105_a(this.getRadius() * 2.0f, height);
        this.func_70107_b(d0, d2, d3);
        if (!this.field_70170_p.field_72995_K) {
            this.func_184212_Q().func_187227_b((DataParameter)BasicEntityAreaParticleCloud.HEIGHT, (Object)height);
        }
    }
    
    public EnumParticleTypes getParticle() {
        return EnumParticleTypes.func_179342_a((int)this.func_184212_Q().func_187225_a((DataParameter)BasicEntityAreaParticleCloud.PARTICLE));
    }
    
    public void setParticle(final EnumParticleTypes particleIn) {
        this.func_184212_Q().func_187227_b((DataParameter)BasicEntityAreaParticleCloud.PARTICLE, (Object)particleIn.func_179348_c());
    }
    
    public int getParticleArgumentOne() {
        return (int)this.func_184212_Q().func_187225_a((DataParameter)BasicEntityAreaParticleCloud.PARTICLE_ARGUMENT_ONE);
    }
    
    public void setParticleArgumentOne(final int value) {
        this.func_184212_Q().func_187227_b((DataParameter)BasicEntityAreaParticleCloud.PARTICLE_ARGUMENT_ONE, (Object)value);
    }
    
    public int getParticleArgumentTwo() {
        return (int)this.func_184212_Q().func_187225_a((DataParameter)BasicEntityAreaParticleCloud.PARTICLE_ARGUMENT_TWO);
    }
    
    public float getRadius() {
        return (float)this.func_184212_Q().func_187225_a((DataParameter)BasicEntityAreaParticleCloud.RADIUS);
    }
    
    public void setRadius(final float radius) {
        final double d0 = this.field_70165_t;
        final double d2 = this.field_70163_u;
        final double d3 = this.field_70161_v;
        this.func_70105_a(radius * 2.0f, this.getHeight());
        this.func_70107_b(d0, d2, d3);
        if (!this.field_70170_p.field_72995_K) {
            this.func_184212_Q().func_187227_b((DataParameter)BasicEntityAreaParticleCloud.RADIUS, (Object)radius);
        }
    }
    
    public float getSpawnRate() {
        return (float)this.func_184212_Q().func_187225_a((DataParameter)BasicEntityAreaParticleCloud.SPAWN_RATE);
    }
    
    public void setSpawnRate(final float rate) {
        this.func_184212_Q().func_187227_b((DataParameter)BasicEntityAreaParticleCloud.SPAWN_RATE, (Object)rate);
    }
    
    public int getWaitTime() {
        return this.waitTime;
    }
    
    public void setWaitTime(final int waitTime) {
        this.waitTime = waitTime;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        float radius = this.getRadius();
        if (this.field_70170_p.field_72995_K) {
            final EnumParticleTypes enumParticleTypes = this.getParticle();
            final int[] aint = new int[enumParticleTypes.func_179345_d()];
            if (aint.length > 0) {
                aint[0] = this.getParticleArgumentOne();
            }
            if (aint.length > 1) {
                aint[1] = this.getParticleArgumentTwo();
            }
            final float amount = (float)(3.141592653589793 * radius * radius) * this.getSpawnRate();
            for (int i = 0; i < amount; ++i) {
                final float phi = this.field_70146_Z.nextFloat() * 3.1415927f * 2.0f;
                final float r = MathHelper.func_76129_c(this.field_70146_Z.nextFloat()) * radius;
                final float dx = MathHelper.func_76134_b(phi) * r;
                final float dz = MathHelper.func_76126_a(phi) * r;
                final float dy = this.field_70146_Z.nextFloat() * this.getHeight();
                if (enumParticleTypes == EnumParticleTypes.SPELL_MOB) {
                    final int rgb = this.getColor();
                    final int cr = rgb >> 16 & 0xFF;
                    final int cg = rgb >> 8 & 0xFF;
                    final int cb = rgb & 0xFF;
                    this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL_MOB, this.field_70165_t + dx, this.field_70163_u + dy, this.field_70161_v + dz, (double)(cr / 255.0f), (double)(cg / 255.0f), (double)(cb / 255.0f), new int[0]);
                }
                else {
                    this.field_70170_p.func_175688_a(enumParticleTypes, this.field_70165_t + dx, this.field_70163_u + dy, this.field_70161_v + dz, (0.5 - this.field_70146_Z.nextDouble()) * 0.15, 0.009999999776482582, (0.5 - this.field_70146_Z.nextDouble()) * 0.15, aint);
                }
            }
        }
        else {
            if (this.field_70173_aa >= this.waitTime + this.duration) {
                this.func_70106_y();
                return;
            }
            if (this.field_70173_aa < this.waitTime) {
                return;
            }
            if (this.radiusPerTick != 0.0f) {
                radius += this.radiusPerTick;
                if (radius < 0.3f) {
                    this.func_70106_y();
                    return;
                }
                this.setRadius(radius);
            }
        }
    }
    
    public void setGetParticleArgumentTwo(final int value) {
        this.func_184212_Q().func_187227_b((DataParameter)BasicEntityAreaParticleCloud.PARTICLE_ARGUMENT_TWO, (Object)value);
    }
    
    public void setRadiusPerTick(final float radiusPerTick) {
        this.radiusPerTick = radiusPerTick;
    }
    
    public boolean func_184198_c(final NBTTagCompound compound) {
        return false;
    }
    
    public boolean func_70039_c(final NBTTagCompound compound) {
        return false;
    }
    
    protected void func_70088_a() {
        this.func_184212_Q().func_187214_a((DataParameter)BasicEntityAreaParticleCloud.COLOR, (Object)0);
        this.func_184212_Q().func_187214_a((DataParameter)BasicEntityAreaParticleCloud.RADIUS, (Object)0.5f);
        this.func_184212_Q().func_187214_a((DataParameter)BasicEntityAreaParticleCloud.HEIGHT, (Object)0.5f);
        this.func_184212_Q().func_187214_a((DataParameter)BasicEntityAreaParticleCloud.PARTICLE, (Object)EnumParticleTypes.SPELL_MOB.func_179348_c());
        this.func_184212_Q().func_187214_a((DataParameter)BasicEntityAreaParticleCloud.PARTICLE_ARGUMENT_ONE, (Object)0);
        this.func_184212_Q().func_187214_a((DataParameter)BasicEntityAreaParticleCloud.PARTICLE_ARGUMENT_TWO, (Object)0);
        this.func_184212_Q().func_187214_a((DataParameter)BasicEntityAreaParticleCloud.SPAWN_RATE, (Object)1.0f);
    }
    
    protected void func_70037_a(final NBTTagCompound compound) {
    }
    
    protected void func_70014_b(final NBTTagCompound compound) {
    }
    
    static {
        RADIUS = EntityDataManager.func_187226_a((Class)BasicEntityAreaParticleCloud.class, DataSerializers.field_187193_c);
        HEIGHT = EntityDataManager.func_187226_a((Class)BasicEntityAreaParticleCloud.class, DataSerializers.field_187193_c);
        PARTICLE = EntityDataManager.func_187226_a((Class)BasicEntityAreaParticleCloud.class, DataSerializers.field_187192_b);
        SPAWN_RATE = EntityDataManager.func_187226_a((Class)BasicEntityAreaParticleCloud.class, DataSerializers.field_187193_c);
        PARTICLE_ARGUMENT_ONE = EntityDataManager.func_187226_a((Class)BasicEntityAreaParticleCloud.class, DataSerializers.field_187192_b);
        PARTICLE_ARGUMENT_TWO = EntityDataManager.func_187226_a((Class)BasicEntityAreaParticleCloud.class, DataSerializers.field_187192_b);
        COLOR = EntityDataManager.func_187226_a((Class)BasicEntityAreaParticleCloud.class, DataSerializers.field_187192_b);
    }
}
