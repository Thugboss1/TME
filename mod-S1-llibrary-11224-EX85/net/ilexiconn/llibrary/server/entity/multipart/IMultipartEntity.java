// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.entity.multipart;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;

public interface IMultipartEntity
{
    Entity[] getParts();
    
    default void onUpdateParts() {
        for (final Entity entity : this.getParts()) {
            entity.func_70071_h_();
        }
    }
    
    default PartEntity create(final float radius, final float angleYaw, final float offsetY, final float sizeX, final float sizeY) {
        return this.create(radius, angleYaw, offsetY, sizeX, sizeY, 1.0f);
    }
    
    default PartEntity create(final float radius, final float angleYaw, final float offsetY, final float sizeX, final float sizeY, final float damageMultiplier) {
        return new PartEntity(this.getEntity(), radius, angleYaw, offsetY, sizeX, sizeY, damageMultiplier);
    }
    
    default EntityLiving getEntity() {
        return (EntityLiving)this;
    }
}
