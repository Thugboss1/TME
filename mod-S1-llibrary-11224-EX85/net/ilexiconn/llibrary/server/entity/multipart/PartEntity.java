// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.entity.multipart;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;

public class PartEntity extends Entity
{
    protected EntityLiving parent;
    protected float radius;
    protected float angleYaw;
    protected float offsetY;
    protected float damageMultiplier;
    
    public PartEntity(final EntityLiving parent, final float radius, final float angleYaw, final float offsetY, final float sizeX, final float sizeY, final float damageMultiplier) {
        super(parent.field_70170_p);
        this.func_70105_a(sizeX, sizeY);
        this.parent = parent;
        this.radius = radius;
        this.angleYaw = (angleYaw + 90.0f) * 0.017453292f;
        this.offsetY = offsetY;
        this.damageMultiplier = damageMultiplier;
    }
    
    public void func_70071_h_() {
        this.func_70634_a(this.parent.field_70165_t + this.radius * Math.cos(this.parent.field_70761_aq * 0.017453292519943295 + this.angleYaw), this.parent.field_70163_u + this.offsetY, this.parent.field_70161_v + this.radius * Math.sin(this.parent.field_70761_aq * 0.017453292519943295 + this.angleYaw));
        if (!this.field_70170_p.field_72995_K) {
            this.collideWithNearbyEntities();
        }
        if (this.parent.field_70128_L) {
            this.field_70170_p.func_72973_f((Entity)this);
        }
        super.func_70071_h_();
    }
    
    public boolean func_70097_a(final DamageSource source, final float damage) {
        return this.parent.func_70097_a(source, damage * this.damageMultiplier);
    }
    
    public boolean func_70028_i(final Entity entity) {
        return this == entity || this.parent == entity;
    }
    
    public void func_70088_a() {
    }
    
    public void func_70037_a(final NBTTagCompound nbtTag) {
    }
    
    public void func_70014_b(final NBTTagCompound nbtTag) {
    }
    
    public boolean func_70067_L() {
        return true;
    }
    
    public void collideWithNearbyEntities() {
        final List<Entity> entities = this.field_70170_p.func_72839_b((Entity)this, this.func_174813_aQ().func_72321_a(0.20000000298023224, 0.0, 0.20000000298023224));
        entities.stream().filter(entity -> entity != this.parent && !(entity instanceof PartEntity) && entity.func_70104_M()).forEach(entity -> entity.func_70108_f((Entity)this.parent));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180426_a(final double x, final double y, final double z, final float yaw, final float pitch, final int posRotationIncrements, final boolean teleport) {
    }
}
