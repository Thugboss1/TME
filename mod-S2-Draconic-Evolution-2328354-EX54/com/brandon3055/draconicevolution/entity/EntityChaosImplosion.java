// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.handlers.IProcess;
import com.brandon3055.brandonscore.handlers.ProcessHandler;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;

public class EntityChaosImplosion extends Entity
{
    protected static final DataParameter<Integer> TICKS;
    
    public EntityChaosImplosion(final World world) {
        super(world);
        this.field_70145_X = true;
        this.func_70105_a(0.0f, 0.0f);
    }
    
    public boolean func_70112_a(final double p_70112_1_) {
        return true;
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityChaosImplosion.TICKS, (Object)this.field_70173_aa);
    }
    
    public void func_70071_h_() {
        if (!this.field_70170_p.field_72995_K) {
            this.field_70180_af.func_187227_b((DataParameter)EntityChaosImplosion.TICKS, (Object)this.field_70173_aa);
        }
        final Vec3D pos = new Vec3D(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        if (this.field_70173_aa < 30 && this.field_70173_aa % 5 == 0 && this.field_70170_p.field_72995_K) {
            BCEffectHandler.spawnFX(DEParticles.CHAOS_IMPLOSION, this.field_70170_p, pos, pos, 1024.0, new int[] { 1 });
        }
        if (this.field_70173_aa >= 100 && this.field_70173_aa < 130 && this.field_70173_aa % 5 == 0 && this.field_70170_p.field_72995_K) {
            BCEffectHandler.spawnFX(DEParticles.CHAOS_IMPLOSION, this.field_70170_p, pos, pos, 1024.0, new int[] { 2 });
        }
        if (this.field_70173_aa < 100) {
            return;
        }
        if (this.field_70173_aa < 600) {
            for (int i = 0; i < 10; ++i) {
                final double x = this.field_70165_t - 18.0 + this.field_70146_Z.nextDouble() * 36.0;
                final double y = this.field_70163_u - 8.0 + this.field_70146_Z.nextDouble() * 16.0;
                final double z = this.field_70161_v - 18.0 + this.field_70146_Z.nextDouble() * 36.0;
                if (this.field_70170_p.field_72995_K) {
                    BCEffectHandler.spawnFX(DEParticles.CHAOS_IMPLOSION, this.field_70170_p, new Vec3D(x, y, z), pos, 512.0, new int[] { 0 });
                }
            }
            if (this.field_70173_aa > 130 && this.field_70170_p.field_72995_K && this.field_70173_aa % 2 == 0) {
                this.shakeScreen();
            }
        }
        if (this.field_70173_aa == 700 && !this.field_70170_p.field_72995_K) {
            BCEffectHandler.spawnFX(DEParticles.CHAOS_IMPLOSION, this.field_70170_p, pos, pos, 1024.0, new int[] { 5 });
            ProcessHandler.addProcess((IProcess)new ProcessChaosImplosion(this.field_70170_p, (int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v));
        }
        if (this.field_70173_aa > 720) {
            this.func_70106_y();
        }
    }
    
    private void shakeScreen() {
        double intensity = (this.field_70173_aa - 130) / 100.0;
        if (intensity > 1.0) {
            intensity = 1.0;
        }
        final List<EntityPlayer> players = this.field_70170_p.func_72872_a((Class)EntityPlayer.class, this.func_174813_aQ().func_72314_b(200.0, 200.0, 200.0));
        for (final EntityPlayer player : players) {
            final double x = (this.field_70146_Z.nextDouble() - 0.5) * 2.0 * intensity;
            final double z = (this.field_70146_Z.nextDouble() - 0.5) * 2.0 * intensity;
            player.func_70091_d(MoverType.SELF, x / 5.0, 0.0, z / 5.0);
            final EntityPlayer entityPlayer = player;
            entityPlayer.field_70177_z -= (float)(x * 2.0);
            final EntityPlayer entityPlayer2 = player;
            entityPlayer2.field_70125_A -= (float)(z * 2.0);
        }
    }
    
    protected void func_70037_a(final NBTTagCompound p_70037_1_) {
    }
    
    protected void func_70014_b(final NBTTagCompound p_70014_1_) {
    }
    
    static {
        TICKS = EntityDataManager.func_187226_a((Class)EntityChaosImplosion.class, DataSerializers.field_187192_b);
    }
}
