// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.utils.FeatureUtils;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.util.DamageSource;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;

public class EntityDragonHeart extends Entity
{
    private static final DataParameter<Integer> AGE;
    public float rotation;
    public float rotationInc;
    public ItemStack renderStack;
    private boolean burstFired;
    
    public EntityDragonHeart(final World world) {
        super(world);
        this.rotation = 0.0f;
        this.rotationInc = 0.0f;
        this.renderStack = new ItemStack((Item)DEFeatures.dragonHeart);
        this.burstFired = false;
        this.func_70105_a(1.0f, 1.0f);
    }
    
    public EntityDragonHeart(final World par1World, final double x, final double y, final double z) {
        super(par1World);
        this.rotation = 0.0f;
        this.rotationInc = 0.0f;
        this.renderStack = new ItemStack((Item)DEFeatures.dragonHeart);
        this.burstFired = false;
        this.func_70107_b(x, y, z);
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
        this.func_70105_a(1.0f, 1.0f);
    }
    
    public boolean func_70112_a(final double distance) {
        return true;
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityDragonHeart.AGE, (Object)0);
    }
    
    public boolean func_70097_a(final DamageSource damageSource, final float dmg) {
        return false;
    }
    
    public void func_70071_h_() {
        this.rotationInc = this.getAge() / 1200.0f * 1.0f;
        this.field_70159_w = 0.0;
        this.field_70179_y = 0.0;
        this.field_70181_x = 0.0;
        if (this.getAge() < 800) {
            this.setAge(800);
        }
        this.setAge(this.getAge() + 1);
        this.rotation += this.rotationInc;
        super.func_70071_h_();
        if (this.getAge() == 1280 && !this.field_70170_p.field_72995_K) {
            this.drop();
        }
        if (this.getAge() > 1290) {
            this.func_70106_y();
        }
        if (this.field_70170_p.field_72995_K && this.getAge() < 1200) {
            for (int i = 0; i < 10; ++i) {
                final double rotation = this.field_70146_Z.nextDouble() * 1024.0;
                final double offsetX = Math.sin(rotation) * (8.0f + this.field_70146_Z.nextFloat() * 4.0f);
                final double offsetZ = Math.cos(rotation) * (8.0f + this.field_70146_Z.nextFloat() * 4.0f);
                BCEffectHandler.spawnFX(DEParticles.DRAGON_HEART, this.field_70170_p, this.field_70165_t + offsetX, this.field_70163_u + 0.6 + (this.field_70146_Z.nextDouble() - 0.5) * 4.0, this.field_70161_v + offsetZ, this.field_70165_t, this.field_70163_u + 0.6 + (this.field_70146_Z.nextDouble() - 0.5) * 0.2, this.field_70161_v, 128.0, new int[0]);
            }
        }
        if (this.field_70170_p.field_72995_K && this.getAge() > 1280 && !this.burstFired) {
            this.burstFired = true;
            for (int i = 0; i < 1000; ++i) {
                final double y = this.field_70146_Z.nextBoolean() ? 10.0 : -10.0;
                final double rotation2 = this.field_70146_Z.nextDouble() * 1024.0;
                final double offsetX2 = Math.sin(rotation2) * 20.0;
                final double offsetZ2 = Math.cos(rotation2) * 20.0;
                final Vec3D dir = Vec3D.getDirectionVec(new Vec3D((Entity)this).add(0.0, 0.6, 0.0), new Vec3D(this.field_70165_t + offsetX2, this.field_70163_u + 0.6 + y, this.field_70161_v + offsetZ2));
                final double dist = 1.0 + this.field_70146_Z.nextDouble() * 15.0;
                BCEffectHandler.spawnFX(DEParticles.DRAGON_HEART, this.field_70170_p, this.field_70165_t, this.field_70163_u + 0.6, this.field_70161_v, this.field_70165_t + dir.x * dist, this.field_70163_u + 0.6 + dir.y * dist, this.field_70161_v + dir.z * dist, 128.0, new int[] { 0, 255, 255 });
            }
        }
    }
    
    private void drop() {
        final EntityPlayer player = this.field_70170_p.func_72890_a((Entity)this, 512.0);
        if (player != null) {
            BCEffectHandler.spawnFX(DEParticles.DRAGON_HEART, this.field_70170_p, new Vec3D((Entity)this), new Vec3D((Entity)player), 128.0, new int[] { 0, 0, 0, 1 });
            FeatureUtils.dropItemNoDellay(new ItemStack((Item)DEFeatures.dragonHeart), this.field_70170_p, new Vec3D((Entity)player).toVector3());
        }
        else {
            FeatureUtils.dropItemNoDellay(new ItemStack((Item)DEFeatures.dragonHeart), this.field_70170_p, new Vec3D((Entity)this).toVector3());
        }
        this.func_70106_y();
    }
    
    public void func_70100_b_(final EntityPlayer player) {
        if (this.getAge() < 1200) {}
    }
    
    public int getAge() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityDragonHeart.AGE);
    }
    
    public void setAge(final int age) {
        this.field_70180_af.func_187227_b((DataParameter)EntityDragonHeart.AGE, (Object)age);
    }
    
    protected void func_70037_a(final NBTTagCompound compound) {
    }
    
    protected void func_70014_b(final NBTTagCompound compound) {
    }
    
    static {
        AGE = EntityDataManager.func_187226_a((Class)EntityDragonHeart.class, DataSerializers.field_187192_b);
    }
}
