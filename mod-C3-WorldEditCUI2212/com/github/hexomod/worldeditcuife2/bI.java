// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class bI extends Vec3d
{
    private Entity a;
    
    public bI(final Entity entity, final float partialTicks) {
        this(entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * partialTicks, entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * partialTicks, entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * partialTicks);
    }
    
    protected bI(final double x, final double y, final double z) {
        super(x, y, z);
    }
    
    public Entity a() {
        return this.a;
    }
    
    public double b() {
        return this.field_72450_a;
    }
    
    public double c() {
        return this.field_72448_b;
    }
    
    public double d() {
        return this.field_72449_c;
    }
}
